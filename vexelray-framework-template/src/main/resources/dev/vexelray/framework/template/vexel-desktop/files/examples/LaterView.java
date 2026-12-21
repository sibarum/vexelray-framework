package ${packageName}.examples.later;

import ${packageName}.core.examples.later.LaterMessages.Reminders;
import ${packageName}.core.examples.later.LaterMessages.Settled;

/**
 * The <i>later</i> example's view: it shows what {@code Later} decides, and nothing else. It hears no widget, sends
 * nothing and does not wait: each keystroke and press starts a flow ({@link LaterFlows}), the flow does the waiting,
 * and a step of the flow tells this what to show.
 */
@dev.vexelray.runtime.api.View
public final class LaterView {

    private final LaterPanel panel;

    public LaterView(LaterPanel panel) {
        this.panel = panel;
    }

    /** The typing stopped, and this is what was searched for. */
    void searched(Settled m) {
        panel.searched(m);
    }

    /** What the reminders are doing now. */
    void reminders(Reminders m) {
        panel.reminders(m);
    }
}
