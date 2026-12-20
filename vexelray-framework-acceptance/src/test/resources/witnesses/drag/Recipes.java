package ${packageName};

import dev.vexelray.runtime.api.Configuration;
import dev.vexelray.runtime.api.Provides;
import dev.vexelray.framework.shell.Appearance;
import dev.vexelray.gui.core.Gui;
import dev.vexelray.gui.core.layout.Length;
import dev.vexelray.gui.widget.TitleBar;

/** The drag witness's parts: the template's look and the tree. The drag is a flow, {@link Drags}. */
@Configuration(components = Counter.class)
final class Recipes {

    @Provides
    Appearance look() {
        return Appearance.of(Look.DARK, Length.rem(${className}.MIN_W_EM), Length.rem(${className}.MIN_H_EM));
    }

    @Provides
    Ui ui(Gui gui, TitleBar titleBar) {
        return new Ui(gui, titleBar);
    }
}
