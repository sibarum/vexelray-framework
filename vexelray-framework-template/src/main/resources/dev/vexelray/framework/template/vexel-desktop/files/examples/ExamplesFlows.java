package ${packageName}.examples;

import dev.vexelray.gui.widget.ListView;
import dev.vexelray.runtime.api.Flow;
import dev.vexelray.runtime.api.Flows;
import dev.vexelray.runtime.api.Retrigger;

/**
 * The Examples window's one interaction: choosing an example in its list shows it. A flow on the list's address, so
 * the view never asks which list a selection is about.
 */
@Flows
public final class ExamplesFlows {

    private ExamplesFlows() {
    }

    /** <b>An example chosen</b> is shown. A newer choice is the one to show ({@code RESTART}). */
    public static Flow choosing() {
        return Flow.on(ListView.Selected.class, ExamplesList.LIST_AT)
                .then(ListView.Selected.class, Flow.tell(ExamplesView.class, ExamplesFlows::chosen))
                .retrigger(Retrigger.RESTART);
    }

    public static void chosen(ExamplesView view, ListView.Selected m) {
        view.chosen(m);
    }
}
