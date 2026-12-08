package dev.vexelray.framework.automation;

import dev.vexelray.runtime.processor.RuntimeProcessor;
import dev.vexelray.runtime.automation.Hearing;
import dev.vexelray.runtime.automation.Timeline;
import dev.vexelray.gui.automation.Windows;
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
 * The starter as an application meets it: compiled against the real {@code -shell} with the real processor, off
 * the starter's own class file.
 *
 * <p>The processor's own tests use stand-ins for {@code Shell} and its neighbours, because the processor cannot
 * depend on {@code -shell}. That leaves exactly this unexercised — a starter in another jar, read through its
 * {@code CLASS}-retention annotations, generating a wiring that has to compile against the {@code Shell} that
 * actually ships. So it is asserted here, where all three are on one classpath.
 */
final class AutomationStarterTest {

    private static final String APP = """
            package app;
            import dev.vexelray.framework.api.*;
            import dev.vexelray.runtime.api.*;
            import dev.vexelray.framework.automation.AutomationStarter;
            @VexelApp(name = "demo", title = "Demo", starters = AutomationStarter.class)
            public final class DemoApp {}
            """;

    @Test
    void namingTheStarterBuildsTheDriverLastAndClosesItAtShutdown(@TempDir Path out) throws IOException {
        Compiled compiled = compile(out, Map.of("app.DemoApp", APP));
        assertEquals(List.of(), compiled.errors());

        String wiring = compiled.wiring();
        // ATTACH, inferred from the Shell parameter: the driver needs the window's real controls.
        String attach = wiring.substring(wiring.indexOf("public void attach("));
        assertTrue(attach.contains("driver = automationStarter.driver(host);"), wiring);
        assertTrue(attach.contains("host.disposer().register(driver);"), wiring);
    }

    /**
     * Phase 5: a driver is opened on the shell, which an application part may not take, so the starter's is the only
     * one; whether to name the starter is the application's whole say. (Before, a {@code @Provides Driver} of the
     * application's own backed the starter's {@code @Default} off.)
     */
    @Test
    void anApplicationCannotOpenADriverOfItsOwn(@TempDir Path out) throws IOException {
        Compiled compiled = compile(out, Map.of("app.DemoApp", APP, "app.Recipes", """
                package app;
                import dev.vexelray.framework.api.*;
                import dev.vexelray.runtime.api.*;
                import dev.vexelray.framework.automation.Driver;
                @Configuration
                final class Recipes {
                    @Provides Driver driver(dev.vexelray.framework.shell.Shell shell) { return Driver.open(shell); }
                }
                """));
        assertEquals(1, compiled.errors().size(), String.join("\n", compiled.errors()));
        assertTrue(compiled.errors().get(0).contains("Recipes.driver() takes shell, the Shell"), compiled.errors().get(0));
    }

    @Test
    void anApplicationThatDoesNotNameTheStarterIsNotDriven(@TempDir Path out) throws IOException {
        Compiled compiled = compile(out, Map.of("app.DemoApp", """
                package app;
                @dev.vexelray.framework.api.VexelApp(name = "demo", title = "Demo")
                public final class DemoApp {}
                """));
        assertEquals(List.of(), compiled.errors());
        assertFalse(compiled.wiring().contains("Driver"), compiled.wiring());
    }

    /**
     * The seam {@code hear} rests on, end to end with no window: the generated wiring's graph names the channels and
     * its {@code topics()} hands over their constants, and a {@link Hearing} over the two, which is what
     * {@code Driver.sockets} builds, hears a message sent on the application's bus and renders it as its record does.
     */
    @Test
    void theSocketHearsAChannelTheGeneratedGraphNames(@TempDir Path out) throws Exception {
        Compiled compiled = compile(out, Map.of("app.DemoApp", APP, "app.Messages", """
                package app;
                public final class Messages {
                    public static final sibarum.atchung.Topic<Saved> SAVED = sibarum.atchung.Topic.edge(Saved.class);
                    public record Saved(String path) {}
                }
                """, "app.Saver", """
                package app;
                import dev.vexelray.framework.api.*;
                import dev.vexelray.runtime.api.*;
                @Component
                public final class Saver {
                    @Subscribe void saved(Messages.Saved saved) {}
                }
                """));
        assertEquals(List.of(), compiled.errors());
        try (java.net.URLClassLoader loader = new java.net.URLClassLoader(
                new java.net.URL[]{out.resolve("classes").toUri().toURL()}, getClass().getClassLoader())) {
            var constructor = loader.loadClass("app.DemoAppWiring").getDeclaredConstructor();
            constructor.setAccessible(true);     // package-private, as main() is its only caller
            dev.vexelray.framework.shell.Wiring wiring = (dev.vexelray.framework.shell.Wiring) constructor.newInstance();
            List<sibarum.atchung.Topic<?>> topics = wiring.topics();
            assertEquals(List.of("app.Messages.Saved"), topics.stream().map(sibarum.atchung.Topic::name).toList());

            sibarum.atchung.Atchung bus = sibarum.atchung.Atchung.create();
            try (Hearing hearing = new Hearing(bus, wiring.busGraph(), topics)) {
                Windows windows = new Windows(List::of, Timeline.NONE, null, hearing);
                assertEquals("ok hearing app.Messages.Saved capacity=" + Hearing.CAPACITY,
                        windows.command("hear Saved"));
                publish(bus, topics.getFirst(), loader.loadClass("app.Messages$Saved")
                        .getDeclaredConstructor(String.class).newInstance("notes.txt"));
                assertEquals("ok Saved[path=notes.txt]", windows.command("await heard Saved notes"));
                assertTrue(windows.command("hear Svaed").startsWith("err no topic 'Svaed' in this program's bus graph;"
                        + " did you mean app.Messages.Saved?"), windows.command("hear Svaed"));
            }
            assertEquals(0, bus.subscriberCount(topics.getFirst()), "closing the hearing closes its subscriptions");
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> void publish(sibarum.atchung.Atchung bus, sibarum.atchung.Topic<T> topic, Object message) {
        bus.publish(topic, (T) message);
    }

    // --- harness --------------------------------------------------------------------------------------------

    private record Compiled(List<String> errors, Path sources) {

        String wiring() throws IOException {
            return Files.readString(sources.resolve("app/DemoAppWiring.java"));
        }
    }

    private static Compiled compile(Path out, Map<String, String> sources) throws IOException {
        Path classes = Files.createDirectories(out.resolve("classes"));
        Path generated = Files.createDirectories(out.resolve("generated"));
        JavaCompiler javac = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try (StandardJavaFileManager files = javac.getStandardFileManager(diagnostics, Locale.ROOT, null)) {
            files.setLocation(StandardLocation.CLASS_OUTPUT, List.of(classes.toFile()));
            files.setLocation(StandardLocation.SOURCE_OUTPUT, List.of(generated.toFile()));
            List<JavaFileObject> units = new ArrayList<>();
            for (Map.Entry<String, String> e : sources.entrySet()) {
                units.add(source(e.getKey(), e.getValue()));
            }
            JavaCompiler.CompilationTask task = javac.getTask(null, files, diagnostics,
                    List.of("-classpath", System.getProperty("java.class.path")), null, units);
            task.setProcessors(List.of(new RuntimeProcessor()));
            task.call();
        }
        List<String> errors = new ArrayList<>();
        for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
            if (d.getKind() == Diagnostic.Kind.ERROR) {
                errors.add(d.getMessage(Locale.ROOT));
            }
        }
        return new Compiled(errors, generated);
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
}
