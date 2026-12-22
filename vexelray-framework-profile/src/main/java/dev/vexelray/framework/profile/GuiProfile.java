package dev.vexelray.framework.profile;

import dev.vexelray.runtime.model.Channel;
import dev.vexelray.runtime.model.Entry;
import dev.vexelray.runtime.model.Generator;
import dev.vexelray.runtime.model.Mailbox;
import dev.vexelray.runtime.model.Model;
import dev.vexelray.runtime.model.Param;
import dev.vexelray.runtime.model.Part;
import dev.vexelray.runtime.model.Plan;
import dev.vexelray.runtime.model.Problem;
import dev.vexelray.runtime.model.Rule;
import dev.vexelray.runtime.spi.Check;
import dev.vexelray.runtime.spi.HandBack;
import dev.vexelray.runtime.spi.Profile;
import dev.vexelray.runtime.spi.Root;
import dev.vexelray.runtime.spi.SettingSource;
import dev.vexelray.runtime.spi.Stage;
import dev.vexelray.runtime.spi.ViewDriver;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * What a {@code @VexelApp} is, as vexelray-runtime's processor asks a kind of executable (runtime-migration.md §2):
 * the old processor's {@code Framework} table, written as a {@link Profile}. The runtime reads and checks the program
 * and writes its wiring; this says what is the window's.
 *
 * <p><b>Named by string</b>, as {@code Framework} named them: {@code -shell} would put the graphics stack on every
 * application's processor path. {@code GuiProfileTableTest} holds every string against the class it names, with
 * {@code -shell} on its class path.
 *
 * <ul>
 *   <li><b>Phases</b>: {@code Phase}'s constants that construct, lower case (D6); {@code RUN} constructs nothing.</li>
 *   <li><b>Roots and hand-backs</b>: {@code Framework.ROOTS} and {@code HAND_BACKS}. The shell's own refusal (only the
 *       framework's starters take it) is a {@link #rules() rule}, since the runtime's refusals are by type alone.</li>
 *   <li><b>Views</b> are built from {@code tree} and drained on the GUI thread through {@code Views}.</li>
 *   <li><b>Members</b> (D3): the window's facts as {@code app()}, and {@code formerNames()}, {@code icon()},
 *       {@code startsHidden()}, {@code computeQueue()}, {@code closeHearers()} and the bus graph ({@link BusGraph}).</li>
 * </ul>
 */
public class GuiProfile implements Profile {

    public static final String ENTRY = "dev.vexelray.framework.api.VexelApp";
    public static final String DRAW = "dev.vexelray.framework.api.Draw";
    public static final String IN_WINDOW = "dev.vexelray.framework.api.InWindow";

    static final String SHELL = "dev.vexelray.framework.shell.Shell";
    static final String WIRING = "dev.vexelray.framework.shell.Wiring";
    static final String APP_INFO = "dev.vexelray.framework.shell.AppInfo";
    static final String VIEWS = "dev.vexelray.framework.shell.Views";
    static final String DIALOGS = "dev.vexelray.framework.shell.Dialogs";
    static final String CLIPBOARD = "dev.vexelray.framework.shell.ClipboardBackend";
    static final String COMPUTE_QUEUE = "dev.vexelray.gui.core.app.ComputeQueue";
    /** The runtime's {@code Environment.TIMELINE}: what a view's {@code Timed<T>} is built from. */
    static final String TIMELINE = "sibarum.kronometer.atchung.KronBridge";
    static final String CLOSE_REQUESTED = "dev.vexelray.framework.core.CloseRequested";
    static final String CLOSE_ANSWER = "dev.vexelray.framework.core.CloseAnswer";
    static final String CORE = "dev.vexelray.runtime.core.";
    /** The framework's own packages: a starter there (the automation driver) may still take the shell. */
    static final String OWN = "dev.vexelray.framework.";

    /** {@code Phase}'s constructing constants, lower case, in order (D6). */
    static final List<String> PHASES = List.of("config", "model", "gui", "tree", "window", "attach");

    @Override
    public String entry() {
        return ENTRY;
    }

    @Override
    public List<String> phases() {
        return PHASES;
    }

    @Override
    public String wiringBase() {
        return WIRING;
    }

    @Override
    public String phaseMethod(String phase) {
        if (!PHASES.contains(phase)) {
            throw new IllegalArgumentException("the GUI profile has no phase '" + phase + "'");
        }
        return phase;
    }

    @Override
    public String hostType() {
        return SHELL;
    }

    /**
     * {@code Framework.ROOTS}, with each value's portability (plan §2.5): the launch and the facts about the runtime are
     * values anyone may hold, and the rest is this window's.
     */
    @Override
    public List<Root> roots() {
        return List.of(
                // It reaches everything, so it is a value of the last phase.
                new Root(SHELL, "", "attach", false, true),
                new Root(CORE + "Launch", "launch", "config", false, false),
                new Root(CORE + "RuntimeInfo", "info", "config", false, false),
                new Root(APP_INFO, "appInfo", "config", false, false),
                // Hands no code to anyone: it publishes, and a subscriber hears it on its own lane (T7.2).
                new Root(CORE + "Timer", "timer", "config", false, true),
                new Root("dev.vexelray.framework.shell.PointerLock", "pointerLock", "config", false, true),
                // From the first phase and not the main thread's: what it hands out holds a question until there is
                // a window to ask it in.
                new Root(DIALOGS, "dialogs", "config", false, true),
                new Root("dev.vexelray.runtime.home.Settings", "settings", "config", false, true),
                // Configured in GUI, handed to the application at TREE, so a part that takes it is built after all of
                // that by ordering. The title bar and the windows reach the Gui, so they move with it.
                new Root("dev.vexelray.gui.core.Gui", "gui", "tree", false, true),
                new Root("dev.vexelray.gui.widget.TitleBar", "titleBar", "tree", false, true),
                new Root("dev.vexelray.framework.shell.Windows", "windows", "tree", false, true),
                new Root("dev.vexelray.gui.keymap.Keymap", "keymap", "tree", false, true),
                // The bus joined to the frame clock, which a view's Timed<T> is read on (the runtime's bindings plan
                // B3): read on the timeline, which the main thread ticks, so it is the main thread's.
                new Root(TIMELINE, "timeline", "tree", true, true),
                // "Vulkan, the window and present stay on the main thread" (vexelray-gui/CLAUDE.md).
                new Root("dev.vexelray.gui.core.app.GuiApp", "app", "window", true, true),
                // The exception to it, and the only one: a queue nothing on the main thread submits to (T3.1).
                new Root(COMPUTE_QUEUE, "computeQueue", "window", false, true),
                // Making a feed allocates and submits nothing, so it is not the main thread's.
                new Root("dev.vexelray.gui.core.Feeds", "feeds", "window", false, true),
                new Root(CLIPBOARD, "clipboard", "attach", false, true));
    }

    /** {@code Framework.HAND_BACKS}: each the last phase the shell takes it in before it reaches for its own. */
    @Override
    public List<HandBack> handBacks() {
        return List.of(
                new HandBack("dev.vexelray.framework.shell.Appearance", "appearance", "config"),
                new HandBack("dev.vexelray.text.FontSet", "fonts", "config"),
                new HandBack("dev.vexelray.framework.shell.InputBackend", "input", "tree"),
                new HandBack(CLIPBOARD, "clipboard", "window"),
                new HandBack("dev.vexelray.framework.shell.LivenessPolicy", "liveness", "attach"),
                new HandBack(DIALOGS, "dialogs", "window"));
    }

    /** Besides the runtime's own (the bus, {@code Senders}, the lanes, the disposer, executors): the frame's hooks. */
    @Override
    public Map<String, String> refused() {
        return Map.of("dev.vexelray.framework.core.FrameHooks", "T7.1: no application code runs in the frame. Work"
                + " over time belongs to a @Component hearing a Timer, and what changes on screen to a view");
    }

    @Override
    public boolean mainThreadForApplication() {
        return false;
    }

    @Override
    public SettingSource settings() {
        return SettingSource.HOST;
    }

    /**
     * Built from {@code tree}, when the Gui is handed out; drained in the widget tick on the GUI thread, so a view may
     * take the window's main-thread values; a view hearing vexelray-gui's own messages (a widget's) is not a crossing.
     */
    @Override
    public ViewDriver views() {
        return new ViewDriver("tree", Set.of("dev.vexelray.gui.core.Gui"), VIEWS, Set.of("dev.vexelray.gui."), true);
    }

    /**
     * A widget's messages name the widget, {@code "<tree>.<widget>"}: so a flow may start on one button's presses,
     * {@code Flow.on(Button.Pressed.class, "explorer.zoomIn")} (runtime flows plan F3), and nobody routes by address.
     *
     * <p>A window's close names who is asked ({@code CloseRequested.to}), so a flow may be asked it,
     * {@code Flow.on(CloseRequested.class, "editor.quit")}: the address is what the gate asks it by, among the parts
     * that hear the question ({@link #closeIsAnswered}). A quit is then a flow like any other interaction, and can
     * read the view as it is asked, which a part on another lane cannot.
     */
    @Override
    public Map<String, String> addressed() {
        return Map.of("dev.vexelray.gui.core.Addressed", "address", CLOSE_REQUESTED, "to");
    }

    /**
     * Colours: a {@code Paint}, the {@code Role} every theme answers, the {@code Ink} a picture's marks hold. Open
     * interfaces and values by contract, which the reconciler depends on, so accepted everywhere (ruled 2026-11-12).
     */
    static final Set<String> PAINTS = Set.of("dev.vexelray.gui.core.style.Paint", "dev.vexelray.gui.core.style.Role",
            "dev.vexelray.gui.draw.Ink");

    /**
     * A feed, an SDG drawing and a technique view (a handle the GUI thread's host runs): mutable by design, and handed
     * over rather than changed by the one that handed them (T7.3). Accepted where a value crosses and in a view's drawn
     * state, and refused as state a holder keeps, a provided value or a job's field, as the old processor held them.
     */
    static final Set<String> HANDLES = Set.of("dev.vexelray.gui.core.Feed", "dev.vexelray.gui.core.ImageSdg",
            "dev.vexelray.gui.core.TechniqueView");

    /** vexelray-gui's node: a handle only in a view's drawn state, which only the asked half addresses. */
    static final String NODE = "dev.vexelray.gui.core.Node";

    @Override
    public Set<String> trustedValues() {
        return PAINTS;
    }

    @Override
    public Set<String> trustedHandles() {
        return HANDLES;
    }

    @Override
    public Set<String> annotations() {
        return Set.of(DRAW, IN_WINDOW);
    }

    /** The draws this compilation's check found, which {@link #after} registers. */
    private final Draws draws = new Draws();

    /** The javac half: the icon, and each view's draw, its body read by the frame's rules. */
    @Override
    public List<Check> checks() {
        return List.of(new Icon(), draws, new ViewCode());
    }

    /** Each view's draw, handed to the tree of its window once the view is built (D8). */
    @Override
    public List<Generator.After> after(Model model, Plan plan, Entry entry) {
        return draws.after();
    }

    @Override
    public List<String> modes() {
        return List.of("session", "fixed");
    }

    @Override
    public List<Stage> stages() {
        return List.of();
    }

    @Override
    public List<Rule> rules() {
        return List.of(GuiProfile::shellIsTheFrameworks, GuiProfile::closeIsAnswered, GuiProfile::widgetEdgesAreFlows);
    }

    /**
     * A view's mailbox on one of vexelray-gui's own messages, a widget saying what the person did (a press, a submit, a
     * menu's choice, a selection, a field's text), is an interaction written outside a flow: a note naming the flow to
     * write (flows-first FFQ1). Its rows are what the Inspector cannot fold into an interaction, and a view hearing a
     * widget's message is the routing by address that a flow's trigger does for it. A widget's state is folded to its
     * latest in a frame, so the flow named for one restarts on each change (the runtime refuses a state trigger under
     * any other policy, unless the flow follows it as a stream).
     *
     * <p>A note, not an error: it is safe code, and a check never refuses safe code. A component that is not a view is
     * not noted: it hears across a lane, which is not routing by address on the GUI thread.
     */
    static void widgetEdgesAreFlows(Model model, java.util.function.Consumer<Problem> report) {
        for (Part p : model.parts()) {
            if (!(p instanceof Part.Component c) || !c.view()) {
                continue;
            }
            for (Mailbox m : c.mailboxes()) {
                if (!model.environment().viewOwns(m.payload())) {
                    continue;
                }
                List<Channel> channels = model.channelsOf(m.payload());
                if (channels.size() != 1) {
                    continue;
                }
                String what = m.payload().simple();
                String policy = channels.get(0).state()
                        ? ".retrigger(Retrigger.RESTART), since " + what + " is a state and only its latest is sure"
                                + " to arrive"
                        : "and the .retrigger policy a second one meets";
                report.accept(new Problem(false, m.where(), c.name() + "." + m.method() + "() hears " + what
                        + ", a widget's own message: that is an interaction, and an interaction is a flow (flows-first"
                        + " FFQ1). Write it in a @Flows class beside the view, starting on the widget by its address,"
                        + " Flow.on(" + what + ".class, \"<tree>.<widget>\"), with tell(" + c.type().simple()
                        + ".class, ...) for what the view shows, " + policy + ". The template's EXAMPLES.md has a"
                        + " recipe for each kind"));
            }
        }
    }

    /**
     * The shell reaches everything (the frame hooks, the disposer, every value in every phase), so an application part
     * may not take it; the framework's own starters may (ROADMAP phase 5). The runtime refuses by type alone, so this is
     * the GUI's rule.
     */
    static void shellIsTheFrameworks(Model model, java.util.function.Consumer<Problem> report) {
        for (Part p : model.parts()) {
            String owner = p instanceof Part.Provider provider ? provider.configuration() : p.type().name();
            if (owner.startsWith(OWN)) {
                continue;
            }
            for (Param param : params(p)) {
                if (param.type().name().equals(SHELL)) {
                    report.accept(new Problem(true, param.where(), p.name() + " takes " + param.name() + ", the"
                            + " Shell. The Shell is the framework's, and reaches everything it does: the frame hooks,"
                            + " the disposer, every value in every phase. Take what is needed as a value of its own"
                            + " (Windows, Dialogs, Settings, Launch, the Gui), send a message (WindowCommand, Ask,"
                            + " PickFile, Open), or hear one: a recipe that took the Shell to be built last can hear"
                            + " WindowOpened for the main window instead"));
                }
            }
        }
    }

    /**
     * A part that hears {@code CloseRequested}, by a mailbox or through its inbox, holds every window's close until it
     * answers, so it must be able to: it sends {@code CloseAnswer}, by a sender it takes or by {@code @Publishes} (the
     * old processor's {@code Channels}).
     */
    static void closeIsAnswered(Model model, java.util.function.Consumer<Problem> report) {
        Map<String, String> byAddress = new java.util.HashMap<>();
        for (CloseFlow close : closeFlows(model)) {
            dev.vexelray.runtime.model.Flow f = close.flow();
            dev.vexelray.runtime.model.Flow.Address a = close.address();
            String other = a == null ? null : byAddress.putIfAbsent(a.value(), f.name());
            if (other != null) {
                report.accept(new Problem(true, f.where(), "flows '" + other + "' and '" + f.name() + "' are both"
                        + " asked a window's close at \"" + a.value() + "\": the gate asks by address and takes one"
                        + " answer, so each flow on CloseRequested needs an address of its own"));
                continue;
            }
            if (a == null || a.keyed() || a.value().endsWith(dev.vexelray.runtime.model.Flow.Address.FAMILY)) {
                report.accept(new Problem(true, f.where(), "flow '" + f.name() + "' starts on CloseRequested with no"
                        + " address of its own: the close gate asks each hearer by name, one at a time, so a flow is"
                        + " asked by the address it starts on. Write Flow.on(CloseRequested.class, \"<a name>\")"));
                continue;
            }
            if (!answersClose(model, f)) {
                report.accept(new Problem(true, f.where(), "flow '" + f.name() + "' is asked a window's close, and"
                        + " none of its steps can answer it: every window's close waits for a CloseAnswer, so a step"
                        + " of the flow must be one of a component's that sends CloseAnswer (@Publishes, or a"
                        + " Sender<CloseAnswer> it takes)"));
            }
        }
        for (Part p : model.parts()) {
            if (!(p instanceof Part.Component c) || (c.mailboxes().stream()
                    .noneMatch(m -> m.payload().name().equals(CLOSE_REQUESTED))
                    && c.hears().stream().noneMatch(t -> t.name().equals(CLOSE_REQUESTED)))) {
                continue;
            }
            if (!sendsCloseAnswer(c)) {
                report.accept(new Problem(true, c.where(), c.name() + " hears CloseRequested, and does not send"
                        + " CloseAnswer: every window's close waits for its answer, so it must be able to give one."
                        + " Take a Sender<CloseAnswer>, or list it in @Publishes"));
            }
        }
    }

    /** A flow a window's close is asked of, and the address it is asked by; {@code null} when it names none. */
    record CloseFlow(dev.vexelray.runtime.model.Flow flow, dev.vexelray.runtime.model.Flow.Address address) {
    }

    /**
     * The flows a window's close is asked of: those that start on {@code CloseRequested}, whether it is all that starts
     * them or one trigger among several ({@code orOn}). One this missed would let a window close without asking.
     */
    static List<CloseFlow> closeFlows(Model model) {
        return model.flows().stream().flatMap(f -> f.starts().stream()
                .filter(s -> s.trigger().name().equals(CLOSE_REQUESTED))
                .map(s -> new CloseFlow(f, s.address()))).toList();
    }

    /** Whether a step of {@code f} is a ledger step of a component that can send {@code CloseAnswer}. */
    static boolean answersClose(Model model, dev.vexelray.runtime.model.Flow f) {
        for (dev.vexelray.runtime.model.Flow.Link l : f.links()) {
            for (dev.vexelray.runtime.model.Flow.Step s : l.alternatives()) {
                if (s.place() != dev.vexelray.runtime.model.Flow.Place.LEDGER || s.on() == null) {
                    continue;
                }
                for (Part p : model.parts()) {
                    if (p instanceof Part.Component c && sendsCloseAnswer(c) && c.params().stream()
                            .anyMatch(param -> s.on().equals(param.ledger()))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static boolean sendsCloseAnswer(Part.Component c) {
        return c.params().stream().anyMatch(param -> param.sends() != null && param.sends().name().equals(CLOSE_ANSWER))
                || c.publishes().stream().anyMatch(t -> t.name().equals(CLOSE_ANSWER));
    }

    static List<Param> params(Part p) {
        return switch (p) {
            case Part.Provider provider -> provider.params();
            case Part.Component c -> c.params();
            case Part.Job j -> j.params();
            case Part.Daemon d -> d.params();
        };
    }

    @Override
    public List<Generator.Member> members(Model model, Plan plan, Entry entry) {
        List<Generator.Member> out = new ArrayList<>();
        Set<String> keys = new LinkedHashSet<>();
        for (Plan.Step s : plan.steps()) {
            for (Plan.Arg a : s.args()) {
                if (a instanceof Plan.Arg.FromSetting setting) {
                    keys.add(setting.setting().key());
                }
            }
        }
        StringBuilder app = new StringBuilder("new " + APP_INFO + "(\n                ")
                .append(literal(entry.runtimeName())).append(", ").append(entry.member("title"))
                .append(", ").append(entry.member("width")).append(", ").append(entry.member("height"))
                .append(",\n                java.util.Set.of(");
        String sep = "";
        for (String k : keys) {
            app.append(sep).append(literal(k));
            sep = ", ";
        }
        app.append("))");
        out.add(new Generator.Member("app", "    private static final " + APP_INFO + " APP = " + app + ";\n\n"
                + "    @Override\n    public " + APP_INFO + " app() {\n        return APP;\n    }\n"));
        List<String> former = strings(entry.member("formerNames"));
        if (!former.isEmpty()) {
            out.add(Generator.Member.returning("java.util.List<String>", "formerNames", list(former)));
        }
        if (entry.isTrue("startsHidden")) {
            out.add(Generator.Member.returning("boolean", "startsHidden", "true"));
        }
        String icon = entry.member("icon");
        if (icon != null && !icon.equals("\"\"")) {
            out.add(Generator.Member.returning("String", "icon", icon));
        }
        // A component takes the compute queue, so the device is made with one to lend it (T3.1).
        boolean computeQueue = plan.steps().stream().flatMap(s -> s.args().stream())
                .anyMatch(a -> a instanceof Plan.Arg.FromHost h && h.root().type().equals(COMPUTE_QUEUE));
        if (computeQueue) {
            out.add(Generator.Member.returning("boolean", "computeQueue", "true"));
        }
        // Every window's close is asked of each part that hears CloseRequested, by a mailbox or its inbox, and each
        // flow that starts on it, in turn, in the order of their names and not of their building (regions.md ruling 3).
        java.util.SortedSet<String> closers = new java.util.TreeSet<>();
        for (Plan.Step s : plan.steps()) {
            if (s.part() instanceof Part.Component c && (c.mailboxes().stream()
                    .anyMatch(m -> m.payload().name().equals(CLOSE_REQUESTED))
                    || c.hears().stream().anyMatch(t -> t.name().equals(CLOSE_REQUESTED)))) {
                closers.add(c.type().name());
            }
        }
        // A flow is asked by the address it starts on (addressed()), among the parts and in the same order.
        for (CloseFlow f : closeFlows(model)) {
            if (f.address() != null && !f.address().keyed()) {
                closers.add(f.address().value());
            }
        }
        if (!closers.isEmpty()) {
            out.add(Generator.Member.returning("java.util.List<String>", "closeHearers", list(List.copyOf(closers))));
        }
        List<String> addresses = flowAddresses(model);
        if (!addresses.isEmpty()) {
            out.add(Generator.Member.returning("java.util.List<" + FLOW_ADDRESS + ">", "flowAddresses",
                    "java.util.List.of(\n                " + String.join(",\n                ", addresses) + ")"));
        }
        out.add(BusGraph.member(model, plan));
        return out;
    }

    /** The shell's record of an address a flow listens on. */
    static final String FLOW_ADDRESS = "dev.vexelray.framework.shell.FlowAddress";

    /**
     * Each address of a widget's own message that a flow starts on or waits at, as the expression that makes its
     * record, once each. An application's own message is left out: what its address means is the application's.
     */
    private static List<String> flowAddresses(Model model) {
        java.util.SortedSet<String> out = new java.util.TreeSet<>();
        for (dev.vexelray.runtime.model.Flow f : model.flows()) {
            for (dev.vexelray.runtime.model.Flow.Start s : f.starts()) {
                flowAddress(model, f, s.trigger(), s.address(), out);
            }
            for (dev.vexelray.runtime.model.Flow.Link l : f.links()) {
                for (dev.vexelray.runtime.model.Flow.Step s : l.alternatives()) {
                    for (dev.vexelray.runtime.model.Flow.Branch b : (s.waiting() == null
                            ? List.<dev.vexelray.runtime.model.Flow.Branch>of() : s.waiting().branches())) {
                        flowAddress(model, f, b.message(), b.address(), out);
                    }
                }
            }
        }
        return List.copyOf(out);
    }

    private static void flowAddress(Model model, dev.vexelray.runtime.model.Flow f, dev.vexelray.runtime.model.Type message,
                                    dev.vexelray.runtime.model.Flow.Address a, java.util.Set<String> out) {
        if (a == null || a.trigger() || !model.environment().viewOwns(message)) {
            return;
        }
        out.add("new " + FLOW_ADDRESS + "(" + literal(shortName(f.name())) + ", " + literal(shortName(message.name()))
                + ", " + literal(a.value()) + ")");
    }

    /** The last two names of {@code qualified}: {@code "Button.Pressed"}, {@code "NavigatorFlows.goingUp"}. */
    private static String shortName(String qualified) {
        int last = qualified.lastIndexOf('.');
        return qualified.substring(qualified.lastIndexOf('.', last - 1) + 1);
    }

    /** An annotation member's array as javac writes it, {@code {"a", "b"}} or {@code "a"}, as its strings. */
    static List<String> strings(String source) {
        List<String> out = new ArrayList<>();
        if (source == null) {
            return out;
        }
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("\"((?:[^\"\\\\]|\\\\.)*)\"").matcher(source);
        while (m.find()) {
            out.add(m.group(1).replace("\\\"", "\"").replace("\\\\", "\\"));
        }
        return out;
    }

    static String list(List<String> values) {
        StringBuilder out = new StringBuilder("java.util.List.of(");
        String sep = "";
        for (String v : values) {
            out.append(sep).append(literal(v));
            sep = ", ";
        }
        return out.append(')').toString();
    }

    /** {@code s} as a Java string literal, as the runtime's generator writes one. */
    static String literal(String s) {
        StringBuilder out = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            switch (c) {
                case '"' -> out.append("\\\"");
                case '\\' -> out.append("\\\\");
                case '\n' -> out.append("\\n");
                case '\r' -> out.append("\\r");
                case '\t' -> out.append("\\t");
                default -> {
                    if (c < 0x20) {
                        out.append(String.format("\\u%04x", (int) c));
                    } else {
                        out.append(c);
                    }
                }
            }
        }
        return out.append('"').toString();
    }
}
