package ${packageName};

import ${packageName}.examples.interact.InteractNodes;
import dev.vexelray.framework.shell.Shell;
import dev.vexelray.framework.shell.VexelApplication;
import dev.vexelray.framework.shell.Frames;
import dev.vexelray.gui.core.Cuts;
import dev.vexelray.gui.widget.Button;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The interact example in the whole application built headless: its flows run as the generated wiring builds them, and
 * its view in the frames this test runs ({@link Frames}). It checks that each flow is wired to the widget it starts
 * on, and that nothing changes in one frame. It sits here, beside the generated wiring, because the wiring is
 * package-private.
 */
class InteractWindowTest {

    private Shell shell;
    private ${className}AppWiring wiring;
    private Frames frames;
    private final List<Cuts> cuts = new ArrayList<>();

    @BeforeEach
    void build() {
        wiring = new ${className}AppWiring();
        shell = VexelApplication.tree(wiring, new String[0]);
        frames = VexelApplication.frames(shell);
        cuts.add(Cuts.watch(shell.gui()));
        cuts.add(Cuts.watch(wiring.examples().gui()));
    }

    @AfterEach
    void dispose() {
        List<Cuts.Cut> found = new ArrayList<>();
        for (Cuts c : cuts) {
            found.addAll(c.found());
            c.close();
        }
        shell.disposer().close();
        assertEquals(List.of(), found, "changed on screen in one frame; keep the node and change it (see cuts)");
    }

    @Test
    void typingSearchesOnceTheTypingStops() {
        InteractNodes panel = wiring.interact();
        panel.searchField().insert("cat");
        frames.until("the search", () -> String.valueOf(panel.said(InteractNodes.SEARCHED)).startsWith("Searched"));
        assertEquals("Searched for \"cat\", once, after 1 change", panel.said(InteractNodes.SEARCHED));
    }

    @Test
    void aRowIsMeasuredInARunOfItsOwn() {
        InteractNodes panel = wiring.interact();
        shell.bus().publish(Button.PRESSED, new Button.Pressed(InteractNodes.AT + InteractNodes.ROW + 1));
        frames.until("row 1 measured", () -> panel.said(InteractNodes.MEASURED + 1) != null
                && !panel.said(InteractNodes.MEASURED + 1).startsWith("Measuring"));
        assertTrue(panel.said(InteractNodes.MEASURED + 1).contains("files"), panel.said(InteractNodes.MEASURED + 1));
        assertEquals(null, panel.said(InteractNodes.MEASURED + 0), "only the row pressed was measured");
    }
}
