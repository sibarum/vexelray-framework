/**
 * The window's half of the vocabulary an application is written in: {@link VexelApp}, {@link Draw},
 * {@link InWindow}, and the retired {@link BeforeFrame} with its {@link FrameStage}.
 *
 * <h2>Where the rest went</h2>
 *
 * <p>Since M4 (vexelray-framework's {@code docs/plans/runtime-migration.md}), the generic annotations — components,
 * configurations and providers, settings, subscriptions and lanes, jobs, sources and destinations, closers, the
 * main-thread mark and {@code @View} — are {@code vexelray-runtime-api}'s, in {@code dev.vexelray.runtime.api}, which
 * this module depends on, so a module that names only this one still reaches both. {@code RunMode} went with them:
 * a run mode is a {@code Launch} mode string, and a view's window is {@link InWindow}.
 *
 * <h2>Who reads it</h2>
 *
 * <p>{@code vexelray-framework-processor}, which since M4 is the runtime's processor and the GUI profile
 * ({@code vexelray-framework-profile}). The runtime's processor reads the generic annotations, turns every rule a
 * declaration or a component's delivery can decide into a compile error, and writes the {@code Wiring}; the profile
 * adds what is the window's: that a {@link VexelApp} is a GUI application, the Shell's roots and parts, the
 * {@link Draw} checks, and the rules on view code — view deliveries, handlers handed to the GUI, display functions,
 * the SPI seam and technique calls.
 *
 * <p><b>Nothing here is discovered.</b> The processor reads the elements of the compilation it was given, plus
 * types it resolves <em>by name</em>, such as the class literals in {@link VexelApp#starters()}. It never walks the
 * classpath looking for annotated types.
 *
 * <p><b>Retention is {@link java.lang.annotation.RetentionPolicy#CLASS}</b>: nothing reflects, so {@code RUNTIME}
 * would buy nothing, and {@code SOURCE} would erase an annotation on an element the processor resolved from a jar.
 */
package dev.vexelray.framework.api;
