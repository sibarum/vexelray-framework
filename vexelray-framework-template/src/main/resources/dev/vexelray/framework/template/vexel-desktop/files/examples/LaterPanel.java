package ${packageName}.examples.later;

import ${packageName}.core.examples.later.LaterMessages.Reminders;
import ${packageName}.core.examples.later.LaterMessages.Settled;
import ${packageName}.examples.Example;
import ${packageName}.examples.ExamplesWindow;
import dev.vexelray.gui.widget.TextField;

/**
 * The <i>later</i> example's part of the Examples window, as its view sees it: what to show, and where each widget
 * is (its address), which the flows start on and wait for. {@link LaterNodes} is the part itself. An interface for
 * the reason {@code ExamplesWindow} gives.
 */
public interface LaterPanel {

    /** What a script may refer to, as {@code examples/<landmark>}. */
    String SEARCH = "later.search";
    String SEARCHED = "later.searched";
    String REMIND = "later.remind";
    String NEVER_MIND = "later.never-mind";
    String REMINDERS = "later.reminders";

    /** The addresses the flows start on and wait for: the window's tree, then the widget's name. */
    String AT = ExamplesWindow.KEY + ".";
    String SEARCH_AT = AT + SEARCH;
    String REMIND_AT = AT + REMIND;
    String NEVER_MIND_AT = AT + NEVER_MIND;

    /** This example as the Examples window lists and shows it. */
    Example example();

    /** The search field, which a test beside the wiring types into as a person would. */
    TextField searchField();

    /** What the readout {@code landmark} last said, or null before it said anything: for the example's window test. */
    String said(String landmark);

    /** The typing stopped, and this was searched for. */
    void searched(Settled settled);

    /** What the reminders are doing now. */
    void reminders(Reminders reminders);
}
