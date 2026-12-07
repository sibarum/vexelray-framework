package dev.vexelray.framework.processor;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Compiles fixtures with the real {@code javac} and reads what the processor said.
 *
 * <p><b>Two compilations, not one.</b> A library is compiled first, with no processor, into a directory the
 * application then compiles against — so the checks that read an annotation off a <em>class file</em> are
 * exercised on one. That is the case {@code RetentionPolicy.CLASS} was chosen for, and the case the
 * interface rule turns on: {@code lib.Device} is a {@code final} class from another jar and may be provided as
 * one; the application's own concrete class may not.
 *
 * <p>Each failing fixture asserts on its <em>only</em> error, so a check that fires twice, or a second check
 * that fires beside the intended one, fails the test rather than hiding behind a {@code contains}.
 */
class VexelProcessorTest {

    /**
     * Another jar: a main-thread type, a final class, and a starter with a default the app overrides — and
     * stand-ins for the {@code -shell} and GUI types generated wiring names, since the processor cannot depend on
     * {@code -shell}. {@code -core} is real: it is on this module's classpath.
     *
     * <p>The stand-ins record what the wiring does to them in {@code Shell.LOG}, so a test can run the generated
     * class one phase at a time and read back what was built when.
     */
    private static final Map<String, String> LIB = Map.ofEntries(
            Map.entry("lib.Window", """
                package lib;
                @dev.vexelray.framework.api.MainThread
                public final class Window {}
                """),
            Map.entry("lib.Device", """
                package lib;
                public final class Device {}
                """),
            Map.entry("lib.Clock", """
                package lib;
                public interface Clock {}
                """),
            Map.entry("lib.Starter", """
                package lib;
                import dev.vexelray.framework.api.*;
                @Configuration
                public final class Starter {
                    @Default @Provides public Clock clock() { return null; }
                    @Default @Provides public Device device() { return null; }
                }
                """),
            // Another module's component and job, which no round of the application's compilation offers: they reach
            // the wiring only because Parts lists them and the application names Parts as a starter.
            Map.entry("lib.Asked", """
                package lib;
                public record Asked(String what) {
                    public static final sibarum.atchung.Topic<Asked> TOPIC = sibarum.atchung.Topic.edge(Asked.class);
                }
                """),
            Map.entry("lib.Measured", """
                package lib;
                public record Measured(String what, int size) {
                    public static final sibarum.atchung.Topic<Measured> TOPIC =
                            sibarum.atchung.Topic.edge(Measured.class);
                }
                """),
            Map.entry("lib.Remote", """
                package lib;
                import dev.vexelray.framework.api.*;
                @Component(lane = "remote") @Publishes(Asked.class)
                public final class Remote {
                    @Subscribe public void measured(Measured m) {}
                }
                """),
            Map.entry("lib.Measure", """
                package lib;
                import dev.vexelray.framework.api.*;
                @Job
                public final class Measure {
                    public Measured run(Asked a) { return new Measured(a.what(), a.what().length()); }
                }
                """),
            Map.entry("lib.Ledgered", """
                package lib;
                import dev.vexelray.framework.api.*;
                @Component
                public final class Ledgered {
                    public Ledgered(sibarum.atchung.Inbox inbox) {}
                }
                """),
            Map.entry("lib.Parts", """
                package lib;
                import dev.vexelray.framework.api.*;
                @Configuration(components = {Remote.class, Ledgered.class}, jobs = Measure.class)
                public final class Parts {}
                """),
            // Another module's job that takes a part with state, which that module has no recipe for: the
            // application's does, the way a -gui module builds what its -core module's job colours with.
            Map.entry("lib.Palette", """
                package lib;
                public final class Palette { private int asked; }
                """),
            Map.entry("lib.Tint", """
                package lib;
                public record Tint(String what) {
                    public static final sibarum.atchung.Topic<Tint> TOPIC = sibarum.atchung.Topic.edge(Tint.class);
                }
                """),
            Map.entry("lib.Tinted", """
                package lib;
                public record Tinted(String what) {
                    public static final sibarum.atchung.Topic<Tinted> TOPIC = sibarum.atchung.Topic.edge(Tinted.class);
                }
                """),
            Map.entry("lib.Paint", """
                package lib;
                import dev.vexelray.framework.api.*;
                @Job
                public final class Paint {
                    private final Palette palette;
                    public Paint(Palette palette) { this.palette = palette; }
                    public Tinted run(Tint t) { return new Tinted(t.what()); }
                }
                """),
            Map.entry("lib.Painting", """
                package lib;
                import dev.vexelray.framework.api.*;
                @Configuration(jobs = Paint.class)
                public final class Painting {}
                """),
            Map.entry("dev.vexelray.runtime.core.Jobs", """
                package dev.vexelray.runtime.core; import dev.vexelray.framework.shell.Shell;
                public final class Jobs {
                    public static <Q, R> void reply(Shell shell, String job, sibarum.atchung.Topic<Q> topic,
                                                    java.util.function.Function<Q, R> run,
                                                    sibarum.atchung.Topic<R> reply) {
                        Shell.LOG.add("job " + job + " " + topic.name() + " " + topic.payloadType().getSimpleName()
                                + " -> " + reply.name() + " " + reply.payloadType().getSimpleName());
                    }
                    public static <Q> void effect(Shell shell, String job, sibarum.atchung.Topic<Q> topic,
                                                  java.util.function.Consumer<Q> run) {
                        Shell.LOG.add("job " + job + " " + topic.name() + " " + topic.payloadType().getSimpleName());
                    }
                }
                """),
            Map.entry("dev.vexelray.runtime.api.Closer", """
                package dev.vexelray.runtime.api;
                public interface Closer { void closeOnStop(AutoCloseable resource); }
                """),
            Map.entry("dev.vexelray.runtime.core.Sources", """
                package dev.vexelray.runtime.core; import dev.vexelray.framework.shell.Shell;
                public final class Sources {
                    public static <T> sibarum.atchung.Sender<T> sender(Shell shell, String source,
                                                                      sibarum.atchung.Topic<T> topic) {
                        Shell.LOG.add("source sender " + source + " " + topic.name());
                        return null;
                    }
                    public static <Q, R> void run(Shell shell, String source, String thread,
                                                  sibarum.atchung.Topic<Q> request,
                                                  java.util.function.BiFunction<Q, dev.vexelray.runtime.api.Closer, R> run,
                                                  sibarum.atchung.Topic<R> reply, sibarum.atchung.Topic<?> stop) {
                        Shell.LOG.add("source " + source + " vexel-source-" + thread + " " + request.name() + " -> "
                                + reply.name() + (stop == null ? "" : " stop " + stop.name()));
                    }
                }
                """),
            Map.entry("dev.vexelray.runtime.core.Destinations", """
                package dev.vexelray.runtime.core; import dev.vexelray.framework.shell.Shell;
                public final class Destinations {
                    public static final class Write<C> {
                        final String topic;
                        Write(String topic) { this.topic = topic; }
                    }
                    public static <C, M> Write<C> write(sibarum.atchung.Topic<M> topic,
                                                        java.util.function.BiConsumer<C, M> to) {
                        return new Write<>(topic.name());
                    }
                    private static String writes(java.util.List<? extends Write<?>> writes) {
                        StringBuilder out = new StringBuilder();
                        for (Write<?> w : writes) {
                            out.append(" write ").append(w.topic);
                        }
                        return out.toString();
                    }
                    public static <Q, C, R> void keyed(Shell shell, String part, String thread,
                                                       sibarum.atchung.Topic<Q> request,
                                                       java.util.function.Function<Q, C> open,
                                                       java.util.function.BiFunction<Q, C, R> run,
                                                       sibarum.atchung.Topic<R> reply, sibarum.atchung.Topic<?> stop,
                                                       java.util.function.Consumer<C> close,
                                                       java.util.List<Write<C>> writes) {
                        Shell.LOG.add("destination " + part + " vexel-destination-" + thread + " " + request.name()
                                + (reply == null ? "" : " -> " + reply.name()) + (stop == null ? "" : " stop "
                                + stop.name()) + writes(writes));
                    }
                    public static <C> void atStart(Shell shell, String part, String thread,
                                                   java.util.function.Supplier<C> open,
                                                   java.util.function.Consumer<C> close,
                                                   java.util.List<Write<C>> writes) {
                        Shell.LOG.add("destination " + part + " vexel-destination-" + thread + " at start"
                                + writes(writes));
                    }
                }
                """),
            // The runtime's -core, stood in for as -shell is: the processor reads names, never these classes, so its path
            // carries none of the runtime, and a stand-in Shell that is not a Host can be handed to the doors it calls.
            Map.entry("dev.vexelray.runtime.core.Launch", """
                package dev.vexelray.runtime.core;
                public record Launch(String mode, int frames, java.util.Map<String, String> overrides,
                                     java.util.List<String> rest) {
                    public static final String SESSION = "session";
                    public static final String FIXED = "fixed";
                }
                """),
            Map.entry("dev.vexelray.runtime.core.Timer", """
                package dev.vexelray.runtime.core;
                public final class Timer {
                    public Timer(sibarum.atchung.Atchung bus) {}
                }
                """),
            Map.entry("dev.vexelray.runtime.core.Disposer", """
                package dev.vexelray.runtime.core;
                public final class Disposer implements AutoCloseable {
                    private final java.util.List<AutoCloseable> held = new java.util.ArrayList<>();
                    public <T extends AutoCloseable> T register(T resource) { held.add(resource); return resource; }
                    public void beforeClose(Runnable action) {}
                    // The runtime's order and its rule: every one closed, last registered first, and the first failure
                    // thrown once all have been.
                    public void close() {
                        RuntimeException failure = null;
                        for (int i = held.size() - 1; i >= 0; i--) {
                            try {
                                held.get(i).close();
                            } catch (Exception e) {
                                if (failure == null) {
                                    failure = e instanceof RuntimeException r ? r
                                            : new IllegalStateException("shutdown failed", e);
                                }
                            }
                        }
                        held.clear();
                        if (failure != null) {
                            throw failure;
                        }
                    }
                }
                """),
            Map.entry("dev.vexelray.runtime.core.Ask", """
                package dev.vexelray.runtime.core;
                public record Ask(long id, String title, String message, java.util.List<String> buttons, String from) {
                    public static final sibarum.atchung.Topic<Ask> TOPIC = sibarum.atchung.Topic.edge(Ask.class);
                    public Ask(long id, String title, String message, java.util.List<String> buttons, Class<?> from) {
                        this(id, title, message, buttons, from.getCanonicalName());
                    }
                    public Answer answer(int button) { return new Answer(id, button, from); }
                    public static Ask info(long id, String title, String message, Class<?> from) {
                        return new Ask(id, title, message, java.util.List.of("OK"), from);
                    }
                }
                """),
            Map.entry("dev.vexelray.runtime.core.Answer", """
                package dev.vexelray.runtime.core;
                public record Answer(long id, int button, String to) {
                    public static final sibarum.atchung.Topic<Answer> TOPIC =
                            sibarum.atchung.Topic.edge(Answer.class, Answer::to);
                    public Answer(long id, int button) { this(id, button, null); }
                }
                """),
            Map.entry("dev.vexelray.runtime.core.Lanes", """
                package dev.vexelray.runtime.core;
                public final class Lanes {}
                """),
            Map.entry("dev.vexelray.framework.shell.Shell", """
                package dev.vexelray.framework.shell;
                import dev.vexelray.framework.core.*; import dev.vexelray.runtime.core.*;
                import java.util.*;
                public final class Shell {
                    public static final List<String> LOG = new ArrayList<>();
                    private final Launch launch;
                    private final Map<String, String> file;
                    private final FrameHooks hooks = new FrameHooks();
                    private final Disposer disposer = new Disposer();
                    public Shell(Launch launch, Map<String, String> file) { this.launch = launch; this.file = file; }
                    public Launch launch() { return launch; }
                    public AppInfo appInfo() { return null; }
                    public FrameHooks hooks() { return hooks; }
                    public Disposer disposer() { return disposer; }
                    public Shell appearance(Appearance a) { LOG.add("appearance applied"); return this; }
                    public Shell input(InputBackend i) { LOG.add("input handed back"); return this; }
                    public Shell clipboard(ClipboardBackend c) { LOG.add("clipboard handed back"); return this; }
                    public ClipboardBackend clipboard() { return null; }
                    public dev.vexelray.runtime.core.Timer timer() { return new dev.vexelray.runtime.core.Timer(sibarum.atchung.Atchung.create()); }
                    public Shell liveness(LivenessPolicy p) { LOG.add("liveness handed back"); return this; }
                    public sibarum.atchung.Inbox inbox(String name) { LOG.add("inbox " + name); return sibarum.atchung.Atchung.create().tick(null).inbox(name); }
                    public Senders senders() { return new Senders(); }
                    public dev.vexelray.gui.core.Gui gui() { return new dev.vexelray.gui.core.Gui(); }
                    public dev.vexelray.gui.core.app.GuiApp app() { return new dev.vexelray.gui.core.app.GuiApp(); }
                    public dev.vexelray.gui.core.app.ComputeQueue computeQueue() { LOG.add("compute queue lent"); return new dev.vexelray.gui.core.app.ComputeQueue(); }
                    public dev.vexelray.gui.widget.TitleBar titleBar() { return new dev.vexelray.gui.widget.TitleBar(); }
                    public String setting(String k, String d) { return file.getOrDefault(k, d); }
                    public int setting(String k, int d) { return file.containsKey(k) ? Integer.parseInt(file.get(k)) : d; }
                    public long setting(String k, long d) { return d; }
                    public float setting(String k, float d) { return d; }
                    public boolean setting(String k, boolean d) { return d; }
                    public List<String> settingList(String k) { return List.of(); }
                }
                """),
            Map.entry("dev.vexelray.framework.shell.Wiring", """
                package dev.vexelray.framework.shell;
                public abstract class Wiring {
                    public abstract AppInfo app();
                    public dev.vexelray.runtime.core.BuildInfo build() { return null; }
                    public String appId() { return null; }
                    public java.util.List<String> formerNames() { return java.util.List.of(); }
                    public String busGraph() { return null; }
                    public java.util.List<sibarum.atchung.Topic<?>> topics() { return null; }
                    public Wiring again() { return null; }
                    public boolean computeQueue() { return false; }
                    public java.util.List<String> closeHearers() { return java.util.List.of(); }
                    public java.util.List<String> answerHearers() { return null; }
                    public String icon() { return null; }
                    public void config(Shell shell) {}
                    public void model(Shell shell) {}
                    public void gui(Shell shell) {}
                    public void tree(Shell shell) {}
                    public void window(Shell shell) {}
                    public void attach(Shell shell) {}
                }
                """),
            Map.entry("dev.vexelray.framework.shell.AppInfo", """
                package dev.vexelray.framework.shell;
                public record AppInfo(String name, String title, int width, int height,
                                      java.util.Set<String> settingKeys) {}
                """),
            Map.entry("dev.vexelray.runtime.core.BuildInfo", """
                package dev.vexelray.runtime.core; import dev.vexelray.framework.shell.Shell;
                public record BuildInfo(String group, String artifact, String version, String source,
                                        java.util.List<String> stack, String name, String built, String notices,
                                        java.util.Map<String, String> issues) {}
                """),
            Map.entry("dev.vexelray.runtime.core.Senders", """
                package dev.vexelray.runtime.core; import dev.vexelray.framework.shell.Shell;
                public final class Senders {
                    public <T> sibarum.atchung.Sender<T> to(sibarum.atchung.Topic<T> topic) {
                        Shell.LOG.add("senders " + topic.name());
                        return sibarum.atchung.Atchung.create().tick(null).inbox("senders").sender(topic);
                    }
                }
                """),
            Map.entry("dev.vexelray.runtime.core.Absences", """
                package dev.vexelray.runtime.core; import dev.vexelray.framework.shell.Shell;
                import java.util.*;
                public final class Absences {
                    public static final List<String> REPORTED = new ArrayList<>();
                    public static void provided(String provider, String type, String... parts) {
                        REPORTED.add(provider + " " + type + " " + Arrays.toString(parts));
                    }
                    public static void handedBack(String provider, String type, String... parts) {
                        REPORTED.add(provider + " " + type + " kept " + Arrays.toString(parts));
                    }
                }
                """),
            Map.entry("dev.vexelray.framework.shell.Views", """
                package dev.vexelray.framework.shell;
                public final class Views {
                    public static <T> void mailbox(dev.vexelray.gui.core.Gui gui, String mailbox,
                                                   sibarum.atchung.Topic<T> topic, java.util.function.Consumer<T> on,
                                                   int capacity, String... keys) {
                        Shell.LOG.add("view mailbox " + mailbox + " " + topic.name() + " " + java.util.List.of(keys));
                    }
                    public static final java.util.List<dev.vexelray.gui.core.spi.Asked> ASKED =
                            new java.util.ArrayList<>();
                    public static void draw(dev.vexelray.gui.core.Gui gui, dev.vexelray.gui.core.spi.Asked part) {
                        Shell.LOG.add("view draw");
                        ASKED.add(part);
                    }
                    public static dev.vexelray.gui.core.Gui tree(Shell shell, String window) {
                        Shell.LOG.add("view tree " + window);
                        return shell.gui();
                    }
                    /** Ask every registered part for a frame at {@code present}, logging the offsets it sets. */
                    public static long ask(long present) {
                        long due = dev.vexelray.gui.core.Frame.NEVER;
                        for (dev.vexelray.gui.core.spi.Asked a : ASKED) {
                            due = Math.min(due, a.draw(new dev.vexelray.gui.core.Frame(present, false),
                                    (node, dx, dy) -> { Shell.LOG.add("offset " + node.name + " " + dy); return null; }));
                        }
                        return due;
                    }
                }
                """),
            Map.entry("dev.vexelray.gui.core.Frame", """
                package dev.vexelray.gui.core;
                public record Frame(long presentNanos, boolean reducedMotion) {
                    public static final long NEVER = Long.MAX_VALUE;
                }
                """),
            Map.entry("dev.vexelray.gui.core.Drawn", """
                package dev.vexelray.gui.core;
                public interface Drawn {
                    Drawn offset(Node node, float dx, float dy);
                    default Drawn param(TechniqueView view, int index, float value) { return this; }
                }
                """),
            Map.entry("dev.vexelray.gui.core.Node", """
                package dev.vexelray.gui.core;
                public final class Node {
                    public final String name;
                    public Node(String name) { this.name = name; }
                }
                """),
            Map.entry("dev.vexelray.gui.core.Feed", """
                package dev.vexelray.gui.core;
                public final class Feed {
                    private int shown = -1;
                    public int due(long stamp) { return shown; }
                }
                """),
            Map.entry("dev.vexelray.gui.core.TechniqueView", """
                package dev.vexelray.gui.core;
                public final class TechniqueView {
                    private int width;
                    public TechniqueView size(int w, int h) { width = w; return this; }
                }
                """),
            Map.entry("dev.vexelray.gui.core.ImageSdg", """
                package dev.vexelray.gui.core;
                public record ImageSdg(int[] pageWidths, float[] instance) {
                }
                """),
            Map.entry("dev.vexelray.gui.draw.Ink", """
                package dev.vexelray.gui.draw;
                public interface Ink {
                }
                """),
            Map.entry("dev.vexelray.gui.core.style.Paint", """
                package dev.vexelray.gui.core.style;
                public interface Paint extends dev.vexelray.gui.draw.Ink {
                }
                """),
            Map.entry("dev.vexelray.gui.core.style.Role", """
                package dev.vexelray.gui.core.style;
                public interface Role extends Paint {
                }
                """),
            Map.entry("dev.vexelray.gui.core.spi.Asked", """
                package dev.vexelray.gui.core.spi;
                public interface Asked {
                    long draw(dev.vexelray.gui.core.Frame frame, dev.vexelray.gui.core.Drawn out);
                }
                """),
            Map.entry("dev.vexelray.gui.widget.Tree", """
                package dev.vexelray.gui.widget;
                public final class Tree {
                    public static final sibarum.atchung.Topic<Chosen> CHOSEN =
                            sibarum.atchung.Topic.edge(Chosen.class);
                    public record Chosen(String tree, Object item) {}
                }
                """),
            Map.entry("dev.vexelray.runtime.core.Inboxes", """
                package dev.vexelray.runtime.core; import dev.vexelray.framework.shell.Shell;
                public final class Inboxes {
                    public static sibarum.atchung.Inbox of(Shell shell, String name, String lane,
                                                           sibarum.atchung.Topic<?>... hears) {
                        java.util.List<String> names = new java.util.ArrayList<>();
                        for (sibarum.atchung.Topic<?> t : hears) {
                            names.add(t.name());
                        }
                        LOG_HEARS.add(String.join(",", names));
                        return shell.inbox(name);
                    }
                    public static <T> void mailbox(Shell shell, String component, String lane, String mailbox,
                                                   sibarum.atchung.Topic<T> topic, java.util.function.Consumer<T> on,
                                                   int capacity, String... keys) {
                        Shell.LOG.add("mailbox " + component + " " + lane + " " + topic.name() + " "
                                + capacity + " " + java.util.List.of(keys));
                    }
                    public static <T> sibarum.atchung.Sender<T> sender(Shell shell, String component, String lane,
                                                                       sibarum.atchung.Topic<T> topic) {
                        Shell.LOG.add("sender " + component + " " + lane + " " + topic.name());
                        return sibarum.atchung.Atchung.create().tick(null).inbox(component).sender(topic);
                    }
                    public static final java.util.List<String> LOG_HEARS = new java.util.ArrayList<>();
                }
                """),
            Map.entry("dev.vexelray.framework.shell.Appearance", """
                package dev.vexelray.framework.shell;
                public final class Appearance {}
                """),
            Map.entry("dev.vexelray.framework.shell.InputBackend", """
                package dev.vexelray.framework.shell;
                public interface InputBackend extends AutoCloseable { void close(); }
                """),
            Map.entry("dev.vexelray.framework.shell.ClipboardBackend", """
                package dev.vexelray.framework.shell;
                public interface ClipboardBackend extends AutoCloseable { void close(); }
                """),
            Map.entry("dev.vexelray.framework.shell.LivenessPolicy", """
                package dev.vexelray.framework.shell;
                public interface LivenessPolicy {}
                """),
            Map.entry("dev.vexelray.gui.core.Gui", """
                package dev.vexelray.gui.core;
                public final class Gui {
                    public <E> Gui hear(Node node, sibarum.atchung.Subscriber<? super E> stage) { return this; }
                    public void batch(Runnable edits) { edits.run(); }
                }
                """),
            // The widget library's display-function seams, as vexelray-gui's widget module has them (T7.2).
            Map.entry("dev.vexelray.gui.widget.Nodes", """
                package dev.vexelray.gui.widget;
                public final class Nodes {
                    public dev.vexelray.gui.core.Node text(String text) { return new dev.vexelray.gui.core.Node(text); }
                }
                """),
            Map.entry("dev.vexelray.gui.widget.Face", """
                package dev.vexelray.gui.widget;
                @FunctionalInterface
                public interface Face<T> {
                    dev.vexelray.gui.core.Node build(Nodes nodes, T item);
                }
                """),
            Map.entry("dev.vexelray.gui.widget.ListView", """
                package dev.vexelray.gui.widget;
                public final class ListView<T> {
                    public ListView(dev.vexelray.gui.core.Gui gui, float rowRem, Face<T> builder) {}
                }
                """),
            Map.entry("dev.vexelray.gui.widget.Select", """
                package dev.vexelray.gui.widget;
                public final class Select<T> {
                    public Select(dev.vexelray.gui.core.Gui gui, java.util.function.Function<T, String> label) {}
                }
                """),
            Map.entry("dev.vexelray.gui.core.app.GuiApp", """
                package dev.vexelray.gui.core.app;
                public final class GuiApp {}
                """),
            Map.entry("dev.vexelray.gui.core.app.ComputeQueue", """
                package dev.vexelray.gui.core.app;
                public final class ComputeQueue {}
                """),
            Map.entry("dev.vexelray.gui.widget.TitleBar", """
                package dev.vexelray.gui.widget;
                public final class TitleBar {}
                """));

    private static final String IMPORTS = """
            package app;
            import dev.vexelray.framework.api.*;
            import lib.*;
            """;

    @TempDir
    static Path temp;

    private static Path lib;

    @BeforeAll
    static void compileTheLibrary() throws IOException {
        lib = Files.createDirectories(temp.resolve("lib"));
        List<String> errors = compile(LIB, lib, null, false);
        assertEquals(List.of(), errors, "the library itself must compile");
    }

    // --- a correct application -------------------------------------------------------------------------------

    @Test
    void aCorrectApplicationCompilesWithNoErrors() {
        assertEquals(List.of(), app(
                """
                @VexelApp(name = "demo", title = "Demo", starters = Starter.class)
                public final class DemoApp {}
                """,
                """
                public interface Store {}
                """,
                """
                public interface Pen {}
                """,
                """
                public record Edit(int at) {
                    public static final sibarum.atchung.Topic<Edit> TOPIC = sibarum.atchung.Topic.edge(Edit.class);
                }
                """,
                """
                @Configuration
                public final class AppConfig {
                    @Provides public Store store(@Setting(value = "store.size", def = "4") int size) { return null; }
                    // Backs lib.Starter's @Default off, in every mode.
                    @Provides public Clock clock() { return null; }
                    // A final class from another jar, which the application cannot give an interface to.
                    @Provides public Device device(@Setting("device.name") String name) { return null; }
                    // Package-private and the application's own, so exempt from the interface rule.
                    @Provides Pump pump() { return new Pump(); }
                    // Two providers for one type, in disjoint modes: they never meet.
                    @OnMode(RunMode.WINDOWED) @Provides public Pen windowedPen() { return null; }
                    @OnMode(RunMode.FRAMES) @Provides public Pen scriptedPen() { return null; }
                    // A guard that fails is code that does not exist, so it cannot conflict.
                    @ConditionalOnType("does.not.Exist") @Provides public Store ghost() { return null; }
                }
                """,
                """
                @Component(lane = "compose")
                public final class Composer {
                    // A shareable provided value, a sender on a declared topic, and settings.
                    public Composer(Device device, sibarum.atchung.Sender<Edit> edits,
                                    @Setting(value = "compose.fast", def = "true") boolean fast,
                                    @Setting(value = "compose.recent") java.util.List<String> recent) {}
                }
                """,
                """
                @Component
                public final class Helper {
                    private int heard;
                    @Subscribe public void on(Edit e) { heard++; }
                }
                """,
                """
                final class Pump {}
                """));
    }

    // --- the colour rule ------------------------------------------------------------------------------------

    /**
     * T7.1: no application code runs on the main thread, so {@code @MainThread} is refused on any part of an
     * application, a type or a provider. A main-thread type compiled elsewhere ({@code lib.Window}) is still read as
     * one, below.
     */
    @Test
    void mainThreadIsRefusedOnAnApplicationsType() {
        onlyError(app("""
                @MainThread public final class Target {}
                """), "@MainThread on Target: no application code runs on the main thread (T7.1)");
    }

    @Test
    void mainThreadIsRefusedOnAProvider() {
        onlyError(app("""
                @Configuration
                public final class AppConfig {
                    @MainThread @Provides public Device device() { return null; }
                }
                """), "@MainThread on AppConfig.device: no application code runs on the main thread (T7.1)");
    }

    /**
     * T3.1: the window is the main thread's, and the framework's {@code GuiApp} carries no annotation — it lives in
     * a repo that must not learn this one exists — so the processor's table of framework values marks it instead.
     */
    @Test
    void aComponentAskingForTheWindowIsAnError() {
        onlyError(app("""
                @Component(lane = "compose")
                public final class Composer { public Composer(dev.vexelray.gui.core.app.GuiApp app) {} }
                """), "T2.2: Composer takes app, a main-thread value (GuiApp is the main thread's");
    }

    @Test
    void aComponentIsLentTheComputeQueueAndTheDeviceIsMadeWithOne() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Component(lane = "physics")
                public final class Physics { public Physics(dev.vexelray.gui.core.app.ComputeQueue queue) {} }
                """);
        assertEquals(List.of(), compiled.errors(), "T3.1 keeps the queue that draws on the main thread, not this one");
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());
        assertEquals(true, run.computeQueue(), "the device is asked for a queue to lend");
        assertEquals(List.of(), run.phase("config"));
        assertEquals(List.of("compute queue lent"), run.phase("window"), "built when the device exists");
    }

    /**
     * Phase 5's close gate: a window's close is asked of the application exactly when a part hears
     * {@code CloseRequested}, and that part answers. Otherwise closing closes.
     */
    @Test
    void aPartThatHearsCloseRequestedIsAskedEveryClose() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Component
                public final class Guard {
                    private final sibarum.atchung.Sender<dev.vexelray.framework.core.CloseAnswer> answer;
                    public Guard(sibarum.atchung.Sender<dev.vexelray.framework.core.CloseAnswer> answer) { this.answer = answer; }
                    @Subscribe public void asked(dev.vexelray.framework.core.CloseRequested r) { answer.send(new dev.vexelray.framework.core.CloseAnswer(r.ticket(), true)); }
                }
                """);
        assertEquals(List.of(), compiled.errors());
        assertEquals(1, compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).closeHearers().size());

        Compiled plain = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), plain.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).closeHearers(),
                "an application that hears no CloseRequested closes its windows when asked");
    }

    /**
     * A part in a module with no {@code @VexelApp} is built only if a configuration of that module lists it, and the
     * application's processor cannot tell one was forgotten. The module's own compilation can, and warns.
     */
    @Test
    void aPartInALibraryThatNoConfigurationListsIsWarnedAbout() {
        assertEquals(List.of(), build("""
                @Component
                public final class Loose {}
                """, """
                @Job
                public final class Stray { public Reply run(Request r) { return new Reply(); }
                    public record Request() { public static final sibarum.atchung.Topic<Request> TOPIC = sibarum.atchung.Topic.edge(Request.class); }
                    public record Reply() { public static final sibarum.atchung.Topic<Reply> TOPIC = sibarum.atchung.Topic.edge(Reply.class); }
                }
                """).errors());
        assertEquals(2, WARNINGS.stream().filter(w -> w.contains("no @Configuration here lists it")).count(),
                WARNINGS.toString());
        assertTrue(WARNINGS.stream().anyMatch(w -> w.startsWith("Loose ") && w.endsWith("components = {...}")),
                WARNINGS.toString());
        assertTrue(WARNINGS.stream().anyMatch(w -> w.startsWith("Stray ") && w.endsWith("jobs = {...}")),
                WARNINGS.toString());

        assertEquals(List.of(), build("""
                @Component
                public final class Loose {}
                """, """
                @Configuration(components = Loose.class)
                public final class Core {}
                """).errors());
        assertTrue(WARNINGS.stream().noneMatch(w -> w.contains("lists it")), "listed: " + WARNINGS);

        assertEquals(List.of(), build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Component
                public final class Loose {}
                """).errors());
        assertTrue(WARNINGS.stream().noneMatch(w -> w.contains("lists it")),
                "beside the @VexelApp, a part is found where it is declared: " + WARNINGS);
    }

    /**
     * Two parts that ask the person used to share one id space, since every part that heard {@code Answer} heard every
     * answer. Now each is handed only the answers addressed to it, by its qualified name, whether it hears them by a
     * {@code @Subscribe} or through {@code @Hears} and its inbox, and the wiring lists the addresses that hear.
     */
    @Test
    void aPartHearsOnlyTheAnswersToItsOwnQuestions() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Component
                public final class Zeta {
                    public Zeta(sibarum.atchung.Sender<dev.vexelray.runtime.core.Ask> ask) {}
                    @Subscribe public void answered(dev.vexelray.runtime.core.Answer a) {}
                }
                """, """
                @Component @Hears(dev.vexelray.runtime.core.Answer.class)
                @dev.vexelray.framework.api.Publishes(dev.vexelray.runtime.core.Ask.class)
                public final class Alpha { public Alpha(sibarum.atchung.Inbox inbox) {} }
                """);
        assertEquals(List.of(), compiled.errors());
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());
        List<String> hearers = run.answerHearers();
        assertEquals(2, hearers.size(), hearers.toString());
        assertTrue(hearers.get(0).endsWith(".Alpha") && hearers.get(1).endsWith(".Zeta"), hearers.toString());
        List<String> config = run.phase("config");
        String zeta = hearers.get(1);
        assertTrue(config.stream().anyMatch(l -> l.startsWith("mailbox " + zeta + " ")
                        && l.contains("dev.vexelray.runtime.core.Answer") && l.endsWith("[" + zeta + "]")),
                "Zeta's mailbox is keyed by its own address: " + config);

        Compiled plain = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), plain.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).answerHearers(),
                "a generated wiring answers even when nothing hears: none is an answer, and null is a hand-written one");
    }

    @Test
    void aCloseRequestedNobodyAnswersIsAnError() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Component
                public final class Guard { @Subscribe public void asked(dev.vexelray.framework.core.CloseRequested r) {} }
                """), "Guard hears CloseRequested, and does not send CloseAnswer");
    }

    /**
     * regions.md ruling 3: every part that hears {@code CloseRequested} is asked in turn, in the order of their
     * qualified names and not of their declaration, and each must answer its own turn.
     */
    @Test
    void everyPartThatHearsCloseRequestedIsAskedInTurnByName() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Component
                public final class Zeta {
                    public Zeta(sibarum.atchung.Sender<dev.vexelray.framework.core.CloseAnswer> answer) {}
                    @Subscribe public void asked(dev.vexelray.framework.core.CloseRequested r) {}
                }
                """, """
                @Component @Hears(dev.vexelray.framework.core.CloseRequested.class)
                @dev.vexelray.framework.api.Publishes(dev.vexelray.framework.core.CloseAnswer.class)
                public final class Alpha { public Alpha(sibarum.atchung.Inbox inbox) {} }
                """);
        assertEquals(List.of(), compiled.errors());
        List<String> hearers = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).closeHearers();
        assertEquals(2, hearers.size(), hearers.toString());
        assertTrue(hearers.get(0).endsWith("Alpha") && hearers.get(1).endsWith("Zeta"), hearers.toString());
    }

    @Test
    void aSecondHearerThatLeavesTheAnswerToTheFirstIsAnError() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Component
                public final class Guard {
                    public Guard(sibarum.atchung.Sender<dev.vexelray.framework.core.CloseAnswer> answer) {}
                    @Subscribe public void asked(dev.vexelray.framework.core.CloseRequested r) {}
                }
                """, """
                @Component @Hears(dev.vexelray.framework.core.CloseRequested.class)
                public final class Other { public Other(sibarum.atchung.Inbox inbox) {} }
                """), "Other hears CloseRequested, and does not send CloseAnswer");
    }

    // --- build identity -------------------------------------------------------------------------------------

    @Test
    void theBuildBillIsBakedIntoTheWiringAsAConstant() throws Exception {
        String bill = String.join("\n",
                "group=dev.example", "artifact=demo", "version=0.1.0-SNAPSHOT",
                "commit=ef816d9a", "dirty=true", "digest=0a1b2c3d4e5f", "source=ef816d9a+dirty.0a1b2c3d4e5f",
                "issues=https://example.dev/demo/issues", "name=Démo", "built=2026-10-24T10:00:00Z",
                "notices=https://example.dev/demo/NOTICES.txt",
                "stack.count=2",
                "stack.1=dev.vexelray.gui:vexelray-gui-core:0.1.1-SNAPSHOT@1e057d6",
                "stack.2=sibarum.atchung:atchung-probe:1.1-SNAPSHOT@4612f44",
                "stack.2.issues=https://example.dev/atchung/issues") + "\n";
        Compiled compiled = buildWith(Map.of(BuildBill.RESOURCE, bill), """
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), compiled.errors());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("public dev.vexelray.runtime.core.BuildInfo build() {\n"
                + "        return new dev.vexelray.runtime.core.BuildInfo(\n"
                + "                \"dev.example\", \"demo\", \"0.1.0-SNAPSHOT\",\n"
                + "                \"ef816d9a+dirty.0a1b2c3d4e5f\",\n"
                + "                java.util.List.of(\n"
                + "                        \"dev.vexelray.gui:vexelray-gui-core:0.1.1-SNAPSHOT@1e057d6\",\n"
                + "                        \"sibarum.atchung:atchung-probe:1.1-SNAPSHOT@4612f44\"),\n"
                + "                \"D\\u00e9mo\", \"2026-10-24T10:00:00Z\",\n"
                + "                \"https://example.dev/demo/NOTICES.txt\",\n"
                + "                java.util.Map.ofEntries(\n"
                + "                        java.util.Map.entry(\"dev.example:demo\", \"https://example.dev/demo/issues\"),\n"
                + "                        java.util.Map.entry(\"sibarum.atchung:atchung-probe\", \"https://example.dev/atchung/issues\")));"),
                wiring);
    }

    @Test
    void theBillsAppIdIsBakedInWhereThePomOverrodeIt() throws Exception {
        String bill = String.join("\n",
                "group=dev.example", "artifact=demo-vexel-demo", "version=0.1.0-SNAPSHOT",
                "commit=ef816d9a", "dirty=false", "digest=", "source=ef816d9a", "app.id=dev.example.demo",
                "stack.count=0") + "\n";
        Compiled compiled = buildWith(Map.of(BuildBill.RESOURCE, bill), """
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), compiled.errors());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("public String appId() {\n        return \"dev.example.demo\";"), wiring);
    }

    @Test
    void formerNamesAreBakedInAndMustMatchWhatTheInstallerReplaces() throws Exception {
        String bill = String.join("\n", "group=dev.example", "artifact=demo", "version=0.1", "commit=c", "dirty=false",
                "digest=", "source=c", "app.id=dev.example.demo", "installer.id=demo", "installer.replaces=old,older",
                "stack.count=0") + "\n";
        Compiled agreed = buildWith(Map.of(BuildBill.RESOURCE, bill), """
                @VexelApp(name = "demo", title = "Demo", formerNames = {"older", "old"})
                public final class DemoApp {}
                """);
        assertEquals(List.of(), agreed.errors());
        assertTrue(Files.readString(agreed.out().resolve("app/DemoAppWiring.java"))
                .contains("public java.util.List<String> formerNames() {\n        return java.util.List.of(\"older\", \"old\");"));

        Compiled missing = buildWith(Map.of(BuildBill.RESOURCE, bill), """
                @VexelApp(name = "demo", title = "Demo", formerNames = "old")
                public final class DemoApp {}
                """);
        assertTrue(missing.errors().stream().anyMatch(e -> e.contains("does not list [older]")), missing.errors().toString());

        Compiled settingsOnly = buildWith(Map.of(BuildBill.RESOURCE, bill), """
                @VexelApp(name = "demo", title = "Demo", formerNames = {"old", "older", "demo-vexel-demo"})
                public final class DemoApp {}
                """);
        assertEquals(List.of(), settingsOnly.errors(), "a former name that was never an install id is fine");

        Compiled renamedOnlyHere = buildWith(Map.of(BuildBill.RESOURCE, bill), """
                @VexelApp(name = "fresh", title = "Demo", formerNames = {"old", "older"})
                public final class DemoApp {}
                """);
        assertTrue(renamedOnlyHere.errors().stream().anyMatch(e -> e.contains("has the id \"demo\"")),
                renamedOnlyHere.errors().toString());

        Compiled self = buildWith(Map.of(), """
                @VexelApp(name = "demo", title = "Demo", formerNames = "demo")
                public final class DemoApp {}
                """);
        assertTrue(self.errors().stream().anyMatch(e -> e.contains("formerNames")), self.errors().toString());
    }

    @Test
    void withoutABillTheWiringLeavesTheBuildUnknown() throws Exception {
        Compiled compiled = buildWith(Map.of(), """
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), compiled.errors(), "a note, not an error: an application built without the plugin");
        assertFalse(Files.readString(compiled.out().resolve("app/DemoAppWiring.java")).contains(" build() {"));
        assertFalse(Files.readString(compiled.out().resolve("app/DemoAppWiring.java")).contains(" appId() {"));
    }

    // --- @VexelApp(icon) -------------------------------------------------------------------------------------

    private static final String GENERATED_METADATA =
            "META-INF/native-image/dev.vexelray.framework.generated/app.DemoAppWiring/reachability-metadata.json";

    @Test
    void aNamedIconIsHandedToTheShellAndRegisteredForNativeImage() throws Exception {
        Compiled compiled = buildWith(Map.of("app/demo.ico", "an icon"), """
                @VexelApp(name = "demo", title = "Demo", icon = "demo.ico")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), compiled.errors());
        assertEquals("demo.ico", compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).icon(),
                "by name, resolved beside the wiring as it was beside the application");
        String metadata = Files.readString(compiled.out().resolve(GENERATED_METADATA));
        assertTrue(metadata.contains("\"glob\": \"app/demo.ico\""), metadata);
        assertTrue(metadata.contains("\"glob\": \"app/demo-window.ico\""), "and the other windows' variant: " + metadata);
        assertTrue(metadata.contains("\"glob\": \"app/demo-background.ico\""), "and the hidden one's: " + metadata);
        assertTrue(metadata.contains("\"glob\": \"app/demo.sdgb\""), "and the drawing's: " + metadata);
        assertTrue(metadata.contains("\"glob\": \"app/demo-*.vxpx\""), "and the art pair's: " + metadata);
    }

    @Test
    void anAbsoluteIconNameIsResolvedFromTheRoot() throws Exception {
        Compiled compiled = buildWith(Map.of("marks/demo.ico", "an icon"), """
                @VexelApp(name = "demo", title = "Demo", icon = "/marks/demo.ico")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), compiled.errors());
        assertTrue(Files.readString(compiled.out().resolve(GENERATED_METADATA)).contains("\"marks/demo.ico\""));
    }

    @Test
    void anIconThatIsNotThereIsACompileError() {
        onlyError(buildWith(Map.of(), """
                @VexelApp(name = "demo", title = "Demo", icon = "demo.ico")
                public final class DemoApp {}
                """).errors(), "there is no resource app/demo.ico on the class output or the class path");
    }

    @Test
    void anIconIsAnIcoOrAPng() {
        onlyError(buildWith(Map.of("app/demo.bmp", "a bitmap"), """
                @VexelApp(name = "demo", title = "Demo", icon = "demo.bmp")
                public final class DemoApp {}
                """).errors(), "an icon is an .ico or a .png");
    }

    @Test
    void anApplicationNamingNoIconLeavesItToTheFramework() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals(null, compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).icon());
        assertFalse(Files.exists(compiled.out().resolve(GENERATED_METADATA)), "nothing to register");
    }

    @Test
    void anApplicationThatLendsNoQueueAsksForNone() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), compiled.errors());
        assertEquals(false, compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).computeQueue());
    }

    @Test
    void theComputeQueueIsLentToOneComponent() {
        onlyError(app("""
                @Component(lane = "physics")
                public final class Physics { public Physics(dev.vexelray.gui.core.app.ComputeQueue queue) {} }
                """, """
                @Component(lane = "fluid")
                public final class Fluid { public Fluid(dev.vexelray.gui.core.app.ComputeQueue queue) {} }
                """), "T3.1: Fluid takes the ComputeQueue, and so does Physics");
    }

    @Test
    void aProviderIsNotLentTheComputeQueue() {
        onlyError(app("""
                public interface Solver {}
                """, """
                @Configuration
                public final class AppConfig {
                    @Provides public Solver solver(dev.vexelray.gui.core.app.ComputeQueue queue) { return null; }
                }
                """), "T3.1: AppConfig.solver takes the ComputeQueue");
    }

    @Test
    void mainThreadIsReadOffACompiledType() {
        onlyError(app("""
                @Component(lane = "compose")
                public final class Composer { public Composer(Window window) {} }
                """), "T2.2: Composer takes window, a main-thread value (Window is @MainThread)");
    }

    /** T2.2: a provider takes no main-thread value either, since none of an application's parts is the main thread's. */
    @Test
    void aProviderMayNotTakeAMainThreadValue() {
        onlyError(app("""
                public interface Surface {}
                """, """
                @Configuration
                public final class AppConfig {
                    @Provides public Surface surface(Window window) { return null; }
                }
                """), "T2.2: AppConfig.surface takes window, a main-thread value (Window is @MainThread). A main-thread"
                + " value is the framework's");
    }

    /** T2.1's case, a component that is also main-thread, is now the one refusal of {@code @MainThread}. */
    @Test
    void aComponentIsNotAlsoMainThread() {
        onlyError(app("""
                @MainThread @Component(lane = "compose")
                public final class Composer {}
                """), "@MainThread on Composer");
    }

    /**
     * T2.3: a component never holds another, on one lane or two. 0.1 allowed it where they shared a thread, which made
     * moving one to a lane of its own a compile error rather than a change of capacity.
     */
    @Test
    void componentsOnOneLaneMayNotHoldEachOther() {
        onlyError(app("""
                @Component
                public final class Composer { public Composer(Helper helper) {} }
                """, """
                @Component
                public final class Helper {}
                """), "T2.3: Composer holds Helper. A component never holds another, on one lane or two");
    }

    @Test
    void componentsOnDifferentLanesMayNotHoldEachOther() {
        onlyError(app("""
                @Component(lane = "compose")
                public final class Composer { public Composer(Indexer indexer) {} }
                """, """
                @Component(lane = "index")
                public final class Indexer {}
                """), "T2.3: Composer holds Indexer");
    }

    @Test
    void aProviderMayNotHoldAComponent() {
        onlyError(app("""
                public interface Store {}
                """, """
                @Component(lane = "compose")
                public final class Composer {}
                """, """
                @Configuration
                public final class AppConfig {
                    @Provides public Store store(Composer composer) { return null; }
                }
                """), "T3.7: AppConfig.store takes the component Composer");
    }

    // --- one provider per type ------------------------------------------------------------------------------

    @Test
    void twoProvidersForOneTypeAreAnErrorNamingBoth() {
        onlyError(app("""
                @Configuration
                public final class AppConfig {
                    @Provides public Clock one() { return null; }
                    @Provides public Clock two() { return null; }
                }
                """), "Two providers, and neither is a @Default: AppConfig.one and AppConfig.two both provide"
                + " lib.Clock in WINDOWED");
    }

    @Test
    void overlappingModesStillConflictInTheModeTheyShare() {
        onlyError(app("""
                @Configuration
                public final class AppConfig {
                    @OnMode({RunMode.WINDOWED, RunMode.FRAMES}) @Provides public Clock one() { return null; }
                    @OnMode(RunMode.FRAMES) @Provides public Clock two() { return null; }
                }
                """), "both provide lib.Clock in FRAMES");
    }

    @Test
    void twoDefaultsWithNothingToBackThemOffConflict() {
        onlyError(app("""
                @Configuration
                public final class AppConfig {
                    @Default @Provides public Clock clock() { return null; }
                }
                """, """
                @VexelApp(name = "demo", title = "Demo", starters = Starter.class)
                public final class DemoApp {}
                """), "Two @Default providers");
    }

    @Test
    void aDefaultBackedOffInOneModeStillWinsInTheOther() {
        assertEquals(List.of(), app("""
                @Configuration
                public final class AppConfig {
                    @OnMode(RunMode.WINDOWED) @Provides public Clock clock() { return null; }
                }
                """, """
                @VexelApp(name = "demo", title = "Demo", starters = Starter.class)
                public final class DemoApp {}
                """));
    }

    // --- shapes ---------------------------------------------------------------------------------------------

    @Test
    void providingAConcreteClassOfTheApplicationsOwnIsAnError() {
        onlyError(app("""
                public final class Store {}
                """, """
                @Configuration
                public final class AppConfig {
                    @Provides public Store store() { return null; }
                }
                """), "returns Store, a concrete class of this application's own");
    }

    /**
     * A starter compiled on its own meets the interface rule, since its types are source there: a library's starter
     * returning a concrete class is told so where it is written, not by the first application that names it. The
     * framework's own starters are exempt, as their taking the shell is: what they return moves with the framework.
     */
    @Test
    void aStarterCompiledOnItsOwnMeetsTheInterfaceRuleUnlessItIsTheFrameworks() throws IOException {
        onlyError(app("""
                public final class Socket {}
                """, """
                @Configuration
                public final class SocketStarter {
                    @Provides public Socket socket() { return null; }
                }
                """), "returns Socket, a concrete class of this application's own");

        String framework = """
                package dev.vexelray.framework.spike;
                import dev.vexelray.framework.api.*;
                """;
        List<String> errors = compile(Map.of(
                "dev.vexelray.framework.spike.Socket", framework + "public final class Socket {}",
                "dev.vexelray.framework.spike.SocketStarter", framework + """
                        @Configuration
                        public final class SocketStarter {
                            @Provides public Socket socket() { return null; }
                        }
                        """), Files.createTempDirectory(temp, "starter"), lib, false);
        assertEquals(List.of(), errors);
    }

    @Test
    void providingARecordIsTheSmellRatherThanTheException() {
        onlyError(app("""
                public record Size(int w, int h) {}
                """, """
                @Configuration
                public final class AppConfig {
                    @Provides public Size size() { return null; }
                }
                """), "returns Size, a record");
    }

    @Test
    void anEmptyRecordIsAnEffectAndIsToldTheMarkerShapeRatherThanAnInterface() {
        List<String> errors = app("""
                public record Restored() {}
                """, """
                @Configuration
                public final class AppConfig {
                    @Provides public Restored restore() { return null; }
                }
                """);
        onlyError(errors, "returns Restored, an empty record, which reads as a recipe run for its effect");
        onlyError(errors, "return void, and the wiring calls it in the phase its parameters put it in");
        assertFalse(errors.get(0).contains("Return an interface"), errors.get(0));
    }

    /**
     * A recipe run for its effect returns void: called once, in the phase its parameters put it in, and holding
     * nothing. Two of them are not a conflict, since neither provides anything (VexelRay IDE's {@code Restored}, Pix's window
     * binding and the template's close gate each returned a marker to get past the error this used to be).
     */
    // --- a component's inbox on the logic lane ---------------------------------------------------------------

    /**
     * A component that takes an {@code Inbox} is handed its own, named after it, in the first phase: the logic lane's,
     * where everything it hears runs. Nothing is placed for it, since it has no lane of its own.
     */
    @Test
    void aComponentIsHandedItsOwnInboxInTheFirstPhase() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Component
                public final class Editor {
                    public Editor(sibarum.atchung.Inbox inbox) {
                        dev.vexelray.framework.shell.Shell.LOG.add("built with " + inbox.name());
                    }
                }
                """);
        assertEquals(List.of(), compiled.errors());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("dev.vexelray.runtime.core.Inboxes.of(shell, \"app.Editor\", \"<default>\")"),
                wiring);

        Run run = compiled.run(dev.vexelray.framework.api.RunMode.FRAMES, Map.of());
        assertEquals(List.of("inbox app.Editor", "built with app.Editor"), run.phase("config"));
    }

    @Test
    void aComponentThatTakesItsInboxDeclaresNoMailbox() {
        onlyError(app(EDIT, """
                @Component
                public final class Editor {
                    public Editor(sibarum.atchung.Inbox inbox) {}
                    @Subscribe public void on(Edit e) {}
                }
                """), "Editor takes its Inbox and also declares a @Subscribe mailbox");
    }

    /** A payload with its topic declared beside it: what most fixtures below hear. */
    private static final String EDIT = """
            public record Edit(int at) {
                public static final sibarum.atchung.Topic<Edit> TOPIC = sibarum.atchung.Topic.edge(Edit.class);
            }
            """;

    /** A second payload and topic, for a component hearing two channels. */
    private static final String MOVE = """
            public record Move(int by) {
                public static final sibarum.atchung.Topic<Move> TOPIC = sibarum.atchung.Topic.edge(Move.class);
            }
            """;

    @Test
    void anInboxIsAComponentsAndNoProvidersOrJobs() {
        onlyError(app("""
                @Configuration
                final class Recipes {
                    @Provides Clock clock(sibarum.atchung.Inbox inbox) { return null; }
                }
                """), "takes an Inbox, which is a component's own");
    }

    /**
     * T4: a component that hears through its inbox says so with {@code @Hears}, and the channel checks read it: a job's
     * reply it hears is heard, and the wiring hands the topics to the inbox for the startup check, by the constants the
     * class literals name.
     */
    @Test
    void aReplyHeardThroughAnInboxIsHeardWhenItIsDeclared() throws Exception {
        String job = """
                @Job
                public final class Answerer {
                    public Told run(Ask a) { return new Told(a.q()); }
                }
                """;
        String app = """
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """;
        String ask = """
                public record Ask(String q) {
                    static final sibarum.atchung.Topic<Ask> TOPIC = sibarum.atchung.Topic.edge(Ask.class);
                }
                """;
        String told = """
                public record Told(String a) {
                    static final sibarum.atchung.Topic<Told> TOPIC = sibarum.atchung.Topic.edge(Told.class);
                }
                """;
        String other = """
                public record Other(String o) {
                    static final sibarum.atchung.Topic<Other> TOPIC = sibarum.atchung.Topic.edge(Other.class);
                }
                """;
        assertTrue(build(app, ask, told, job, """
                @Component
                public final class Editor { public Editor(sibarum.atchung.Inbox inbox) {} }
                """).errors().stream().anyMatch(e -> e.contains("answers with Told, and no component hears it")),
                "without the declaration the reply is unheard");

        Compiled compiled = build(app, ask, told, other, job, """
                @Component @Hears({Told.class, Other.class})
                public final class Editor { public Editor(sibarum.atchung.Inbox inbox) {} }
                """);
        assertEquals(List.of(), compiled.errors());
        assertTrue(Files.readString(compiled.out().resolve("app/DemoAppWiring.java"))
                .contains("Inboxes.of(shell, \"app.Editor\", \"<default>\", app.Told.TOPIC, app.Other.TOPIC)"));
    }

    /** A class in {@code @Hears} is a channel like any: one with no declared topic does not compile. */
    @Test
    void hearsNamingAPayloadWithNoTopicIsAnError() {
        onlyError(app("public record Loose(String a) {}", """
                @Component @Hears(Loose.class)
                public final class Editor { public Editor(sibarum.atchung.Inbox inbox) {} }
                """), "T4.1: @Hears on Editor lists Loose, and no topic of it is declared");
    }

    /** A component that declares a lane of its own is handed its inbox on that lane of the logic's tick. */
    @Test
    void aComponentOnADeclaredLaneIsHandedItsInboxOnThatLane() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Component(lane = "physics")
                public final class Physics { public Physics(sibarum.atchung.Inbox inbox) {} }
                """);
        assertEquals(List.of(), compiled.errors());
        assertTrue(Files.readString(compiled.out().resolve("app/DemoAppWiring.java"))
                .contains("Inboxes.of(shell, \"app.Physics\", \"physics\")"));
    }

    @Test
    void hearsIsForAComponentThatTakesItsInbox() {
        onlyError(app(MESSAGES_TOLD, """
                @Component @Hears(Told.class)
                public final class Editor { public Editor() {} }
                """), "Editor declares @Hears and takes no Inbox");
    }

    // --- a view on the GUI thread ----------------------------------------------------------------------------

    /**
     * T7.4: a view's mailboxes are the frame's, not a lane's. Nothing is placed for it, it is built once the Gui exists
     * even if it takes nothing, a widget's topic is the widget's own constant (so its kind is the publisher's), and a
     * widget's message is not a crossing, so its {@code Object} is not refused.
     */
    @Test
    void aViewHearsAWidgetOnTheGuiThreadWithTheWidgetsOwnTopic() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @View
                public final class Navigator {
                    public Navigator() {}
                    @Subscribe public void chosen(dev.vexelray.gui.widget.Tree.Chosen c) {}
                }
                """);
        assertEquals(List.of(), compiled.errors());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("dev.vexelray.framework.shell.Views.mailbox(shell.gui(), \"app.Navigator#chosen\","
                + " dev.vexelray.gui.widget.Tree.CHOSEN, navigator::chosen, 64);"), wiring);

        Run run = compiled.run(dev.vexelray.framework.api.RunMode.FRAMES, Map.of());
        assertEquals(List.of(), run.phase("config"));
        assertEquals(List.of("view mailbox app.Navigator#chosen dev.vexelray.gui.widget.Tree.Chosen []"),
                run.phase("tree"));
    }

    /** A view's drawn state may hold a feed beside its nodes, and its asked half may ask the feed what is due. */
    @Test
    void aViewsDrawnStateMayHoldAFeed() {
        assertEquals(List.of(), build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @View
                public final class Player {
                    public record Playing(dev.vexelray.gui.core.Node screen, dev.vexelray.gui.core.Feed feed, long at) {}
                    public Playing state = new Playing(new dev.vexelray.gui.core.Node("screen"),
                            new dev.vexelray.gui.core.Feed(), 0L);
                    public Player() {}
                    @Draw
                    public static long draw(Playing s, dev.vexelray.gui.core.Frame frame, dev.vexelray.gui.core.Drawn out) {
                        return s.feed().due(frame.presentNanos() - s.at()) < 0 ? frame.presentNanos()
                                : dev.vexelray.gui.core.Frame.NEVER;
                    }
                }
                """).errors());
    }

    /**
     * A view's drawn state may hold a technique view beside its nodes, as it holds a feed, and its asked half may set
     * the view's numbers (vexelray-gui's docs/plans/device-feed.md C).
     */
    @Test
    void aViewsDrawnStateMayHoldATechniqueViewAndItsDrawSetItsNumbers() {
        assertEquals(List.of(), build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @View
                public final class Orbit {
                    public record Seen(dev.vexelray.gui.core.TechniqueView view, float yaw) {}
                    public Seen state = new Seen(new dev.vexelray.gui.core.TechniqueView(), 0f);
                    public Orbit() {}
                    @Draw
                    public static long draw(Seen s, dev.vexelray.gui.core.Frame frame, dev.vexelray.gui.core.Drawn out) {
                        out.param(s.view(), 0, s.yaw());
                        return dev.vexelray.gui.core.Frame.NEVER;
                    }
                }
                """).errors());
    }

    /**
     * Inspector FN-18: a view of a second window is asked by that window's tree, the one its nodes are in, and not the
     * main one, which ignores them. Its mailboxes stay on the main tree.
     */
    @Test
    void aViewNamingItsWindowIsAskedByThatWindowsTree() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @View(window = "graph")
                public final class GraphView {
                    public record Dots(dev.vexelray.gui.core.Node dot, float y) {}
                    public Dots state = new Dots(new dev.vexelray.gui.core.Node("dot"), 0f);
                    public GraphView() {}
                    @Subscribe public void chosen(dev.vexelray.gui.widget.Tree.Chosen c) {}
                    @Draw
                    public static long draw(Dots s, dev.vexelray.gui.core.Frame frame, dev.vexelray.gui.core.Drawn out) {
                        out.offset(s.dot(), 0f, s.y());
                        return dev.vexelray.gui.core.Frame.NEVER;
                    }
                }
                """);
        assertEquals(List.of(), compiled.errors());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("dev.vexelray.framework.shell.Views.draw(dev.vexelray.framework.shell.Views.tree("
                + "shell, \"graph\"), (frame, out) -> app.GraphView.draw(graphView.state, frame, out));"), wiring);
        assertTrue(wiring.contains("dev.vexelray.framework.shell.Views.mailbox(shell.gui(), \"app.GraphView#chosen\""),
                wiring);

        Run run = compiled.run(dev.vexelray.framework.api.RunMode.FRAMES, Map.of());
        assertEquals(List.of("view mailbox app.GraphView#chosen dev.vexelray.gui.widget.Tree.Chosen []",
                "view tree graph", "view draw"), run.phase("tree"));
    }

    /**
     * T7.6: a view's {@code @Draw} method is registered to be asked on every frame, with whatever its state field holds
     * when it is asked, so a state its {@code @Subscribe} method replaced is drawn on the next frame with nothing more
     * said. The body's rules are {@link DrawCheckTest}'s.
     */
    @Test
    void aViewsDrawIsAskedWithTheStateItsFieldHoldsOnEachFrame() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @View
                public final class Timeline {
                    public record Strip(dev.vexelray.gui.core.Node rows, float y, long settles) {}
                    public Strip state = new Strip(new dev.vexelray.gui.core.Node("rows"), 0f, 0L);
                    public Timeline() {}
                    @Draw
                    public static long draw(Strip s, dev.vexelray.gui.core.Frame frame, dev.vexelray.gui.core.Drawn out) {
                        out.offset(s.rows(), 0f, s.y());
                        return frame.presentNanos() < s.settles() ? frame.presentNanos()
                                : dev.vexelray.gui.core.Frame.NEVER;
                    }
                }
                """);
        assertEquals(List.of(), compiled.errors());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("dev.vexelray.framework.shell.Views.draw(shell.gui(), (frame, out) ->"
                + " app.Timeline.draw(timeline.state, frame, out));"), wiring);

        Run run = compiled.run(dev.vexelray.framework.api.RunMode.FRAMES, Map.of());
        assertEquals(List.of("view draw"), run.phase("tree"));
        Class<?> views = run.wiring().getClass().getClassLoader().loadClass("dev.vexelray.framework.shell.Views");
        var ask = views.getMethod("ask", long.class);
        run.log().clear();
        assertEquals(Long.MAX_VALUE, ask.invoke(null, 10L), "at rest");
        assertEquals(List.of("offset rows 0.0"), run.log());

        // What a @Subscribe method does: a new state in the field. The next frame draws it, and is due again.
        Object timeline = run.part("timeline");
        var strip = timeline.getClass().getField("state");
        Object rows = strip.getType().getMethod("rows").invoke(strip.get(timeline));
        strip.set(timeline, strip.getType().getConstructors()[0].newInstance(rows, -30f, 100L));
        run.log().clear();
        assertEquals(20L, ask.invoke(null, 20L), "moving: due on the next frame");
        assertEquals(List.of("offset rows -30.0"), run.log());
    }

    @Test
    void aComponentOnALaneHearingAWidgetsObjectIsStillACrossing() {
        assertTrue(app("""
                @Component
                public final class Logic {
                    @Subscribe public void chosen(dev.vexelray.gui.widget.Tree.Chosen c) {}
                }
                """).stream().anyMatch(e -> e.startsWith("T2.4: Logic.chosen receives")));
    }

    @Test
    void onlyAViewMayHoldAView() {
        onlyError(app("""
                @View
                public final class Navigator { public Navigator() {} }
                """, """
                @Component
                public final class Editor { public Editor(Navigator nav) {} }
                """), "T7.4: Editor takes the view Navigator");
    }

    @Test
    void aClassIsAComponentOrAViewAndNotBoth() {
        onlyError(app("""
                @View @Component
                public final class Both { public Both() {} }
                """), "Both is both a @Component and a @View");
    }

    @Test
    void aVoidRecipeRunsForItsEffectInItsPhase() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                final class Session {}
                """, """
                @Configuration
                final class Recipes {
                    @Provides Session session() { return new Session(); }
                    @Provides void restore(Session session, dev.vexelray.gui.core.Gui gui) {
                        dev.vexelray.framework.shell.Shell.LOG.add("restored " + (session != null));
                    }
                    @Provides void arm() { dev.vexelray.framework.shell.Shell.LOG.add("armed"); }
                }
                """);
        assertEquals(List.of(), compiled.errors());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertFalse(wiring.contains(" restore;") || wiring.contains(" restore()  {"), wiring);
        assertTrue(wiring.contains("recipes.restore(session, shell.gui());"), wiring);

        Run run = compiled.run(dev.vexelray.framework.api.RunMode.FRAMES, Map.of());
        assertEquals(List.of("armed"), run.phase("config"), "no parameters: the first phase");
        assertEquals(List.of(), run.phase("model"));
        assertEquals(List.of(), run.phase("gui"));
        assertEquals(List.of("restored true"), run.phase("tree"), "it takes the Gui, so it runs where the Gui is handed out");
    }

    /** T2.2: a recipe run for its effect that takes the window would be application code on the main thread. */
    @Test
    void aVoidRecipeTakingTheMainThreadIsRefused() {
        onlyError(app("""
                @Configuration
                public final class AppConfig {
                    @Provides public void bind(dev.vexelray.gui.core.app.GuiApp app) {}
                }
                """), "T2.2: AppConfig.bind takes app, a main-thread value (GuiApp is the main thread's");
    }

    @Test
    void providingAPrimitiveIsAValue() {
        onlyError(app("""
                @Configuration
                public final class AppConfig {
                    @Provides public int size() { return 0; }
                }
                """), "returns int, which is a value");
    }

    @Test
    void aProviderOutsideAConfigurationIsAnError() {
        onlyError(app("""
                public final class Loose {
                    @Provides public Clock clock() { return null; }
                }
                """), "is not inside a @Configuration class");
    }

    @Test
    void aDefaultThatIsNotAProviderIsAnError() {
        onlyError(app("""
                public final class Loose {
                    @Default public void nothing() {}
                }
                """), "@Default on Loose.nothing, which is not a @Provides method");
    }

    @Test
    void aComponentWithTwoConstructorsIsAnError() {
        onlyError(app("""
                @Component(lane = "compose")
                public final class Composer {
                    public Composer() {}
                    Composer(int x) {}
                }
                """), "has 2 non-private constructors");
    }

    @Test
    void aRecordIsNotAComponent() {
        onlyError(app("""
                @Component(lane = "compose")
                public record Composer(int x) {}
                """), "@Component Composer is a record");
    }

    @Test
    void aBlankLaneIsAnError() {
        onlyError(app("""
                @Component(lane = " ")
                public final class Composer {}
                """), "has a blank lane");
    }

    @Test
    void aLaneThatIsNotANameIsAnError() {
        onlyError(app("""
                @Component(lane = "<default>x")
                public final class Composer {}
                """), "has the lane \"<default>x\", which is not a name");
    }

    @Test
    void theFrameworksOwnLaneNamesAreRefused() {
        for (String reserved : new String[] {"logic", "job", "replay"}) {
            onlyError(app("""
                    @Component(lane = "%s")
                    public final class Composer {}
                    """.formatted(reserved)), "has the lane \"" + reserved + "\", which is the framework's own");
        }
    }

    // --- channels: @Subscribe, Sender and @Publishes ---------------------------------------------------------

    /**
     * Every component is on the logic lane's tick: its {@code @Subscribe} methods are subscriptions on its inbox, on
     * the lane it declares, each with the payload's declared topic, so the channel's kind is its declaration's. No
     * placement and no loss policy: the topic's kind is the policy.
     */
    @Test
    void aSubscribeBecomesAMailboxOnTheComponentsInboxOnItsLane() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, EDIT, MOVE, """
                @Component(lane = "compose")
                public final class Composer {
                    @Subscribe(capacity = 8) public void edited(Edit e) {}
                    @Subscribe public void moved(Move m) {}
                }
                """);
        assertEquals(List.of(), compiled.errors());
        assertTrue(Files.readString(compiled.out().resolve("app/DemoAppWiring.java")).contains(
                "dev.vexelray.runtime.core.Inboxes.mailbox(shell, \"app.Composer\", \"compose\","
                        + " \"app.Composer#edited\", app.Edit.TOPIC, composer::edited, 8);"));
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());
        assertEquals(List.of("mailbox app.Composer compose app.Edit 8 []",
                "mailbox app.Composer compose app.Move 64 []"), run.phase("config"));
    }

    @Test
    void componentsThatNameNoLaneSubscribeOnTheLogicLane() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, EDIT, MOVE, """
                @Component
                public final class One { @Subscribe public void on(Edit e) {} }
                """, """
                @Component
                public final class Two { @Subscribe public void on(Move m) {} }
                """);
        assertEquals(List.of(), compiled.errors());
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());
        assertEquals(List.of("mailbox app.One <default> app.Edit 64 []", "mailbox app.Two <default> app.Move 64 []"),
                run.phase("config"));
    }

    /** T4.8: a key filter is a declaration the wiring hands to the mailbox, on a state topic. */
    @Test
    void aKeyFilterIsHandedToTheMailbox() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                public record Cell(String id, int value) {
                    public static final sibarum.atchung.Topic<Cell> TOPIC =
                            sibarum.atchung.Topic.state(Cell.class, Cell::id);
                }
                """, """
                @Component
                public final class Sum {
                    @Subscribe(key = {"main.a", "main.b"}) public void on(Cell c) {}
                }
                """);
        assertEquals(List.of(), compiled.errors());
        assertTrue(Files.readString(compiled.out().resolve("app/DemoAppWiring.java")).contains(
                "app.Cell.TOPIC, sum::on, 64, \"main.a\", \"main.b\");"));
        assertEquals(List.of("mailbox app.Sum <default> app.Cell 64 [main.a, main.b]"),
                compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).phase("config"));
    }

    @Test
    void aKeyFilterOnAnEdgeIsAnError() {
        onlyError(app(EDIT, """
                @Component
                public final class Sink { @Subscribe(key = "main.a") public void on(Edit e) {} }
                """), "T4.8: @Subscribe Sink.on filters by key [main.a], and TOPIC is an edge");
    }

    @Test
    void aKeyFilterNamesEachKeyOnce() {
        onlyError(app("""
                public record Cell(String id) {
                    public static final sibarum.atchung.Topic<Cell> TOPIC =
                            sibarum.atchung.Topic.state(Cell.class, Cell::id);
                }
                """, """
                @Component
                public final class Sink { @Subscribe(key = {"a", "a"}) public void on(Cell c) {} }
                """), "filters by the keys [a, a], which has a blank or a repeated one");
    }

    /** T4.1: a payload in this compilation hears and sends on the one topic declared beside it. */
    @Test
    void aSubscribedPayloadWithNoDeclaredTopicIsAnError() {
        onlyError(app("""
                public record Edit(int at) {}
                """, """
                @Component
                public final class Sink { @Subscribe public void on(Edit e) {} }
                """), "T4.1: @Subscribe Sink.on hears Edit, and no topic of it is declared");
    }

    @Test
    void aPayloadWithTwoDeclaredTopicsIsAnError() {
        onlyError(app("""
                public record Edit(int at) {
                    public static final sibarum.atchung.Topic<Edit> A = sibarum.atchung.Topic.edge(Edit.class);
                    public static final sibarum.atchung.Topic<Edit> B = sibarum.atchung.Topic.edge(Edit.class);
                }
                """, """
                @Component
                public final class Sink { @Subscribe public void on(Edit e) {} }
                """), "and 2 topics of it are declared (A, B)");
    }

    /** T4.1: a topic in source says its kind; {@code Topic.of} does not, wherever the constant is and whoever hears it. */
    @Test
    void aTopicMadeWithOfDoesNotDeclareItsKind() {
        onlyError(app("""
                public final class Messages {
                    public record Said(String s) {}
                    public static final sibarum.atchung.Topic<Said> SAID = sibarum.atchung.Topic.of("said", Said.class);
                }
                """), "T4.1: the topic SAID is not declared as a channel is: it is made with Topic.of");
    }

    /**
     * T4.1: a channel is named by its payload, so a topic named by a string is refused, edge or state alike. A string is
     * a name nothing can check the other ends against; a class literal is one javac checks.
     */
    @Test
    void aTopicNamedByAStringIsNotDeclaredAsAChannelIs() {
        onlyError(app("""
                public record Edit(int at) {
                    public static final sibarum.atchung.Topic<Edit> TOPIC = sibarum.atchung.Topic.edge("edits", Edit.class);
                }
                """), "T4.1: the topic TOPIC is not declared as a channel is: it is named by a string");
        onlyError(app("""
                public record Cell(String id) {
                    public static final sibarum.atchung.Topic<Cell> TOPIC =
                            sibarum.atchung.Topic.state("cells", Cell.class, Cell::id);
                }
                """), "T4.1: the topic TOPIC is not declared as a channel is: it is named by a string");
    }

    /**
     * ROADMAP fork 5: a send is declared by construction. A component's {@code Sender<T>} is its own inbox's, on its
     * lane, so what it sends is ordered by the tick; a view's or a recipe's is an ordinary publish.
     */
    @Test
    void aSenderIsBuiltOnThePayloadsDeclaredTopic() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, EDIT, """
                @Component(lane = "compose")
                public final class Composer { public Composer(sibarum.atchung.Sender<Edit> edits) {} }
                """, """
                @View
                public final class Toolbar { public Toolbar(sibarum.atchung.Sender<Edit> edits) {} }
                """, """
                @Configuration
                final class Recipes {
                    @Provides void start(sibarum.atchung.Sender<Edit> edits) {}
                }
                """);
        assertEquals(List.of(), compiled.errors());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("new app.Composer(dev.vexelray.runtime.core.Inboxes.sender(shell, \"app.Composer\","
                + " \"compose\", app.Edit.TOPIC))"), wiring);
        assertTrue(wiring.contains("new app.Toolbar(shell.senders().to(app.Edit.TOPIC))"), wiring);
        assertTrue(wiring.contains("recipes.start(shell.senders().to(app.Edit.TOPIC))"), wiring);
        assertEquals(java.util.Set.of("sender app.Composer compose app.Edit", "senders app.Edit"), java.util.Set.copyOf(
                compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).phase("config")));
    }

    @Test
    void aSenderWhosePayloadHasNoDeclaredTopicIsAnError() {
        onlyError(app("""
                public record Edit(int at) {}
                """, """
                @Component
                public final class Composer { public Composer(sibarum.atchung.Sender<Edit> edits) {} }
                """), "sends Edit, and no topic of it is declared");
    }

    @Test
    void aJobAnswersWithItsReplyAndTakesNoSender() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, TOLD, EDIT, """
                @Job
                public final class Answer {
                    public Answer(sibarum.atchung.Sender<Edit> edits) {}
                    public Told run(Ask a) { return new Told(a.q()); }
                }
                """), "@Job Answer takes edits, a Sender. A job answers with its reply");
    }

    // --- a part compiled in another module ----------------------------------------------------------------------

    /**
     * An application split into modules: lib.Remote and lib.Measure are class files to this compilation, which no
     * round offers. Named through the starter that lists them, they are built, placed and subscribed as if they were
     * the application's own, and checked against its channels: Remote's mailbox is what hears Measure's reply.
     */
    @Test
    void aComponentAndAJobFromAnotherModuleAreWiredThroughTheConfigurationThatListsThem() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo", starters = Parts.class)
                public final class DemoApp {}
                """);
        assertEquals(List.of(), compiled.errors());
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());
        assertEquals(List.of("mailbox lib.Remote remote lib.Measured 64 []",
                "inbox lib.Ledgered",
                "job lib.Measure lib.Asked Asked -> lib.Measured Measured"), run.phase("config"));
        String graph = run.busGraph();
        assertTrue(graph.contains("sends lib.Remote topic=lib.Asked"), "a send read off a class file:\n" + graph);
        assertTrue(graph.contains("sends lib.Measure topic=lib.Measured"), "a job answers:\n" + graph);
    }

    /**
     * A module compiled on its own, whose job takes a part with state that no recipe of the module's builds. It sees
     * only its own recipes, and the part may be another module's to build, so whether anything supplies it is the
     * application's question: the module compiles.
     */
    @Test
    void aModulesJobMayTakeAPartAnotherModuleBuilds() throws IOException {
        Path out = Files.createTempDirectory(temp, "module");
        List<String> errors = compile(Map.of(
                "mod.Grammars", """
                    package mod;
                    public final class Grammars { private int parsed; }
                    """,
                "mod.Mark", """
                    package mod;
                    public record Mark(String text) {
                        public static final sibarum.atchung.Topic<Mark> TOPIC = sibarum.atchung.Topic.edge(Mark.class);
                    }
                    """,
                "mod.Marked", """
                    package mod;
                    public record Marked(String text) {
                        public static final sibarum.atchung.Topic<Marked> TOPIC =
                                sibarum.atchung.Topic.edge(Marked.class);
                    }
                    """,
                "mod.MarkText", """
                    package mod;
                    @dev.vexelray.framework.api.Job
                    public final class MarkText {
                        private final Grammars grammars;
                        public MarkText(Grammars grammars) { this.grammars = grammars; }
                        public Marked run(Mark m) { return new Marked(m.text()); }
                    }
                    """), out, lib, false);
        assertEquals(List.of(), errors);
    }

    /** The application builds the part another module's job takes, so the job is wired with it. */
    @Test
    void anotherModulesJobTakesThePartTheApplicationsRecipeBuilds() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo", starters = Painting.class)
                public final class DemoApp {}
                """, """
                @Component @Publishes(Tint.class)
                public final class Painter { @Subscribe public void tinted(Tinted t) {} }
                """, """
                @Configuration
                public final class Parts { @Provides public Palette palette() { return null; } }
                """);
        assertEquals(List.of(), compiled.errors());
        assertTrue(compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).phase("config")
                .contains("job lib.Paint lib.Tint Tint -> lib.Tinted Tinted"));
    }

    /** With every recipe in view and none building it, the part is state the job made for itself after all. */
    @Test
    void anotherModulesJobIsRefusedWhenNoRecipeBuildsItsPart() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo", starters = Painting.class)
                public final class DemoApp {}
                """, """
                @Component @Publishes(Tint.class)
                public final class Painter { @Subscribe public void tinted(Tinted t) {} }
                """), "@Job Paint has the field palette, a lib.Palette, which is neither shareable nor something the"
                + " container supplies");
    }

    @Test
    void withoutTheStarterAnotherModulesComponentIsNotBuilt() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).phase("config"));
    }

    @Test
    void aConfigurationListsOnlyComponentsAsComponents() {
        onlyError(app("""
                @Configuration(components = Measure.class)
                public final class Wrong {}
                """), "lists lib.Measure among its components, and it is not a @Component. It is a @Job: list it"
                + " under jobs");
    }

    // --- @Job --------------------------------------------------------------------------------------------------

    @Test
    void aJobIsBuiltAndSubscribedOnTheJobLane() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                public record Read(String path) {
                    public static final sibarum.atchung.Topic<Read> TOPIC = sibarum.atchung.Topic.edge(Read.class);
                }
                """, """
                public record Text(String path, String text) {
                    public static final sibarum.atchung.Topic<Text> TOPIC = sibarum.atchung.Topic.edge(Text.class);
                }
                """, """
                @Job
                public final class ReadFile {
                    private final Device device;
                    public ReadFile(Device device) { this.device = device; }
                    public Text run(Read r) { return new Text(r.path(), ""); }
                }
                """, """
                @Job
                public final class WriteFile {
                    public void run(Text t) {}
                }
                """, """
                @Component(lane = "editor")
                public final class Editor { @Subscribe public void read(Text t) {} }
                """, """
                @Configuration
                public final class Parts { @Provides public Device device() { return null; } }
                """);
        assertEquals(List.of(), compiled.errors());
        List<String> config = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).phase("config");
        assertTrue(config.contains("job app.ReadFile app.Read Read -> app.Text Text"), config.toString());
        assertTrue(config.contains("job app.WriteFile app.Text Text"), config.toString());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("app.Read.TOPIC, readFile::run, app.Text.TOPIC);"), wiring);
    }

    private static String job(String body) {
        return """
                @Job
                public final class Answer {
                %s
                }
                """.formatted(body);
    }

    private static final String TOLD = """
            @Component(lane = "listener")
            public final class Listener { @Subscribe public void told(Told t) {} }
            """;

    private static final String MESSAGES_ASK = """
            public record Ask(String q) {
                public static final sibarum.atchung.Topic<Ask> TOPIC = sibarum.atchung.Topic.edge(Ask.class);
            }
            """;

    private static final String MESSAGES_TOLD = """
            public record Told(String a) {
                public static final sibarum.atchung.Topic<Told> TOPIC = sibarum.atchung.Topic.edge(Told.class);
            }
            """;

    @Test
    void aJobKeepsNoStateThatChanges() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, TOLD, job("""
                    private int asked;
                    public Told run(Ask a) { return new Told(a.q()); }
                """)), "has the field asked, which is not final");
    }

    /** In the application's compilation, where every recipe is in view: see {@link #aModulesJobMayTakeAPartAnotherModuleBuilds}. */
    @Test
    void aJobsFieldIsShareableOrSupplied() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, MESSAGES_ASK, MESSAGES_TOLD, TOLD, job("""
                    private final java.util.List<String> seen = new java.util.ArrayList<>();
                    public Told run(Ask a) { return new Told(a.q()); }
                """)), "has the field seen, a java.util.List<java.lang.String>, which is neither shareable nor"
                + " something the container supplies");
    }

    @Test
    void aJobDeclaresNoThrows() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, TOLD, job("""
                    public Told run(Ask a) throws java.io.IOException { return new Told(a.q()); }
                """)), "Answer.run declares java.io.IOException. A failure a job expects is part of its reply");
    }

    @Test
    void aJobsRequestCrossesALaneAsItself() {
        onlyError(app(MESSAGES_TOLD, TOLD, """
                public final class Ask {
                    public static final sibarum.atchung.Topic<Ask> TOPIC = sibarum.atchung.Topic.edge(Ask.class);
                    public int[] counts;
                }
                """, job("""
                    public Told run(Ask a) { return new Told(""); }
                """)), "T2.4: Answer.run's request is app.Ask");
    }

    @Test
    void aReplyNobodyHearsIsALostResult() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, MESSAGES_ASK, MESSAGES_TOLD, job("""
                    public Told run(Ask a) { return new Told(a.q()); }
                """)), "@Job Answer answers with Told, and no component hears it");
    }

    /** A reply is {@code run}'s return type, so a job answers on that type's channel with nothing to name. */
    @Test
    void aJobsReplyIsItsReturnTypesChannel() {
        onlyError(app(MESSAGES_ASK, "public record Loose(String a) {}", """
                @Job
                public final class Answer { public Loose run(Ask a) { return new Loose(a.q()); } }
                """), "T4.1: @Job Answer answers Loose, and no topic of it is declared");
    }

    /** A request is answered once, so one job takes each request type. */
    @Test
    void oneJobPerRequestType() {
        onlyError(app(MESSAGES_ASK, """
                @Job
                public final class One { public void run(Ask a) {} }
                """, """
                @Job
                public final class Two { public void run(Ask a) {} }
                """), "@Job Two and @Job One both take Ask");
    }

    @Test
    void aJobIsReachedByPublishingNeverHeld() {
        onlyError(app(MESSAGES_ASK, """
                @Job
                public final class Answer { public void run(Ask a) {} }
                """, """
                @Component(lane = "asker")
                public final class Asker { public Asker(Answer answer) {} }
                """), "Asker takes the job Answer. A job is reached by publishing its topic");
    }

    @Test
    void aJobTakesNoComponent() {
        onlyError(app(MESSAGES_ASK, """
                @Component(lane = "asker")
                public final class Asker {}
                """, """
                @Job
                public final class Answer { public Answer(Asker asker) {} public void run(Ask a) {} }
                """), "T2.3: @Job Answer takes the component Asker");
    }

    /** A job's channels are its types: a request with no declared topic is a channel nobody can send on. */
    @Test
    void aJobWhoseRequestHasNoTopicIsAnError() {
        onlyError(app("public record Loose(String q) {}", """
                @Job
                public final class Answer { public void run(Loose a) {} }
                """), "T4.1: @Job Answer takes Loose, and no topic of it is declared");
    }

    // --- @Source -----------------------------------------------------------------------------------------------

    private static final String MESSAGES_STOP = """
            public record Hush(String q) {
                public static final sibarum.atchung.Topic<Hush> TOPIC = sibarum.atchung.Topic.edge(Hush.class);
            }
            """;

    private static final String MESSAGES_LINE = """
            public record Line(String text) {
                public static final sibarum.atchung.Topic<Line> TOPIC = sibarum.atchung.Topic.edge(Line.class);
            }
            """;

    @Test
    void aSourceIsBuiltWithOutsideSendersAndStartedPerRequest() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, MESSAGES_ASK, MESSAGES_TOLD, MESSAGES_STOP, MESSAGES_LINE, """
                @Source(stop = Hush.class)
                public final class LinkRows {
                    private final sibarum.atchung.Sender<Line> lines;
                    public LinkRows(sibarum.atchung.Sender<Line> lines) { this.lines = lines; }
                    public Told run(Ask a, Closer closer) { return new Told(a.q()); }
                }
                """, """
                @Source
                public final class Plain {
                    public Told run(Hush h) { return new Told(h.q()); }
                }
                """, """
                @Component(lane = "editor")
                public final class Editor {
                    @Subscribe public void told(Told t) {}
                    @Subscribe public void line(Line l) {}
                }
                """);
        assertEquals(List.of(), compiled.errors());
        List<String> config = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).phase("config");
        assertTrue(config.contains("source sender app.LinkRows app.Line"), config.toString());
        assertTrue(config.contains("source app.LinkRows vexel-source-link-rows app.Ask -> app.Told stop app.Hush"),
                config.toString());
        assertTrue(config.contains("source app.Plain vexel-source-plain app.Hush -> app.Told"), config.toString());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("(request, closer) -> linkRows.run(request, closer::closeOnStop)"), wiring);
        assertTrue(wiring.contains("(request, closer) -> plain.run(request)"), wiring);
    }

    private static String source(String body) {
        return """
                @Source
                public final class Reader {
                %s
                }
                """.formatted(body);
    }

    @Test
    void aSourcesRunReturnsWhyItEnded() {
        onlyError(app(MESSAGES_ASK, source("""
                    public void run(Ask a) {}
                """)), "Reader.run returns nothing. A source's run returns why it ended");
    }

    @Test
    void aSourcesRunTakesOnlyACloserAfterItsRequest() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, TOLD, source("""
                    public Told run(Ask a, String more) { return new Told(""); }
                """)), "the only thing a source's run takes there is a Closer");
    }

    @Test
    void aSourcesStopMessageIsADeclaredChannel() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, TOLD, "public record Loose(String q) {}", """
                @Source(stop = Loose.class)
                public final class Reader { public Told run(Ask a) { return new Told(""); } }
                """), "T4.1: @Source Reader is stopped by Loose, and no topic of it is declared");
    }

    @Test
    void aSourceKeepsNoStateThatChanges() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, TOLD, source("""
                    private int lines;
                    public Told run(Ask a) { return new Told(""); }
                """)), "@Source Reader has the field lines, which is not final");
    }

    @Test
    void aSourceAndAJobDoNotShareARequest() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, TOLD, source("""
                    public Told run(Ask a) { return new Told(""); }
                """), """
                @Job
                public final class Answer { public void run(Ask a) {} }
                """), "both take Ask. A request is answered once");
    }

    @Test
    void aJobThatSendsIsPointedAtASource() {
        onlyError(app(MESSAGES_ASK, MESSAGES_LINE, """
                @Job
                public final class Answer {
                    public Answer(sibarum.atchung.Sender<Line> lines) {}
                    public void run(Ask a) {}
                }
                """), "reading that keeps sending is a @Source");
    }

    @Test
    void aSourceIsReachedByPublishingNeverHeld() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, TOLD, source("""
                    public Told run(Ask a) { return new Told(""); }
                """), """
                @Component(lane = "asker")
                public final class Asker { public Asker(Reader reader) {} }
                """), "Asker takes the source Reader. A source is reached by publishing its request");
    }

    // --- @Destination ------------------------------------------------------------------------------------------

    /** A connection the tests' destinations keep: any object the framework holds for a key. */
    private static final String CONN = """
            public final class Conn {}
            """;

    @Test
    void aSourceThatIsADestinationKeepsAConnectionPerKeyAndWritesWhatItHears() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, MESSAGES_ASK, MESSAGES_TOLD, MESSAGES_STOP, MESSAGES_LINE, CONN, """
                @Source(stop = Hush.class) @Destination
                public final class Shell2 {
                    private final sibarum.atchung.Sender<Told> told;
                    public Shell2(sibarum.atchung.Sender<Told> told) { this.told = told; }
                    public Conn open(Ask a) { return new Conn(); }
                    public Told run(Ask a, Conn c) { return new Told(a.q()); }
                    public void write(Conn c, Line l) {}
                    public void close(Conn c) {}
                }
                """, """
                @Destination
                public final class Log {
                    public Conn open() { return new Conn(); }
                    public void write(Conn c, Hush h) {}
                    public void write(Conn c, Line l) {}
                    public void close(Conn c) {}
                }
                """, TOLD);
        assertEquals(List.of(), compiled.errors());
        List<String> config = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).phase("config");
        assertTrue(config.contains("source sender app.Shell2 app.Told"), config.toString());
        assertTrue(config.contains("destination app.Shell2 vexel-destination-shell2 app.Ask -> app.Told stop app.Hush"
                + " write app.Line"), config.toString());
        assertTrue(config.contains("destination app.Log vexel-destination-log at start write app.Hush write app.Line"),
                config.toString());
    }

    private static String destination(String body) {
        return """
                @Destination
                public final class Out {
                %s
                }
                """.formatted(body);
    }

    @Test
    void aDestinationOpensOnce() {
        onlyError(app(MESSAGES_LINE, CONN, destination("""
                    public void write(Conn c, Line l) {}
                    public void close(Conn c) {}
                """)), "@Destination Out has 0 open methods, and must have exactly one");
    }

    @Test
    void aDestinationWrites() {
        onlyError(app(CONN, destination("""
                    public Conn open() { return new Conn(); }
                    public void close(Conn c) {}
                """)), "@Destination Out has no write method");
    }

    @Test
    void aWriteTakesTheConnectionFirst() {
        onlyError(app(MESSAGES_LINE, CONN, destination("""
                    public Conn open() { return new Conn(); }
                    public void write(Line l, Conn c) {}
                    public void close(Conn c) {}
                """)), "Out.write must take the connection, app.Conn, and then one message");
    }

    @Test
    void whatADestinationWritesIsADeclaredChannel() {
        onlyError(app(CONN, "public record Loose(String s) {}", destination("""
                    public Conn open() { return new Conn(); }
                    public void write(Conn c, Loose l) {}
                    public void close(Conn c) {}
                """)), "T4.1: @Destination Out writes Loose, and no topic of it is declared");
    }

    @Test
    void whatADestinationWritesCrossesAsItself() {
        onlyError(app(CONN, """
                public final class Mutable {
                    public static final sibarum.atchung.Topic<Mutable> TOPIC = sibarum.atchung.Topic.edge(Mutable.class);
                    public int n;
                }
                """, destination("""
                    public Conn open() { return new Conn(); }
                    public void write(Conn c, Mutable m) {}
                    public void close(Conn c) {}
                """)), "T2.4: Out.write's message is app.Mutable, and it cannot cross a lane as itself");
    }

    @Test
    void aDestinationThatReadsTakesItsConnectionNotACloser() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, MESSAGES_LINE, CONN, TOLD, """
                @Source @Destination
                public final class Out {
                    public Conn open(Ask a) { return new Conn(); }
                    public Told run(Ask a, Closer closer) { return new Told(""); }
                    public void write(Conn c, Line l) {}
                    public void close(Conn c) {}
                }
                """), "A part with a connection takes no Closer");
    }

    @Test
    void aRunOnADestinationMakesItASource() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, MESSAGES_LINE, CONN, TOLD, destination("""
                    public Conn open(Ask a) { return new Conn(); }
                    public Told run(Ask a, Conn c) { return new Told(""); }
                    public void write(Conn c, Line l) {}
                    public void close(Conn c) {}
                """)), "one that also reads is annotated @Source as well");
    }

    @Test
    void aDestinationKeepsNoStateThatChanges() {
        onlyError(app(MESSAGES_LINE, CONN, destination("""
                    private int written;
                    public Conn open() { return new Conn(); }
                    public void write(Conn c, Line l) {}
                    public void close(Conn c) {}
                """)), "@Destination Out has the field written, which is not final");
    }

    @Test
    void aDestinationThatOnlyWritesSendsNothing() {
        onlyError(app(MESSAGES_LINE, MESSAGES_TOLD, TOLD, CONN, """
                @Destination
                public final class Out {
                    public Out(sibarum.atchung.Sender<Told> told) {}
                    public Conn open() { return new Conn(); }
                    public void write(Conn c, Line l) {}
                    public void close(Conn c) {}
                }
                """), "Out takes told, a Sender");
    }

    @Test
    void aDestinationAndASourceDoNotShareARequest() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, MESSAGES_LINE, CONN, TOLD, source("""
                    public Told run(Ask a) { return new Told(""); }
                """), destination("""
                    public Conn open(Ask a) { return new Conn(); }
                    public void write(Conn c, Line l) {}
                    public void close(Conn c) {}
                """)), "both take Ask. A request is answered once");
    }

    @Test
    void aDestinationIsReachedByPublishingNeverHeld() {
        onlyError(app(MESSAGES_LINE, CONN, destination("""
                    public Conn open() { return new Conn(); }
                    public void write(Conn c, Line l) {}
                    public void close(Conn c) {}
                """), """
                @Component(lane = "asker")
                public final class Asker { public Asker(Out out) {} }
                """), "Asker takes the destination Out");
    }

    @Test
    void aConfigurationListsADestinationUnderDestinations() {
        onlyError(app(MESSAGES_ASK, MESSAGES_TOLD, TOLD, source("""
                    public Told run(Ask a) { return new Told(""); }
                """), """
                @Configuration(destinations = Reader.class)
                public final class Parts {}
                """), "lists app.Reader among its destinations, and it is not a @Destination. It is a @Source");
    }

    // --- T2.4: a payload must be able to cross a lane as itself --------------------------------------------------

    private static String sink(String payload) {
        return """
                @Component(lane = "a")
                public final class Sink {
                    @Subscribe public void on(%s p) {}
                }
                """.formatted(payload);
    }

    @Test
    void aRecordOfValuesCanCrossALane() {
        assertEquals(List.of(), app("""
                public record Range(int from, int to) {}
                """, """
                public record Edit(Range range, String text, java.time.Instant at, java.util.Optional<String> note,
                                   java.util.UUID id) {
                    public static final sibarum.atchung.Topic<Edit> T = sibarum.atchung.Topic.edge(Edit.class);
                }
                """, sink("Edit")));
    }

    @Test
    void aFinalClassOfFinalValuesCanCrossALane() {
        assertEquals(List.of(), app("""
                public final class Point {
                    public static final sibarum.atchung.Topic<Point> T = sibarum.atchung.Topic.edge(Point.class);
                    private final int x;
                    private final int y;
                    public Point(int x, int y) { this.x = x; this.y = y; }
                }
                """, sink("Point")));
    }

    @Test
    void aSealedInterfaceOfRecordsCanCrossALane() {
        assertEquals(List.of(), app("""
                public sealed interface Shape permits Circle, Square {
                    sibarum.atchung.Topic<Shape> T = sibarum.atchung.Topic.edge(Shape.class);
                }
                """, """
                public record Circle(int r) implements Shape {}
                """, """
                public record Square(int side) implements Shape {}
                """, sink("Shape")));
    }

    @Test
    void aListSetOrMapOfShareableValuesMayCrossInAPayload() {
        assertEquals(List.of(), app("""
                public record Edit(java.util.List<String> lines, java.util.Set<Long> ids,
                                   java.util.Map<String, java.util.List<Integer>> marks) {
                    public static final sibarum.atchung.Topic<Edit> T = sibarum.atchung.Topic.edge(Edit.class);
                    public Edit {
                        lines = java.util.List.copyOf(lines);
                        ids = java.util.Set.copyOf(ids);
                        marks = java.util.Map.copyOf(marks);
                    }
                }
                """, sink("Edit")));
    }

    /** A job answers with the feed it wrote: the handle crosses, and the pixels stay in its slots (frame-contract.md D). */
    @Test
    void aFeedMayCrossInAPayloadThoughItIsMutable() {
        assertEquals(List.of(), app("""
                public record Pictured(java.nio.file.Path path, dev.vexelray.gui.core.Feed feed) {
                    public static final sibarum.atchung.Topic<Pictured> T = sibarum.atchung.Topic.edge(Pictured.class);
                }
                """, sink("Pictured")));
    }

    /** An SDG drawing crosses as a feed does: a handle a job built and the GUI thread only reads, though it holds arrays. */
    @Test
    void anSdgDrawingMayCrossInAPayloadThoughItHoldsArrays() {
        assertEquals(List.of(), app("""
                public record Pictured(java.nio.file.Path path, java.util.Optional<dev.vexelray.gui.core.ImageSdg> drawing) {
                    public static final sibarum.atchung.Topic<Pictured> T = sibarum.atchung.Topic.edge(Pictured.class);
                }
                """, sink("Pictured")));
    }

    /**
     * A named colour crosses as a colour did: a span or a picture in roles is what a themed application is meant to
     * write, and a paint is a value by its type's contract, so refusing it refused safe code.
     */
    @Test
    void aNamedColourMayCrossAndBeHeld() {
        assertEquals(List.of(), app("""
                public record Styled(dev.vexelray.gui.core.style.Role heading, dev.vexelray.gui.core.style.Paint body,
                                     java.util.List<dev.vexelray.gui.draw.Ink> marks) {
                    public static final sibarum.atchung.Topic<Styled> T = sibarum.atchung.Topic.edge(Styled.class);
                }
                """, sink("Styled")));
    }

    /** Only vexelray-gui's: an application's own open interface of the same name is as unknown as any other. */
    @Test
    void anInterfaceLikeAPaintIsNotOne() {
        onlyError(app("""
                public interface Paint {}
                """, """
                public record Styled(Paint body) {}
                """, sink("Styled")), "Styled.body: Paint is an interface that is not sealed");
    }

    @Test
    void aRecordLikeAnSdgDrawingIsNotOne() {
        onlyError(app("""
                public record ImageSdg(int[] pageWidths) {}
                """, """
                public record Pictured(ImageSdg drawing) {}
                """, sink("Pictured")), "Pictured.drawing -> ImageSdg.pageWidths: int[] is an array");
    }

    @Test
    void aClassLikeAFeedIsNotOne() {
        onlyError(app("""
                public final class Feed {
                    private int shown = -1;
                }
                """, """
                public record Pictured(Feed feed) {}
                """, sink("Pictured")), "Pictured.feed -> Feed.shown: is not final");
    }

    @Test
    void aCollectionOfSomethingMutableIsRefusedAndTheMessageNamesThePath() {
        onlyError(app("""
                public record Edit(java.util.List<StringBuilder> lines) {}
                """, sink("Edit")), "T2.4: Sink.on receives app.Edit, and it cannot cross a lane as itself:"
                + " Edit.lines -> List of java.lang.StringBuilder -> AbstractStringBuilder.value: is not final");
    }

    @Test
    void anArrayInANestedRecordIsRefused() {
        onlyError(app("""
                public record Cells(int[] values) {}
                """, """
                public record Edit(Cells cells) {}
                """, sink("Edit")), "Edit.cells -> Cells.values: int[] is an array");
    }

    @Test
    void aClassWithAMutableFieldIsRefused() {
        onlyError(app("""
                public final class Cursor {
                    private int at;
                    public void move() { at++; }
                }
                """, sink("Cursor")), "Cursor.at: is not final");
    }

    @Test
    void aClassThatIsNotFinalIsRefused() {
        onlyError(app("""
                public class Open {}
                """, sink("Open")), "Open is neither final nor sealed, so a subclass could add mutable state");
    }

    @Test
    void aFinalClassOverAnAbstractClassOfFinalValuesCanCrossALane() {
        assertEquals(List.of(), app("""
                public abstract class Base { private final int x = 0; }
                """, """
                public final class Derived extends Base {
                    public static final sibarum.atchung.Topic<Derived> T = sibarum.atchung.Topic.edge(Derived.class);
                    private final String y = "";
                }
                """, sink("Derived")));
    }

    @Test
    void aMutableFieldInASuperclassIsRefused() {
        onlyError(app("""
                public abstract class Base { protected int x; }
                """, """
                public final class Derived extends Base {}
                """, sink("Derived")), "Base.x: is not final");
    }

    @Test
    void anInnerClassIsRefusedBecauseItHoldsItsEnclosingInstance() {
        onlyError(app("""
                @Component(lane = "a")
                public final class Sink {
                    int mutable;
                    public final class Ping {}
                    @Subscribe public void on(Ping p) {}
                }
                """), "Ping: is an inner class, so it holds a reference to the instance that made it");
    }

    @Test
    void aStaticNestedClassCanCrossALane() {
        assertEquals(List.of(), app("""
                @Component(lane = "a")
                public final class Sink {
                    int mutable;
                    public static final class Ping {
                        public static final sibarum.atchung.Topic<Ping> T = sibarum.atchung.Topic.edge(Ping.class);
                    }
                    @Subscribe public void on(Ping p) {}
                }
                """));
    }

    @Test
    void aSealedClassOfFinalSubclassesCanCrossALane() {
        assertEquals(List.of(), app("""
                public sealed abstract class Shape permits Circle {
                    public static final sibarum.atchung.Topic<Shape> T = sibarum.atchung.Topic.edge(Shape.class);
                    private final int id = 0;
                }
                """, """
                public final class Circle extends Shape { private final int r = 0; }
                """, sink("Shape")));
    }

    @Test
    void aSealedClassWithAMutablePermittedSubclassIsRefused() {
        onlyError(app("""
                public sealed abstract class Shape permits Blob {}
                """, """
                public final class Blob extends Shape { int[] cells; }
                """, sink("Shape")), "Shape -> Blob.cells: is not final");
    }

    @Test
    void anInterfaceThatIsNotSealedIsRefused() {
        onlyError(app("""
                public interface Message {}
                """, sink("Message")), "Message is an interface that is not sealed");
    }

    // --- the declared graph, as text (T4.5) ---------------------------------------------------------------------
    /**
     * A part that sends and is not one the wiring runs is a {@code sender}; a method's send is its type's; a
     * constructor's {@code Sender<T>} is a send on T's declared topic; every channel is named by its payload's canonical
     * name, which is the name a topic named by its payload carries at run time; a component this build does not construct
     * is not drawn; the logic lane is called {@code logic}, as its thread is; and each topic says its kind.
     */
    @Test
    void theWiringCarriesTheDeclaredGraphAsTheBusGraphText() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                public record Job(int id) {
                    public static final sibarum.atchung.Topic<Job> TOPIC = sibarum.atchung.Topic.edge(Job.class);
                }
                """, """
                public record Ping(int n) {
                    public static final sibarum.atchung.Topic<Ping> TOPIC = sibarum.atchung.Topic.edge(Ping.class);
                }
                """, """
                @Component(lane = "worker")
                public final class Worker {
                    @Subscribe(capacity = 8) public void onJob(Job j) {}
                    @Publishes(Ping.class) public void reply() {}
                }
                """, """
                @Component
                public final class Echo {
                    @Subscribe public void onPing(Ping p) {}
                }
                """, """
                @Component(lane = "pinger")
                public final class Pinger { public Pinger(sibarum.atchung.Sender<Ping> ping) {} }
                """, """
                @Publishes({Ping.class, Job.class})
                public final class Ui {}
                """, """
                @Component(lane = "ghost") @ConditionalOnType("does.not.Exist") @Publishes(Job.class)
                public final class Ghost {}
                """);
        assertEquals("""
                # vexelray bus graph 2
                part component app.Echo lane=logic
                part component app.Pinger lane=pinger
                part component app.Worker lane=worker
                part sender app.Ui lane=-
                hears app.Echo#onPing topic=app.Ping by=mailbox capacity=64
                hears app.Worker#onJob topic=app.Job by=mailbox capacity=8
                sends app.Pinger topic=app.Ping
                sends app.Ui topic=app.Job
                sends app.Ui topic=app.Ping
                sends app.Worker topic=app.Ping
                topic app.Job kind=edge
                topic app.Ping kind=edge
                """, compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).busGraph());
    }

    /**
     * Every kind of part says what it is and where it runs, and every way of hearing is a line: a component that hears
     * through its inbox, by what {@code @Hears} lists; a job, by its request; a source, by what starts and stops it; a
     * view, on the gui lane, by its mailboxes. A component that takes the timer says so, and a state topic says it is
     * one, read off its constant when the wiring loads.
     */
    @Test
    void theGraphSaysEachPartsKindAndEveryWayItHears() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, MESSAGES_ASK, MESSAGES_TOLD, MESSAGES_STOP, MESSAGES_LINE, """
                public record Shown(String text) {
                    public static final sibarum.atchung.Topic<Shown> TOPIC = sibarum.atchung.Topic.state(Shown.class);
                }
                """, """
                @Source(stop = Hush.class)
                public final class LinkRows {
                    public LinkRows(sibarum.atchung.Sender<Line> lines) {}
                    public Told run(Ask a, Closer closer) { return new Told(a.q()); }
                }
                """, """
                @Job
                public final class Answerer {
                    public Hush run(Told t) { return new Hush(t.a()); }
                }
                """, """
                @Component @Hears({Line.class, Hush.class, Told.class}) @Publishes({Ask.class, Shown.class})
                public final class Bench {
                    public Bench(sibarum.atchung.Inbox inbox, dev.vexelray.runtime.core.Timer timer) {}
                }
                """, """
                @View
                public final class Screen {
                    @Subscribe public void shown(Shown s) {}
                }
                """);
        assertEquals(List.of(), compiled.errors());
        assertEquals("""
                # vexelray bus graph 2
                part component app.Bench lane=logic timer
                part job app.Answerer lane=job
                part source app.LinkRows lane=own
                part view app.Screen lane=gui
                hears app.Answerer topic=app.Told by=request
                hears app.Bench topic=app.Hush by=inbox
                hears app.Bench topic=app.Line by=inbox
                hears app.Bench topic=app.Told by=inbox
                hears app.LinkRows topic=app.Ask by=start
                hears app.LinkRows topic=app.Hush by=stop
                hears app.Screen#shown topic=app.Shown by=mailbox capacity=64
                sends app.Answerer topic=app.Hush
                sends app.Bench topic=app.Ask
                sends app.Bench topic=app.Shown
                sends app.LinkRows topic=app.Line
                sends app.LinkRows topic=app.Told
                topic app.Ask kind=edge
                topic app.Hush kind=edge
                topic app.Line kind=edge
                topic app.Shown kind=state
                topic app.Told kind=edge
                """, compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).busGraph());
    }

    /**
     * The graph names a channel as the processor knows it, its payload's canonical name, and that is the name the topic
     * carries at run time: a record nested in {@code Messages} is {@code app.Messages.Open} in the text and in the
     * mailbox the wiring subscribes, so the Inspector matches the two with nothing read off a declaration.
     */
    @Test
    void theGraphNamesAChannelAsItIsNamedAtRunTime() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                public final class Messages {
                    public static final sibarum.atchung.Topic<Open> OPEN = sibarum.atchung.Topic.edge(Open.class);
                    public record Open(String path) {}
                }
                """, """
                @Component
                public final class Editor { @Subscribe public void open(Messages.Open o) {} }
                """);
        assertEquals(List.of(), compiled.errors());
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());
        assertTrue(run.busGraph().contains("hears app.Editor#open topic=app.Messages.Open by=mailbox capacity=64"),
                run.busGraph());
        assertEquals(List.of("mailbox app.Editor <default> app.Messages.Open 64 []"), run.phase("config"));
    }

    /**
     * Beside the graph, the wiring hands over the constant of every channel its {@code topic} lines name, in the same
     * order: what the automation socket's {@code hear} subscribes to, so a script names a channel by the graph and
     * nothing reflects to find it. Each is the declared constant itself, kind and key included.
     */
    @Test
    void theWiringHandsOverTheConstantOfEveryChannelTheGraphNames() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                public final class Messages {
                    public static final sibarum.atchung.Topic<Open> OPEN = sibarum.atchung.Topic.edge(Open.class);
                    public record Open(String path) {}
                    public static final sibarum.atchung.Topic<Shown> SHOWN =
                            sibarum.atchung.Topic.state(Shown.class, Shown::window);
                    public record Shown(String window, String text) {}
                }
                """, """
                @Component @Publishes(Messages.Shown.class)
                public final class Editor { @Subscribe public void open(Messages.Open o) {} }
                """);
        assertEquals(List.of(), compiled.errors());
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());
        List<String> lines = run.busGraph().lines().filter(l -> l.startsWith("topic ")).toList();
        assertEquals(List.of("topic app.Messages.Open kind=edge", "topic app.Messages.Shown kind=state"), lines);
        List<sibarum.atchung.Topic<?>> topics = run.topics();
        assertEquals(List.of("app.Messages.Open", "app.Messages.Shown"),
                topics.stream().map(sibarum.atchung.Topic::name).toList());
        assertEquals(sibarum.atchung.Topic.Kind.STATE, topics.get(1).kind());
        assertTrue(topics.get(1).keyed(), "the constant itself, so its key goes with it");
        assertFalse(topics.get(0).keyed());
    }

    /** A wiring whose graph names no channel hands over none, and says so with an empty list rather than nothing. */
    @Test
    void aWiringWithNoChannelsHandsOverAnEmptyList() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals(List.of(), compiled.errors());
        assertEquals(List.of(), compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).topics());
    }

    /** A class in {@code @Publishes} is a channel like any: one with no declared topic does not compile. */
    @Test
    void publishesNamingAPayloadWithNoTopicIsAnError() {
        onlyError(app("public record Loose(String a) {}", """
                @Publishes(Loose.class)
                public final class Ui {}
                """), "T4.1: @Publishes on Ui lists Loose, and no topic of it is declared");
    }

    // --- T4.5: what a ledger's steps send is declared ------------------------------------------------------------

    /** Three payloads with their topics, and the ledger component the cases below vary. */
    private static final String PING = """
            public record Ping(String a) {
                public static final sibarum.atchung.Topic<Ping> TOPIC = sibarum.atchung.Topic.edge(Ping.class);
            }
            """;
    private static final String PONG = """
            public record Pong(String a) {
                public static final sibarum.atchung.Topic<Pong> TOPIC = sibarum.atchung.Topic.edge(Pong.class);
            }
            """;
    private static final String DING = """
            public record Ding(String a) {
                public static final sibarum.atchung.Topic<Ding> TOPIC = sibarum.atchung.Topic.edge(Ding.class);
            }
            """;

    /** A component on a ledger, declared with {@code annotations}, whose one step runs {@code body} then answers. */
    private static String counter(String annotations, String params, String body) {
        return annotations + """

                public final class Counter {
                    public Counter(sibarum.atchung.Inbox inbox%s) {
                        sibarum.atchung.Ledger.Builder<String> b = sibarum.atchung.Ledger.of("");
                        sibarum.atchung.Step<String, Ping> ping = b.step("ping", Counter::ping);
                        b.on(Ping.TOPIC, ping);
                        b.build(inbox, "counter", 16);
                    }
                    private static String ping(String s, Ping p, sibarum.atchung.Out out) {
                        %s
                        return s;
                    }
                    private static void tell(sibarum.atchung.Out out, String what) {
                        out.send(Ding.TOPIC, new Ding(what));
                    }
                }
                """.formatted(params, body);
    }

    private static List<String> t45Warnings() {
        return WARNINGS.stream().filter(w -> w.startsWith("T4.5")).toList();
    }

    @Test
    void aStepsSendOnAChannelItsComponentDoesNotPublishIsAnError() {
        onlyError(app(PING, PONG, DING, counter("@Component @Hears(Ping.class) @Publishes(Pong.class)", "",
                        "out.send(Pong.TOPIC, new Pong(p.a())); out.send(Ding.TOPIC, new Ding(p.a()));")),
                "T4.5: step 'ping' sends Ding, and Counter does not list it in @Publishes, so the message graph is"
                        + " missing the send: add Ding.class to @Publishes on Counter");
    }

    /** A component that lists nothing is held to an empty list: the fix is the same annotation, written. */
    @Test
    void aComponentWithNoPublishesAtAllIsToldToListWhatItsStepSends() {
        onlyError(app(PING, PONG, DING, counter("@Component @Hears(Ping.class)", "",
                "out.send(Pong.TOPIC, new Pong(p.a()));")), "add Pong.class to @Publishes on Counter");
    }

    /**
     * Every send a step makes is declared, so the graph the Inspector draws carries each ledger send as the
     * component's, and nothing is warned: each payload listed is one a step sends.
     */
    @Test
    void aStepsDeclaredSendsCompileAndAreDrawnInTheGraph() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, PING, PONG, DING, counter("@Component @Hears(Ping.class) @Publishes({Pong.class, Ding.class})", "",
                "out.send(Pong.TOPIC, new Pong(p.a())); tell(out, p.a());"));
        assertEquals(List.of(), compiled.errors());
        assertEquals(List.of(), t45Warnings());
        String graph = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).busGraph();
        assertTrue(graph.contains("sends app.Counter topic=app.Pong"), graph);
        assertTrue(graph.contains("sends app.Counter topic=app.Ding"), graph);
    }

    /** A send in a helper the step calls is the step's; a helper two steps reach is reported once. */
    @Test
    void aSendInAHelperIsTheStepsAndIsReportedOnce() {
        String twoSteps = counter("@Component @Hears(Ping.class) @Publishes(Pong.class)", "", "tell(out, p.a());")
                .replace("b.on(Ping.TOPIC, ping);", "b.on(Ping.TOPIC, ping); b.step(\"again\", Counter::ping);");
        onlyError(app(PING, PONG, DING, twoSteps), "T4.5: step 'ping' sends Ding");
    }

    /** {@code @Publishes} on the step's own method is drawn as the component's send, so it declares it. */
    @Test
    void publishesOnTheStepsMethodDeclaresItsSend() {
        String annotated = counter("@Component @Hears(Ping.class)", "", "out.send(Pong.TOPIC, new Pong(p.a()));")
                .replace("private static String ping(", "@Publishes(Pong.class) private static String ping(");
        assertEquals(List.of(), app(PING, PONG, DING, annotated));
    }

    /** A ledger in a class that is no part and lists nothing is a test's or a library's: no graph draws its sends. */
    @Test
    void aStepOutsideAnyPartIsNotHeldToAList() {
        assertEquals(List.of(), app(PING, PONG, """
                public final class Harness {
                    static sibarum.atchung.Ledger.Builder<String> steps() {
                        sibarum.atchung.Ledger.Builder<String> b = sibarum.atchung.Ledger.of("");
                        b.step("ping", (String s, Ping p, sibarum.atchung.Out out) -> {
                            out.send(Pong.TOPIC, new Pong(p.a()));
                            return s;
                        });
                        return b;
                    }
                }
                """));
    }

    /**
     * A send through a {@code Topic<E>} names no one channel, so it is not refused, and since it could be any of them,
     * no payload the component lists is said to be unsent either.
     */
    @Test
    void aSendWhosePayloadCannotBeNamedIsLetThrough() {
        String generic = counter("@Component @Hears(Ping.class) @Publishes({Pong.class, Ding.class})", "",
                "relay(out, Pong.TOPIC, new Pong(p.a()));").replace("private static void tell(", """
                private static <E> void relay(sibarum.atchung.Out out, sibarum.atchung.Topic<E> topic, E e) {
                        out.send(topic, e);
                    }
                    private static void tell(""");
        assertEquals(List.of(), app(PING, PONG, DING, generic));
        assertEquals(List.of(), t45Warnings());
    }

    /**
     * The converse: a payload the component lists that no step sends, when its steps are all it can send with, draws a
     * send that never happens. A warning, not an error: it misleads a reader and breaks nothing.
     */
    @Test
    void aListedPayloadNoStepSendsIsWarnedOf() {
        assertEquals(List.of(), app(PING, PONG, DING, counter(
                "@Component @Hears(Ping.class) @Publishes({Pong.class, Ding.class})", "",
                "out.send(Pong.TOPIC, new Pong(p.a()));")));
        assertEquals(List.of("T4.5: @Publishes on Counter lists Ding, and no step of Counter sends it, and nothing"
                + " else of it can, so the graph draws a send that never happens: take Ding out of @Publishes, or send"
                + " it from the step that should"), t45Warnings());
    }

    /** Whatever else could send for the component keeps the converse quiet: it is said only when it is certain. */
    @Test
    void theConverseIsNotSaidWhereSomethingElseMaySend() {
        String unsent = "@Component @Hears(Ping.class) @Publishes({Pong.class, Ding.class})";
        String sendsPong = "out.send(Pong.TOPIC, new Pong(p.a()));";
        // A timer publishes on a topic for whoever holds it.
        assertEquals(List.of(), app(PING, PONG, DING,
                counter(unsent, ", dev.vexelray.runtime.core.Timer timer", sendsPong)));
        assertEquals(List.of(), t45Warnings());
        // A sender of the payload sends it.
        assertEquals(List.of(), app(PING, PONG, DING,
                counter(unsent, ", sibarum.atchung.Sender<Ding> dings", sendsPong)));
        assertEquals(List.of(), t45Warnings());
        // The inbox makes a sender of its own.
        assertEquals(List.of(), app(PING, PONG, DING, counter(unsent, "", sendsPong)
                .replace("b.build(inbox, \"counter\", 16);",
                        "b.build(inbox, \"counter\", 16); inbox.sender(Ding.TOPIC);")));
        assertEquals(List.of(), t45Warnings());
        // The Out goes to code that is not read.
        assertEquals(List.of(), app(PING, PONG, DING, counter(unsent, "",
                sendsPong + " java.util.function.Consumer<sibarum.atchung.Out> c = o -> {}; c.accept(out);")));
        assertEquals(List.of(), t45Warnings());
        // The builder goes where more steps may be declared on it.
        assertEquals(List.of(), app(PING, PONG, DING, counter(unsent, "", sendsPong)
                .replace("b.on(Ping.TOPIC, ping);", "b.on(Ping.TOPIC, ping); more(b);")
                .replace("private static void tell(",
                        "private static void more(sibarum.atchung.Ledger.Builder<String> b) {}\n"
                                + "    private static void tell(")));
        assertEquals(List.of(), t45Warnings());
    }

    // --- T4.5 on the template's own controller ------------------------------------------------------------------

    /** The template's controller, its messages and its document, as a generated project's {@code -core} has them. */
    private static Map<String, String> templateCore(java.util.function.UnaryOperator<String> editor)
            throws IOException {
        Path files = Path.of("..", "vexelray-framework-template", "src", "main", "resources", "dev", "vexelray",
                "framework", "template", "vexel-desktop", "files");
        Map<String, String> sources = new java.util.LinkedHashMap<>();
        // Every feature's messages. Markdown's two records carry a widget library's types, and this module builds
        // against no widget library.
        for (String feature : List.of("Editor", "File", "Session", "Navigator", "Markdown")) {
            sources.put("app.core." + feature + "Messages", Files.readString(files.resolve(feature + "Messages.java"))
                    .replace("${packageName}", "app").replace("dev.vexelray.gui.core.text.Span", "String")
                    .replace("Markdown.Style style", "String style"));
        }
        sources.put("app.core.Doc", Files.readString(files.resolve("Doc.java")).replace("${packageName}", "app"));
        sources.put("app.core.Editor", editor.apply(Files.readString(files.resolve("Editor.java"))
                .replace("${packageName}", "app")));
        return sources;
    }

    private static List<String> compileTemplateCore(java.util.function.UnaryOperator<String> editor)
            throws IOException {
        return compile(templateCore(editor), Files.createTempDirectory(temp, "core"), lib, false);
    }

    /** The template's Editor declares every send its steps make, and lists nothing they do not. */
    @Test
    void theTemplatesEditorDeclaresEverySendItsStepsMake() throws IOException {
        assertEquals(List.of(), compileTemplateCore(s -> s));
        assertEquals(List.of(), t45Warnings());
    }

    @Test
    void theTemplatesEditorWithoutRecallInItsPublishesIsRefusedAtTheStepThatSendsIt() throws IOException {
        onlyError(compileTemplateCore(s -> s.replace("Recall.class, Remember.class", "Remember.class")),
                "T4.5: step 'begin' sends Recall, and Editor does not list it in @Publishes");
    }

    @Test
    void theTemplatesEditorListingAPayloadNoStepSendsIsWarnedOf() throws IOException {
        assertEquals(List.of(), compileTemplateCore(s -> s.replace("Recall.class, Remember.class",
                "Recall.class, Remember.class, Go.class")));
        assertEquals(1, t45Warnings().size(), t45Warnings().toString());
        assertTrue(t45Warnings().get(0).startsWith("T4.5: @Publishes on Editor lists Go, and no step"),
                t45Warnings().toString());
    }

    @Test
    void anApplicationThatDeclaresNoChannelHasAnEmptyGraphRatherThanNone() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """);
        assertEquals("# vexelray bus graph 2\n",
                compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).busGraph());
    }

    // --- cycles: T4.4 and T4.7 are withdrawn ------------------------------------------------------------------

    /**
     * Under the tick no send blocks: a message is queued for the next round and the sender carries on, so a cycle of
     * declared sends is request and response, and a loop is the hop limit's to catch at run time (T5.7). 0.1's
     * {@code BLOCK} mailbox, and the checks of a blocking cycle (T4.4) and a blocking send from the main thread (T4.7),
     * are gone with {@code Overflow}.
     */
    @Test
    void aCycleOfDeclaredSendsIsRequestAndResponseAndIsFine() {
        assertEquals(List.of(), app("""
                public record Order(int id) {
                    public static final sibarum.atchung.Topic<Order> TOPIC = sibarum.atchung.Topic.edge(Order.class);
                }
                """, """
                public record Ack(int id) {
                    public static final sibarum.atchung.Topic<Ack> TOPIC = sibarum.atchung.Topic.edge(Ack.class);
                }
                """, """
                @Component(lane = "a")
                public final class Orders {
                    public Orders(sibarum.atchung.Sender<Order> orders) {}
                    @Subscribe public void acked(Ack a) {}
                }
                """, """
                @Component(lane = "b")
                public final class Billing {
                    public Billing(sibarum.atchung.Sender<Ack> acks) {}
                    @Subscribe public void billed(Order o) {}
                }
                """));
    }

    @Test
    void aSubscribeOutsideAComponentIsAnError() {
        onlyError(app("""
                public record Edit(int at) {}
                """, """
                public final class Loose { @Subscribe public void on(Edit e) {} }
                """), "@Subscribe Loose.on is not on a @Component");
    }

    @Test
    void aSubscribeMustTakeOnePayloadThatCanNameATopic() {
        onlyError(app("""
                @Component(lane = "a")
                public final class Sink { @Subscribe public void on(int n) {} }
                """), "takes int, which cannot name a channel");
        onlyError(app("""
                @Component(lane = "a")
                public final class Sink { @Subscribe public void on(java.util.List<String> n) {} }
                """), "cannot name a channel");
        onlyError(app("""
                @Component(lane = "a")
                public final class Sink { @Subscribe public void on(String a, String b) {} }
                """), "takes 2 parameters, and must take exactly one");
        onlyError(app(MESSAGES_TOLD, """
                @Component(lane = "a")
                public final class Sink { @Subscribe public String on(Told a) { return a.a(); } }
                """), "returns a value");
        onlyError(app("""
                @Component(lane = "a")
                public final class Sink { @Subscribe public void on(String a) {} }
                """), "T4.1: @Subscribe Sink.on hears String, and no topic of it is declared");
    }

    @Test
    void aSettingWithNoAccessorIsAnError() {
        onlyError(app("""
                @Component(lane = "compose")
                public final class Composer { public Composer(@Setting(value = "ratio", def = "1") double r) {} }
                """), "Settings has no accessor for one");
    }

    @Test
    void anIntSettingWithNoDefaultDoesNotParse() {
        onlyError(app("""
                @Component(lane = "compose")
                public final class Composer { public Composer(@Setting("size") int size) {} }
                """), "def = \"\", which is not an int");
    }

    @Test
    void aBooleanDefaultIsTrueOrFalseAndNothingElse() {
        onlyError(app("""
                @Component(lane = "compose")
                public final class Composer { public Composer(@Setting(value = "fast", def = "yes") boolean f) {} }
                """), "which is neither true nor false");
    }

    @Test
    void aListSettingHasNoDefault() {
        onlyError(app("""
                @Component(lane = "compose")
                public final class Composer {
                    public Composer(@Setting(value = "recent", def = "a") java.util.List<String> recent) {}
                }
                """), "a list has no default");
    }

    @Test
    void aSettingOnAParameterNothingSuppliesIsAnError() {
        onlyError(app("""
                public final class Loose {
                    void set(@Setting(value = "name") String name) {}
                }
                """), "is not on a parameter the container supplies");
    }

    /**
     * T7.1: a frame hook is application code on the main thread, in the frame budget, so {@code @BeforeFrame} is
     * refused wherever it is, and the refusal says where the work goes instead. 0.1's checks of a hook's shape (no
     * parameters, no throws, not a component's, something builds it) went with it.
     */
    @Test
    void aFrameHookIsRefused() {
        onlyError(app("""
                public final class Hooks {
                    @BeforeFrame void drain() {}
                }
                """), "@BeforeFrame Hooks.drain: no application code runs on the main thread (T7.1)");
        onlyError(app("""
                @Component(lane = "compose")
                public final class Composer {
                    @BeforeFrame void drain() {}
                }
                """), "@BeforeFrame Composer.drain: no application code runs on the main thread (T7.1)");
    }

    @Test
    void aStarterMustBeAConfiguration() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo", starters = Device.class)
                public final class DemoApp {}
                """), "names lib.Device as a starter, and it is not a @Configuration class");
    }

    /**
     * A starter whose module left the class path — MainFrame dropping vexelray-codec and still naming its
     * ImageStarter — used to crash the processor with a ClassCastException, which is all the build said. Now
     * javac's own error stands, and the processor says what it most likely means.
     */
    @Test
    void aStarterThatDoesNotResolveIsAnErrorNotACrash() {
        List<String> errors = app("""
                @VexelApp(name = "demo", title = "Demo", starters = {Starter.class, Gone.class})
                public final class DemoApp {}
                """);
        assertTrue(errors.stream().anyMatch(e -> e.contains("Gone")), () -> "javac names the class:\n" + errors);
        assertTrue(errors.stream().anyMatch(e -> e.contains("names a starter that does not resolve")),
                () -> "and the processor says what that means:\n" + errors);
    }

    @Test
    void thereIsOneApplication() {
        onlyError(app("""
                @VexelApp(name = "one", title = "One")
                public final class One {}
                """, """
                @VexelApp(name = "two", title = "Two")
                public final class Two {}
                """), "A second @VexelApp");
    }

    // --- generation -----------------------------------------------------------------------------------------

    /** An application with one of everything the wiring handles, each part logging when it is built. */
    private static final String[] RECORDING_APP = {
            """
            @VexelApp(name = "demo", title = "Demo \\"quoted\\"", width = 640, height = 480)
            public final class DemoApp {}
            """,
            """
            final class Model {
                Model(int size) { dev.vexelray.framework.shell.Shell.LOG.add("model " + size); }
            }
            """,
            """
            final class Ui {
                Ui(dev.vexelray.gui.core.Gui gui, Model model) { dev.vexelray.framework.shell.Shell.LOG.add("ui"); }
            }
            """,
            """
            record Task(String what) {
                static final sibarum.atchung.Topic<Task> TOPIC = sibarum.atchung.Topic.edge(Task.class);
            }
            """,
            """
            final class Socket implements AutoCloseable {
                Socket(dev.vexelray.framework.shell.ClipboardBackend clipboard) { dev.vexelray.framework.shell.Shell.LOG.add("socket"); }
                public void close() { dev.vexelray.framework.shell.Shell.LOG.add("socket closed"); }
            }
            """,
            """
            final class Preview {
                Preview(Model model) { dev.vexelray.framework.shell.Shell.LOG.add("preview"); }
            }
            """,
            """
            @Configuration
            final class Recipes {
                @Provides dev.vexelray.framework.shell.Appearance look() {
                    dev.vexelray.framework.shell.Shell.LOG.add("look");
                    return new dev.vexelray.framework.shell.Appearance();
                }
                @Provides Model model(@Setting(value = "store.size", def = "4") int size) { return new Model(size); }
                @Provides Ui ui(dev.vexelray.gui.core.Gui gui, Model model) { return new Ui(gui, model); }
                @Provides Socket socket(dev.vexelray.framework.shell.ClipboardBackend clipboard) { return new Socket(clipboard); }
                @OnMode(RunMode.WINDOWED) @Provides Preview preview(Model model) { return new Preview(model); }
            }
            """,
            """
            @Component(lane = "work")
            public final class Worker {
                public Worker(Model model) { dev.vexelray.framework.shell.Shell.LOG.add("worker"); }
                @Subscribe public void job(Task task) {}
            }
            """};


    /**
     * What the wiring built is readable through an accessor named for the part, so a test or a capture that holds
     * the wiring drives the objects a user does. Null until the phase that builds it, and for a part a mode does
     * not build.
     */
    @Test
    void whatWasBuiltCanBeReadBackFromTheWiring() throws Exception {
        Compiled compiled = build(RECORDING_APP);
        assertEquals(List.of(), compiled.errors());
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());

        assertEquals(null, run.part("model"), "nothing is built before its phase");
        run.phase("config");
        assertEquals("app.Model", run.part("model").getClass().getName());
        assertEquals(null, run.part("ui"), "the Ui is built in TREE, which has not run");
        run.phase("model");
        run.phase("gui");
        assertEquals(null, run.part("ui"), "the Gui is configured in GUI and handed to parts only from TREE");
        run.phase("tree");
        assertEquals("app.Ui", run.part("ui").getClass().getName());
    }
    @Test
    void eachPartIsBuiltInThePhaseItsParametersPutItIn() throws Exception {
        Compiled compiled = build(RECORDING_APP);
        assertEquals(List.of(), compiled.errors());
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());

        // CONFIG: the look is applied the moment it exists; the model takes only a setting; the worker takes the
        // model, a CONFIG value, and its mailbox is subscribed on the logic lane's tick as it is built.
        assertEquals(List.of("look", "appearance applied", "model 4", "preview", "worker",
                "mailbox app.Worker work app.Task 64 []"),
                run.phase("config"));
        assertEquals(List.of(), run.phase("model"));
        assertEquals(List.of(), run.phase("gui"), "GUI is the framework's: no part is handed the Gui in it");
        assertEquals(List.of("ui"), run.phase("tree"), "the Gui is handed to parts from TREE");
        assertEquals(List.of(), run.phase("window"), "the GuiApp is the main thread's, and no part takes it");
        assertEquals(List.of("socket"), run.phase("attach"), "a part taking the whole Shell is built last");

        assertEquals(0, run.hooks(), "no application part reaches the frame (T7.1)");
        run.shutdown();
        assertEquals(List.of("socket closed"), run.phase("shutdown"), "an AutoCloseable part is closed at shutdown");
    }

    @Test
    void theApplicationsFactsAndItsSettingKeysAreItsInfo() throws Exception {
        Run run = build(RECORDING_APP).run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());
        assertEquals("AppInfo[name=demo, title=Demo \"quoted\", width=640, height=480, settingKeys=[store.size]]",
                run.info());
    }

    @Test
    void aSettingIsReadThroughTheShell() throws Exception {
        Run run = build(RECORDING_APP).run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of("store.size", "9"));
        assertTrue(run.phase("config").contains("model 9"), () -> run.log.toString());
    }

    @Test
    void aPartGuardedToOneModeIsNotBuiltInAnother() throws Exception {
        Run run = build(RECORDING_APP).run(dev.vexelray.framework.api.RunMode.FRAMES, Map.of());
        assertFalse(run.phase("config").contains("preview"), () -> run.log.toString());
        assertTrue(run.phase("config").contains("model 4"));
    }

    @Test
    void aParameterNothingProvidesIsAnErrorNamingIt() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Configuration
                final class Recipes {
                    @Provides Clock clock(Device device) { return null; }
                }
                """), "Recipes.clock takes device, a lib.Device, and nothing provides one");
    }

    @Test
    void aCycleIsAnErrorNamingThePath() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                final class A {}
                """, """
                final class B {}
                """, """
                @Configuration
                final class Recipes {
                    @Provides A a(B b) { return null; }
                    @Provides B b(A a) { return null; }
                }
                """), "A cycle: Recipes.a -> Recipes.b -> Recipes.a");
    }

    @Test
    void theAppearanceCanTakeOnlyConfigValues() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Configuration
                final class Recipes {
                    @Provides dev.vexelray.framework.shell.Appearance look(dev.vexelray.gui.core.Gui gui) {
                        return null;
                    }
                }
                """), "provides the Appearance, and takes something that exists only from TREE");
    }

    /**
     * The README's promise, as generated code: a provider returning one of the framework's defaults hands it back,
     * and the framework uses it instead of opening its own. Handed back rather than registered for shutdown as well,
     * because the shell closes what it is handed and a second registration would close it twice.
     */
    @Test
    void aProvidedInputBackendAndClipboardAreHandedBackAndClosedOnlyByTheShell() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                final class Recorded implements dev.vexelray.framework.shell.InputBackend {
                    public void close() { dev.vexelray.framework.shell.Shell.LOG.add("recorded closed"); }
                }
                """, """
                final class Confined implements dev.vexelray.framework.shell.ClipboardBackend {
                    public void close() { dev.vexelray.framework.shell.Shell.LOG.add("confined closed"); }
                }
                """, """
                @Configuration
                final class Recipes {
                    @Provides dev.vexelray.framework.shell.InputBackend input() { return new Recorded(); }
                    @Provides dev.vexelray.framework.shell.ClipboardBackend clipboard(dev.vexelray.gui.core.Gui gui) {
                        return new Confined();
                    }
                }
                """);
        assertEquals(List.of(), compiled.errors());
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());

        assertEquals(List.of("input handed back"), run.phase("config"), "a provider taking nothing is CONFIG's");
        assertEquals(List.of(), run.phase("gui"));
        assertEquals(List.of("clipboard handed back"), run.phase("tree"), "a provider taking the Gui is built in TREE");
        run.shutdown();
        assertEquals(List.of(), run.phase("shutdown"), "the wiring registers neither: the shell owns both");
    }

    /**
     * {@code Provides}' promise: a provider answering null is absent, its dependents are still built with the null,
     * and the framework reports it once — naming the provider and each part then built with it, a part guarded to
     * another mode left out. A hand-back's report says the framework keeps its own. A provider answering a value
     * reports nothing.
     */
    @Test
    void aProviderAnsweringNullIsReportedOnceNamingWhatWasBuiltWithIt() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                final class Backend {}
                """, """
                final class User {
                    User(Backend backend) { dev.vexelray.framework.shell.Shell.LOG.add("user got " + backend); }
                }
                """, """
                final class Viewer {}
                """, """
                final class Present {}
                """, """
                @Configuration
                final class Recipes {
                    @Provides Backend backend() { return null; }
                    @Provides User user(Backend backend) { return new User(backend); }
                    @OnMode(RunMode.WINDOWED) @Provides Viewer viewer(Backend backend) { return new Viewer(); }
                    @Provides Present present() { return new Present(); }
                    @Provides dev.vexelray.framework.shell.InputBackend input() { return null; }
                }
                """);
        assertEquals(List.of(), compiled.errors());
        String wiring = Files.readString(compiled.out().resolve("app/DemoAppWiring.java"));
        assertTrue(wiring.contains("if (backend == null) {\n            dev.vexelray.runtime.core.Absences.provided("
                + "\"Recipes.backend\", \"Backend\", \"Recipes.user\", (dev.vexelray.runtime.core.Launch.SESSION"
                + ".equals(shell.launch().mode()) ? \"Recipes.viewer\" : null));"), wiring);
        assertTrue(wiring.contains("} else {\n            dev.vexelray.runtime.core.Absences.handedBack("
                + "\"Recipes.input\", \"InputBackend\");"), wiring);

        Run run = compiled.run(dev.vexelray.framework.api.RunMode.FRAMES, Map.of());
        @SuppressWarnings("unchecked")
        List<String> reported = (List<String>) run.shellType().getClassLoader()
                .loadClass("dev.vexelray.runtime.core.Absences").getField("REPORTED").get(null);
        assertEquals(List.of("user got null"), run.phase("config"), "the null is still passed on");
        assertEquals(List.of("Recipes.backend Backend [Recipes.user, null]", "Recipes.input InputBackend kept []"),
                reported, "once each, the viewer left out: FRAMES does not build it");
        for (String phase : List.of("model", "gui", "tree", "window", "attach")) {
            run.phase(phase);
        }
        assertEquals(2, reported.size(), "a provider is called once, so it is reported once");
    }

    /** The liveness policy is handed back the same way, and is not closeable, so the shell has nothing to close. */
    @Test
    void aProvidedLivenessPolicyIsHandedBack() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Configuration
                final class Recipes {
                    @Provides dev.vexelray.framework.shell.LivenessPolicy liveness() {
                        return new dev.vexelray.framework.shell.LivenessPolicy() {};
                    }
                }
                """);
        assertEquals(List.of(), compiled.errors());
        Run run = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of());
        assertEquals(List.of("liveness handed back"), run.phase("config"));
    }

    @Test
    void anInputBackendBuiltAfterTheFrameworkOpensItsOwnIsAnError() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Configuration
                final class Recipes {
                    @Provides dev.vexelray.framework.shell.InputBackend input(
                            dev.vexelray.framework.shell.ClipboardBackend clipboard) {
                        return null;
                    }
                }
                """), "provides the InputBackend, and takes something that exists only from ATTACH. The input"
                + " backend is opened at the start of WINDOW");
    }

    /**
     * Phase 5: the shell reaches everything the framework does, so an application part never takes it. What it took
     * the shell for is a value of its own, or a message. (The framework's own starters, the automation driver, may.)
     */
    @Test
    void aPartTakingTheShellIsAnError() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                @Configuration
                final class Recipes {
                    @Provides String start(dev.vexelray.framework.shell.Shell shell) {
                        return "";
                    }
                }
                """), "takes shell, a Shell. the Shell is the framework's");
    }

    @Test
    void aPartWhoseDependencyNeverExistsIsNeverBuiltAndSaysSo() {
        onlyError(app("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, """
                final class Model {}
                """, """
                final class View {}
                """, """
                @Configuration
                final class Recipes {
                    @OnMode(RunMode.WINDOWED) @Provides Model model() { return null; }
                    @OnMode(RunMode.FRAMES) @Provides View view(Model model) { return null; }
                }
                """), "Recipes.view is never built");
    }

    /**
     * T2.5 and T4.5: the framework's machinery for sending, running and closing is not handed to an application part.
     * A part sends by taking a {@code Sender<T>}, runs where its declaration puts it, and is closed by being
     * {@code AutoCloseable}. ({@code Placement}, 0.1's door to a component's own thread, is gone from the framework.)
     */
    @Test
    void theFrameworksMachineryIsNotHandedToAPart() {
        Map<String, String> refused = Map.of(
                "sibarum.atchung.Atchung", "T4.5: the raw bus is not handed to an application part",
                "dev.vexelray.runtime.core.Senders", "T4.5: Senders hands out a sender for any topic",
                "dev.vexelray.runtime.core.Lanes", "T2.5: the lanes are the framework's",
                "dev.vexelray.framework.core.FrameHooks", "T7.1: no application code runs in the frame",
                "dev.vexelray.runtime.core.Disposer", "the disposer runs code at shutdown that nothing declares",
                "java.util.concurrent.ExecutorService", "T2.5: an executor runs whatever it is handed");
        for (Map.Entry<String, String> r : refused.entrySet()) {
            onlyError(app("""
                    @Component(lane = "work")
                    public final class Worker { public Worker(%s it) {} }
                    """.formatted(r.getKey())), "Worker takes it, a " + r.getKey().substring(r.getKey().lastIndexOf('.') + 1)
                    + ". " + r.getValue());
        }
        onlyError(app("""
                public interface Store {}
                """, """
                @Configuration
                public final class Recipes {
                    @Provides public Store store(sibarum.atchung.Atchung bus) { return null; }
                }
                """), "Recipes.store takes bus, a Atchung. T4.5: the raw bus");
        onlyError(app(MESSAGES_ASK, """
                @Job
                public final class Answer {
                    public Answer(java.util.concurrent.Executor pool) {}
                    public void run(Ask a) {}
                }
                """), "@Job Answer takes pool, a Executor. T2.5: an executor runs whatever it is handed");
    }

    /**
     * T2.6: a provided value can reach any number of parts, so one a component takes is deeply immutable, or the
     * framework's own service.
     */
    @Test
    void aProvidedValueAComponentTakesIsShareable() {
        onlyError(app("""
                public interface Store {}
                """, """
                @Configuration
                public final class AppConfig {
                    @Provides public Store store() { return null; }
                }
                """, """
                @Component
                public final class Composer { public Composer(Store store) {} }
                """), "T2.6: Composer takes store, which AppConfig.store provides, and it is not shareable");
        assertEquals(List.of(), app("""
                @Configuration
                public final class AppConfig {
                    @Provides public Device device() { return null; }
                }
                """, """
                @Component
                public final class Composer {
                    public Composer(Device device, dev.vexelray.runtime.core.Timer timer) {}
                }
                """), "a final class of no state is shareable, and the Timer is the framework's");
    }

    /** T2.7: a component's state is changed by its own deliveries and nothing else, so no field asks for a lock. */
    @Test
    void aComponentsFieldAsksForNoSynchronisation() {
        onlyError(app("""
                @Component
                public final class Counter { private volatile int n; }
                """), "T2.7: Counter's field n is volatile");
        onlyError(app("""
                @Component
                public final class Counter { private final java.util.concurrent.atomic.AtomicInteger n = null; }
                """), "T2.7: Counter's field n is a AtomicInteger, from java.util.concurrent");
        onlyError(app("""
                @Component
                public final class Counter { private Runnable later; }
                """), "T2.7: Counter's field later is a Runnable, a functional interface");
        assertEquals(List.of(), app("""
                @Component
                public final class Counter {
                    private static final java.util.concurrent.atomic.AtomicInteger MADE = null;
                    private int n;
                    private final java.util.List<String> seen = new java.util.ArrayList<>();
                }
                """), "plain state, and a constant that is not the instance's, are the component's own");
    }

    /** T3.1: the compute queue's submissions would make every other component's tick wait on the logic lane. */
    @Test
    void theComputeQueueIsLentOnlyToAComponentOnALaneOfItsOwn() {
        onlyError(app("""
                @Component
                public final class Physics { public Physics(dev.vexelray.gui.core.app.ComputeQueue queue) {} }
                """), "T3.1: Physics takes the ComputeQueue and runs on the logic lane");
    }

    @Test
    void aConfigurationTheWiringCannotConstructIsAnError() {
        onlyError(app("""
                public interface Store {}
                """, """
                @Configuration
                public final class Recipes {
                    public Recipes(int x) {}
                    @Provides public Store store() { return null; }
                }
                """), "has no non-private constructor taking nothing");
    }

    @Test
    void aPackagePrivateClassOfTheApplicationsOwnMayBeProvided() {
        assertEquals(List.of(), app("""
                final class Model {}
                """, """
                @Configuration
                final class Recipes {
                    @Provides Model model() { return new Model(); }
                }
                """));
    }

    // --- registration ---------------------------------------------------------------------------------------

    /**
     * Found through its service file when named on the processor path, which is how an application's build
     * reaches it — rather than handed to the compiler as an instance, the way the other tests do.
     */
    @Test
    void theServiceFileNamesTheProcessor() throws IOException {
        Path out = Files.createTempDirectory(temp, "discovered");
        List<String> errors = compile(Map.of("app.Composer", IMPORTS + """
                @MainThread @Component(lane = "compose")
                public final class Composer {}
                """), out, lib, true);
        onlyError(errors, "@MainThread on Composer");
    }

    // --- All<T> and Optional<T>: a part's pieces (docs/plans/regions.md) --------------------------------------

    private static final String PIECE = """
            public interface Piece { String name(); }
            """;

    /** A piece by name, package-private, so a recipe of the application's own may build it. */
    private static final String NAMED = """
            record Named(String name) implements Piece {}
            """;

    /** A holder that logs the pieces it was handed, in the order it was handed them. */
    private static final String HOLDER = """
            final class Holder {
                Holder(java.util.List<String> names) { dev.vexelray.framework.shell.Shell.LOG.add("holder " + names); }
            }
            """;

    @Test
    void allTakesEveryProviderInTheOrderOfTheirNames() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, PIECE, NAMED, HOLDER, """
                @Configuration
                public final class ZParts {
                    @Provides public Piece zebra() { dev.vexelray.framework.shell.Shell.LOG.add("zebra"); return new Named("zebra"); }
                    @Provides public Piece aardvark() { dev.vexelray.framework.shell.Shell.LOG.add("aardvark"); return new Named("aardvark"); }
                }
                """, """
                @Configuration
                public final class AParts {
                    @Provides public Piece mole() { dev.vexelray.framework.shell.Shell.LOG.add("mole"); return new Named("mole"); }
                    @OnMode(RunMode.FRAMES) @Provides public Piece owl() { return new Named("owl"); }
                }
                """, """
                @Configuration
                public final class Owner {
                    @Provides Holder holder(All<Piece> pieces) {
                        return new Holder(pieces.list().stream().map(Piece::name).toList());
                    }
                }
                """);
        assertEquals(List.of(), compiled.errors(), "two providers of a type taken as All<T> are no conflict");
        List<String> built = compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).phase("config");
        assertEquals("holder [mole, aardvark, zebra]", built.get(built.size() - 1),
                "after every piece, by configuration and then method name, with the one this mode does not build"
                        + " left out: " + built);
        List<String> scripted = compiled.run(dev.vexelray.framework.api.RunMode.FRAMES, Map.of()).phase("config");
        assertEquals("holder [mole, owl, aardvark, zebra]", scripted.get(scripted.size() - 1));
    }

    @Test
    void allWithNothingToGatherIsEmptyAndOptionalIsTheOneOrNone() throws Exception {
        Compiled compiled = build("""
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """, PIECE, HOLDER, """
                interface Centre { String name(); }
                """, """
                interface Corner { String name(); }
                """, """
                @Configuration
                public final class Owner {
                    @Provides Centre centre() { return () -> "middle"; }
                    @Provides Holder holder(All<Piece> pieces, java.util.Optional<Centre> centre,
                                                   java.util.Optional<Corner> corner) {
                        return new Holder(java.util.List.of(pieces.size() + " pieces",
                                centre.map(Centre::name).orElse("no centre"), corner.map(Corner::name).orElse("no corner")));
                    }
                }
                """);
        assertEquals(List.of(), compiled.errors(), "nothing to gather, and nothing optional provided, are both fine");
        assertEquals(List.of("holder [0 pieces, middle, no corner]"),
                compiled.run(dev.vexelray.framework.api.RunMode.WINDOWED, Map.of()).phase("config"));
    }

    @Test
    void optionalWithTwoProvidersIsTheConflictItAlwaysWas() {
        onlyError(app("""
                @Configuration
                public final class Owner {
                    @Provides public Piece one() { return null; }
                    @Provides public Piece two() { return null; }
                    @Provides public Object holder(java.util.Optional<Piece> piece) { return null; }
                }
                """, PIECE), "Two providers, and neither is a @Default: Owner.one and Owner.two both provide");
    }

    @Test
    void aTypeTakenAsAllCannotAlsoBeTakenAsOne() {
        onlyError(app("""
                @Configuration
                public final class Owner {
                    @Provides public Piece one() { return null; }
                    @Provides public Object holder(All<Piece> pieces) { return null; }
                    @Provides public String single(Piece piece) { return null; }
                }
                """, PIECE), "is taken as All<Piece> elsewhere, so it has any number of providers");
    }

    @Test
    void aTypeTakenAsAllCannotAlsoBeTakenAsOptional() {
        onlyError(app("""
                @Configuration
                public final class Owner {
                    @Provides public Object holder(All<Piece> pieces) { return null; }
                    @Provides public String single(java.util.Optional<Piece> piece) { return null; }
                }
                """, PIECE), "as an Optional of one app.Piece");
    }

    @Test
    void aDefaultProviderOfAGatheredTypeIsRefused() {
        onlyError(app("""
                @Configuration
                public final class Owner {
                    @Default @Provides public Piece one() { return null; }
                    @Provides public Object holder(All<Piece> pieces) { return null; }
                }
                """, PIECE), "there is nothing for a default to stand back from");
    }

    @Test
    void onlyARecipeTakesAll() {
        onlyError(app("""
                @Component
                public final class Gatherer {
                    public Gatherer(All<Piece> pieces) {}
                }
                """, PIECE), "Gatherer takes pieces, an All, and only a recipe takes one");
    }

    @Test
    void allNamesWhatItGathers() {
        onlyError(app("""
                @Configuration
                public final class Owner {
                    @SuppressWarnings("rawtypes")
                    @Provides public Object holder(All pieces) { return null; }
                }
                """), "with no declared type to gather");
    }

    @Test
    void thePiecesOfAllAreHeldToTheColourRule() {
        onlyError(app("""
                @Configuration
                public final class Owner {
                    @Provides public Object holder(All<dev.vexelray.gui.core.app.GuiApp> windows) { return null; }
                }
                """), "T2.2: Owner.holder takes windows, whose pieces are main-thread values");
    }

    // --- a type that does not resolve -------------------------------------------------------------------------

    /**
     * Rasterware FN-30: {@code -gui} compiled alone against a {@code -core} older than it names a type that is not there.
     * Each signature the wiring reads that names it is said once, with what fixes it, beside javac's own symbol; nothing
     * crashes (a view's {@code @Subscribe} and a {@code Sender} did, with an NPE naming nothing), and nothing is said
     * about it that is not so (a {@code @Provides} taking it was called a cycle).
     */
    @Test
    void aTypeTheWiringReadsThatDoesNotResolveIsSaidOnceWithWhatFixesIt() {
        String app = """
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """;
        Map<String, String> parts = new java.util.LinkedHashMap<>();
        parts.put("V.x", "@View public final class V { public V() {} @Subscribe public void x(Gone g) {} }");
        parts.put("C's constructor", "@Component public final class C { public C(sibarum.atchung.Sender<Gone> s) {} }");
        parts.put("K.s", "@Configuration public final class K { @Provides public String s(Gone g) { return null; } }");
        for (Map.Entry<String, String> part : parts.entrySet()) {
            List<String> errors = app(app, part.getValue());
            assertTrue(errors.stream().anyMatch(e -> e.startsWith(part.getKey() + " names Gone, which does not resolve")
                    && e.contains("build it first")), () -> part.getKey() + ":\n" + String.join("\n", errors));
            assertTrue(errors.stream().allMatch(e -> e.contains("does not resolve") || e.contains("cannot find symbol")),
                    () -> part.getKey() + " was told something else:\n" + String.join("\n", errors));
        }
    }

    /**
     * Rasterware FN-34: a view names nothing in vexelray-gui's {@code spi}, the widget libraries' seam, whether imported
     * or spelt out; {@code Seams.of(gui)} is public, so this is what keeps a view's code to the checks it has.
     */
    @Test
    void aViewThatNamesTheWidgetLibrariesSeamIsRefused() {
        String app = """
                @VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """;
        onlyError(app(app, """
                import dev.vexelray.gui.core.spi.Asked;
                @View
                public final class Imports {
                    public Imports() {}
                }
                """), "@View Imports names dev.vexelray.gui.core.spi, the widget libraries' seam");
        onlyError(app(app, """
                @View
                public final class Spells {
                    public Spells() {}
                    long asked(dev.vexelray.gui.core.spi.Asked a) { return 0L; }
                }
                """), "@View Spells names dev.vexelray.gui.core.spi");
    }

    // --- T5.8: a delivery never blocks -------------------------------------------------------------------------

    private static final String OPENED = """
            public record Opened(String path) {
                public static final sibarum.atchung.Topic<Opened> TOPIC = sibarum.atchung.Topic.edge(Opened.class);
            }
            """;

    /** A component hearing {@code Opened}, whose delivery's body is {@code body}, beside the class members {@code more}. */
    private static String loader(String body, String more) {
        return """
                @Component
                public final class Loader {
                    private String text = "";
                    @Subscribe public void open(Opened m) {
                        %s
                    }
                    %s
                }
                """.formatted(body, more);
    }

    @Test
    void aComponentsDeliveryThatReadsAFileIsRefused() {
        onlyError(app(OPENED, loader("""
                try {
                    text = java.nio.file.Files.readString(java.nio.file.Path.of(m.path()));
                } catch (java.io.IOException e) {
                    text = "";
                }
                """, "")), "@Subscribe Loader.open calls Files.readString, which does I/O. A component's delivery never"
                + " blocks, never sleeps and never waits for a reply (docs/threading.md T5.8): make it a @Job");
    }

    @Test
    void aComponentsDeliveryThatSleepsOrWaitsOnAFutureIsRefused() {
        onlyError(app(OPENED, loader("""
                try { Thread.sleep(10); } catch (InterruptedException e) { text = ""; }
                """, "")), "@Subscribe Loader.open calls Thread.sleep, which blocks its thread");
        onlyError(app(OPENED, loader("""
                try {
                    text = java.util.concurrent.CompletableFuture.supplyAsync(() -> "x").get();
                } catch (Exception e) {
                    text = "";
                }
                """, "")), "@Subscribe Loader.open calls CompletableFuture.get, which blocks its thread");
    }

    @Test
    void aDeliveryIsReadThroughItsHelpersToTheCallThatBlocks() {
        // A private helper, then a final class's method, then a record's constructor: each certainly runs what is read.
        onlyError(app(OPENED, loader("text = read(m.path());", """
                private static String read(String path) { return Disk.slurp(path); }
                """), """
                public final class Disk {
                    public static String slurp(String path) { return new Slurped(path).text(); }
                }
                """, """
                public record Slurped(String text) {
                    public Slurped {
                        try {
                            text = java.nio.file.Files.readString(java.nio.file.Path.of(text));
                        } catch (java.io.IOException e) {
                            text = "";
                        }
                    }
                }
                """), "@Subscribe Loader.open calls Files.readString, which does I/O");
    }

    /**
     * What it cannot be sure of, it lets through: a call an override may replace, a call through an interface, work
     * handed to another thread, a lambda that may run later, a lock that may never be contended, a thread started, and a
     * method a job or a test calls that no delivery reaches.
     */
    @Test
    void aDeliveryIsNotRefusedForWhatTheCheckCannotBeSureBlocks() {
        // T2.7 keeps a lock and a callback out of a component's fields, but not out of its locals.
        assertEquals(List.of(), app(OPENED, loader("""
                java.util.function.Supplier<String> source = () -> slurp("x");
                text = store.load(m.path()) + source.get();
                new Thread(() -> slurp(m.path())).start();
                java.util.Optional.of(m.path()).map(Loader::slurp);
                synchronized (this) { text = text.trim(); }
                java.util.concurrent.locks.Lock lock = new java.util.concurrent.locks.ReentrantLock();
                lock.lock();
                lock.unlock();
                java.util.concurrent.Executors.newSingleThreadExecutor().execute(() -> slurp(m.path()));
                """, """
                private final Store store = new Store();
                static String slurp(String path) {
                    try {
                        return java.nio.file.Files.readString(java.nio.file.Path.of(path));
                    } catch (java.io.IOException e) {
                        return "";
                    }
                }
                """), """
                public class Store {
                    public String load(String path) { return path; }
                }
                """, """
                public final class Disk extends Store {
                    @Override public String load(String path) { return Loader.slurp(path); }
                }
                """));
    }

    @Test
    void aViewsDeliveryThatTouchesTheDiskIsRefusedWithTheGuiThreadsReason() {
        onlyError(app(OPENED, """
                @View
                public final class Shown {
                    private boolean there;
                    public Shown() {}
                    @Subscribe public void opened(Opened m) {
                        there = java.nio.file.Files.exists(java.nio.file.Path.of(m.path()));
                    }
                }
                """), "@Subscribe Shown.opened calls Files.exists, which does I/O. A view's delivery runs on the GUI"
                + " thread, in the frame, and never blocks, sleeps or waits (docs/threading.md T5.8, T7.4): send the"
                + " request a @Job hears");
    }

    /** A function a view hands Gui runs on the GUI thread as a delivery, so it is held to T5.8 as one. */
    @Test
    void aHandlerAViewHandsTheGuiIsReadAsADelivery() {
        onlyError(app("""
                @View
                public final class Pane {
                    private int clicks;
                    public Pane(dev.vexelray.gui.core.Gui gui) {
                        gui.hear(new dev.vexelray.gui.core.Node("pane"), (Object click) -> {
                            clicks++;
                            try { Thread.sleep(5); } catch (InterruptedException e) { clicks = 0; }
                        });
                    }
                }
                """), "the handler handed to Gui.hear in Pane's constructor calls Thread.sleep, which blocks its"
                + " thread. A view's delivery runs on the GUI thread");
        onlyError(app("""
                @View
                public final class Pane {
                    private final dev.vexelray.gui.core.Node node = new dev.vexelray.gui.core.Node("pane");
                    public Pane(dev.vexelray.gui.core.Gui gui) {
                        gui.hear(node, this::clicked);
                    }
                    private void clicked(Object click) {
                        try { new java.net.Socket("localhost", 80); } catch (java.io.IOException e) { }
                    }
                }
                """), "the handler handed to Gui.hear in Pane's constructor calls new Socket, which goes to the network");
    }

    // --- T7.2: a view's display functions --------------------------------------------------------------------

    /** A view and the page it builds, whose list draws each item with {@code face}, beside the members {@code more}. */
    private static String page(String face, String more) {
        return """
                public final class Page {
                    private String prefix = "";
                    final dev.vexelray.gui.widget.ListView<String> list;
                    Page(dev.vexelray.gui.core.Gui gui) {
                        list = new dev.vexelray.gui.widget.ListView<String>(gui, 2f, %s);
                    }
                    %s
                }
                """.formatted(face, more);
    }

    @Test
    void aDisplayFunctionThatDoesIoIsRefused() {
        onlyError(app(page("""
                (nodes, item) -> nodes.text(java.nio.file.Files.isDirectory(java.nio.file.Path.of(item))
                        ? item + "/" : item)
                """, "")), "the display function handed to new ListView in Page's constructor calls Files.isDirectory,"
                + " which does I/O. A display function is presentation: it takes the item and returns a description,"
                + " on the GUI thread, whenever the widget asks (docs/threading.md T7.2)");
    }

    @Test
    void aDisplayFunctionIsReadThroughTheMethodItNames() {
        onlyError(app(page("Page::row", """
                private static dev.vexelray.gui.core.Node row(dev.vexelray.gui.widget.Nodes nodes, String item) {
                    Thread later = new Thread(() -> {});
                    return nodes.text(item + later.getName());
                }
                """)), "the display function handed to new ListView in Page's constructor calls new Thread, which starts"
                + " work on another thread");
    }

    @Test
    void aDisplayFunctionThatSendsIsRefused() {
        onlyError(app(OPENED, page("""
                (nodes, item) -> { opened.send(new Opened(item)); return nodes.text(item); }
                """, "private final sibarum.atchung.Sender<Opened> opened = null;")),
                "the display function handed to new ListView in Page's constructor calls Sender.send, which sends a"
                        + " message");
    }

    @Test
    void aDisplayFunctionThatReadsStateNoPartOwnsIsRefused() {
        onlyError(app(page("(nodes, item) -> nodes.text(Page.shown + item)", "static String shown = \"\";")),
                "the display function handed to new ListView in Page's constructor reads the static field app.Page.shown,"
                        + " which is not final");
        onlyError(app("""
                public final class Labels {
                    private volatile String suffix = "";
                    Labels(dev.vexelray.gui.core.Gui gui) {
                        new dev.vexelray.gui.widget.Select<String>(gui, item -> item + suffix);
                    }
                }
                """), "the display function handed to new Select in Labels's constructor uses the volatile field"
                + " app.Labels.suffix");
    }

    /** A Face is a display function wherever it is handed, since it is the widget library's own type. */
    @Test
    void aFaceHeldInAVariableIsStillADisplayFunction() {
        onlyError(app("""
                public final class Faces {
                    static final dev.vexelray.gui.widget.Face<String> ROW = (nodes, item) -> {
                        System.out.println(item);
                        return nodes.text(item);
                    };
                }
                """), "the Face in Faces uses java.lang.System.out, the process's own stream, which does I/O");
    }

    /**
     * What a display function may do: read the view's own state and the item, build, call what it cannot see into or
     * what an override may replace; and a function handed to anything but a widget is not one.
     */
    @Test
    void aDisplayFunctionMayReadItsViewsStateAndBuild() {
        assertEquals(List.of(), app(page("""
                (nodes, item) -> nodes.text(prefix + item + label(item) + names.apply(item) + Page.MARK)
                """, """
                static final String MARK = "*";
                private final java.util.function.Function<String, String> names = s -> s;
                String label(String item) { return item.isEmpty() ? "?" : item.strip(); }
                void update(String p) {
                    prefix = p;
                    java.util.Optional.of(p).map(s -> { try { return java.nio.file.Files.readString(
                            java.nio.file.Path.of(s)); } catch (java.io.IOException e) { return ""; } });
                }
                """)));
    }

    // --- harness --------------------------------------------------------------------------------------------

    private static List<String> app(String... bodies) {
        return build(bodies).errors();
    }

    private static Compiled build(String... bodies) {
        return buildWith(Map.of(), bodies);
    }

    /**
     * {@link #build}, with files already in the class output, as Maven's resources phase leaves
     * {@code src/main/resources} there before the compiler runs.
     */
    private static Compiled buildWith(Map<String, String> resources, String... bodies) {
        Map<String, String> sources = new java.util.LinkedHashMap<>();
        for (String body : bodies) {
            sources.put("app." + typeName(body), IMPORTS + body);
        }
        try {
            Path out = Files.createTempDirectory(temp, "app");
            for (Map.Entry<String, String> r : resources.entrySet()) {
                Path file = out.resolve(r.getKey());
                Files.createDirectories(file.getParent());
                Files.writeString(file, r.getValue());
            }
            return new Compiled(compile(sources, out, lib, false), out);
        } catch (IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    /** What a compilation said, and where it put the classes — the generated wiring among them. */
    private record Compiled(List<String> errors, Path out) {

        /**
         * Load {@code app.DemoAppWiring} beside the stand-ins and a shell for this mode and settings file.
         * Reflection is a test's privilege here: the framework's own rule is about the startup path.
         */
        Run run(dev.vexelray.framework.api.RunMode mode, Map<String, String> file) throws Exception {
            assertEquals(List.of(), errors);
            java.net.URLClassLoader loader = new java.net.URLClassLoader(
                    new java.net.URL[]{out.toUri().toURL(), lib.toUri().toURL()},
                    VexelProcessorTest.class.getClassLoader());
            Class<?> shellType = loader.loadClass("dev.vexelray.framework.shell.Shell");
            // The runtime's launch, whose mode is a String: the stand-in's, as everything of the runtime's is here.
            Class<?> launchType = loader.loadClass("dev.vexelray.runtime.core.Launch");
            Object launch = launchType.getConstructor(String.class, int.class, Map.class, List.class)
                    .newInstance(mode == dev.vexelray.framework.api.RunMode.FRAMES ? "fixed" : "session", 0, Map.of(),
                            List.of());
            Object shell = shellType.getConstructor(launchType, Map.class).newInstance(launch, file);
            @SuppressWarnings("unchecked")
            List<String> log = (List<String>) shellType.getField("LOG").get(null);
            log.clear();
            var ctor = loader.loadClass("app.DemoAppWiring").getDeclaredConstructor();
            ctor.setAccessible(true);
            return new Run(ctor.newInstance(), shell, shellType, log);
        }
    }

    /** A generated wiring, driven one phase at a time the way {@code VexelApplication} drives it. */
    private record Run(Object wiring, Object shell, Class<?> shellType, List<String> log) {

        /** Call one phase method and return what was built during it. */
        List<String> phase(String name) throws Exception {
            if (name.equals("shutdown")) {
                return List.copyOf(log);
            }
            log.clear();
            var method = wiring.getClass().getSuperclass().getMethod(name, shellType);
            method.invoke(wiring, shell);
            return List.copyOf(log);
        }

        /** The part the wiring's accessor of that name returns. */
        Object part(String name) throws Exception {
            var accessor = wiring.getClass().getDeclaredMethod(name);
            accessor.setAccessible(true);
            return accessor.invoke(wiring);
        }

        /** What the wiring answers {@code Wiring.icon}: the resource holding the mark, or null. */
        String icon() throws Exception {
            return (String) wiring.getClass().getSuperclass().getMethod("icon").invoke(wiring);
        }

        /** What the wiring answers {@code Wiring.computeQueue}: whether the device is made with a queue to lend. */
        boolean computeQueue() throws Exception {
            return (boolean) wiring.getClass().getSuperclass().getMethod("computeQueue").invoke(wiring);
        }

        /** What the wiring answers {@code Wiring.closeHearers}: the parts a window's close is asked of, in turn. */
        @SuppressWarnings("unchecked")
        List<String> closeHearers() throws Exception {
            return (List<String>) wiring.getClass().getSuperclass().getMethod("closeHearers").invoke(wiring);
        }

        /** What the wiring answers {@code Wiring.answerHearers}: the addresses an {@code Ask}'s answer can reach. */
        @SuppressWarnings("unchecked")
        List<String> answerHearers() throws Exception {
            return (List<String>) wiring.getClass().getSuperclass().getMethod("answerHearers").invoke(wiring);
        }

        /** What the wiring answers {@code Wiring.busGraph}: the declared message graph, as text. */
        String busGraph() throws Exception {
            return (String) wiring.getClass().getSuperclass().getMethod("busGraph").invoke(wiring);
        }

        /** What the wiring answers {@code Wiring.topics}: the constants of the channels the graph names. */
        @SuppressWarnings("unchecked")
        List<sibarum.atchung.Topic<?>> topics() throws Exception {
            return (List<sibarum.atchung.Topic<?>>) wiring.getClass().getSuperclass().getMethod("topics").invoke(wiring);
        }

        String info() throws Exception {
            return String.valueOf(wiring.getClass().getSuperclass().getMethod("app").invoke(wiring));
        }

        int hooks() throws Exception {
            var hooks = (dev.vexelray.framework.core.FrameHooks) shellType.getMethod("hooks").invoke(shell);
            return hooks.size();
        }

        /** Close what the wiring registered, leaving what that logged for {@code phase("shutdown")}. */
        void shutdown() throws Exception {
            log.clear();
            ((AutoCloseable) shellType.getMethod("disposer").invoke(shell)).close();
            List<String> closed = List.copyOf(log);
            log.clear();
            log.addAll(closed);
        }
    }

    /** The declared type's name: the word after the first {@code class}, {@code interface} or {@code record}. */
    private static String typeName(String body) {
        String[] words = body.split("[\\s{(<]+");
        for (int i = 0; i < words.length - 1; i++) {
            if (words[i].equals("class") || words[i].equals("interface") || words[i].equals("record")) {
                return words[i + 1];
            }
        }
        throw new IllegalArgumentException("no type in " + body);
    }

    /**
     * Compiles {@code sources} into {@code out} and returns the error messages.
     *
     * @param against  a class directory to compile against, or {@code null}
     * @param discover find the processor through the processor path, rather than being handed one
     */
    /** What the last compilation warned, beside the errors it returns. */
    private static final List<String> WARNINGS = new ArrayList<>();

    private static List<String> compile(Map<String, String> sources, Path out, Path against, boolean discover)
            throws IOException {
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try (StandardJavaFileManager files = javac.getStandardFileManager(diagnostics, Locale.ROOT, null)) {
            files.setLocation(StandardLocation.CLASS_OUTPUT, List.of(out.toFile()));
            String classpath = System.getProperty("java.class.path")
                    + (against == null ? "" : File.pathSeparator + against);
            List<String> options = new ArrayList<>(List.of("-classpath", classpath));
            boolean processed = against != null;
            if (processed && discover) {
                options.addAll(List.of("-processorpath", classpath));
            } else if (!processed) {
                options.add("-proc:none");
            }
            List<JavaFileObject> units = new ArrayList<>();
            for (Map.Entry<String, String> e : sources.entrySet()) {
                units.add(source(e.getKey(), e.getValue()));
            }
            JavaCompiler.CompilationTask task = javac.getTask(null, files, diagnostics, options, null, units);
            if (processed && !discover) {
                task.setProcessors(List.of(new VexelProcessor()));
            }
            task.call();
        }
        WARNINGS.clear();
        List<String> errors = new ArrayList<>();
        for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) {
                errors.add(d.getMessage(Locale.ROOT));
            } else if (d.getKind() == Diagnostic.Kind.WARNING || d.getKind() == Diagnostic.Kind.MANDATORY_WARNING) {
                WARNINGS.add(d.getMessage(Locale.ROOT));
            }
        }
        return errors;
    }

    private static JavaFileObject source(String fqcn, String code) {
        URI uri = URI.create("string:///" + fqcn.replace('.', '/') + JavaFileObject.Kind.SOURCE.extension);
        return new SimpleJavaFileObject(uri, JavaFileObject.Kind.SOURCE) {
            @Override
            public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return code;
            }
        };
    }

    private static void onlyError(List<String> errors, String fragment) {
        assertEquals(1, errors.size(), () -> "expected exactly one error containing \"" + fragment + "\", got:\n"
                + String.join("\n", errors));
        assertTrue(errors.get(0).contains(fragment), () -> "expected \"" + fragment + "\" in:\n" + errors.get(0));
    }
}
