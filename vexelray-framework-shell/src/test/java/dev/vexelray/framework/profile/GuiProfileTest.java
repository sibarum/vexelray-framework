package dev.vexelray.framework.profile;

import dev.vexelray.runtime.processor.RuntimeProcessor;
import dev.vexelray.runtime.testing.Compilation;
import dev.vexelray.runtime.testing.Compilation.Compiled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The old processor's GUI cases (VexelProcessorTest's), run by the runtime's processor with the GUI profile it finds on
 * its path, against the real Shell and widgets rather than the stubs the old tests compiled beside them (framework
 * migration plan M3). Each compiles an application and reads its wiring or its errors.
 */
final class GuiProfileTest {

    @TempDir
    Path out;

    static final String IMPORTS = "package app;\nimport dev.vexelray.runtime.api.*;\n"
            + "import dev.vexelray.framework.api.VexelApp;\nimport dev.vexelray.framework.api.Draw;\n"
            + "import dev.vexelray.framework.api.InWindow;\n";

    static final String APP = IMPORTS + "@VexelApp(name = \"demo\", title = \"Demo\")\npublic final class DemoApp {}\n";

    Compiled compile(String... sources) {
        return Compilation.of(sources).processors(new RuntimeProcessor()).in(out).run();
    }

    static List<String> errors(Compiled c) {
        return c.errors().stream().map(d -> d.getMessage(Locale.ROOT)).toList();
    }

    static void hasError(Compiled c, String fragment) {
        assertTrue(errors(c).stream().anyMatch(e -> e.contains(fragment)), c.toString());
    }

    static List<String> notes(Compiled c) {
        return c.notes().stream().map(d -> d.getMessage(Locale.ROOT)).toList();
    }

    /**
     * The wiring lists each address of a widget's message a flow starts on or waits at, for the shell to compare with the
     * widgets; an application's own message, whose address is its own business, is not among them.
     */
    @Test
    void theWiringListsTheAddressesItsFlowsListenOn() throws Exception {
        Compiled c = compile(APP, IMPORTS + """
                @View
                public final class Panel {
                    public Panel(dev.vexelray.gui.core.Gui gui) {}
                    void pressed(dev.vexelray.gui.widget.Button.Pressed p) {}
                    void typed(dev.vexelray.gui.widget.TextField.Changed m) {}
                }
                """, IMPORTS + """
                @Flows
                public final class PanelFlows {
                    static Flow pressing() {
                        return Flow.on(dev.vexelray.gui.widget.Button.Pressed.class, "main.save")
                                .orOn(dev.vexelray.gui.widget.Button.Pressed.class, "main.row.*")
                                .retrigger(Retrigger.MANY).then(dev.vexelray.gui.widget.Button.Pressed.class, Flow.tell(Panel.class, PanelFlows::pressed));
                    }
                    static Flow typing() {
                        return Flow.on(dev.vexelray.gui.widget.TextField.Changed.class, "main.path")
                                .retrigger(Retrigger.RESTART).then(dev.vexelray.gui.widget.TextField.Changed.class, Flow.tell(Panel.class, PanelFlows::typed));
                    }
                    static void pressed(Panel panel, dev.vexelray.gui.widget.Button.Pressed p) { panel.pressed(p); }
                    static void typed(Panel panel, dev.vexelray.gui.widget.TextField.Changed m) { panel.typed(m); }
                }
                """);
        assertTrue(c.ok(), c.toString());
        String wiring = c.generated("app/DemoAppWiring.java");
        String at = "new dev.vexelray.framework.shell.FlowAddress(\"PanelFlows.";
        assertTrue(wiring.contains(at + "pressing\", \"Button.Pressed\", \"main.row.*\"),"), wiring);
        assertTrue(wiring.contains(at + "pressing\", \"Button.Pressed\", \"main.save\"),"), wiring);
        assertTrue(wiring.contains(at + "typing\", \"TextField.Changed\", \"main.path\"))"), wiring);
    }

    // --- views ------------------------------------------------------------------------------------------------

    /**
     * FFQ1: a view's mailbox on a widget's message is noted, naming the flow to write, a restarting one for a state
     * (read as one from the widget's class file, by its @TopicKind); a component's is not, as it hears across a lane.
     */
    @Test
    void aViewHearingAWidgetIsNotedWithTheFlowToWrite() {
        Compiled c = compile(APP, IMPORTS + """
                @View
                public final class Panel {
                    public Panel(dev.vexelray.gui.core.Gui gui) {}
                    @Subscribe public void pressed(dev.vexelray.gui.widget.Button.Pressed p) {}
                    @Subscribe public void typed(dev.vexelray.gui.widget.TextField.Changed m) {}
                }
                """, IMPORTS + """
                @Component
                public final class Counter {
                    @Subscribe public void pressed(dev.vexelray.gui.widget.Button.Pressed p) {}
                }
                """);
        assertTrue(c.ok(), c.toString());
        List<String> flows = notes(c).stream().filter(n -> n.contains("an interaction is a flow")).toList();
        assertEquals(2, flows.size(), c.toString());
        String pressed = flows.stream().filter(n -> n.startsWith("Panel.pressed() hears Pressed, a widget's")).findAny()
                .orElseThrow();
        assertTrue(pressed.contains("Flow.on(Pressed.class, \"<tree>.<widget>\")"), pressed);
        assertTrue(pressed.contains("the .retrigger policy a second one meets"), pressed);
        String typed = flows.stream().filter(n -> n.startsWith("Panel.typed() hears Changed")).findAny().orElseThrow();
        assertTrue(typed.contains(".retrigger(Retrigger.RESTART), since Changed is a state"), typed);
    }

    /** A view hears a widget's message on the GUI thread, by the channel the widget declares on itself (T7.4). */
    @Test
    void aViewHearsAWidgetOnTheGuiThreadWithTheWidgetsOwnTopic() {
        Compiled c = compile(APP, IMPORTS + """
                @View
                public final class Panel {
                    public Panel(dev.vexelray.gui.core.Gui gui) {}
                    @Subscribe public void pressed(dev.vexelray.gui.widget.Button.Pressed p) {}
                }
                """);
        assertTrue(c.ok(), c.toString());
        assertTrue(c.generated("app/DemoAppWiring.java").contains("dev.vexelray.framework.shell.Views.mailbox(host,"
                + " \"app.Panel#pressed\", dev.vexelray.gui.widget.Button.PRESSED, panel::pressed, 64);"), c.toString());
    }

    /** A view reads a bound state on the frame clock, from the timeline the shell hands out (runtime bindings B3). */
    @Test
    void aViewReadsABoundStateOnTheShellsTimeline() {
        Compiled c = compile(APP, IMPORTS + """
                @Bindable
                public record Lift(double value) {
                    public static final sibarum.atchung.Topic<Lift> TOPIC = sibarum.atchung.Topic.state(Lift.class);
                    public static final Lift INITIAL = new Lift(0);
                }
                """, IMPORTS + """
                @Component
                public final class Car {
                    public Car(Owned<Lift> lift) {}
                }
                """, IMPORTS + """
                @View
                public final class Gauge {
                    public Gauge(dev.vexelray.gui.core.Gui gui, dev.vexelray.runtime.kron.Timed<Lift> lift) {}
                }
                """);
        assertTrue(c.ok(), c.toString());
        assertTrue(c.generated("app/DemoAppWiring.java").contains("dev.vexelray.runtime.kron.Timed.of(host.timeline(),"
                + " app.Lift.TOPIC, app.Lift.INITIAL)"), c.toString());
    }

    static String drawn(String annotations, String state, String body) {
        return IMPORTS + """
                %s
                public final class Panel {
                    public record State(%s) {}
                    public State state = null;
                    public Panel(dev.vexelray.gui.core.Gui gui) {}
                    @Draw public static long draw(State state, dev.vexelray.gui.core.Frame frame,
                            dev.vexelray.gui.core.Drawn out) {
                        %s
                        return 0;
                    }
                }
                """.formatted(annotations, state, body);
    }

    /** The asked half is handed the view's state as its field holds it on each frame, by the main window's tree. */
    @Test
    void aViewsDrawIsAskedWithTheStateItsFieldHoldsOnEachFrame() {
        Compiled c = compile(APP, drawn("@View", "int n", ""));
        assertTrue(c.ok(), c.toString());
        String wiring = c.generated("app/DemoAppWiring.java");
        assertTrue(wiring.contains("dev.vexelray.framework.shell.Views.draw(host.gui(), (frame, out) ->"
                + " app.Panel.draw(panel.state, frame, out));"), wiring);
    }

    /** A view in another window is asked by that window's tree (Q3: @InWindow, which was View.window). */
    @Test
    void aViewNamingItsWindowIsAskedByThatWindowsTree() {
        Compiled c = compile(APP, drawn("@View @InWindow(\"tools\")", "int n", ""));
        assertTrue(c.ok(), c.toString());
        assertTrue(c.generated("app/DemoAppWiring.java").contains("dev.vexelray.framework.shell.Views.draw("
                + "dev.vexelray.framework.shell.Views.tree(host, \"tools\"), (frame, out) ->"), c.toString());
    }

    /** Drawn state holds its nodes and a feed as handles, a technique view too; anything mutable is refused. */
    @Test
    void aViewsDrawnStateMayHoldNodesAndHandlesAndNothingMutable() {
        assertTrue(compile(APP, drawn("@View", "dev.vexelray.gui.core.Node node, dev.vexelray.gui.core.Feed feed,"
                + " dev.vexelray.gui.core.TechniqueView technique", "")).ok());
        hasError(compile(APP, drawn("@View", "java.util.ArrayList<String> rows", "")), "is not deeply immutable");
    }

    /** The asked half allocates nothing and calls nothing on a node, since it runs in every frame. */
    @Test
    void aDrawsBodyIsHeldToTheFrame() {
        Compiled c = compile(APP, drawn("@View", "dev.vexelray.gui.core.Node node",
                "int[] a = new int[4]; state.node().id();"));
        assertFalse(c.ok(), c.toString());
        assertTrue(errors(c).stream().allMatch(e -> e.startsWith("@Draw Panel.draw()")), c.toString());
        hasError(c, "A node in an asked half is a handle");
    }

    @Test
    void aDrawIsStaticReturnsALongAndIsOnAView() {
        hasError(compile(APP, drawn("@View", "int n", "").replace("public static long", "public long")),
                "is not static");
        hasError(compile(APP, drawn("@Component", "int n", "")), "is not on a @View");
    }

    // --- the window's facts -------------------------------------------------------------------------------------

    /** T3.1: the window is the main thread's, and its GuiApp carries no annotation: the profile's roots say so. */
    @Test
    void aComponentAskingForTheWindowIsAnError() {
        hasError(compile(APP, IMPORTS + """
                @Component(lane = "compose")
                public final class Composer { public Composer(dev.vexelray.gui.core.app.GuiApp app) {} }
                """), "T2.2: Composer takes app, a main-thread value");
    }

    @Test
    void aComponentIsLentTheComputeQueue() {
        Compiled c = compile(APP, IMPORTS + """
                @Component(lane = "physics")
                public final class Physics { public Physics(dev.vexelray.gui.core.app.ComputeQueue queue) {} }
                """);
        assertTrue(c.ok(), c.toString());
        assertTrue(c.generated("app/DemoAppWiring.java").contains("public boolean computeQueue() {\n        return"
                + " true;"), c.toString());
    }

    /** Every part that hears CloseRequested, by a mailbox or its inbox, is asked in turn by name; each answers. */
    @Test
    void everyPartThatHearsCloseRequestedIsAskedInTurnByNameAndAnswers() {
        String zeta = IMPORTS + """
                @Component
                public final class Zeta {
                    public Zeta(sibarum.atchung.Sender<dev.vexelray.framework.core.CloseAnswer> answer) {}
                    @Subscribe public void asked(dev.vexelray.framework.core.CloseRequested r) {}
                }
                """;
        Compiled c = compile(APP, zeta, IMPORTS + """
                @Component @Hears(dev.vexelray.framework.core.CloseRequested.class)
                @Publishes(dev.vexelray.framework.core.CloseAnswer.class)
                public final class Alpha {
                    public Alpha(sibarum.atchung.Inbox inbox) {
                        sibarum.atchung.Ledger.Builder<String> b = sibarum.atchung.Ledger.of("");
                        b.on(dev.vexelray.framework.core.CloseRequested.TOPIC, b.step("asked", Alpha::asked));
                        b.build(inbox, "alpha", 16);
                    }
                    private static String asked(String s, dev.vexelray.framework.core.CloseRequested r,
                            sibarum.atchung.Out out) {
                        out.send(dev.vexelray.framework.core.CloseAnswer.TOPIC,
                                new dev.vexelray.framework.core.CloseAnswer(r.ticket(), true));
                        return s;
                    }
                }
                """);
        assertTrue(c.ok(), c.toString());
        assertTrue(c.generated("app/DemoAppWiring.java").contains("return java.util.List.of(\"app.Alpha\","
                + " \"app.Zeta\");"), c.toString());
        hasError(compile(APP, IMPORTS + """
                @Component
                public final class Guard { @Subscribe public void asked(dev.vexelray.framework.core.CloseRequested r) {} }
                """), "Guard hears CloseRequested, and does not send CloseAnswer");
    }

    /**
     * A flow that starts on CloseRequested is asked a window's close as a part is, by the address it starts on, in the
     * same order; it must have an address of its own, shared with no other, and a step of a component that can answer.
     */
    @Test
    void aFlowIsAskedAWindowsCloseByItsAddressAndMustBeAbleToAnswer() {
        String doc = IMPORTS + "public record Doc(int open) { public static final Doc INITIAL = new Doc(0); }\n";
        Compiled c = compile(APP, doc, keeper(true), quitting("\"keeper.quit\""));
        assertTrue(c.ok(), c.toString());
        assertTrue(c.generated("app/DemoAppWiring.java").contains("return java.util.List.of(\"keeper.quit\");"),
                c.toString());
        hasError(compile(APP, doc, keeper(true), quitting("")), "flow 'app.Quitting.quit' starts on"
                + " CloseRequested with no"
                + " address of its own");
        hasError(compile(APP, doc, keeper(false), quitting("\"keeper.quit\"")), "flow 'app.Quitting.quit' is asked a"
                + " window's close, and none of its steps can answer it");
        hasError(compile(APP, doc, keeper(true), quitting("\"keeper.quit\""),
                quitting("Again", "\"keeper.quit\"")), "are both asked a window's close at \"keeper.quit\"");
    }

    /** One trigger among several is asked too: a flow the gate missed would let the window close without asking. */
    @Test
    void aFlowIsAskedAWindowsCloseWhenItIsOneOfSeveralTriggers() {
        String doc = IMPORTS + "public record Doc(int open) { public static final Doc INITIAL = new Doc(0); }\n";
        String several = quitting("\"keeper.quit\"").replace("Flow.on(dev.vexelray.framework.core.CloseRequested.class",
                "Flow.on(dev.vexelray.framework.core.WindowOpened.class).orOn(dev.vexelray.framework.core.CloseRequested"
                        + ".class");
        assertTrue(several.contains(".orOn("), several);
        several = several.replace(".retrigger(", ".or(dev.vexelray.framework.core.WindowOpened.class,"
                + " Flow.decide(Quitting::opened)).retrigger(");
        several = several.substring(0, several.lastIndexOf('}'))
                + "    static String opened(dev.vexelray.framework.core.WindowOpened w) { return \"\"; }\n}\n";
        Compiled c = compile(APP, doc, keeper(true), several);
        assertTrue(c.ok(), c.toString());
        assertTrue(c.generated("app/DemoAppWiring.java").contains("return java.util.List.of(\"keeper.quit\");"),
                c.toString());
    }

    /** Owns the ledger of {@code Doc}; its step answers the close, and it says it sends CloseAnswer if {@code says}. */
    static String keeper(boolean says) {
        return IMPORTS + (says ? "@Publishes(dev.vexelray.framework.core.CloseAnswer.class)\n" : "") + """
                @Component
                public final class Keeper {
                    public Keeper(sibarum.atchung.Inbox inbox, sibarum.atchung.Ledger.Builder<Doc> b) {
                        b.build(inbox, "keeper", 16);
                    }
                    public static Doc asked(Doc d, dev.vexelray.framework.core.CloseRequested r,
                            sibarum.atchung.Out out) {
                        out.send(dev.vexelray.framework.core.CloseAnswer.TOPIC,
                                new dev.vexelray.framework.core.CloseAnswer(r.ticket(), true));
                        return d;
                    }
                }
                """;
    }

    /** A flow on CloseRequested, at {@code address} (a literal, or nothing). */
    static String quitting(String address) {
        return quitting("Quitting", address);
    }

    static String quitting(String name, String address) {
        return IMPORTS + "@Flows\npublic final class " + name + " {\n    static Flow quit() {\n"
                + "        return Flow.on(dev.vexelray.framework.core.CloseRequested.class"
                + (address.isEmpty() ? "" : ", " + address) + ")\n"
                + "                .then(dev.vexelray.framework.core.CloseRequested.class,"
                + " Flow.step(Doc.class, Keeper::asked))\n"
                + "                .retrigger(Retrigger.MANY);\n    }\n}\n";
    }

    /** The shell is the framework's: an application part may not take it. */
    @Test
    void anApplicationPartMayNotTakeTheShell() {
        hasError(compile(APP, IMPORTS + """
                @Configuration
                public final class Recipes {
                    @Provides public String title(dev.vexelray.framework.shell.Shell shell) { return ""; }
                }
                """), "the Shell. The Shell is the framework's");
    }

    @Test
    void formerNamesAreBakedIn() {
        Compiled c = compile(IMPORTS + "@VexelApp(name = \"demo\", title = \"Demo\", formerNames = \"old\")\n"
                + "public final class DemoApp {}\n");
        assertTrue(c.ok(), c.toString());
        String wiring = c.generated("app/DemoAppWiring.java");
        assertTrue(wiring.contains("public java.util.List<String> formerNames() {\n        return"
                + " java.util.List.of(\"old\");"), wiring);
        assertTrue(wiring.contains("java.util.List.of(\"old\"), java.util.Set.of())"), "and the host's info has it");
    }

    // --- the icon -----------------------------------------------------------------------------------------------

    static final String ICON_APP = IMPORTS + "@VexelApp(name = \"demo\", title = \"Demo\", icon = \"%s\")\n"
            + "public final class DemoApp {}\n";

    Path resource(String path) throws IOException {
        Path at = out.resolve("classes").resolve(path);
        Files.createDirectories(at.getParent());
        return Files.write(at, new byte[] {0, 0, 1, 0});
    }

    @Test
    void aNamedIconIsHandedToTheShellAndRegisteredForNativeImage() throws IOException {
        resource("app/demo.ico");
        Compiled c = compile(ICON_APP.formatted("demo.ico"));
        assertTrue(c.ok(), c.toString());
        assertTrue(c.generated("app/DemoAppWiring.java").contains("public String icon() {\n        return"
                + " \"demo.ico\";"), c.toString());
        String json = Files.readString(out.resolve("classes/META-INF/native-image/dev.vexelray.framework.generated/"
                + "app.DemoAppWiring/reachability-metadata.json"));
        assertEquals(Icon.metadata(List.of("app/demo.ico", "app/demo-window.ico", "app/demo-background.ico",
                "app/demo.sdgb", "app/demo.pair", "app/demo-*.vxpx")), json);
    }

    @Test
    void anAbsoluteIconNameIsResolvedFromTheRoot() throws IOException {
        resource("marks/demo.png");
        assertTrue(compile(ICON_APP.formatted("/marks/demo.png")).ok());
    }

    @Test
    void anIconThatIsNotThereOrIsNotAnIcoOrAPngIsACompileError() {
        hasError(compile(ICON_APP.formatted("missing.ico")), "there is no resource app/missing.ico");
        hasError(compile(ICON_APP.formatted("demo.svg")), "an icon is an .ico or a .png");
    }

    @Test
    void anApplicationNamingNoIconLeavesItToTheFramework() {
        Compiled c = compile(APP);
        assertTrue(c.ok(), c.toString());
        assertFalse(c.generated("app/DemoAppWiring.java").contains("icon()"), c.toString());
        assertFalse(Files.exists(out.resolve("classes/META-INF/native-image")));
    }
}
