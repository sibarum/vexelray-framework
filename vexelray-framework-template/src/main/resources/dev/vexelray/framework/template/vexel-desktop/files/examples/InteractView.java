package ${packageName}.examples.interact;

import ${packageName}.core.examples.interact.InteractMessages.Measured;

/**
 * The <i>interact</i> example's view: what each flow in {@link Interactions} tells it, shown. A {@code @View}, so it
 * runs on the GUI thread, in the frame; and it hears nothing, so it has no {@code @Subscribe} and no {@code Sender}:
 * which widget a message came from is a flow's trigger, by its address, not a test here.
 *
 * <p>What it keeps is what it shows: how many moves the drag in progress has had, and the search field's text and how
 * many changes it has had since the last search.
 */
@dev.vexelray.runtime.api.View
public final class InteractView {

    private final InteractNodes nodes;
    private int moves;
    private String typed = "";
    private int keystrokes;

    public InteractView(InteractNodes nodes) {
        this.nodes = nodes;
    }

    void moved(double value) {
        moves++;
        nodes.dragging(moves, value);
    }

    void dropped(double value) {
        nodes.dropped(moves, value);
        moves = 0;
    }

    void typed(String text) {
        typed = text;
        keystrokes++;
        nodes.typing(keystrokes);
    }

    void settled() {
        nodes.searched(typed, keystrokes);
        keystrokes = 0;
    }

    void asking(boolean open, String news) {
        nodes.asking(open, news);
    }

    void measuring(int row) {
        if (row >= 0) {
            nodes.measuring(row);
        }
    }

    void measured(Measured m) {
        int row = InteractNodes.row(m.row());
        if (row >= 0) {
            nodes.measured(row, m);
        }
    }
}
