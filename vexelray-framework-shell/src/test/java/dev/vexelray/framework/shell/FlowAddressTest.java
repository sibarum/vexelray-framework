package dev.vexelray.framework.shell;

import dev.vexelray.gui.core.edit.History;
import dev.vexelray.gui.widget.Button;
import dev.vexelray.gui.widget.TextField;
import dev.vexelray.gui.widget.TreeView;
import org.junit.jupiter.api.Test;
import sibarum.probe.Level;
import sibarum.probe.Logging;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** A flow on an address nothing answers to is said at startup, and a headless test can ask. */
class FlowAddressTest {

    private static final AppInfo DEMO = new AppInfo("flow-address-test", "Demo", 640, 480, Set.of());

    /** Say it again with INFO on, which a developer's console shows and a test's log, set as the tree starts, does not. */
    private static void sayAgain(Shell shell) {
        Logging.setLevel("framework.shell", Level.INFO);
        FlowAddress.report(shell.flowAddresses(), shell);
    }

    private static FlowAddress at(String address) {
        return new FlowAddress("DemoFlows.demo", "Button.Pressed", address);
    }

    private static Wiring listening(String... addresses) {
        return new Wiring() {
            @Override
            public AppInfo app() {
                return DEMO;
            }

            @Override
            public List<FlowAddress> flowAddresses() {
                return java.util.Arrays.stream(addresses).map(FlowAddressTest::at).toList();
            }

            @Override
            public void tree(Shell shell) {
                new Button(shell.gui(), "Save").name("save");
                new TextField(shell.gui(), "").name("path");
                new TreeView<String>(shell.gui(), "files");
                shell.gui().history(new History());
                new Button(shell.windows().named("tools", "Tools", 300, 200).gui(), "Run").name("run");
            }
        };
    }

    @Test
    void anAddressAWidgetAnswersToIsNotSaid() {
        try (Logging.Capture log = Logging.capture()) {
            Shell shell = VexelApplication.tree(listening("main.save", "main.path", "main.files", "main."
                    + History.ADDRESS, "tools.run", "main.row.*"), new String[0]);
            try {
                sayAgain(shell);
                assertEquals(List.of(), VexelApplication.frames(shell).unanswered());
                assertFalse(log.has(Level.INFO, "DemoFlows.demo"), log.records().toString());
            } finally {
                Logging.setLevel("framework.shell", Level.WARN);
                shell.disposer().close();
            }
        }
    }

    /** The window exists, so the widget may still be made: said, with the names there are, and no warning. */
    @Test
    void aWidgetThatIsNotThereIsSaidUntilItIs() {
        try (Logging.Capture log = Logging.capture()) {
            Shell shell = VexelApplication.tree(listening("main.svae", "main.save"), new String[0]);
            try {
                sayAgain(shell);
                assertTrue(log.has(Level.INFO, "until it does: {svae=[DemoFlows.demo]}. It has [files, history, path, save]"), log.records().toString());
                assertFalse(log.has(Level.WARN, "main.svae"), log.records().toString());
                Frames frames = VexelApplication.frames(shell);
                assertEquals(List.of(at("main.svae")), frames.unanswered());
                new Button(shell.gui(), "Late").name("svae");
                assertEquals(List.of(), frames.unanswered());
            } finally {
                Logging.setLevel("framework.shell", Level.WARN);
                shell.disposer().close();
            }
        }
    }

    /** A chip says Toggled and no Pressed, so a flow on its press is as dead as one on nothing, and says why. */
    @Test
    void aWidgetThatNeverSaysThatIsAWarning() {
        try (Logging.Capture log = Logging.capture()) {
            Shell shell = VexelApplication.tree(listening("main.save", "main.follow"), new String[0]);
            try {
                Frames frames = VexelApplication.frames(shell);
                Button follow = new Button(shell.gui(), "Follow").toggle(true).name("follow");
                assertEquals(List.of(at("main.follow")), frames.unanswered());
                assertTrue(log.has(Level.WARN, "'main.follow' is a chip, and says Button.Toggled"),
                        log.records().toString());
                follow.toggle(false);
                assertEquals(List.of(), frames.unanswered(), "a plain button says it");
            } finally {
                shell.disposer().close();
            }
        }
    }

    /** Every window is declared by TREE, so an address in none, a family's too, is certainly a mistake. */
    @Test
    void aWindowThatIsNotThereIsAWarning() {
        try (Logging.Capture log = Logging.capture()) {
            Shell shell = VexelApplication.tree(listening("mian.save", "tool.row.*"), new String[0]);
            try {
                assertTrue(log.has(Level.WARN, "no window is called 'mian'"), log.records().toString());
                assertTrue(log.has(Level.WARN, "no window is called 'tool'"), log.records().toString());
            } finally {
                Logging.setLevel("framework.shell", Level.WARN);
                shell.disposer().close();
            }
        }
    }
}
