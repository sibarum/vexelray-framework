package dev.vexelray.framework.shell;

import dev.vexelray.gui.core.Gui;
import sibarum.atchung.Subscriber;
import sibarum.atchung.Topic;
import dev.vexelray.framework.api.InWindow;

/**
 * What the generated wiring calls to give a {@code @View} its mailboxes: each {@code @Subscribe} method drained on
 * the GUI thread in each frame's widget tick, after input is dispatched and before layout ({@code docs/threading.md},
 * T7.4). An application does not call it.
 *
 * <p>The view's mailboxes are the frame's own queue, the one the widgets drain, so a view hears a widget's event in the
 * frame the input arrived and what it writes is drawn in that frame. On a state topic only the last write per key
 * since the last frame waits; on an edge every message, and one more than {@code capacity} is a fault naming the topic.
 */
public final class Views {

    private Views() {
    }

    /**
     * A mailbox for a view: {@code topic} delivered to {@code subscriber} on the GUI thread, in the widget tick.
     * The topic is the payload's own declared constant, the one the {@code @Subscribe} method's parameter names, so its
     * kind is the publisher's. {@code keys}, when any, are the keys of a state topic it is handed and the only ones.
     * {@code mailbox} is its name in the bus graph, {@code class#method}, which each delivery's {@code receive} row
     * says after the widgets' inbox, so a reader following a message's cause sees which view method it reached.
     */
    public static <T> void mailbox(Gui gui, String mailbox, Topic<T> topic, Subscriber<T> subscriber, int capacity,
                                   String... keys) {
        gui.mailbox(mailbox, topic, subscriber, capacity, keys.length == 0 ? null : java.util.Set.of(keys));
    }

    /**
     * {@link #mailbox(Gui, String, Topic, Subscriber, int, String...)} on the shell's main tree: the GUI profile's view
     * drainer, as the runtime's generator calls it, with the host where the old processor passed {@code shell.gui()}.
     */
    public static <T> void mailbox(Shell shell, String mailbox, Topic<T> topic, Subscriber<T> subscriber, int capacity,
                                   String... keys) {
        mailbox(shell.gui(), mailbox, topic, subscriber, capacity, keys);
    }

    /**
     * The inbox a flow whose every place is a view runs its coordinator on (vexelray-framework's
     * {@code docs/plans/flows-first.md}, P3): the main tree's own queue, the one its views' mailboxes are drained from.
     * The flow then hears what a widget published, takes its step and tells the view in the widget tick of the frame
     * the input arrived, and what the view writes is drawn in it; on a lane, each would be a frame late. Nothing of the
     * application's runs here but what is told on the view, which runs on its thread anyway: the coordinator is the
     * runtime's. The generated wiring calls it; an application does not.
     */
    public static sibarum.atchung.Inbox coordinator(Shell shell) {
        dev.vexelray.gui.core.spi.Seams seams = dev.vexelray.gui.core.spi.Seams.of(shell.gui());
        // A run there waits within a bound (a drag for its end), kept with the framework's timer as the logic lane's
        // are, and a default bound running out is the bug it is (atchung's chains plan, rulings 3, 7 and 14). Saying it
        // again for the next flow says the same.
        dev.vexelray.runtime.core.Timer timer = shell.timer();
        seams.keepBoundsWith(new sibarum.atchung.Alarm() {
            @Override
            public <T> Cancel after(java.time.Duration delay, sibarum.atchung.Topic<T> topic, T message) {
                return timer.after(delay, topic, message)::cancel;
            }
        }, CHAINS::warn);
        return seams.queue();
    }

    private static final sibarum.probe.Log CHAINS = sibarum.probe.Log.of("framework.chains");

    /**
     * A view's {@code @Draw} method, registered with the tree to be asked on every frame it draws (T7.6,
     * vexelray-gui's {@code docs/plans/frame-contract.md}). The generated {@code part} reads the view's state field and
     * calls the static method with it; the processor has checked the method's body, so this is the one place
     * application code is handed to the host's asking, and it is code the compiler has read.
     */
    public static void draw(Gui gui, dev.vexelray.gui.core.spi.Asked part) {
        dev.vexelray.gui.core.spi.Seams.of(gui).ask(part);
    }

    /**
     * The tree of the window a view names in {@code @View @InWindow(...)}: the one that asks its {@code @Draw}. The
     * window must be declared by the time the view is built, which it is when the view takes what the declaring recipe
     * returns; otherwise the start stops here, naming the windows there are.
     */
    public static Gui tree(Shell shell, String window) {
        return shell.windows().treeOf(window);
    }
}
