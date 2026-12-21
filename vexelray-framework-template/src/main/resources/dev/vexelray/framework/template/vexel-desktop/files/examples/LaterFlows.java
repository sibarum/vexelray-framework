package ${packageName}.examples.later;

import ${packageName}.core.examples.later.Later;
import ${packageName}.core.examples.later.Later.State;
import ${packageName}.core.examples.later.LaterMessages.RemindMe;
import ${packageName}.core.examples.later.LaterMessages.Reminders;
import ${packageName}.core.examples.later.LaterMessages.Settled;
import ${packageName}.core.examples.later.LaterMessages.Typed;
import dev.vexelray.gui.widget.Button;
import dev.vexelray.gui.widget.TextField;
import dev.vexelray.runtime.api.Flow;
import dev.vexelray.runtime.api.Flows;
import dev.vexelray.runtime.api.Retrigger;
import sibarum.atchung.Broken;
import sibarum.atchung.Quiet;

import java.time.Duration;

/**
 * The <i>later</i> example's two waits, each a flow: what starts it, every step it takes and where each runs, and what
 * a second trigger does. The deciding is {@link Later}'s, in {@code -core}, reached by {@code Flow.step}; the showing
 * is {@link LaterView}'s, reached by {@code Flow.tell}; the waiting is here, and nowhere else.
 *
 * <p>A bound is a literal ({@code Duration.ofMillis(400)}), since the processor reads a flow and never runs it; it is
 * {@link Later#QUIET} and {@link Later#REMINDER}, which {@code LaterTest} checks. Its steps are public: the generated
 * wiring that calls them is in the application's top package, not this one.
 */
@Flows
public final class LaterFlows {

    private LaterFlows() {
    }

    /**
     * <b>Search once the typing stops.</b> Each keystroke starts a run and cuts the one before it ({@code RESTART}).
     * The run counts the keystroke, then waits until no keystroke has come for {@link Later#QUIET}; the one that gets
     * there has {@link Later} say what to search for, and the view shows it.
     */
    public static Flow searching() {
        return Flow.on(TextField.Changed.class, LaterPanel.SEARCH_AT)
                .then(TextField.Changed.class, Flow.decide(LaterFlows::keystroke))
                .then(Typed.class, Flow.step(State.class, Later::typed))
                .none(Flow.heardAtTrigger(TextField.Changed.class)).within(Duration.ofMillis(400))
                .then(Quiet.class, Flow.step(State.class, Later::settled))
                .then(Settled.class, Flow.tell(LaterView.class, LaterFlows::searched))
                .retrigger(Retrigger.RESTART);
    }

    /**
     * <b>Remind me, unless I say never mind.</b> Each press is a reminder of its own ({@code MANY}): it is counted and
     * shown, then waits for no press of Never mind within {@link Later#REMINDER}. Quiet, and it is due; a press breaks
     * every reminder still waiting, and each run goes on with {@code Broken}, which its own link takes. An outcome no
     * link takes would end the run quietly, and the count would be wrong.
     */
    public static Flow reminding() {
        return Flow.on(Button.Pressed.class, LaterPanel.REMIND_AT)
                .then(Button.Pressed.class, Flow.decide(LaterFlows::remindMe))
                .then(RemindMe.class, Flow.step(State.class, Later::remind))
                .then(Reminders.class, Flow.tell(LaterView.class, LaterFlows::waiting))
                .none(Flow.heard(Button.Pressed.class, LaterPanel.NEVER_MIND_AT)).within(Duration.ofSeconds(3))
                .then(Quiet.class, Flow.step(State.class, Later::due))
                .or(Broken.class, Flow.step(State.class, Later::calledOff))
                .then(Reminders.class, Flow.tell(LaterView.class, LaterFlows::ended))
                .retrigger(Retrigger.MANY);
    }

    // ------------------------------------------------------------------ the steps

    public static Typed keystroke(TextField.Changed m) {
        return new Typed(m.text());
    }

    public static RemindMe remindMe(Button.Pressed p) {
        return new RemindMe();
    }

    public static void searched(LaterView view, Settled m) {
        view.searched(m);
    }

    /** A reminder is waiting: shown as it starts. */
    public static void waiting(LaterView view, Reminders m) {
        view.reminders(m);
    }

    /** A reminder was due or called off: shown as it ends. */
    public static void ended(LaterView view, Reminders m) {
        view.reminders(m);
    }
}
