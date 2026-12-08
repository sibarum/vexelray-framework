package dev.vexelray.framework.api;

import dev.vexelray.runtime.api.Stability;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Calls this no-argument method once per frame, in the given {@link FrameStage}, before the tree is reconciled.
 *
 * <p><b>Refused in an application since 0.2</b> (T7.1, ROADMAP fork 4): no application code runs on the main thread,
 * and {@code vexelray-framework-processor} reports this annotation wherever it finds it, naming what replaces it: a
 * component hearing a {@code Timer}, a view told by messages, a widget's motion, or the frame contract. It is kept so
 * that refusal can name the replacement, rather than an application meeting a symbol that is simply gone. What follows
 * is what it did in 0.1.
 *
 * <p>Generated as a direct call from an array walked in stage order — no listener list, no iterator, no
 * megamorphic dispatch, and nothing allocated per frame. This is the difference that matters between a frame
 * hook and a Spring application event: an event published sixty times a second through a reflective multicaster
 * would be the most expensive thing in the loop.
 *
 * <p><b>The method must not throw.</b> A hook that throws is stopped for the rest of the run: reported once,
 * with its stack, and never called again, so whatever it kept up to date is stale from then on. That is containment
 * rather than permission. The loop is the application, and one hook failing no longer takes it down, but the hook
 * is still gone. Where the stack's own operations can fail transiently the hand-written edge already answers
 * this way — a failed input poll <i>"drops this frame's input rather than tears down the loop"</i> — and a
 * per-frame hook is the last place a stack trace does anyone any good, because it will arrive sixty times
 * before it is read.
 *
 * <p><b>No component's.</b> The frame is the main thread's, and no component enters it — a hook on a
 * {@link dev.vexelray.runtime.api.Component} would run on the main thread against state that belongs to the component's own. Publish to
 * the component instead.
 *
 * <p><b>Refused.</b> Since M4 the refusal is the GUI profile's ({@code vexelray-framework-profile}, on the
 * processor path through {@code vexelray-framework-processor}), and nothing generates a hook any more.
 *
 * @see FrameStage for why the stage is a named position rather than an integer priority
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.CLASS)
@Stability(Stability.Level.EXPERIMENTAL)
public @interface BeforeFrame {

    /** Which stage of the frame this runs in. {@link FrameStage#APP} unless there is a reason otherwise. */
    FrameStage value() default FrameStage.APP;
}
