package ${packageName}.examples;

import dev.vexelray.framework.core.WindowCommand;
import dev.vexelray.gui.core.input.Shortcut;
import dev.vexelray.gui.keymap.Keymap;
import dev.vexelray.gui.widget.ListView;
import sibarum.atchung.Sender;
import sibarum.tactroller.api.Key;

/**
 * The Examples window's view: F1 opens the window, and choosing an example in its list shows it
 * ({@link ExamplesFlows}). A second {@code @View} beside the editor's, with its own widgets: a flow starts on a
 * widget by its address, so neither view hears the other's.
 *
 * <p>The chord is a declaration, as the editor's are: F1 sends a {@link WindowCommand} that the framework carries out,
 * and the person can rebind it from the title bar's key button, where it is listed as <i>Examples</i>.
 */
@dev.vexelray.runtime.api.View
public final class ExamplesView {

    private final ExamplesList page;

    public ExamplesView(ExamplesList page, Keymap keys, Sender<WindowCommand> windows) {
        this.page = page;
        keys.action("help.examples", "Examples", Shortcut.of(Key.F1))
                .sends(windows, WindowCommand.show(ExamplesWindow.KEY));
    }

    /** An example chosen in the list: told by {@link ExamplesFlows#choosing}. */
    void chosen(ListView.Selected m) {
        page.chosen(m);
    }
}
