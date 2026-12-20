package ${packageName};

/** Every name the drag witness's driver writes down. */
final class Landmarks {

    static final String CARD = "card";

    /** The slider a person drags, and its address in the main window's tree, which the flow starts on. */
    static final String LEVEL = "level";
    static final String LEVEL_AT = "main.level";

    /** What the view was told: the value of the last move, and how many moves the drag had when it was dropped. */
    static final String SHOWN = "shown";
    static final String DROPPED = "dropped";

    private Landmarks() {
    }
}
