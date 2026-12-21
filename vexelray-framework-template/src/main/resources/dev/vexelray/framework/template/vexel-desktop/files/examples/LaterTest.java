package ${packageName}.core.examples.later;

import ${packageName}.core.examples.later.LaterMessages.RemindMe;
import ${packageName}.core.examples.later.LaterMessages.Reminders;
import ${packageName}.core.examples.later.LaterMessages.Settled;
import ${packageName}.core.examples.later.LaterMessages.Typed;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import sibarum.atchung.Atchung;
import sibarum.atchung.Broken;
import sibarum.atchung.Chain;
import sibarum.atchung.Fatal;
import sibarum.atchung.HandClock;
import sibarum.atchung.Inbox;
import sibarum.atchung.Ledger;
import sibarum.atchung.Out;
import sibarum.atchung.Quiet;
import sibarum.atchung.Step;
import sibarum.atchung.Tick;
import sibarum.atchung.Topic;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * {@link Later} alone, on a tick of this test's with a clock of this test's: time passes only when a test says
 * ({@code clock.advance}), so a 3-second reminder is tested in no time at all, and in the same order every run. A
 * default bound that runs out fails the test, so a wait left unbounded by mistake would show here.
 *
 * <p>The waits are {@code -gui}'s {@code LaterFlows}, which this module cannot see. So this test runs them as the
 * generated wiring does, as chains of {@link Later}'s own steps: each link and each bound as the flow writes it, on
 * topics of the test's own for the keystroke and the presses, and the view's part played by a ledger of the test's
 * that keeps what it was told. A change to one of those flows is made here too.
 */
class LaterTest {

    /** What the flows start on and wait for: the search field's keystrokes, and the two buttons' presses. */
    private static final Topic<Typed> TYPED = Topic.edge(Typed.class);
    private static final Topic<RemindMe> REMIND_ME = Topic.edge(RemindMe.class);
    private static final Topic<NeverMind> NEVER_MIND = Topic.edge(NeverMind.class);

    /** A press of Never mind. */
    private record NeverMind() {
    }

    private Fatal previous;
    private Atchung bus;
    private Tick tick;
    private HandClock clock;
    private Later later;
    /** The view's stand-in: everything a flow told it, in order. */
    private Ledger<List<Object>> shown;
    /** How much of {@link #shown} the test has taken. */
    private int seen;

    @BeforeEach
    void build() {
        previous = Atchung.fatal();
        Atchung.onFatal(Fatal.THROW);
        bus = Atchung.create();
        clock = new HandClock(bus);
        tick = bus.tick(null).alarm(clock).whenOverdue(Tick.Overdue.FAIL);
        later = flows(tick.inbox("later"), tick.inbox("view"));
    }

    /**
     * {@link Later} as the wiring builds it, with {@code LaterFlows}' two waits run as chains on its steps. What a
     * flow tells the view, a step on {@code view}'s ledger keeps in {@link #shown}.
     */
    private Later flows(Inbox inbox, Inbox view) {
        Ledger.Builder<Later.State> b = Ledger.of(Later.State.INITIAL);
        Step<Later.State, Typed> typed = b.step("flow.typed", Later::typed);
        Step<Later.State, Quiet> settled = b.step("flow.settled", Later::settled);
        Step<Later.State, RemindMe> remind = b.step("flow.remind", Later::remind);
        Step<Later.State, Quiet> due = b.step("flow.due", Later::due);
        Step<Later.State, Broken> calledOff = b.step("flow.calledOff", Later::calledOff);
        Later built = new Later(inbox, b);
        Ledger<Later.State> ledger = b.built();

        Ledger.Builder<List<Object>> v = Ledger.of(List.of());
        Step<List<Object>, Settled> searched = v.step("searched", LaterTest::told);
        Step<List<Object>, Reminders> reminders = v.step("reminders", LaterTest::told);
        shown = v.build(view, "view", 64);

        Chain.start("searching", ledger, typed).on(TYPED)
                .none(TYPED).within(Later.QUIET)
                .then(Quiet.class, ledger, settled)
                .then(Settled.class, shown, searched)
                .build();
        Chain.start("reminding", ledger, remind).on(REMIND_ME)
                .then(Reminders.class, shown, reminders)
                .none(NEVER_MIND).within(Later.REMINDER)
                .then(Quiet.class, ledger, due)
                .or(Broken.class, ledger, calledOff)
                .then(Reminders.class, shown, reminders)
                .build();
        return built;
    }

    /** The view's part: keep what it was told, and pass it on, as a told link does. */
    private static List<Object> told(List<Object> told, Object message, Out out) {
        out.result(message);
        List<Object> next = new ArrayList<>(told);
        next.add(message);
        return List.copyOf(next);
    }

    @AfterEach
    void restoreTheFatalPolicy() {
        Atchung.onFatal(previous);
    }

    /** Publish {@code message} as the view would, and run the tick until nothing is left to deliver. */
    private <T> void tell(Topic<T> topic, T message) {
        bus.publish(topic, message);
        settle();
    }

    /** Let {@code time} pass, and deliver what it made due. */
    private void wait(Duration time) {
        clock.advance(time);
        settle();
    }

    private void settle() {
        tick.run(System.nanoTime() + 60_000_000_000L);
    }

    private <T> List<T> took(Class<T> kind) {
        List<Object> all = shown.state().value();
        List<T> out = all.subList(seen, all.size()).stream().filter(kind::isInstance).map(kind::cast).toList();
        seen = all.size();
        return out;
    }

    @Test
    void aSearchWaitsUntilTheTypingStopsAndSearchesOnce() {
        tell(TYPED, new Typed("c"));
        wait(Duration.ofMillis(150));
        tell(TYPED, new Typed("ca"));
        wait(Duration.ofMillis(150));
        tell(TYPED, new Typed("cat"));
        assertEquals(List.of(), took(Settled.class), "still typing");

        wait(Later.QUIET);

        assertEquals(List.of(new Settled("cat", 3)), took(Settled.class), "one search, for the last text");
    }

    @Test
    void theKeystrokeThatStartsAWaitDoesNotBreakIt() {
        tell(TYPED, new Typed("x"));
        wait(Later.QUIET);
        assertEquals(List.of(new Settled("x", 1)), took(Settled.class));
    }

    @Test
    void aReminderIsDueWhenItsTimeHasPassed() {
        tell(REMIND_ME, new RemindMe());
        assertEquals(List.of(new Reminders(1, "Reminding you in 3 seconds")), took(Reminders.class));

        wait(Later.REMINDER.minusMillis(1));
        assertEquals(List.of(), took(Reminders.class), "not yet");
        wait(Duration.ofMillis(1));

        assertEquals(List.of(new Reminders(0, "Reminder: 3 seconds have passed")), took(Reminders.class));
    }

    @Test
    void neverMindCallsOffEveryReminderStillWaiting() {
        tell(REMIND_ME, new RemindMe());
        wait(Duration.ofSeconds(1));
        tell(REMIND_ME, new RemindMe());
        took(Reminders.class);

        tell(NEVER_MIND, new NeverMind());
        assertEquals(List.of(new Reminders(1, "Never mind: the reminder was called off"),
                new Reminders(0, "Never mind: the reminder was called off")), took(Reminders.class));

        wait(Later.REMINDER);
        assertEquals(List.of(), took(Reminders.class), "a called-off reminder is never due");
        assertEquals(0, later.state().waiting());
    }
}
