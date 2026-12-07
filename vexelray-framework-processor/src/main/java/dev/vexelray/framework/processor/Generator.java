package dev.vexelray.framework.processor;

import dev.vexelray.framework.api.BeforeFrame;
import dev.vexelray.framework.api.Component;
import dev.vexelray.framework.api.Hears;
import dev.vexelray.framework.api.OnMode;
import dev.vexelray.framework.api.RunMode;
import dev.vexelray.framework.api.Setting;
import dev.vexelray.framework.api.VexelApp;
import dev.vexelray.framework.api.View;
import dev.vexelray.framework.core.Phase;

import javax.annotation.processing.Filer;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Elements;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic;
import javax.tools.StandardLocation;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Writes the application's wiring: one {@code Wiring} subclass, named after the {@code @VexelApp} type and beside
 * it, that builds every live provider and component in the phase its parameters put it in.
 *
 * <h2>What it decides, and where each decision was already written</h2>
 *
 * <ul>
 *   <li><b>Phase is inferred, never declared</b> ({@code Component}, {@code Phase}): the latest phase of anything a
 *       part takes. The framework's own values carry the phase {@code Shell} hands them out from
 *       ({@link Framework}); a part that takes nothing is built in {@link Phase#CONFIG}.</li>
 *   <li><b>One provider wins per type per mode</b> ({@code Default}), which {@link Graph} has already checked, so
 *       here it is only a question of which one to call under which {@code if}.</li>
 *   <li><b>A part whose dependency is absent in a mode is absent in that mode</b> ({@code OnMode}) — worked out
 *       here and said at the build, as a note, rather than left as a null a phase later.</li>
 *   <li><b>Nothing is discovered</b>: a parameter names a type, and that type is a framework value, a
 *       {@code @Setting}, a component's own inbox or a sender on a declared topic, or exactly one part's. Anything else is a
 *       compile error naming the parameter — the first place this can be said, since only an application has a
 *       complete answer.</li>
 *   <li><b>What the shell takes back</b>: a provided {@code Appearance}, {@code InputBackend} or
 *       {@code ClipboardBackend} replaces the framework's own, and so has to exist by the phase the framework
 *       reaches for it in ({@link Framework#HAND_BACKS}); anything else {@code AutoCloseable} is closed in reverse
 *       at shutdown.</li>
 *   <li><b>Every component is on the logic lane</b> ({@code Inboxes}): its {@code @Subscribe} methods are
 *       subscriptions on an inbox named after it, on the lane it declares, and a {@code Sender<T>} it takes is its
 *       inbox's sender on {@code T}'s declared topic. A view's mailboxes are the frame's ({@code Views}), and a
 *       sender anything else takes is an ordinary publish ({@code Senders}).</li>
 *   <li><b>A job is built like a component and subscribed, not placed</b> ({@code Job}): its {@code run} is handed to
 *       {@code Jobs}, which runs each request on the job lane and publishes what it returns.</li>
 *   <li><b>A provider answering null is reported once</b> ({@code Provides}): the null is still passed on, and the
 *       wiring calls {@code Absences} where the provider is called, naming it and every part that takes its type —
 *       through {@code -shell}, which logs, since the generated code and {@code -core} do not.</li>
 * </ul>
 *
 * <p>The output is plain Java — constructor calls and method calls in dependency order, a few {@code if}s on the
 * run mode, and nothing else — so it costs a native binary what the hand-written wiring it replaces cost. It is
 * written with fully-qualified names throughout, because two parts from two packages can share a simple name.
 */
final class Generator {

    private static final Set<RunMode> EVERY_MODE = EnumSet.allOf(RunMode.class);

    private final Mirrors mirrors;
    private final Declarations declarations;
    private final Graph graph;
    private final Channels channels;
    private final Elements elements;
    private final Types types;
    private final Report report;
    private final Filer filer;

    Generator(Mirrors mirrors, Declarations declarations, Graph graph, Channels channels, Elements elements,
              Types types, Report report, Filer filer) {
        this.mirrors = mirrors;
        this.declarations = declarations;
        this.graph = graph;
        this.channels = channels;
        this.elements = elements;
        this.types = types;
        this.report = report;
        this.filer = filer;
    }

    // --- the plan --------------------------------------------------------------------------------------------

    /** One thing the wiring builds: a provider's call, or a component's construction. */
    private final class Binding {
        final Graph.Provider provider;
        final TypeElement component;
        final TypeMirror type;
        final Set<RunMode> declared;
        final List<Arg> args = new ArrayList<>();
        final List<Channels.Mailbox> mailboxes = new ArrayList<>();
        /** For a {@code @Job}, its channels; {@code component} is then the job's class. */
        Channels.JobChannel job;
        /** For a {@code @Destination}, its channels; {@code component} is then its class. */
        Channels.DestinationChannel destination;
        Set<RunMode> modes;
        Slot slot;
        Phase phase = Phase.CONFIG;
        int visit;

        Binding(Graph.Provider provider, TypeElement component, TypeMirror type, Set<RunMode> modes) {
            this.provider = provider;
            this.component = component;
            this.type = type;
            this.declared = EnumSet.copyOf(modes);
            this.modes = EnumSet.copyOf(modes);
        }

        Element element() {
            return provider != null ? provider.method() : component;
        }

        /** Whether this is a part the job lane or a thread of its own runs: a job, a source or a destination. */
        boolean part() {
            return job != null || destination != null;
        }

        String where() {
            return provider != null ? Mirrors.where(provider.method()) : Mirrors.simple(component);
        }

        List<? extends VariableElement> parameters() {
            return provider != null ? provider.method().getParameters() : constructor(component).getParameters();
        }

        /** A recipe run for its effect: called in its phase, holding nothing afterwards. */
        boolean effect() {
            return provider != null && provider.effect();
        }
    }

    /** One field of the wiring: a type, and every binding that may write it — one per mode, at most. */
    private static final class Slot {
        final TypeMirror type;
        final List<Binding> writers = new ArrayList<>();
        String field;

        Slot(TypeMirror type) {
            this.type = type;
        }

        Set<RunMode> modes() {
            Set<RunMode> out = EnumSet.noneOf(RunMode.class);
            for (Binding b : writers) {
                out.addAll(b.modes);
            }
            return out;
        }
    }

    /**
     * One parameter, resolved. Open, and asked rather than switched on: each kind knows its own expression,
     * phase, and the modes it exists in.
     */
    private interface Arg {
        String expression();

        Phase phase();

        Set<RunMode> modes();

        /** The bindings this one needs built first. */
        default List<Binding> needs() {
            return List.of();
        }

        /** The {@code @Setting} key this reads, or {@code null}. */
        default String key() {
            return null;
        }
    }

    private record RootArg(Framework.Root root) implements Arg {
        public String expression() {
            return root.expression();
        }

        public Phase phase() {
            return root.phase();
        }

        public Set<RunMode> modes() {
            return EVERY_MODE;
        }
    }

    /**
     * A component's own inbox on the logic lane, named after the component. Built in {@link Phase#CONFIG}, like the
     * bus it is made from, so a component that takes nothing else is built first.
     */
    private record InboxArg(String name, String lane, List<String> hears) implements Arg {
        public String expression() {
            StringBuilder call = new StringBuilder(Framework.INBOXES).append(".of(shell, ").append(literal(name))
                    .append(", ").append(literal(lane));
            for (String topic : hears) {
                call.append(", ").append(topic);
            }
            return call.append(')').toString();
        }

        public Phase phase() {
            return Phase.CONFIG;
        }

        public Set<RunMode> modes() {
            return EVERY_MODE;
        }
    }

    /**
     * A sender on a declared topic (ROADMAP fork 5). A component's is its own inbox's, so what it sends is queued in
     * its outbox and ordered by the tick; anything else's, a view's or a recipe's, is an ordinary publish through
     * {@code Senders}. Built in {@link Phase#CONFIG}, like the inbox and the bus.
     */
    private record SenderArg(String expression) implements Arg {
        public Phase phase() {
            return Phase.CONFIG;
        }

        public Set<RunMode> modes() {
            return EVERY_MODE;
        }
    }

    private record SettingArg(String key, String call) implements Arg {
        public String expression() {
            return call;
        }

        public Phase phase() {
            return Phase.CONFIG;
        }

        public Set<RunMode> modes() {
            return EVERY_MODE;
        }
    }

    private static final class SlotArg implements Arg {
        final Slot slot;

        SlotArg(Slot slot) {
            this.slot = slot;
        }

        public String expression() {
            return slot.field;
        }

        public Phase phase() {
            Phase latest = Phase.CONFIG;
            for (Binding b : slot.writers) {
                if (b.phase.compareTo(latest) > 0) {
                    latest = b.phase;
                }
            }
            return latest;
        }

        public Set<RunMode> modes() {
            return slot.modes();
        }

        public List<Binding> needs() {
            return slot.writers;
        }
    }

    /**
     * {@code All<T>}: every slot a provider of {@code T} writes, in the order of their providers' qualified names, and
     * none of them null, since a mode that does not build one leaves it out ({@code All.of} drops a null). It exists in
     * every mode, with what that mode builds, so it narrows nothing; it is built after every piece.
     */
    private record AllArg(String piece, List<Slot> pieces) implements Arg {
        public String expression() {
            StringBuilder call = new StringBuilder(Graph.ALL).append(".<").append(piece).append(">of(");
            for (int i = 0; i < pieces.size(); i++) {
                call.append(i == 0 ? "" : ", ").append(pieces.get(i).field);
            }
            return call.append(')').toString();
        }

        public Phase phase() {
            Phase latest = Phase.CONFIG;
            for (Slot s : pieces) {
                for (Binding b : s.writers) {
                    if (b.phase.compareTo(latest) > 0) {
                        latest = b.phase;
                    }
                }
            }
            return latest;
        }

        public Set<RunMode> modes() {
            return EVERY_MODE;
        }

        public List<Binding> needs() {
            List<Binding> out = new ArrayList<>();
            for (Slot s : pieces) {
                out.addAll(s.writers);
            }
            return out;
        }
    }

    /**
     * {@code Optional<T>}: the one provider of {@code T}, or empty when there is none, or none in this mode. Like
     * {@link AllArg} it exists in every mode, so a part that takes it is built whether or not {@code T} is.
     */
    private record OptionalArg(String piece, Slot slot) implements Arg {
        public String expression() {
            return slot == null ? "java.util.Optional.<" + piece + ">empty()"
                    : "java.util.Optional.<" + piece + ">ofNullable(" + slot.field + ")";
        }

        public Phase phase() {
            return slot == null ? Phase.CONFIG : new SlotArg(slot).phase();
        }

        public Set<RunMode> modes() {
            return EVERY_MODE;
        }

        public List<Binding> needs() {
            return slot == null ? List.of() : slot.writers;
        }
    }

    private final List<Binding> bindings = new ArrayList<>();
    private final List<Slot> slots = new ArrayList<>();
    private final Map<TypeElement, String> configurations = new LinkedHashMap<>();
    private final Set<String> fieldNames = new HashSet<>();
    /** The application being written for: what a generated name must be visible from. */
    private TypeElement app;

    /**
     * Plan and write the wiring for {@code app}, or report why not.
     *
     */
    void generate(TypeElement app) {
        this.app = app;
        // Taken by the generated code itself: a field named like a phase method's parameter or its local would
        // be shadowed by it, and the call would read the wrong thing without a word from javac.
        // "info" is the one zero-argument method Wiring declares, and each part now has an accessor named for
        // its field; the phase methods take a Shell, so a part called "model" or "gui" only overloads them.
        fieldNames.addAll(List.of("INFO", "shell", "mode", "info"));
        List<Graph.Provider> providers = graph.providersSeen();
        for (Graph.Provider p : providers) {
            Set<RunMode> wins = EnumSet.noneOf(RunMode.class);
            for (RunMode m : RunMode.values()) {
                if (p.modes().contains(m.name()) && graph.winsIn(p, m, providers)) {
                    wins.add(m);
                }
            }
            if (!wins.isEmpty()) {
                bindings.add(new Binding(p, null, p.type(), wins));
            }
        }
        for (TypeElement c : graph.componentsSeen()) {
            if (constructor(c) != null) {
                bindings.add(new Binding(null, c, c.asType(), declaredModes(c)));
            }
        }
        // A job is constructed as a component is, by its one constructor in the phase its parameters put it in, and
        // then subscribed to its topic on the job lane instead of being placed on one of its own.
        for (TypeElement j : graph.jobsSeen()) {
            if (graph.isDestination(j)) {
                Channels.DestinationChannel d = channels.destination(j);
                if (constructor(j) != null && d != null) {
                    Binding b = new Binding(null, j, j.asType(), declaredModes(j));
                    b.destination = d;
                    bindings.add(b);
                }
                continue;
            }
            Channels.JobChannel channel = channels.job(j);
            if (constructor(j) != null && channel != null) {
                Binding b = new Binding(null, j, j.asType(), declaredModes(j));
                b.job = channel;
                bindings.add(b);
            }
        }
        for (Binding b : bindings) {
            if (b.effect()) {
                continue;   // provides nothing: no field, no accessor, and nothing can take it
            }
            // A piece of an All<T> is a part of its own, held in a field of its own, and never one of a mode's
            // providers of a single type.
            Slot slot = graph.isGathered(b.type) ? newSlot(b.type) : slotFor(b.type);
            slot.writers.add(b);
            b.slot = slot;
        }
        for (Slot s : slots) {
            s.field = field(s.writers.size() == 1 && s.writers.get(0).provider != null
                    ? Mirrors.simple(s.writers.get(0).provider.method())
                    : decapitalize(Mirrors.element(s.type) != null
                        ? Mirrors.simple(Mirrors.element(s.type)) : "value"));
        }
        for (Binding b : bindings) {
            resolve(b);
        }
        if (report.failed()) {
            return;
        }
        narrowModes();
        List<Binding> order = new ArrayList<>();
        for (Binding b : bindings) {
            if (!order(b, order, new ArrayList<>())) {
                return;
            }
        }
        for (Binding b : bindings) {
            handedBackInTime(b);
            accessible(app, b);
        }
        claimMailboxes(app);
        if (report.failed()) {
            return;
        }
        write(app, order);
    }

    private Slot slotFor(TypeMirror type) {
        for (Slot s : slots) {
            if (types.isSameType(s.type, type)) {
                return s;
            }
        }
        return newSlot(type);
    }

    private Slot newSlot(TypeMirror type) {
        Slot s = new Slot(type);
        slots.add(s);
        return s;
    }

    /** Where a slot's provider is, as the order of {@code All<T>} reads it: configuration, then method. */
    private static String providedAt(Slot s) {
        Graph.Provider p = s.writers.get(0).provider;
        return p == null ? Mirrors.element(s.type).getQualifiedName().toString()
                : p.configuration().getQualifiedName() + "." + p.method().getSimpleName();
    }

    // --- resolving a parameter -------------------------------------------------------------------------------

    private void resolve(Binding b) {
        for (VariableElement p : b.parameters()) {
            Arg arg = argument(b, p);
            if (arg != null) {
                b.args.add(arg);
            }
        }
    }

    private Arg argument(Binding b, VariableElement parameter) {
        AnnotationMirror setting = mirrors.find(parameter, Setting.class);
        if (setting != null) {
            return setting(mirrors.string(setting, "value"), mirrors.string(setting, "def"), parameter.asType());
        }
        TypeMirror type = parameter.asType();
        TypeElement element = Mirrors.element(type);
        if (element != null) {
            Framework.Root root = Framework.root(element.getQualifiedName().toString());
            if (root != null) {
                return new RootArg(root);
            }
            // Graph has refused an inbox anywhere but a component's constructor.
            if (element.getQualifiedName().contentEquals(Framework.INBOX) && b.component != null && !b.part()) {
                AnnotationMirror hears = mirrors.find(b.component, Hears.class);
                List<String> heard = new ArrayList<>();
                if (hears != null) {
                    for (TypeMirror payload : mirrors.types(hears, "value")) {
                        heard.add(topic(app, b.component, payload));
                    }
                }
                return new InboxArg(b.component.getQualifiedName().toString(), declarations.lane(b.component), heard);
            }
            // Channels has refused a sender with no declared topic, and Graph a job's.
            if (Channels.isSender(parameter) && Channels.sent(parameter) != null) {
                String topic = topic(app, parameter, Channels.sent(parameter));
                boolean component = b.component != null && !b.part() && !mirrors.has(b.component, View.class);
                if (b.part() && graph.isSource(b.component)) {
                    // Outside every tick, and every message in a cause of the source's own.
                    return new SenderArg(Framework.SOURCES + ".sender(shell, "
                            + literal(b.component.getQualifiedName().toString()) + ", " + topic + ")");
                }
                return new SenderArg(component
                        ? Framework.INBOXES + ".sender(shell, " + literal(b.component.getQualifiedName().toString())
                          + ", " + literal(declarations.lane(b.component)) + ", " + topic + ")"
                        : "shell.senders().to(" + topic + ")");
            }
        }
        // Graph has refused either shape anywhere but a recipe, and a gathered type taken any other way.
        TypeMirror all = Graph.piece(type, Graph.ALL);
        if (all != null) {
            List<Slot> pieces = new ArrayList<>();
            for (Slot s : slots) {
                if (types.isSameType(s.type, all)) {
                    pieces.add(s);
                }
            }
            pieces.sort(java.util.Comparator.comparing(Generator::providedAt));
            return new AllArg(all.toString(), pieces);
        }
        TypeMirror optional = Graph.piece(type, Graph.OPTIONAL);
        if (optional != null) {
            for (Slot s : slots) {
                if (types.isSameType(s.type, optional)) {
                    return new OptionalArg(optional.toString(), s);
                }
            }
            return new OptionalArg(optional.toString(), null);
        }
        for (Slot s : slots) {
            if (types.isSameType(s.type, type)) {
                return new SlotArg(s);
            }
        }
        if (type.getKind().isPrimitive()) {
            error(parameter, b.where() + " takes " + Mirrors.simple(parameter) + ", a " + type + ", and nothing"
                    + " supplies a bare value. Bind it with @Setting");
        } else {
            error(parameter, b.where() + " takes " + Mirrors.simple(parameter) + ", a " + type + ", and nothing"
                    + " provides one. Write a @Provides method returning " + type + ", or take something the"
                    + " framework supplies — the Shell, the Gui, the GuiApp and the rest of its accessors");
        }
        return null;
    }

    /** {@code shell.setting(...)} with a default literal of the parameter's own type — the overload picks the type. */
    private Arg setting(String key, String def, TypeMirror type) {
        String k = literal(key);
        TypeKind kind = type.getKind();
        if (kind == TypeKind.INT) {
            return new SettingArg(key, "shell.setting(" + k + ", " + Integer.parseInt(def) + ")");
        }
        if (kind == TypeKind.LONG) {
            return new SettingArg(key, "shell.setting(" + k + ", " + Long.parseLong(def) + "L)");
        }
        if (kind == TypeKind.FLOAT) {
            return new SettingArg(key, "shell.setting(" + k + ", " + floatLiteral(Float.parseFloat(def)) + ")");
        }
        if (kind == TypeKind.BOOLEAN) {
            return new SettingArg(key, "shell.setting(" + k + ", " + def + ")");
        }
        TypeElement element = Mirrors.element(type);
        if (element != null && element.getQualifiedName().contentEquals("java.util.List")) {
            return new SettingArg(key, "shell.settingList(" + k + ")");
        }
        return new SettingArg(key, "shell.setting(" + k + ", " + literal(def) + ")");
    }

    // --- modes -----------------------------------------------------------------------------------------------

    /**
     * Narrow each binding to the modes all of its dependencies exist in, until nothing moves. Monotone — a set
     * only ever loses members — so it stops.
     */
    private void narrowModes() {
        boolean moved = true;
        while (moved) {
            moved = false;
            for (Binding b : bindings) {
                Set<RunMode> modes = EnumSet.copyOf(b.declared);
                for (Arg a : b.args) {
                    modes.retainAll(a.modes());
                }
                if (!modes.equals(b.modes)) {
                    b.modes = modes.isEmpty() ? EnumSet.noneOf(RunMode.class) : modes;
                    moved = true;
                }
            }
        }
        for (Binding b : bindings) {
            if (b.modes.isEmpty()) {
                error(b.element(), b.where() + " is never built: in every mode it would exist in (" + b.declared
                        + "), something it takes does not. Guard its dependency to the same modes, or"
                        + " this one to fewer");
            } else if (!b.modes.equals(b.declared)) {
                report.printMessage(Diagnostic.Kind.NOTE, b.where() + " is built only in " + b.modes
                        + ", because something it takes exists only there", b.element());
            }
        }
    }

    /** A component's own {@code @OnMode}; empty or absent means every mode. */
    private Set<RunMode> declaredModes(Element element) {
        AnnotationMirror onMode = mirrors.find(element, OnMode.class);
        Set<String> listed = onMode == null ? Set.of() : mirrors.constants(onMode, "value");
        if (listed.isEmpty()) {
            return EVERY_MODE;
        }
        Set<RunMode> out = EnumSet.noneOf(RunMode.class);
        for (String name : listed) {
            out.add(RunMode.valueOf(name));
        }
        return out;
    }

    // --- phase and order -------------------------------------------------------------------------------------

    /**
     * Depth first: a binding's phase is the latest of its arguments', and it is placed after everything it needs.
     * A binding met again while it is still being visited is a cycle, reported with the path that closed it.
     */
    private boolean order(Binding b, List<Binding> order, List<Binding> path) {
        if (b.visit == 2) {
            return true;
        }
        if (b.visit == 1) {
            StringBuilder cycle = new StringBuilder();
            for (int i = path.indexOf(b); i < path.size(); i++) {
                cycle.append(path.get(i).where()).append(" -> ");
            }
            error(b.element(), "A cycle: " + cycle + b.where() + ". Something has to be built first, and here"
                    + " everything needs something built after it. Break it with a publish rather than a"
                    + " reference");
            return false;
        }
        b.visit = 1;
        path.add(b);
        Phase phase = Phase.CONFIG;
        for (Arg a : b.args) {
            for (Binding need : a.needs()) {
                if (!order(need, order, path)) {
                    return false;
                }
            }
            if (a.phase().compareTo(phase) > 0) {
                phase = a.phase();
            }
        }
        // A view's mailboxes are the Gui's, which is handed out in TREE: a view taking nothing later is built then.
        if (b.component != null && mirrors.has(b.component, View.class) && phase.compareTo(Phase.TREE) < 0) {
            phase = Phase.TREE;
        }
        b.phase = phase;
        path.remove(path.size() - 1);
        b.visit = 2;
        order.add(b);
        return true;
    }

    /**
     * A value the framework takes back is taken at a fixed moment, so what provides it has to be built by then: the
     * look before the first widget reads a role, the input backend before the window exists, the clipboard before
     * it is installed.
     */
    private void handedBackInTime(Binding b) {
        Framework.HandBack handBack = handBack(b.type);
        if (handBack != null && b.phase.compareTo(handBack.last()) > 0) {
            error(b.element(), b.where() + " provides the " + Mirrors.simple(Mirrors.element(b.type))
                    + ", and takes something that exists only from " + b.phase + ". " + handBack.why()
                    + " — so it can be built only out of values that exist by " + handBack.last());
        }
    }

    private static Framework.HandBack handBack(TypeMirror type) {
        TypeElement element = Mirrors.element(type);
        return element == null ? null : Framework.handBack(element.getQualifiedName().toString());
    }

    /**
     * The declared constant a channel of {@code payload} is, as the wiring writes it: what a mailbox subscribes to and a
     * sender sends on, so the channel's kind is its declaration's and every subscriber hears it alike. {@link Channels}
     * has refused a payload with none or with several, so there is exactly one by the time anything is written.
     */
    private String topic(TypeElement app, Element at, TypeMirror payload) {
        VariableElement constant = channels.topicOf(payload);
        if (!visibleFrom(app, constant) || !visibleFrom(app, constant.getEnclosingElement())) {
            error(at, "the topic " + Topics.expression(constant) + " is not visible from " + Mirrors.simple(app)
                    + "'s package, where the generated wiring names it. Make it public");
        }
        return Topics.expression(constant);
    }

    // --- mailboxes -------------------------------------------------------------------------------------------

    /**
     * Each component's {@code @Subscribe} methods become mailboxes on its inbox, or a view's in its frame, subscribed
     * where the component is constructed.
     */
    private void claimMailboxes(TypeElement app) {
        for (Binding b : bindings) {
            if (b.component == null) {
                continue;
            }
            for (Channels.Mailbox m : channels.mailboxes(b.component)) {
                b.mailboxes.add(m);
                if (!visibleFrom(app, m.method())) {
                    error(m.method(), "@Subscribe " + m.where() + " is not visible from " + Mirrors.simple(app)
                            + "'s package, where the generated wiring hands it to the mailbox. Make it public");
                }
            }
        }
    }

    // --- visibility ------------------------------------------------------------------------------------------

    private void accessible(TypeElement app, Binding b) {
        if (b.provider != null) {
            ExecutableElement method = b.provider.method();
            if (!visibleFrom(app, method) || !visibleFrom(app, b.provider.configuration())) {
                error(method, "@Provides " + b.where() + " is not visible from " + Mirrors.simple(app)
                        + "'s package, where the generated wiring calls it. A starter's configuration and its"
                        + " providers are public");
            }
        } else if (!visibleFrom(app, b.component) || !visibleFrom(app, constructor(b.component))) {
            error(b.component, (!b.part() ? "@Component " : graph.kind(b.component) + " ")
                    + b.where() + " is not visible from "
                    + Mirrors.simple(app) + "'s package, where the generated wiring constructs it");
        } else if (b.job != null && !visibleFrom(app, b.job.run())) {
            error(b.job.run(), Mirrors.where(b.job.run()) + " is not visible from " + Mirrors.simple(app)
                    + "'s package, where the generated wiring hands it to the job lane. Make it public");
        }
    }

    private boolean visibleFrom(TypeElement app, Element element) {
        for (Element e = element; e != null && e.getKind() != ElementKind.PACKAGE; e = e.getEnclosingElement()) {
            if (e.getModifiers().contains(Modifier.PRIVATE)) {
                return false;
            }
            if (!e.getModifiers().contains(Modifier.PUBLIC)
                    && !elements.getPackageOf(e).equals(elements.getPackageOf(app))) {
                return false;
            }
        }
        return true;
    }

    // --- writing ---------------------------------------------------------------------------------------------

    private void write(TypeElement app, List<Binding> order) {
        PackageElement pkg = elements.getPackageOf(app);
        String name = Mirrors.simple(app) + "Wiring";
        String qualified = pkg.isUnnamed() ? name : pkg.getQualifiedName() + "." + name;
        AnnotationMirror vexelApp = mirrors.find(app, VexelApp.class);

        Set<String> keys = new LinkedHashSet<>();
        for (Binding b : order) {
            for (Arg a : b.args) {
                if (a.key() != null) {
                    keys.add(a.key());
                }
            }
        }
        StringBuilder src = new StringBuilder();
        if (!pkg.isUnnamed()) {
            src.append("package ").append(pkg.getQualifiedName()).append(";\n\n");
        }
        src.append("/**\n")
                .append(" * What {@link ").append(Mirrors.simple(app)).append("} builds, and in which phase —")
                .append(" generated from its annotations by\n")
                .append(" * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides}")
                .append(" methods and components\n")
                .append(" * it was generated from, and it follows.\n")
                .append(" */\n")
                .append("@javax.annotation.processing.Generated(\"dev.vexelray.framework.processor.VexelProcessor\")\n")
                .append("final class ").append(name).append(" extends ").append(Framework.WIRING).append(" {\n\n");

        src.append("    private static final ").append(Framework.APP_INFO).append(" INFO = new ")
                .append(Framework.APP_INFO).append("(\n            ")
                .append(literal(mirrors.string(vexelApp, "name"))).append(", ")
                .append(literal(mirrors.string(vexelApp, "title"))).append(", ")
                .append(mirrors.value(vexelApp, "width")).append(", ")
                .append(mirrors.value(vexelApp, "height")).append(",\n            java.util.Set.of(");
        String sep = "";
        for (String k : keys) {
            src.append(sep).append(literal(k));
            sep = ", ";
        }
        src.append("));\n\n");

        for (Binding b : order) {
            if (b.provider != null && !b.provider.method().getModifiers().contains(Modifier.STATIC)) {
                TypeElement config = b.provider.configuration();
                if (!configurations.containsKey(config)) {
                    String field = field(decapitalize(Mirrors.simple(config)));
                    configurations.put(config, field);
                    src.append("    private final ").append(config.getQualifiedName()).append(' ').append(field)
                            .append(" = new ").append(config.getQualifiedName()).append("();\n");
                }
            }
        }
        for (Slot s : slots) {
            src.append("    private ").append(s.type).append(' ').append(s.field).append(";\n");
        }
        src.append("\n    @Override\n    public ").append(Framework.APP_INFO).append(" app() {\n")
                .append("        return INFO;\n    }\n");
        // What the application was built from: vexelray-build-maven-plugin wrote its bill into the class output before
        // anything compiled, and it becomes a constant here, so nothing is read at run time and a native image needs
        // no resource for it. Without the plugin the shell's default, BuildInfo.UNKNOWN, stands, and the build says so.
        java.util.Properties bill = BuildBill.read(filer);
        if (bill != null) {
            src.append("\n    @Override\n    public ").append(Framework.BUILD_INFO).append(" build() {\n")
                    .append("        return new ").append(Framework.BUILD_INFO).append("(\n                ")
                    .append(literal(bill.getProperty("group", "-"))).append(", ")
                    .append(literal(bill.getProperty("artifact", "-"))).append(", ")
                    .append(literal(bill.getProperty("version", "-"))).append(",\n                ")
                    .append(literal(bill.getProperty("source", "unknown"))).append(",\n                java.util.List.of(");
            List<String> stack = BuildBill.stack(bill);
            for (int i = 0; i < stack.size(); i++) {
                src.append(i == 0 ? "\n                        " : ",\n                        ")
                        .append(literal(stack.get(i)));
            }
            // What the About window shows besides the identity. A bill from before the plugin wrote these leaves them
            // empty, and the window says so rather than this inventing them.
            src.append("),\n                ").append(literal(bill.getProperty("name", "").trim())).append(", ")
                    .append(literal(bill.getProperty("built", "").trim())).append(",\n                ")
                    .append(literal(bill.getProperty("notices", "").trim()))
                    .append(",\n                java.util.Map.ofEntries(");
            int n = 0;
            for (java.util.Map.Entry<String, String> e : BuildBill.issues(bill).entrySet()) {
                src.append(n++ == 0 ? "\n                        " : ",\n                        ")
                        .append("java.util.Map.entry(").append(literal(e.getKey())).append(", ")
                        .append(literal(e.getValue())).append(')');
            }
            src.append("));\n    }\n");
            // The name its windows go by on the desktop, which the pom may have set apart from the coordinates. A bill
            // from before the plugin wrote it leaves Wiring's default, the coordinates, which is the same thing.
            String appId = bill.getProperty("app.id");
            if (appId != null && !appId.isBlank()) {
                src.append("\n    @Override\n    public String appId() {\n        return ").append(literal(appId.trim()))
                        .append(";\n    }\n");
            }
        } else {
            report.printMessage(javax.tools.Diagnostic.Kind.NOTE, "the build identity of " + qualified
                    + " is unknown: its pom does not run vexelray-build-maven-plugin's identify goal, so the"
                    + " discovery file and hello will say source=unknown (see vexelray-build/README.md)");
        }
        // The declared message graph (Channels.text), for the Inspector's bus circuit: a constant, so a native image
        // carries it with no resource and no reflection, handed to the shell like the build identity above, which the
        // automation module passes on to BusGraph. Always written, since a wiring that declares no channel has an empty
        // graph, which is an answer; a hand-written wiring has none.
        // A topic's kind is its constant's, read when this class loads rather than guessed here: a channel declared in a
        // library this compilation has no source of says it all the same. One the wiring cannot see is read from its
        // declaration's source, or said unknown.
        src.append("\n    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */\n")
                .append("    static final String BUS_GRAPH =");
        Channels.GraphText text = channels.text(graph.componentsSeen(), graph.jobsSeen(), graph);
        List<String> lines = text.lines();
        for (int i = 0; i < lines.size(); i++) {
            src.append(i == 0 ? "\n            " : "\n            + ").append(literal(lines.get(i) + "\n"));
        }
        for (TypeMirror payload : text.topics()) {
            VariableElement constant = channels.topicOf(payload);
            String topicName = Topics.name(payload);
            if (constant != null && visibleFrom(app, constant) && visibleFrom(app, constant.getEnclosingElement())) {
                String c = Topics.expression(constant);
                src.append("\n            + ").append(literal("topic " + topicName + " kind=")).append(" + (").append(c)
                        .append(".kind() == sibarum.atchung.Topic.Kind.STATE ? \"state\\n\" : ").append(c)
                        .append(".keyed() ? \"edge keyed\\n\" : \"edge\\n\")");
            } else {
                String kind = constant == null ? null : channels.kindWritten(constant);
                src.append("\n            + ").append(literal("topic " + topicName + " kind=" + (kind == null ? "?" : kind)
                        + "\n"));
            }
        }
        src.append(";\n\n    @Override\n    public String busGraph() {\n        return BUS_GRAPH;\n    }\n");
        // The channels the graph names, as their constants: what the automation socket's hear subscribes to, so a script
        // can name a channel only by a topic line above and nothing reflects to find its constant. The same constants the
        // topic lines read their kind from, and the same visibility test: one the wiring cannot see is left out, and
        // hear says so when it is named. Always written, an empty list included.
        src.append("\n    @Override\n    public java.util.List<sibarum.atchung.Topic<?>> topics() {\n"
                + "        return java.util.List.of(");
        String topicComma = "";
        for (TypeMirror payload : text.topics()) {
            VariableElement constant = channels.topicOf(payload);
            if (constant != null && visibleFrom(app, constant) && visibleFrom(app, constant.getEnclosingElement())) {
                src.append(topicComma).append("\n                ").append(Topics.expression(constant));
                topicComma = ",";
            }
        }
        src.append(");\n    }\n");
        // Another of itself, for a replay to build the components again from (ROADMAP Done means 5).
        src.append("\n    @Override\n    public ").append(Framework.WIRING).append(" again() {\n        return new ")
                .append(name).append("();\n    }\n");        // A component takes the compute queue, so the device is made with one to lend it (T3.1). Graph has made sure
        // it is one component and no provider.
        if (order.stream().anyMatch(b -> b.args.stream().anyMatch(a -> a instanceof RootArg r
                && r.root().type().equals(Framework.COMPUTE_QUEUE)))) {
            src.append("\n    @Override\n    public boolean computeQueue() {\n        return true;\n    }\n");
        }
        // Parts hear CloseRequested, so every window's close is asked of each in turn, in this order, and waits for each
        // one's CloseAnswer. Channels has made sure every one of them answers.
        if (!channels.closeHearers().isEmpty()) {
            src.append("\n    @Override\n    public java.util.List<String> closeHearers() {\n        return java.util.List.of(");
            String comma = "";
            for (String h : channels.closeHearers()) {
                src.append(comma).append(literal(h));
                comma = ", ";
            }
            src.append(");\n    }\n");
        }
        // Each Ask's answer is addressed to the part that asked; these are the addresses something hears, so the dialogs
        // can say when a choice is offered from anywhere else. Always written, an empty list included: none is an answer.
        src.append("\n    @Override\n    public java.util.List<String> answerHearers() {\n        return java.util.List.of(");
        String answerComma = "";
        for (String h : channels.answerHearers()) {
            src.append(answerComma).append(literal(h));
            answerComma = ", ";
        }
        src.append(");\n    }\n");
        // The mark, by name: the shell decodes it at WINDOW, beside this class, so the name is resolved exactly as
        // Declarations.icon found it. Registered for native-image here too, so no application writes that by hand --
        // and its window and background variants with it (pix-window.ico and pix-background.ico beside pix.ico, see
        // the shell's Mark.window and Mark.background), which the shell looks for and is not obliged to find: a glob
        // that matches nothing registers nothing. The same for what the icon plugin's pair goal makes beside it from the
        // same drawing: the mark as an SDG ({@code pix.sdgb}), which About and a splash draw, and its art pair
        // ({@code pix.pair} and {@code pix-104.vxpx} and so on), which About condenses.
        List<String> former = mirrors.strings(vexelApp, "formerNames");
        if (!former.isEmpty()) {
            src.append("\n    @Override\n    public java.util.List<String> formerNames() {\n        return java.util.List.of(");
            for (int i = 0; i < former.size(); i++) {
                src.append(i == 0 ? "" : ", ").append(literal(former.get(i)));
            }
            src.append(");\n    }\n");
        }
        if (Boolean.TRUE.equals(mirrors.value(vexelApp, "startsHidden"))) {
            src.append("\n    @Override\n    public boolean startsHidden() {\n        return true;\n    }\n");
        }
        String icon = mirrors.string(vexelApp, "icon");
        if (!icon.isEmpty()) {
            src.append("\n    @Override\n    public String icon() {\n        return ").append(literal(icon))
                    .append(";\n    }\n");
            String path = Declarations.iconPath(app, icon);
            int dot = path.lastIndexOf('.');
            String stem = dot <= path.lastIndexOf('/') + 1 ? null : path.substring(0, dot);
            nativeResource(app, qualified, stem == null ? List.of(path)
                    : List.of(path, stem + "-window" + path.substring(dot), stem + "-background" + path.substring(dot),
                            stem + ".sdgb", stem + ".pair", stem + "-*.vxpx"));
        }

        // What was built, readable by whoever holds the wiring: a test, or a capture that has just called
        // VexelApplication.tree. Package-private like the class, typed, and checked by javac -- no lookup by
        // class, so nothing here reflects. Null until the phase that builds it has run, and in a run mode that
        // does not build it.
        for (Slot s : slots) {
            src.append("\n    /** The {@code ").append(s.field).append("} this wiring built; null before its phase, or in a mode that does not build it. */\n")
                    .append("    ").append(s.type).append(' ').append(s.field).append("() {\n")
                    .append("        return ").append(s.field).append(";\n    }\n");
        }

        for (Phase phase : Phase.values()) {
            List<Binding> here = new ArrayList<>();
            for (Binding b : order) {
                if (b.phase == phase) {
                    here.add(b);
                }
            }
            if (here.isEmpty()) {
                continue;
            }
            src.append("\n    @Override\n    public void ").append(Framework.method(phase)).append('(')
                    .append(Framework.SHELL).append(" shell) {\n");
            boolean guarded = false;
            for (Binding b : here) {
                guarded |= !b.modes.equals(EVERY_MODE);
            }
            if (guarded) {
                src.append("        String mode = shell.launch().mode();\n");
            }
            for (Binding b : here) {
                statement(b, src);
            }
            src.append("    }\n");
        }
        src.append("}\n");

        try (Writer out = filer.createSourceFile(qualified, app).openWriter()) {
            out.write(src.toString());
        } catch (IOException e) {
            error(app, "could not write " + qualified + ": " + e.getMessage());
        }
    }

    /**
     * A resource the generated wiring opens, registered for native-image beside the classes: elektroq's rule, that
     * what a processor makes the program reach, the processor also declares. GraalVM reads every
     * {@code META-INF/native-image/<dir>/<dir>/reachability-metadata.json} on the class path, so a directory of the
     * framework's own, keyed by the wiring, cannot meet the application's own metadata or another wiring's.
     */
    private void nativeResource(TypeElement app, String wiring, List<String> paths) {
        String file = "META-INF/native-image/dev.vexelray.framework.generated/" + wiring + "/reachability-metadata.json";
        StringBuilder globs = new StringBuilder();
        for (String path : paths) {
            globs.append(globs.isEmpty() ? "" : ",\n").append("    {\n      \"glob\": ").append(literal(path))
                    .append("\n    }");
        }
        String json = "{\n  \"resources\": [\n" + globs + "\n  ]\n}\n";
        try (Writer out = filer.createResource(StandardLocation.CLASS_OUTPUT, "", file, app).openWriter()) {
            out.write(json);
        } catch (IOException e) {
            error(app, "could not write " + file + ": " + e.getMessage());
        }
    }

    private void statement(Binding b, StringBuilder src) {
        String indent = "        ";
        boolean guard = !b.modes.equals(EVERY_MODE);
        if (guard) {
            src.append(indent).append("if (");
            String or = "";
            for (RunMode m : b.modes) {
                src.append(or).append(Framework.mode(m)).append(".equals(mode)");
                or = " || ";
            }
            src.append(") {\n");
            indent += "    ";
        }
        StringBuilder args = new StringBuilder();
        String sep = "";
        for (Arg a : b.args) {
            args.append(sep).append(a.expression());
            sep = ", ";
        }
        if (b.effect()) {
            // Called for what it does. Nothing to hold, hand back, close or report as absent.
            ExecutableElement method = b.provider.method();
            String target = method.getModifiers().contains(Modifier.STATIC)
                    ? b.provider.configuration().getQualifiedName().toString()
                    : configurations.get(b.provider.configuration());
            src.append(indent).append(target).append('.').append(Mirrors.simple(method)).append('(').append(args)
                    .append(");\n");
            if (guard) {
                src.append("        }\n");
            }
            return;
        }
        String field = b.slot.field;
        src.append(indent).append(field).append(" = ");
        if (b.provider != null) {
            ExecutableElement method = b.provider.method();
            String target = method.getModifiers().contains(Modifier.STATIC)
                    ? b.provider.configuration().getQualifiedName().toString()
                    : configurations.get(b.provider.configuration());
            src.append(target).append('.').append(Mirrors.simple(method)).append('(').append(args).append(");\n");
        } else {
            src.append("new ").append(b.component.getQualifiedName()).append('(').append(args).append(");\n");
        }

        List<String> after = new ArrayList<>();
        Framework.HandBack handBack = handBack(b.type);
        if (handBack != null) {
            after.add("shell." + handBack.setter() + "(" + field + ");");
        }
        TypeElement closeable = elements.getTypeElement("java.lang.AutoCloseable");
        if ((handBack == null || !handBack.owned())
                && closeable != null && types.isAssignable(b.type, closeable.asType())) {
            after.add("shell.disposer().register(" + field + ");");
        }
        boolean view = b.component != null && mirrors.has(b.component, View.class);
        for (Channels.Mailbox m : b.mailboxes) {
            StringBuilder keys = new StringBuilder();
            for (String k : m.keys()) {
                keys.append(", ").append(literal(k));
            }
            // Each part is asked to close in its turn, by a request addressed to it: it hears only those.
            // And hears only the answers to its own questions, by the same address.
            if (Topics.name(m.payload()).equals(Framework.CLOSE_REQUESTED)
                    || Topics.name(m.payload()).equals(Framework.ANSWER)) {
                keys.append(", ").append(literal(b.component.getQualifiedName().toString()));
            }
            String topic = topic(app, m.method(), m.payload());
            String subscriber = field + "::" + Mirrors.simple(m.method());
            after.add(view
                    ? Framework.VIEWS + ".mailbox(shell.gui(), " + literal(m.name()) + ", " + topic + ", "
                      + subscriber + ", " + m.capacity() + keys + ");"
                    : Framework.INBOXES + ".mailbox(shell, " + literal(b.component.getQualifiedName().toString())
                      + ", " + literal(declarations.lane(b.component)) + ", " + literal(m.name()) + ", " + topic
                      + ", " + subscriber + ", " + m.capacity() + keys + ");");
        }
        ExecutableElement draw = view ? declarations.drawOf(b.component) : null;
        if (draw != null && draw.getParameters().size() == 3) {
            // The asked half, handed the view's state as it is on each frame: the field is read in the frame, so a
            // @Subscribe method that replaced it in this frame's widget tick is drawn in this frame.
            List<VariableElement> holders = Declarations.stateFields(b.component, draw.getParameters().get(0).asType());
            if (holders.size() == 1) {
                VariableElement state = holders.get(0);
                if (!visibleFrom(app, draw) || !visibleFrom(app, state)) {
                    error(draw, "@Draw " + Mirrors.where(draw) + " or its state field " + Mirrors.simple(state)
                            + " is not visible from " + Mirrors.simple(app) + "'s package, where the generated wiring"
                            + " calls the one with the other. Make both public");
                }
                // Asked by the tree of the window the view's nodes are in, which only the view can say (@View.window):
                // the main tree ignores a node that is not in it, so a satellite's view asked there is never seen
                // (Inspector FN-18). Its mailboxes stay on the main tree, which ticks while a satellite is closed.
                String window = mirrors.string(mirrors.find(b.component, View.class), "window");
                String tree = window.isEmpty() ? "shell.gui()"
                        : Framework.VIEWS + ".tree(shell, " + literal(window) + ")";
                after.add(Framework.VIEWS + ".draw(" + tree + ", (frame, out) -> "
                        + b.component.getQualifiedName() + "." + Mirrors.simple(draw) + "(" + field + "."
                        + Mirrors.simple(state) + ", frame, out));");
            }
        }
        if (b.destination != null) {
            after.add(destination(app, b.destination, field));
        } else if (b.job != null && graph.isSource(b.component)) {
            // A run per key of the request, each on a thread of its own: Sources. A run that takes no Closer is handed
            // one all the same, and ignores it. Sources hands the runtime's Closer; a run takes the framework's, the
            // same one method, until the generic annotations move at M4.
            Channels.JobChannel j = b.job;
            TypeMirror stop = channels.stopType(b.component);
            String run = j.run().getParameters().size() == 2
                    ? "(request, closer) -> " + field + ".run(request, closer::closeOnStop)"
                    : "(request, closer) -> " + field + ".run(request)";
            after.add(Framework.SOURCES + ".run(shell, " + literal(j.name()) + ", "
                    + literal(threadName(Mirrors.simple(b.component))) + ", " + topic(app, j.run(), j.request()) + ", "
                    + run + ", " + topic(app, j.run(), j.replyType()) + ", "
                    + (stop == null ? "null" : topic(app, b.component, stop)) + ");");
        } else if (b.job != null) {
            Channels.JobChannel j = b.job;
            String request = topic(app, j.run(), j.request());
            after.add(j.replyType() == null
                    ? Framework.JOBS + ".effect(shell, " + literal(j.name()) + ", " + request + ", " + field + "::run);"
                    : Framework.JOBS + ".reply(shell, " + literal(j.name()) + ", " + request + ", " + field
                      + "::run, " + topic(app, j.run(), j.replyType()) + ");");
        }
        // A provider may answer null, which means absent (Provides): reported here, once, since a provider is called
        // once, naming what is then built with the null. A constructor cannot return null, and a primitive is never
        // absent.
        String absent = b.provider != null && !b.type.getKind().isPrimitive() ? absence(b, handBack) : null;
        if (!after.isEmpty()) {
            src.append(indent).append("if (").append(field).append(" != null) {\n");
            for (String line : after) {
                src.append(indent).append("    ").append(line).append('\n');
            }
            src.append(indent).append(absent != null ? "} else {\n" : "}\n");
        } else if (absent != null) {
            src.append(indent).append("if (").append(field).append(" == null) {\n");
        }
        if (absent != null) {
            src.append(indent).append("    ").append(absent).append('\n');
            src.append(indent).append("}\n");
        }
        if (guard) {
            src.append("        }\n");
        }
    }

    /**
     * The call reporting that provider {@code b} answered null: its name, its type, and every part that takes that
     * type — each one that a mode guards named only when the run is in one of its modes, since only then is it
     * built with the null. A hand-back's report also says the framework keeps its own.
     */
    private String absence(Binding b, Framework.HandBack handBack) {
        TypeElement element = Mirrors.element(b.type);
        StringBuilder call = new StringBuilder(Framework.ABSENCES)
                .append(handBack != null ? ".handedBack(" : ".provided(")
                .append(literal(b.where())).append(", ")
                .append(literal(element != null ? Mirrors.simple(element) : b.type.toString()));
        for (Binding d : bindings) {
            boolean takes = false;
            for (Arg a : d.args) {
                takes |= a instanceof SlotArg s && s.slot == b.slot;
            }
            if (!takes) {
                continue;
            }
            call.append(", ");
            if (d.modes.equals(EVERY_MODE)) {
                call.append(literal(d.where()));
                continue;
            }
            call.append('(');
            String or = "";
            for (RunMode m : d.modes) {
                call.append(or).append(Framework.mode(m)).append(".equals(shell.launch().mode())");
                or = " || ";
            }
            call.append(" ? ").append(literal(d.where())).append(" : null)");
        }
        return call.append(");").toString();
    }

    // --- names and literals ----------------------------------------------------------------------------------

    /** A field name not yet taken, and not a keyword. */
    private String field(String wanted) {
        String base = SourceVersion.isName(wanted) ? wanted : wanted + "Value";
        String name = base;
        for (int i = 2; !fieldNames.add(name); i++) {
            name = base + i;
        }
        return name;
    }

    private static String identifier(String text) {
        StringBuilder out = new StringBuilder();
        boolean upper = false;
        for (char c : text.toCharArray()) {
            if (Character.isJavaIdentifierPart(c)) {
                out.append(upper ? Character.toUpperCase(c) : c);
                upper = false;
            } else {
                upper = true;
            }
        }
        return out.isEmpty() ? "lane" : out.toString();
    }

    private static String decapitalize(String s) {
        return s.isEmpty() ? s : Character.toLowerCase(s.charAt(0)) + s.substring(1);
    }

    private static String capitalize(String s) {
        return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private static String floatLiteral(float f) {
        if (Float.isNaN(f)) {
            return "Float.NaN";
        }
        if (Float.isInfinite(f)) {
            return f > 0 ? "Float.POSITIVE_INFINITY" : "Float.NEGATIVE_INFINITY";
        }
        return Float.toString(f) + "f";
    }

    /**
     * The call that puts a destination on its topics: a connection per key of its request, or one opened at start when
     * {@code open} takes nothing; each {@code write} on its message's topic, typed so the overload is the one meant.
     */
    private String destination(TypeElement app, Channels.DestinationChannel d, String field) {
        String connection = d.connection().toString();
        for (ExecutableElement m : List.of(d.open(), d.close())) {
            if (!visibleFrom(app, m)) {
                error(m, Mirrors.where(m) + " is not visible from " + Mirrors.simple(app) + "'s package, where the"
                        + " generated wiring calls it. Make it public");
            }
        }
        StringBuilder writes = new StringBuilder("java.util.List.of(");
        for (int i = 0; i < d.writes().size(); i++) {
            ExecutableElement w = d.writes().get(i);
            if (!visibleFrom(app, w)) {
                error(w, Mirrors.where(w) + " is not visible from " + Mirrors.simple(app) + "'s package, where the"
                        + " generated wiring calls it. Make it public");
            }
            TypeMirror message = Channels.DestinationChannel.message(w);
            writes.append(i == 0 ? "" : ", ").append(Framework.DESTINATIONS).append(".<").append(connection)
                    .append(", ").append(message).append(">write(").append(topic(app, w, message))
                    .append(", (c, m) -> ").append(field).append(".write(c, m))");
        }
        writes.append(")");
        String name = literal(d.name());
        String thread = literal(threadName(Mirrors.simple(d.part())));
        String close = "c -> " + field + ".close(c)";
        if (d.request() == null) {
            return Framework.DESTINATIONS + ".<" + connection + ">atStart(shell, " + name + ", " + thread + ", () -> "
                    + field + ".open(), " + close + ", " + writes + ");";
        }
        String reply = d.replyType() == null ? "java.lang.Object" : d.replyType().toString();
        TypeMirror stop = channels.stopType(d.part());
        return Framework.DESTINATIONS + ".<" + d.request() + ", " + connection + ", " + reply + ">keyed(shell, " + name
                + ", " + thread + ", " + topic(app, d.open(), d.request()) + ", q -> " + field + ".open(q), "
                + (d.run() == null ? "null, null" : "(q, c) -> " + field + ".run(q, c), "
                + topic(app, d.run(), d.replyType()))
                + ", " + (stop == null ? "null" : topic(app, d.part(), stop)) + ", " + close + ", " + writes + ");";
    }

    /** A source's thread name after {@code vexel-source-}: its simple name in lower case, words joined by hyphens. */
    static String threadName(String simple) {
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < simple.length(); i++) {
            char c = simple.charAt(i);
            if (Character.isUpperCase(c) && i > 0 && !Character.isUpperCase(simple.charAt(i - 1))) {
                out.append('-');
            }
            out.append(Character.toLowerCase(c));
        }
        return out.toString();
    }

    /** A Java string literal, escaped so any text survives the trip into source. */
    static String literal(String s) {
        StringBuilder out = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            if (c == '"' || c == '\\') {
                out.append('\\').append(c);
            } else if (c == '\n') {
                out.append("\\n");
            } else if (c == '\r') {
                out.append("\\r");
            } else if (c == '\t') {
                out.append("\\t");
            } else if (c < 0x20 || c > 0x7e) {
                out.append(String.format(Locale.ROOT, "\\u%04x", (int) c));
            } else {
                out.append(c);
            }
        }
        return out.append('"').toString();
    }

    /** The one non-private constructor, or {@code null} — already reported by {@link Declarations}. */
    private static ExecutableElement constructor(TypeElement type) {
        ExecutableElement found = null;
        for (Element e : type.getEnclosedElements()) {
            if (e.getKind() == ElementKind.CONSTRUCTOR && !e.getModifiers().contains(Modifier.PRIVATE)) {
                if (found != null) {
                    return null;
                }
                found = (ExecutableElement) e;
            }
        }
        return found;
    }

    private void error(Element element, String message) {
        report.printMessage(Diagnostic.Kind.ERROR, message, element);
    }
}
