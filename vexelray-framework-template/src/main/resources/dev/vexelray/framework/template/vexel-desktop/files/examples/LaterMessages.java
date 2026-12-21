package ${packageName}.core.examples.later;

/**
 * What the <i>later</i> example's steps take and give: {@link Later} here, and the flows that reach it in
 * {@code -gui}'s {@code examples.later.LaterFlows}. Every feature's messages are in a file of their own, and an
 * example's is in the example's own package too, so that deleting the example's folders takes its messages with it.
 *
 * <p>None has a topic. Each is handed from one step of a flow to the next, on the flow's own topics, which the
 * generated wiring declares: what the person did reaches {@link Later} as a flow's step, and what {@link Later} gives
 * is told on the view by the same flow.
 */
public final class LaterMessages {

    private LaterMessages() {
    }

    /** A keystroke in the search field: its whole text after it. */
    public record Typed(String text) {
    }

    /**
     * The typing stopped for {@link Later#QUIET}: this is what to search for, and how many keystrokes the wait saved a
     * search for.
     */
    public record Settled(String text, int keystrokes) {
    }

    /** The person asked to be reminded in {@link Later#REMINDER}. */
    public record RemindMe() {
    }

    /** How many reminders are waiting now, and what just happened to one. */
    public record Reminders(int waiting, String news) {
    }
}
