package ${packageName}.core.examples.later;

import ${packageName}.core.examples.later.LaterMessages.RemindMe;
import ${packageName}.core.examples.later.LaterMessages.Reminders;
import ${packageName}.core.examples.later.LaterMessages.Settled;
import ${packageName}.core.examples.later.LaterMessages.Typed;
import dev.vexelray.runtime.api.Component;
import sibarum.atchung.Broken;
import sibarum.atchung.Inbox;
import sibarum.atchung.Ledger;
import sibarum.atchung.Out;
import sibarum.atchung.Quiet;

import java.time.Duration;

/**
 * <b>Example: do something later, or once the typing stops.</b> Time is a wait in a flow: a step never sleeps, starts
 * a timer or asks for a message later. It ends, and the flow waits.
 *
 * <p><b>Flow:</b> {@code -gui}'s {@code examples.later.LaterFlows} has the two. Each keystroke starts a run that steps
 * {@link #typed} here, then waits for no keystroke within {@link #QUIET}; a keystroke cuts the run before it
 * ({@code RESTART}), so only the last one's wait goes quiet, and that run steps {@link #settled}, which gives what to
 * search for, and the flow tells the view. A reminder is the same wait on another widget: no press of Never mind
 * within {@link #REMINDER}, and {@link #due} runs; a press breaks the wait, and the run goes on with {@code Broken},
 * which {@link #calledOff} takes.
 *
 * <p>This class holds what the example knows and decides it, as static steps on one state: what the flows hand it, it
 * folds in and gives the next thing to show. It hears nothing and sends nothing, so it knows no widget and no topic.
 *
 * <p><b>The trap:</b> a wait hears only what arrives after it is entered, so the keystroke that started a run never
 * breaks its own wait; and an outcome no link takes ends the run quietly, which is what a broken search wait wants and
 * what a reminder must not do (so its flow says {@code .or(Broken.class, ...)}). The reasoning is the framework's
 * {@code docs/plans/chains.md}, <i>Ruled 2026-11-02: chains as trees, with bounded waits</i>.
 *
 * <p>Every so often (a beat, a poll) is the framework's {@code Timer}, not a wait: a flow has no repeat.
 */
@Component
public final class Later {

    /** How long the typing has to stop before a search: long enough to skip a word's keystrokes, short enough not to wait. */
    public static final Duration QUIET = Duration.ofMillis(400);

    /** How long a reminder waits. */
    public static final Duration REMINDER = Duration.ofSeconds(3);

    /** A person types one keystroke at a time; a mailbox this deep is never full. */
    static final int CAPACITY = 64;

    /**
     * Everything this example knows: the search field's text and how many keystrokes it has had since the last search,
     * and how many reminders are waiting.
     */
    public record State(String typed, int keystrokes, int waiting) {

        /** Where it starts: what the generated wiring builds the ledger's builder from. */
        public static final State INITIAL = new State("", 0, 0);
    }

    private final Ledger<State> ledger;

    /**
     * {@code b} comes with the flows' steps on it already ({@code Flow.step(State.class, Later::typed)} and the rest):
     * the generated wiring declares each before handing it here, so all this does is build it, on this part's lane.
     */
    public Later(Inbox inbox, Ledger.Builder<State> b) {
        ledger = b.build(inbox, "later", CAPACITY);
    }

    /** What this example knows, as last committed: for reading, from any thread. */
    public State state() {
        return ledger.state().value();
    }

    /** A keystroke: counted, and passed on, so the run goes on to its wait. */
    public static State typed(State s, Typed t, Out out) {
        out.result(t);
        return new State(t.text(), s.keystrokes() + 1, s.waiting());
    }

    /** No keystroke for {@link #QUIET}: search for what is there now. An application asks its search job here. */
    public static State settled(State s, Quiet quiet, Out out) {
        out.result(new Settled(s.typed(), s.keystrokes()));
        return new State(s.typed(), 0, s.waiting());
    }

    public static State remind(State s, RemindMe r, Out out) {
        int waiting = s.waiting() + 1;
        out.result(new Reminders(waiting, "Reminding you in " + REMINDER.toSeconds() + " seconds"));
        return new State(s.typed(), s.keystrokes(), waiting);
    }

    public static State due(State s, Quiet quiet, Out out) {
        int waiting = s.waiting() - 1;
        out.result(new Reminders(waiting, "Reminder: " + REMINDER.toSeconds() + " seconds have passed"));
        return new State(s.typed(), s.keystrokes(), waiting);
    }

    public static State calledOff(State s, Broken by, Out out) {
        int waiting = s.waiting() - 1;
        out.result(new Reminders(waiting, "Never mind: the reminder was called off"));
        return new State(s.typed(), s.keystrokes(), waiting);
    }
}
