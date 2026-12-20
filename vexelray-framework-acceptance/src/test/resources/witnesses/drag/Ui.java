package ${packageName};

import dev.vexelray.gui.core.Gui;
import dev.vexelray.gui.core.Node;
import dev.vexelray.gui.core.layout.LayoutEnums.AlignItems;
import dev.vexelray.gui.core.layout.LayoutEnums.Direction;
import dev.vexelray.gui.core.layout.LayoutEnums.Justify;
import dev.vexelray.gui.core.layout.Length;
import dev.vexelray.gui.core.style.Role;
import dev.vexelray.gui.widget.Slider;
import dev.vexelray.gui.widget.TitleBar;

/**
 * The tree for the drag witness: a slider, and two readouts the flow's view writes. It holds no state and hears
 * nothing; a drag of the slider is {@link Drags}' run, and {@link Shown} is told each move.
 */
final class Ui {

    final Node shown;
    final Node dropped;

    Ui(Gui gui, TitleBar titleBar) {
        Node heading = gui.text(${className}.TITLE).font(Type.UI).textSize(Type.HEADING)
                .textColor(gui.theme().color(Role.INK));
        Slider level = new Slider(gui, 0f).name(Landmarks.LEVEL);
        level.node().width(Length.rem(24));
        gui.landmark(Landmarks.LEVEL, level.node());
        shown = readout(gui, Landmarks.SHOWN, "shown none");
        dropped = readout(gui, Landmarks.DROPPED, "dropped none");

        Node card = gui.column()
                .width(Length.AUTO).height(Length.AUTO)
                .gap(Type.GAP)
                .padding(Type.WIDE, Type.WIDE)
                .corner(Type.CORNER)
                .background(gui.theme().color(Role.PANEL))
                .alignItems(AlignItems.CENTER)
                .children(heading, level.node(), shown, dropped);
        gui.landmark(Landmarks.CARD, card);

        Node body = gui.row()
                .width(Length.FILL).height(Length.grow(1f))
                .justify(Justify.CENTER)
                .alignItems(AlignItems.CENTER)
                .background(gui.theme().color(Role.PAGE))
                .children(card);

        gui.root().direction(Direction.COLUMN)
                .background(gui.theme().color(Role.PAGE))
                .children(titleBar.node(), body);
    }

    private static Node readout(Gui gui, String landmark, String text) {
        Node node = gui.text(text).font(Type.UI).textSize(Type.SMALL).textColor(gui.theme().color(Role.INK));
        gui.landmark(landmark, node);
        return node;
    }
}
