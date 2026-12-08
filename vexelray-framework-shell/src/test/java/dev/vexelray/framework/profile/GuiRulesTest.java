package dev.vexelray.framework.profile;

import dev.vexelray.runtime.processor.RuntimeProcessor;
import dev.vexelray.runtime.testing.Compilation;
import dev.vexelray.runtime.testing.Compilation.Compiled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The old processor's GUI refusals that M3's {@link GuiProfileTest} did not carry, found at M4 before the old processor
 * went (framework migration plan): its {@code VexelProcessorTest}'s frame hook, hand-back, shell-refusal, seam, view
 * delivery, handler and display-function cases, and {@code TechniqueCallsTest}, run by the runtime's processor with the
 * GUI profile against the real {@code Gui}, widgets and engine API. The wording is the old processor's wherever the
 * rule is the GUI's.
 */
final class GuiRulesTest {

    @TempDir
    Path out;

    static final String IMPORTS = GuiProfileTest.IMPORTS + "import dev.vexelray.framework.api.BeforeFrame;\n";

    static final String APP = IMPORTS + "@VexelApp(name = \"demo\", title = \"Demo\")\npublic final class DemoApp {}\n";

    static final String OPENED = IMPORTS + """
            public record Opened(String path) {
                public static final sibarum.atchung.Topic<Opened> TOPIC = sibarum.atchung.Topic.edge(Opened.class);
            }
            """;

    List<String> errors(String... sources) {
        String[] all = new String[sources.length + 1];
        all[0] = APP;
        for (int i = 0; i < sources.length; i++) {
            all[i + 1] = sources[i].startsWith("package ") ? sources[i] : IMPORTS + sources[i];
        }
        Compiled c = Compilation.of(all).processors(new RuntimeProcessor()).in(out).run();
        return c.errors().stream().map(d -> d.getMessage(Locale.ROOT)).toList();
    }

    /** Exactly one error, and it contains {@code fragment}. */
    void onlyError(List<String> errors, String fragment) {
        assertEquals(1, errors.size(), () -> "one error, containing: " + fragment + "\n" + String.join("\n", errors));
        assertTrue(errors.getFirst().contains(fragment), () -> "expected: " + fragment + "\n" + errors.getFirst());
    }

    // --- T7.1: nothing of the application's runs in the frame ---------------------------------------------------

    @Test
    void aFrameHookIsRefused() {
        onlyError(errors("""
                public final class Hooks {
                    @BeforeFrame void drain() {}
                }
                """), "@BeforeFrame Hooks.drain: no application code runs on the main thread (T7.1)");
    }

    @Test
    void theFramesHooksAreNotHandedToAPart() {
        onlyError(errors("""
                @Component(lane = "work")
                public final class Worker { public Worker(dev.vexelray.framework.core.FrameHooks it) {} }
                """), "Worker takes it, a FrameHooks. T7.1: no application code runs in the frame");
    }

    // --- the framework's defaults, handed back -----------------------------------------------------------------

    @Test
    void theAppearanceCanTakeOnlyConfigValues() {
        List<String> errors = errors("""
                @Configuration
                public final class Recipes {
                    @Provides public dev.vexelray.framework.shell.Appearance look(dev.vexelray.gui.core.Gui gui) {
                        return null;
                    }
                }
                """);
        onlyError(errors, "Appearance");
    }

    @Test
    void aProvidedInputBackendClipboardAndLivenessPolicyCompile() {
        assertEquals(List.of(), errors("""
                @Configuration
                public final class Recipes {
                    @Provides public dev.vexelray.framework.shell.InputBackend input() { return null; }
                    @Provides public dev.vexelray.framework.shell.ClipboardBackend clipboard(
                            dev.vexelray.gui.core.Gui gui) {
                        return null;
                    }
                    @Provides public dev.vexelray.framework.shell.LivenessPolicy liveness() {
                        return new dev.vexelray.framework.shell.LivenessPolicy() {};
                    }
                }
                """));
    }

    @Test
    void anInputBackendBuiltAfterTheFrameworkOpensItsOwnIsAnError() {
        onlyError(errors("""
                @Configuration
                public final class Recipes {
                    @Provides public dev.vexelray.framework.shell.InputBackend input(
                            dev.vexelray.framework.shell.ClipboardBackend clipboard) {
                        return null;
                    }
                }
                """), "InputBackend");
    }

    // --- Rasterware FN-34: a view names nothing in the widget libraries' seam ------------------------------------

    @Test
    void aViewThatNamesTheWidgetLibrariesSeamIsRefused() {
        onlyError(errors("""
                package app;
                import dev.vexelray.runtime.api.*;
                import dev.vexelray.gui.core.spi.Asked;
                @View
                public final class Imports {
                    public Imports() {}
                }
                """), "@View Imports names dev.vexelray.gui.core.spi, the widget libraries' seam");
        onlyError(errors("""
                @View
                public final class Spells {
                    public Spells() {}
                    long asked(dev.vexelray.gui.core.spi.Asked a) { return 0L; }
                }
                """), "@View Spells names dev.vexelray.gui.core.spi");
    }

    // --- T5.8, T7.4: a view's deliveries and handlers -----------------------------------------------------------

    @Test
    void aViewsDeliveryThatTouchesTheDiskIsRefusedWithTheGuiThreadsReason() {
        onlyError(errors(OPENED, """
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
        onlyError(errors("""
                @View
                public final class Pane {
                    private int clicks;
                    public Pane(dev.vexelray.gui.core.Gui gui) {
                        gui.hear(gui.box(), dev.vexelray.gui.core.NodeEvent.CLICK, click -> {
                            clicks++;
                            try { Thread.sleep(5); } catch (InterruptedException e) { clicks = 0; }
                        });
                    }
                }
                """), "the handler handed to Gui.hear in Pane's constructor calls Thread.sleep, which blocks its"
                + " thread. A view's delivery runs on the GUI thread");
        onlyError(errors("""
                @View
                public final class Pane {
                    public Pane(dev.vexelray.gui.core.Gui gui) {
                        gui.hear(gui.box(), dev.vexelray.gui.core.NodeEvent.CLICK, this::clicked);
                    }
                    private void clicked(dev.vexelray.gui.core.input.ClickEvent click) {
                        try { new java.net.Socket("localhost", 80); } catch (java.io.IOException e) { }
                    }
                }
                """), "calls new Socket, which goes to the network");
    }

    // --- T7.2: a view's display functions ---------------------------------------------------------------------

    /** A page whose list draws each item with {@code face}, beside the members {@code more}. */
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
        onlyError(errors(page("""
                (nodes, item) -> nodes.text(java.nio.file.Files.isDirectory(java.nio.file.Path.of(item))
                        ? item + "/" : item)
                """, "")), "the display function handed to new ListView in Page's constructor calls Files.isDirectory,"
                + " which does I/O. A display function is presentation: it takes the item and returns a description,"
                + " on the GUI thread, whenever the widget asks (docs/threading.md T7.2)");
    }

    @Test
    void aDisplayFunctionIsReadThroughTheMethodItNames() {
        onlyError(errors(page("Page::row", """
                private static dev.vexelray.gui.core.Node row(dev.vexelray.gui.widget.Nodes nodes, String item) {
                    Thread later = new Thread(() -> {});
                    return nodes.text(item + later.getName());
                }
                """)), "calls new Thread, which starts work on another thread");
    }

    @Test
    void aDisplayFunctionThatSendsIsRefused() {
        onlyError(errors(OPENED, page("""
                (nodes, item) -> { opened.send(new Opened(item)); return nodes.text(item); }
                """, "private final sibarum.atchung.Sender<Opened> opened = null;")),
                "the display function handed to new ListView in Page's constructor calls Sender.send, which sends a"
                        + " message");
    }

    @Test
    void aDisplayFunctionThatReadsStateNoPartOwnsIsRefused() {
        onlyError(errors(page("(nodes, item) -> nodes.text(Page.shown + item)", "static String shown = \"\";")),
                "the display function handed to new ListView in Page's constructor reads the static field app.Page.shown,"
                        + " which is not final");
        onlyError(errors("""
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
        onlyError(errors("""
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
        assertEquals(List.of(), errors(page("""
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

    // --- T7.6: a technique is declared, never called -------------------------------------------------------------

    private static String technique(String name, String body) {
        return """
                public final class %s implements dev.vexelray.engine.RenderTechnique {
                    %s
                    @Override public void realize(dev.vexelray.engine.TechniqueContext ctx) {}
                    @Override public void record(dev.vexelray.engine.FrameContext frame) {}
                    @Override public void close() {}
                }
                """.formatted(name, body);
    }

    @Test
    void callingATechniquesLifecycleFromApplicationCodeIsRefused() {
        onlyError(errors(technique("Glow", ""), """
                public final class Owner {
                    private final Glow glow = new Glow();
                    void done() { glow.close(); }
                }
                """), "Owner calls Glow.close(), which only the host that runs a technique calls");
        onlyError(errors(technique("Glow", ""), """
                public final class Owner {
                    private final dev.vexelray.engine.RenderTechnique t = new Glow();
                    void frame(dev.vexelray.engine.FrameContext f) { t.record(f); }
                }
                """), "Owner calls RenderTechnique.record(), which only the host that runs a technique calls");
    }

    @Test
    void aTechniqueCallingItsPartsCompiles() {
        assertEquals(List.of(), errors(technique("Glow", ""), technique("Composite", """
                private final Glow part = new Glow();
                void each(dev.vexelray.engine.FrameContext f) { part.record(f); }
                """)));
    }
}
