package ${packageName}.examples.interact;

import ${packageName}.core.examples.interact.InteractMessages.Measured;
import ${packageName}.examples.Example;
import ${packageName}.examples.ExamplesWindow;
import dev.vexelray.gui.core.Gui;
import dev.vexelray.gui.core.Node;
import dev.vexelray.gui.core.layout.LayoutEnums.AlignItems;
import dev.vexelray.gui.core.layout.Length;
import dev.vexelray.gui.core.style.Role;
import dev.vexelray.gui.widget.Button;
import dev.vexelray.gui.widget.Slider;
import dev.vexelray.gui.widget.TextField;

import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

/**
 * The <i>interact</i> example's part of the Examples window: one widget, or row of them, for each kind of interaction
 * {@link Interactions} writes as a flow. It holds no state and hears nothing; {@link InteractView} says what to show.
 *
 * <p>Each widget is named, and its address is the window's tree and that name: the flows start on the address, so
 * the names here and the {@code …_AT} constants are the one place it is written.
 */
public final class InteractNodes {

    static final String QUESTION = "Interactions as flows: a drag, a search, a question, a row of its own";
    static final String ABOUT = "Nothing in this panel's view hears a widget. Each interaction is a flow in -gui's"
            + " examples/interact/Interactions.java, started by the widget it belongs to, by its address, and every"
            + " step it takes is named there: the drag is one run however many moves it has, the search restarts on"
            + " each keystroke and runs once the typing stops, the question waits for the first of two buttons, and"
            + " each row's run is its own. checks/interact.txt drives this window.";

    /** What a script may refer to, as {@code examples/<landmark>}: each widget's name, and each readout's. */
    public static final String LEVEL = "interact.level";
    public static final String DRAGGED = "interact.dragged";
    public static final String SEARCH = "interact.search";
    public static final String SEARCHED = "interact.searched";
    public static final String DELETE = "interact.delete";
    public static final String CONFIRM = "interact.confirm";
    public static final String KEEP = "interact.keep";
    public static final String ASKED = "interact.asked";
    public static final String ROW = "interact.row.";
    public static final String MEASURED = "interact.measured.";

    /** The addresses the flows start on: the window's tree, then the widget's name. */
    public static final String AT = ExamplesWindow.KEY + ".";
    public static final String LEVEL_AT = AT + LEVEL;
    public static final String SEARCH_AT = AT + SEARCH;
    public static final String DELETE_AT = AT + DELETE;
    public static final String CONFIRM_AT = AT + CONFIRM;
    public static final String KEEP_AT = AT + KEEP;
    /** Every row's button, a family under one stem: one run per row, keyed by the address. */
    public static final String ROWS_AT = AT + ROW + "*";

    /** What each row measures, by name: the folder it started in, and two that every Java runtime has. */
    static final List<String> FOLDERS = List.of("this folder", "the runtime's settings", "the runtime");

    private final Node dragged;
    private final Node searched;
    private final Button delete;
    private final Button confirm;
    private final Button keep;
    private final Node asked;
    private final List<Button> rows;
    private final List<Node> measured;
    private final Node node;
    private final TextField search;
    private final java.util.Map<String, String> said = new java.util.HashMap<>();

    InteractNodes(Gui gui) {
        Slider level = new Slider(gui, 0.5f).name(LEVEL);
        level.node().width(Length.rem(16));
        gui.landmark(LEVEL, level.node());
        dragged = note(gui, "Drag the slider: the whole drag is one run");
        gui.landmark(DRAGGED, dragged);

        search = new TextField(gui, "").name(SEARCH);
        search.node().width(Length.FILL).textSize(Length.rem(0.875f));
        gui.landmark(SEARCH, search.node());
        searched = note(gui, "Type above: it searches once you stop");
        gui.landmark(SEARCHED, searched);

        delete = new Button(gui, "Delete the draft").name(DELETE);
        gui.landmark(DELETE, delete.node());
        confirm = new Button(gui, "Delete it").name(CONFIRM).enabled(false);
        gui.landmark(CONFIRM, confirm.node());
        keep = new Button(gui, "Keep it").name(KEEP).enabled(false);
        gui.landmark(KEEP, keep.node());
        asked = note(gui, "The draft is here");
        gui.landmark(ASKED, asked);

        rows = new java.util.ArrayList<>();
        measured = new java.util.ArrayList<>();
        Node table = gui.column().width(Length.FILL).gap(Length.rem(0.4f)).alignItems(AlignItems.STRETCH);
        for (int i = 0; i < FOLDERS.size(); i++) {
            Button b = new Button(gui, "Measure " + FOLDERS.get(i)).name(ROW + i);
            gui.landmark(ROW + i, b.node());
            Node n = note(gui, "Not measured yet");
            gui.landmark(MEASURED + i, n);
            rows.add(b);
            measured.add(n);
            table.append(gui.row().gap(Length.rem(0.6f)).alignItems(AlignItems.CENTER).children(b.node(), n));
        }

        node = gui.column().width(Length.FILL).gap(Length.rem(1.5f)).alignItems(AlignItems.STRETCH).children(
                section(gui, "A drag the application follows", level.node(), dragged),
                section(gui, "Search as you type", search.node(), searched),
                section(gui, "Confirm or cancel", gui.row().gap(Length.rem(0.6f)).alignItems(AlignItems.CENTER)
                        .children(delete.node(), confirm.node(), keep.node()), asked),
                section(gui, "One run per row", table));
    }

    private static Node section(Gui gui, String heading, Node... body) {
        Node column = gui.column().width(Length.FILL).gap(Length.rem(0.6f)).alignItems(AlignItems.STRETCH);
        column.append(gui.text(heading).fontWeight(600).textColor(Role.INK));
        return column.append(body);
    }

    private static Node note(Gui gui, String text) {
        return gui.text(text).textSize(Length.rem(0.8125f)).textColor(Role.DIM).width(Length.FILL);
    }

    Example example() {
        return Example.of("interact", QUESTION, ABOUT, node);
    }

    // ------------------------------------------------------------------ what the view shows

    void dragging(int moves, double value) {
        say(dragged, DRAGGED, String.format(Locale.ROOT, "Dragging: %.2f, move %d of this run", value, moves));
    }

    void dropped(int moves, double value) {
        say(dragged, DRAGGED, String.format(Locale.ROOT, "Dropped at %.2f after %d %s, in one run", value, moves,
                moves == 1 ? "move" : "moves"));
    }

    void typing(int keystrokes) {
        say(searched, SEARCHED, "Typing… (" + keystrokes + (keystrokes == 1 ? " change" : " changes") + " so far)");
    }

    void searched(String text, int keystrokes) {
        say(searched, SEARCHED, text.isBlank() ? "Nothing to search for"
                : "Searched for \"" + text + "\", once, after " + keystrokes
                        + (keystrokes == 1 ? " change" : " changes"));
    }

    void asking(boolean open, String news) {
        delete.enabled(!open);
        confirm.enabled(open);
        keep.enabled(open);
        say(asked, ASKED, news);
    }

    void measuring(int row) {
        say(measured.get(row), MEASURED + row, "Measuring " + FOLDERS.get(row) + "…");
    }

    void measured(int row, Measured m) {
        say(measured.get(row), MEASURED + row, !m.found() ? "Could not read " + FOLDERS.get(row)
                : String.format(Locale.ROOT, "%,d files, %,d KB", m.files(), (m.bytes() + 1023) / 1024));
    }

    private void say(Node readout, String landmark, String text) {
        readout.text(text);
        said.put(landmark, text);
    }

    /** What the readout {@code landmark} last said, or null before it said anything: for the example's window test. */
    public String said(String landmark) {
        return said.get(landmark);
    }

    /** The search field, for the example's window test to type into. */
    public TextField searchField() {
        return search;
    }

    /** The folder row {@code row} measures. */
    static Path folder(int row) {
        Path java = Path.of(System.getProperty("java.home"));
        return row == 0 ? Path.of("").toAbsolutePath() : row == 1 ? java.resolve("conf") : java;
    }

    /** Which row an address names: the number after the stem, or -1. */
    static int row(Object address) {
        String a = String.valueOf(address);
        int stem = a.lastIndexOf(ROW);
        if (stem < 0) {
            return -1;
        }
        try {
            return Integer.parseInt(a.substring(stem + ROW.length()));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
