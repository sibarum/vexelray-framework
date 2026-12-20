package ${packageName};

import dev.vexelray.runtime.api.Flow;
import dev.vexelray.runtime.api.Flows;
import dev.vexelray.runtime.api.Retrigger;
import dev.vexelray.gui.widget.Slider;

import java.time.Duration;

/**
 * A drag of the level slider, as one run (vexelray-framework's {@code docs/plans/flows-first.md}, P3): started by its
 * first move, each move told on the view, ended by the value the drag commits. Nothing in the view hears the slider.
 */
@Flows
final class Drags {

    private Drags() {
    }

    static Flow dragging() {
        return Flow.on(Slider.Changed.class, Landmarks.LEVEL_AT)
                .during(Flow.heardAtTrigger(Slider.Changed.class), Flow.tell(Shown.class, Drags::moved))
                .until(Flow.heardAtTrigger(Slider.Committed.class))
                .within(Duration.ofMinutes(1))
                .then(Slider.Committed.class, Flow.tell(Shown.class, Drags::dropped))
                .retrigger(Retrigger.IGNORE);
    }

    static void moved(Shown view, Slider.Changed c) {
        view.moved(c);
    }

    static void dropped(Shown view, Slider.Committed c) {
        view.dropped(c);
    }
}
