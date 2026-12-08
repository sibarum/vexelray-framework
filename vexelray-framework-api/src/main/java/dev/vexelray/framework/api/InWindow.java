package dev.vexelray.framework.api;

import dev.vexelray.runtime.api.Stability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * The window a view's nodes are in, by the key it was declared with ({@code windows.named(...)}), for a view that is
 * not in the main window: {@code @View @InWindow("tools")}. The runtime's {@code @View} says nothing of windows, which
 * are the GUI's, so the GUI says it here (runtime-migration.md Q3); it replaces {@code View.window()}, which goes at
 * the switch (M4).
 *
 * <p>It says which window's tree asks the view's {@link Draw}: a tree draws only its own nodes and ignores any other's,
 * so a view of a second window asked by the main tree sets nothing anyone sees (Inspector FN-18). The wiring cannot
 * tell from the constructor, because a view takes the application's own window type (a {@code GraphWindow} holding the
 * {@code Window}), so the view says it.
 *
 * <p>Only the asked half moves. The view's {@code @Subscribe} methods are drained by the main window's widget tick
 * whatever this says, since the main window ticks while a second one is closed, and a closed window's mailbox would
 * fill. A key no window was declared with by the time the view is built stops the start, naming the keys there are:
 * keys are declared in recipe code, so the processor cannot check one.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.CLASS)
@Stability(Stability.Level.EXPERIMENTAL)
public @interface InWindow {

    /** The window's key; not empty, since the main window is what a view without this is in. */
    String value();
}
