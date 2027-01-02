package dev.vexelray.framework.shell;

import dev.vexelray.gui.core.spi.Seams;
import dev.vexelray.runtime.api.Stability;
import sibarum.probe.Log;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * An address in one of the application's windows that a flow listens on, {@code "<window>.<widget>"}: what it starts
 * on, or waits for. The generated wiring lists them ({@link Wiring#flowAddresses}), because an address is a string that
 * no compiler compares with the widgets: misspell one, or rename its widget, and the control does nothing, silently.
 *
 * <p><b>Two mistakes, said differently.</b> Every window is declared by the end of {@code TREE}, so an address in none of
 * them can never be reached: that is a warning. A widget may be made at any time, so one that is not there yet is
 * only said, at {@code INFO}, which a developer's console shows and a packaged application's does not. A family,
 * {@code "main.buffer.*"}, is checked for its window alone: its widgets come and go, and having none is ordinary.
 *
 * <p><b>And a third: a widget that is there and never says that.</b> A chip says {@code Button.Toggled} and no
 * {@code Button.Pressed}, so a flow on its press is as dead as one on no widget. The widget says which messages it never
 * sends ({@link Seams#neverSays(String, java.util.Map)}), and a flow waiting for one is a warning with the widget's reason.
 *
 * <p>A headless test asks the same of the tree as it then is, with {@link Frames#unanswered}.
 *
 * @param flow    the flow, as its class and method: {@code "NavigatorFlows.goingUp"}
 * @param message what it hears there: {@code "Button.Pressed"}
 * @param address the address, as the flow writes it
 */
@Stability(Stability.Level.EXPERIMENTAL)
public record FlowAddress(String flow, String message, String address) {

    private static final Log LOG = Log.of("framework.shell");

    /** What ends an address that names a family. */
    private static final String FAMILY = ".*";

    /** The window it names: what comes before its first dot. */
    String window() {
        int dot = address.indexOf('.');
        return dot < 0 ? address : address.substring(0, dot);
    }

    private String widget() {
        return address.substring(Math.min(address.length(), window().length() + 1));
    }

    /** Why the widget at this address in {@code w} never says this message, or null when it may. */
    private String never(Window w) {
        for (Map.Entry<Class<?>, String> e : Seams.of(w.gui()).neverSays(widget()).entrySet()) {
            String name = e.getKey().getName().replace('$', '.');
            if (name.endsWith("." + message)) {
                return e.getValue();
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return flow + " hears " + message + " at '" + address + "'";
    }

    /**
     * Those of {@code all} that nothing in {@code shell}'s windows answers to now, in the order given. One whose widget
     * is there and never says that is a warning too, which has the reason.
     */
    static List<FlowAddress> unanswered(List<FlowAddress> all, Shell shell) {
        List<FlowAddress> out = new ArrayList<>();
        for (FlowAddress a : all) {
            Window w = shell.windows().find(a.window());
            if (w == null) {
                out.add(a);
            } else if (!a.address.endsWith(FAMILY)) {
                String never = a.never(w);
                if (never != null) {
                    LOG.warn("{}, and never will: '{}' {}", a, a.address, never);
                    out.add(a);
                } else if (!Seams.of(w.gui()).named().contains(a.widget())) {
                    out.add(a);
                }
            }
        }
        return out;
    }

    /**
     * Say those of {@code all} that nothing answers to: a warning for each in no window, and one line a window for the
     * widgets it has not got yet. Once, at startup, when every window is declared.
     */
    static void report(List<FlowAddress> all, Shell shell) {
        Map<Window, Map<String, Set<String>>> absent = new LinkedHashMap<>();
        for (FlowAddress a : unanswered(all, shell)) {
            Window w = shell.windows().find(a.window());
            if (w == null) {
                LOG.warn("{}, and no window is called '{}', so it never will: the windows are {}", a, a.window(),
                        shell.windows().keys());
            } else if (a.never(w) == null) {
                absent.computeIfAbsent(w, k -> new TreeMap<>()).computeIfAbsent(a.widget(), k -> new TreeSet<>())
                        .add(a.flow);
            }
        }
        absent.forEach((w, widgets) -> LOG.info("flows listen in '{}' for what it has nothing called yet, and hear "
                + "nothing until it does: {}. It has {}", w.key(), widgets, new TreeSet<>(Seams.of(w.gui()).named())));
    }
}
