package ${packageName}.examples.interact;

import ${packageName}.core.examples.interact.MeasureFolder;
import ${packageName}.examples.Example;
import ${packageName}.examples.ExamplesWindow;
import dev.vexelray.runtime.api.Configuration;
import dev.vexelray.runtime.api.Provides;

/**
 * The <i>interact</i> example's parts: its panel in the Examples window, and the job its rows ask, which {@code -core}
 * holds and only a configuration can bring. Its view and its flows are this module's own, found by the processor; so
 * deleting this example's folders takes all of it out.
 */
@Configuration(jobs = MeasureFolder.class)
public final class InteractParts {

    /** The panel, which its view tells what to show. */
    @Provides
    public InteractNodes interact(ExamplesWindow examples) {
        return new InteractNodes(examples.gui());
    }

    /** The panel, as the Examples window lists it: one of the {@code All<Example>} its page takes. */
    @Provides
    public Example interactExample(InteractNodes interact) {
        return interact.example();
    }
}
