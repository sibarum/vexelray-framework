package ${packageName}.examples.interact;

import ${packageName}.core.examples.interact.InteractMessages.Measure;
import ${packageName}.core.examples.interact.InteractMessages.Measured;
import ${packageName}.core.examples.interact.MeasureFolder;
import dev.vexelray.gui.widget.Button;
import dev.vexelray.gui.widget.Slider;
import dev.vexelray.gui.widget.TextField;
import dev.vexelray.runtime.api.Flow;
import dev.vexelray.runtime.api.Flows;
import dev.vexelray.runtime.api.Retrigger;
import sibarum.atchung.Quiet;
import sibarum.atchung.TimedOut;

import java.time.Duration;

/**
 * The <i>interact</i> example's interactions, each a flow: what starts it, every step it takes, where each runs, and
 * what a second trigger does while a run is open. One recipe for each kind of interaction an application reaches for
 * (vexelray-framework's {@code docs/plans/flows-first.md}, §2); copy the one that fits.
 *
 * <p>A flow starts on a widget by its address ({@code "<tree>.<name>"}), so no view asks which widget a message is
 * about. A step told on the view ({@code Flow.tell}) is a static method of the view and what came before; nothing
 * waits for it. Told as a link of its own, the run goes on past it with what came before, so a run can show that it
 * is working and then work. Each flow is one interaction, and the Inspector shows it as one.
 *
 * <p>Its steps and outcome records are public: the generated wiring that calls them is in the application's top
 * package, not this one.
 */
@Flows
public final class Interactions {

    private Interactions() {
    }

    /**
     * <b>A drag the application follows.</b> The slider publishes its value as it moves, a state folded to the last in
     * each frame, and the value it settles on when it is let go. One drag is one run: its first move starts it, each
     * move is told as it comes ({@code during}), and the release ends it ({@code until}). Told on the view, each move
     * is shown in the frame it arrived in. A second drag cannot start while this one is open ({@code IGNORE}).
     */
    public static Flow dragging() {
        return Flow.on(Slider.Changed.class, InteractNodes.LEVEL_AT)
                .during(Flow.heardAtTrigger(Slider.Changed.class), Flow.tell(InteractView.class, Interactions::moved))
                .until(Flow.heardAtTrigger(Slider.Committed.class))
                .within(Duration.ofMinutes(1))
                .then(Slider.Committed.class, Flow.tell(InteractView.class, Interactions::dropped))
                .retrigger(Retrigger.IGNORE);
    }

    /**
     * <b>Search as you type.</b> Each change of the field starts a run and cuts the one before it ({@code RESTART}),
     * which is also what its text, a state, means: only the latest matters. The run shows the change, then waits
     * until no change has come for 400 ms, long enough to skip a word's keystrokes and short enough not to
     * wait; the one that gets there searches. (A bound is written as a literal, {@code Duration.ofMillis(400)}: the
     * processor reads a flow and never runs it.) An application sends its search
     * job in place of {@code settled}.
     */
    public static Flow searching() {
        return Flow.on(TextField.Changed.class, InteractNodes.SEARCH_AT)
                .then(TextField.Changed.class, Flow.tell(InteractView.class, Interactions::typed))
                .none(Flow.heardAtTrigger(TextField.Changed.class)).within(Duration.ofMillis(400))
                .then(Quiet.class, Flow.tell(InteractView.class, Interactions::settled))
                .retrigger(Retrigger.RESTART);
    }

    /**
     * <b>Confirm or cancel.</b> The press asks, then the run waits for the first of two buttons, each arriving as a
     * record of its own so the next link can tell them apart. Bounded, as every wait is: unanswered for a minute, the
     * draft is kept. A second press of Delete while the question is open is dropped ({@code IGNORE}).
     */
    public static Flow deleting() {
        return Flow.on(Button.Pressed.class, InteractNodes.DELETE_AT)
                .then(Button.Pressed.class, Flow.tell(InteractView.class, Interactions::ask))
                .any(Flow.heard(Button.Pressed.class, InteractNodes.CONFIRM_AT, Confirmed::new),
                        Flow.heard(Button.Pressed.class, InteractNodes.KEEP_AT, Kept::new))
                .within(Duration.ofMinutes(1))
                .then(Confirmed.class, Flow.tell(InteractView.class, Interactions::deleted))
                .or(Kept.class, Flow.tell(InteractView.class, Interactions::kept))
                .or(TimedOut.class, Flow.tell(InteractView.class, Interactions::unanswered))
                .retrigger(Retrigger.IGNORE);
    }

    /**
     * <b>One run per row.</b> Every row's button is under one stem, so one flow starts on all of them, and
     * {@code keyedByAddress} keeps a run per row: a second press of a row being measured is dropped, and every other
     * row is free. The run shows the row as busy, decides what to ask, has {@link MeasureFolder} do the slow part on
     * its own lane, and shows the answer, which names its row.
     */
    public static Flow measuring() {
        return Flow.on(Button.Pressed.class, InteractNodes.ROWS_AT)
                .keyedByAddress()
                .then(Button.Pressed.class, Flow.tell(InteractView.class, Interactions::busy))
                .then(Button.Pressed.class, Flow.decide(Interactions::measure))
                .then(Measure.class, Flow.work(MeasureFolder.class))
                .then(Measured.class, Flow.tell(InteractView.class, Interactions::measured))
                .retrigger(Retrigger.IGNORE);
    }

    /** Which of the question's buttons answered: a record of its own each, so a link takes one and not the other. */
    public record Confirmed(Button.Pressed press) {
    }

    public record Kept(Button.Pressed press) {
    }

    // ------------------------------------------------------------------ the steps

    public static void moved(InteractView view, Slider.Changed c) {
        view.moved(c.value());
    }

    public static void dropped(InteractView view, Slider.Committed c) {
        view.dropped(c.value());
    }

    public static void typed(InteractView view, TextField.Changed c) {
        view.typed(c.text());
    }

    public static void settled(InteractView view, Quiet quiet) {
        view.settled();
    }

    public static void ask(InteractView view, Button.Pressed p) {
        view.asking(true, "Delete the draft? It cannot be undone");
    }

    public static void deleted(InteractView view, Confirmed c) {
        view.asking(false, "Deleted (as far as an example goes)");
    }

    public static void kept(InteractView view, Kept k) {
        view.asking(false, "Kept");
    }

    public static void unanswered(InteractView view, TimedOut t) {
        view.asking(false, "Kept: nobody answered");
    }

    public static void busy(InteractView view, Button.Pressed p) {
        view.measuring(InteractNodes.row(p.address()));
    }

    /** What a row's press asks for: a decision, so it runs on the flow's coordinator, and gives the job's request. */
    public static Measure measure(Button.Pressed p) {
        int row = InteractNodes.row(p.address());
        return new Measure(String.valueOf(p.address()), InteractNodes.folder(Math.max(row, 0)));
    }

    public static void measured(InteractView view, Measured m) {
        view.measured(m);
    }
}
