package ${packageName};

import dev.vexelray.runtime.api.View;
import dev.vexelray.gui.widget.Slider;

import java.util.Locale;

/**
 * The view a drag is told on: each move, as the flow tells it, and the drop. It marks each told move on the probe, so
 * the driver can find which frame it was told in.
 */
@View
final class Shown {

    private final Ui ui;
    private int moves;

    Shown(Ui ui) {
        this.ui = ui;
    }

    void moved(Slider.Changed c) {
        moves++;
        if (sibarum.probe.Probe.ON) {
            sibarum.probe.Probe.mark(sibarum.probe.Lane.APP, "drag.told", String.format(Locale.ROOT, "%.4f", c.value()));
        }
        ui.shown.text(String.format(Locale.ROOT, "shown %.4f moves %d", c.value(), moves));
    }

    void dropped(Slider.Committed c) {
        ui.dropped.text(String.format(Locale.ROOT, "dropped %.4f after %d", c.value(), moves));
        moves = 0;
    }
}
