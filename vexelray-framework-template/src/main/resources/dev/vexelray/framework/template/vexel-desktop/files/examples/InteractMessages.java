package ${packageName}.core.examples.interact;

import sibarum.atchung.Topic;

import java.nio.file.Path;

/**
 * What the <i>interact</i> example's job is asked and answers: the request a row's run sends {@link MeasureFolder},
 * and its reply. Nothing else of the example is a message of its own: what the person does is the widgets' own
 * messages, which its flows start on, and what the view shows is told to it by those flows.
 */
public final class InteractMessages {

    private InteractMessages() {
    }

    /** Measure {@code folder}, for the row whose button is {@code row} (its address). */
    public static final Topic<Measure> MEASURE_TOPIC = Topic.edge(Measure.class);

    public record Measure(String row, Path folder) {
    }

    /**
     * What {@link MeasureFolder} found in {@code folder}: how many files and bytes, or, when it could not read it,
     * {@code found} false. It names its row, so the step that shows it knows which.
     */
    public static final Topic<Measured> MEASURED_TOPIC = Topic.edge(Measured.class);

    public record Measured(String row, Path folder, int files, long bytes, boolean found) {
    }
}
