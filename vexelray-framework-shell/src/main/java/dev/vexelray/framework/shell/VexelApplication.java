package dev.vexelray.framework.shell;

import dev.vexelray.gui.widget.spi.WidgetSeams;
import dev.vexelray.diag.Diagnostics;
import dev.vexelray.framework.api.FrameStage;
import dev.vexelray.runtime.api.Stability;
import dev.vexelray.runtime.core.BuildInfo;
import dev.vexelray.runtime.core.Disposer;
import dev.vexelray.runtime.core.Faults;
import dev.vexelray.runtime.core.Launch;
import dev.vexelray.runtime.core.UncleanExits;
import dev.vexelray.runtime.host.Logs;
import dev.vexelray.runtime.host.Relaunch;
import dev.vexelray.runtime.host.StackCheck;
import dev.vexelray.framework.core.Phase;
import dev.vexelray.gui.core.Gui;
import dev.vexelray.gui.core.WindowControls;
import dev.vexelray.gui.core.WindowInstrument;
import dev.vexelray.runtime.home.AppHome;
import dev.vexelray.gui.core.app.GuiApp;
import dev.vexelray.runtime.home.Settings;
import dev.vexelray.gui.core.app.WindowMemory;
import dev.vexelray.gui.keymap.Keymap;
import dev.vexelray.gui.krono.KronoGui;
import dev.vexelray.gui.widget.Modals;
import dev.vexelray.gui.widget.TitleBar;
import dev.vexelray.gui.widget.WindowGrips;
import dev.vexelray.os.Icon;
import dev.vexelray.os.NativePlatform;
import dev.vexelray.os.NativeWindow;
import dev.vexelray.os.WindowConfig;


import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * Runs an application: the phases in order, the loop, and the shutdown.
 *
 * <p>This is the ~350 lines of {@code mainframe-template}'s {@code App.java} with the decisions taken. Read
 * that file beside this one — every block below corresponds to one there, and the comments that justified the
 * ordering have moved onto {@link Phase} and {@link FrameStage}, where they are attached to a type rather than
 * to one copy of a file.
 *
 * <p>Nothing here is reflective and nothing here is discovered. The only thing this class knows about an
 * application is its {@link Wiring} — a normal object, called through six direct method calls, one per phase.
 */
@Stability(Stability.Level.EXPERIMENTAL)
public final class VexelApplication {

    private static final sibarum.probe.Log LOG = sibarum.probe.Log.of("framework.app");

    /**
     * The key the main window is remembered under.
     *
     * <p>Named rather than spelled out at each use, for the reason the text editor gives about its own: each is
     * read from more than one place, and a literal that has to agree across call sites is a rename waiting to
     * orphan somebody's window.
     */
    private static final String MAIN = "main";

    /** The store in the application's home the person's chords are kept in: {@code keys.properties}. */
    private static final String KEYS_STORE = "keys";

    /** 5 Hz floor while focused: a missed wake is late, never lost. */
    private static final long IDLE_REFRESH_NANOS = 200_000_000L;

    /**
     * The ceiling: 60 Hz, or the display's rate where that is slower. A GUI has nothing to show faster, and following
     * a high-refresh display let a pointer sweep run a frame per mouse message.
     */
    private static final long MAX_FRAME_NANOS = 16_666_666L;

    /** Usage error. Distinct from 1 so a script can tell "you typed it wrong" from "it went wrong". */
    private static final int EXIT_USAGE = 2;
    /** A module of the application's own is not the one it was built with (StackCheck). */
    private static final int EXIT_STALE = 3;

    private VexelApplication() {
    }

    /**
     * Run {@code wiring} against {@code args}.
     *
     * <p>Returns when the loop ends and everything is closed. A usage error on the command line exits with
     * {@link #EXIT_USAGE} after printing the message and the usage line — deliberately not a stack trace,
     * which is what one of these applications currently produces for a misspelled flag.
     */
    public static void run(Wiring wiring, String[] args) {
        run(wiring, args, null);
    }

    /**
     * As {@link #run(Wiring, String[])}, with <b>every</b> window this application opens made by
     * {@code windows} — the main window, and every popup, named window and dialog after it. {@code null} is
     * the platform's own, which is what {@link #run(Wiring, String[])} passes.
     *
     * <p><b>Package-private: it exists for one test that cannot otherwise be written</b> ({@code WakeSeamsTest}),
     * and a test seam is not part of what an application sees. That test runs a real frame loop against windows
     * that are genuinely created and never shown, in order to ask the one question a hand-driven frame cannot —
     * <i>"after this click, does a frame arrive on its own?"</i> — and it takes over window creation to do it,
     * because a window is on screen from the instant the platform makes it. Without a seam here, the framework's
     * own wake wiring was the part of it no such test could reach: {@link Shell#wake} against
     * {@code krono.kron()::onWork}, and the two {@link Shell#deadline} calls, are unremarkable to write and
     * catastrophic to omit, and {@code -core}'s {@code PacingTest} can only prove them as arithmetic. The GUI's own
     * record is that five missing wakes shipped past a green suite.
     *
     * <p>The factory is handed straight to {@code GuiApp}, so its contract is that constructor's: called on the
     * main thread, in creation order, with the fully resolved config, and returning {@code null} is a bug. A
     * factory that adds nothing is an ordinary application, which is why the default is this method with
     * {@code null} rather than a second code path.
     */
    static void run(Wiring wiring, String[] args, Function<WindowConfig, NativeWindow> windows) {
        AppInfo info = wiring.app();
        // Before the bus exists, let alone anything publishing on it. See Faults for why the framework owns
        // this answer and why it is still a halt.
        Faults.install(wiring.info());
        String[] argv = osArguments(args);
        Launch launch = parseOrExit(argv, info);
        // First thing after the flags are known: the mode (an automation run is the loudest) and the level
        // come from them, and the probe decides once, at class load, from the mode.
        Logs.start(wiring.info(), launch, VexelApplication::redirectStandardError);
        // A restart waits for the process it replaces before opening anything: the settings that process saves on
        // the way out, and its window's placement, are this one's to read (Relaunch).
        Relaunch.awaitPredecessor(launch);

        Shell shell = new Shell(launch, info);
        shell.build(wiring.build());
        // Before anything from the stack runs: a part installed over the one this was built against fails only when the
        // code that differs first runs, so its cause is said here, where the crash's reader will find it (StackCheck).
        String stale = StackCheck.report(shell.build(), VexelApplication.class.getClassLoader());
        if (!stale.isEmpty()) {
            // A module of the application's own that is not the one it was built with: stopped here, named, rather than
            // left to quit in silence when the code between them first runs (Rasterware FN-31).
            sibarum.probe.Log.of("framework.stack").error(stale);
            sibarum.probe.Logging.flush();
            System.exit(EXIT_STALE);
            throw new IllegalStateException("unreachable: System.exit does not return");
        }
        shell.busGraph(wiring.busGraph());
        shell.topics(wiring.topics());
        shell.again(wiring.again());
        shell.arguments(java.util.Arrays.asList(argv));
        UncleanExits exits = unclean();
        try (shell) {
            Disposer disposer = shell.disposer();
            try {
                build(wiring, shell, disposer, info, launch, windows, exits);
            } catch (Throwable stopped) {
                said(info, stopped);
                throw stopped;
            }
            // The loop has ended. A restart the main window's close asked for starts now, before this process
            // closes, and waits for it to finish closing.
            shell.startRestart();
        }
        // Closed, and within the bound: a close the bound had to halt never gets here, and is offered as a crash.
        exits.closed();
    }

    /** What {@link #said} logged, so the uncaught handler does not log it a second time. */
    private static volatile Throwable reported;

    /**
     * Log what stopped the application, and flush, before anything is closed; the caller rethrows it.
     *
     * <p>Rasterware FN-31: a {@code NoSuchMethodError} from the first frame reached the uncaught handler only after the
     * try-with-resources had closed everything, the automation socket first, and a driver that sees its connection
     * drop stops the process: {@code ottermate --launch} did, the window quit 150 ms in, and neither the console nor
     * the file (flushed once a second) had a word of why. The shutdown bound that halts a close that hangs would lose it
     * the same way. So it is said here, while nothing has been closed, and the handler skips it on the way out.
     */
    private static void said(AppInfo info, Throwable stopped) {
        if (reported == null) {
            reported = stopped;
            Thread.UncaughtExceptionHandler handler = Thread.getDefaultUncaughtExceptionHandler();
            if (handler != null) {
                Thread.setDefaultUncaughtExceptionHandler((thread, thrown) -> {
                    if (thrown != reported) {
                        handler.uncaughtException(thread, thrown);
                    }
                });
            }
        }
        LOG.error("stopped: " + info.name() + ", on " + stopped, stopped);
        sibarum.probe.Logging.flush();
    }

    /**
     * Build {@code wiring} as far as {@link Phase#TREE} and hand back the {@link Shell} — no window, no input
     * backend, no window memory and no loop.
     *
     * <p><b>What this is for.</b> {@code Phase.TREE} carries the claim that the widget tree is buildable before
     * a window exists, and states the reason: <i>"A tree that cannot be built without a window could not be
     * captured headlessly."</i> Everything needed to act on that claim was already true — the theme is applied,
     * the clock is attached, the title bar is a working bar against {@code WindowControls.NONE} — and there was
     * no way to ask for it. So the one thing the phase exists to make possible was the one thing the framework
     * could not do.
     *
     * <p>Deliberately not a run mode. {@code RunMode}, until M4 made run modes {@code Launch}'s strings, recorded why the framework's own {@code CAPTURE} mode was
     * removed: {@code GuiApp.capture} is static, builds its own device, and so photographs a marched viewport
     * as the framework's placeholder texture — <i>"correct about the chrome and silently wrong about the
     * content"</i>. That has not stopped being true, which is why what comes back from here is a {@code Shell}
     * and not a PNG. An application that knows its own tree holds nothing device-backed can capture it and know
     * what it is getting; one that does not should reach for {@code WindowInstrument.screenshot()} instead.
     *
     * <p>The caller owns the shutdown, because the caller decides when it has finished with the tree:
     *
     * {@snippet :
     * Shell shell = VexelApplication.tree(new MyWiring(), args);
     * try {
     *     Color page = shell.gui().theme().color(Role.PAGE);
     *     GuiApp.capture(shell.gui(), W, H, page.r(), page.g(), page.b(), out);
     * } finally {
     *     shell.disposer().close();
     * }
     * }
     *
     * <p>No {@code WindowMemory} is built, so nothing reached from here can write a placement — which is what
     * the hand-written capture entry points each had to say for themselves in a comment.
     */
    public static Shell tree(Wiring wiring, String[] args) {
        AppInfo info = wiring.app();
        Faults.install(wiring.info());
        Launch launch = parseOrExit(osArguments(args), info);
        Logs.start(wiring.info(), launch, VexelApplication::redirectStandardError);
        Shell shell = new Shell(launch, info);
        shell.build(wiring.build());
        shell.busGraph(wiring.busGraph());
        shell.topics(wiring.topics());
        try {
            toTree(wiring, shell, shell.disposer(), info);
            FlowAddress.report(shell.flowAddresses(), shell);
            // Components run here too. A tree built headlessly is still a running application as far as its
            // model is concerned, and one whose picture comes from a component would otherwise be captured
            // before anything had composed it. There is no loop to wake, so their wakes stay unconnected --
            // see Shell.startComponents.
            shell.start();
        } catch (RuntimeException | Error e) {
            // The Gui and the clock are registered by the time most failures here can happen, and a caller
            // that never received the Shell has no way to close them.
            try {
                shell.disposer().close();
            } catch (RuntimeException | Error nested) {
                e.addSuppressed(nested);
            }
            throw e;
        }
        return shell;
    }

    /**
     * Run one frame of a tree built by {@link #tree}, on the calling thread, as the window's loop would: the clock
     * ticks to now, input is dispatched, the widgets' and the views' mailboxes are drained, and the tree is laid out at
     * the window's first size. For a headless test, which has no loop: a {@code @View} hears only in a frame, so a
     * test that waits for one to act steps frames while it waits, and the thread calling this is then the GUI thread,
     * as the loop's is.
     *
     * <p>A test that waits for something, or listens for what the application sends, wants {@link #frames} instead,
     * which runs these frames and hears and waits on the test's own thread.
     */
    public static void frame(Shell shell) {
        AppInfo info = shell.appInfo();
        // As the loop's CLOCK hook does, and in its place: before the logic's tick. Without it nothing on the timeline
        // ever runs, so a slide stays where it began and a flow's played step waits out its bound.
        shell.krono().tick();
        // In single-thread mode the frame runs the logic's tick, as the loop's APP hook does.
        shell.runLogicOnMain();
        dev.vexelray.gui.core.spi.Seams.of(shell.gui())
                .frame(info.width(), info.height(), dev.vexelray.gui.core.text.TextFaces.standard());
    }

    /**
     * <b>The frames of a tree built by {@link #tree}, run by a headless test on its own thread</b>: {@link Frames#step}
     * runs one, {@link Frames#hear} hears a topic in the frames it runs, and {@link Frames#until} runs them until
     * something holds, with a bound and a failure that says what never arrived. So a test hears and waits with no
     * thread, sleep or concurrent collection of its own (T7.3). The thread calling this is the GUI thread of the run
     * from here on. Closed with the tree.
     *
     * {@snippet :
     * Shell shell = VexelApplication.tree(new MyAppWiring(), new String[0]);
     * Frames frames = VexelApplication.frames(shell);
     * Heard<Saved> saved = frames.hear(Messages.SAVED_TOPIC);
     * shell.bus().publish(Messages.SAVE_TOPIC, new Save(file));
     * frames.untilHeard(saved, new Saved(file));
     * }
     *
     * <p>One per tree: it listens for the tree's wake, and a tree has one listener.
     */
    public static Frames frames(Shell shell) {
        return new Frames(shell);
    }

    private static Launch parseOrExit(String[] args, AppInfo info) {
        try {
            return Launch.parse(args, info.name(), info.settingKeys());
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println(Launch.usage(info.name(), info.settingKeys()));
            System.exit(EXIT_USAGE);
            throw new IllegalStateException("unreachable: System.exit does not return", e);
        }
    }

    /**
     * {@code args} as the OS holds them ({@link NativePlatform#arguments}): a native image on Windows hands
     * {@code main} its arguments decoded through the ANSI code page, so a path with {@code ’} in it would name
     * another file. Before parsing, so every application gets the real paths without asking. Without a platform
     * on the classpath, or if the platform cannot say, the arguments are taken as given.
     */
    private static String[] osArguments(String[] args) {
        try {
            return NativePlatform.current().arguments(args);
        } catch (RuntimeException e) {
            Diagnostics.dropped("VexelApplication.osArguments", "the arguments as the OS holds them",
                    e + "; parsed as main was given them");
            return args;
        }
    }

    /**
     * {@link Phase#CONFIG} through {@link Phase#TREE} — everything that does not need a window.
     *
     * <p>Split out so that {@link #tree} and {@link #run} cannot disagree about it. A capture that built its
     * tree by a second route would be a capture of a different application, and that is not hypothetical: the
     * text editor's hand-written {@code --capture} cleared to a literal {@code 0.06f, 0.07f, 0.09f} while the
     * entry point twenty lines below it read {@code Role.PAGE} off the theme, and only one of those two could
     * still have been right.
     */
    private static OwnWindows toTree(Wiring wiring, Shell shell, Disposer disposer, AppInfo info) {
        // ---- CONFIG: the settings store, and the look. Both are values; neither needs a Gui. -------------
        shell.phase(Phase.CONFIG);
        adoptFormerHome(info.name(), wiring.formerNames());
        shell.settings(Settings.open(info.name()));
        // The framework's own job, before the application's: an Open from any part is answered from the first tick.
        Links.serve(shell);
        wiring.config(shell);

        // ---- MODEL: what the application knows, before there is anything to draw it with. ----------------
        shell.phase(Phase.MODEL);
        wiring.model(shell);

        // ---- GUI: the look applied before the first widget, and the clock attached before it too. --------
        shell.phase(Phase.GUI);
        // On the application's bus, not a private one: a Gui made without it makes its own fabric, so nothing
        // published on one tree would be heard by the application. It owns no threads: its handlers run on the GUI
        // thread, in the frame (vexelray-gui 0.2, threading.md T1.1). See Shell.bus.
        Gui gui = disposer.register(new Gui(shell.bus(), Windows.MAIN));
        // The look the person chose in an earlier run, for an application with two: read before the first tree is
        // themed, so the run opens in it rather than switching to it in sight. See ThemeChoice.
        ThemeChoice themes = ThemeChoice.open(shell);
        shell.themes(themes);
        Appearance appearance = shell.appearance();
        // The theme and the zoom range, through the same call an application uses on the windows the framework
        // did not build -- so there is one definition of what an appearance means on a Gui rather than two that
        // have to be kept in agreement. Before the first widget, because a role resolves when a widget writes a
        // prop. The chords that move within the zoom range stay the application's: see Appearance.ZoomRange.
        appearance.applyTo(gui);
        if (themes != null) {
            themes.follow(gui);
        }
        // Not part of that call, because Gui.minSize is a floor for one tree's layout and not for the
        // application: the main window's answer is the wrong one for a tool window beside it.
        if (appearance.hasMinSize()) {
            gui.minSize(appearance.minWidth(), appearance.minHeight());
        }
        shell.gui(gui);
        // Every window's close is asked of each part that hears CloseRequested, in turn, and the answers are heard in
        // this tree's frame, on the main thread, where the close routes run.
        shell.closes(new Closes(shell.bus(), wiring.closeHearers(), gui));
        // Each Ask's answer goes back to the part that asked; the dialogs say when a choice goes to a part that hears none.
        shell.answerHearers(wiring.answerHearers());
        shell.flowAddresses(wiring.flowAddresses());
        // Registered after the Gui so it closes before it: the clock outlives the window but not the process.
        KronoGui krono = disposer.register(KronoGui.attach(gui));
        shell.krono(krono);
        // The bus joined to that clock, for each view's Timed<T>: a bound state's publish enters the timeline at the
        // next frame's drain (the runtime's bindings plan B3). Registered after the clock, so it closes first.
        sibarum.kronometer.atchung.KronBridge timeline = disposer.register(
                new sibarum.kronometer.atchung.KronBridge(krono.kron(), shell.bus()));
        timeline.drainOn(krono.frames());
        shell.timeline(timeline);
        // Colour, reveals, moves, arrivals and departures are each window's own, given when its Window is made below
        // (WindowMotion), so the main window and a named one move alike.
        // The chrome, built by the framework so that the strip its instruments live in means the same thing in
        // every window (automation.md 7). Against WindowControls.NONE for now -- a native window cannot
        // photograph itself, so only GuiApp can mint working controls, and they are handed down at ATTACH.
        // Everything about how it draws comes from the application's own theme, applied two lines above.
        if (appearance.drawsOwnFrame()) {
            shell.titleBar(new TitleBar(gui, WindowControls.NONE, info.title()));
        }
        // The chords, on the main window's tree, for the application to declare its commands on through TREE. Empty
        // and unsaved until ATTACH, which decides from what was declared whether the bars show its button.
        shell.keymap(new Keymap(gui));
        // The other windows, declared by name from here to the end of TREE. Each one's tree is built when it is
        // declared, beside this one and with no window; the windows themselves are claimed at ATTACH.
        shell.windows(new Windows(shell, new Window(NamedWindow.of(Windows.MAIN, info.title(), info.width(),
                info.height()), gui, appearance.drawsOwnFrame() ? shell.titleBar() : null, !wiring.startsHidden(),
                shell)));
        wiring.gui(shell);

        // ---- TREE: the widgets, the framework's title bar among them. No window needed. -------------------
        shell.phase(Phase.TREE);
        wiring.tree(shell);
        // The key-bindings window, once every action is declared, and only if one was. See KeyBindings.
        KeyBindings keys = KeyBindings.declare(shell);
        // The About window, which the mark on every title bar opens. Last in TREE, so it is declared after every
        // window of the application's, and an application that declared its own "about" keeps it. See About.
        // The icon it names is where its art pair is found.
        About about = About.declare(shell, info, shell.build(), wiring.getClass(), wiring.icon());
        // The resize controls, on every window and over what its views put in the root: last in TREE for both reasons.
        if (appearance.drawsOwnFrame()) {
            WindowGrips.install(gui, appearance.grips());
            for (Window w : shell.windows().declared()) {
                WindowGrips.install(w.gui(), appearance.grips());
            }
        }
        return new OwnWindows(about, keys);
    }

    /** The windows the framework declares for itself at the end of {@code TREE}; each null when there is none. */
    private record OwnWindows(About about, KeyBindings keys) {
    }

    private static void build(Wiring wiring, Shell shell, Disposer disposer, AppInfo info, Launch launch,
                              Function<WindowConfig, NativeWindow> windows, UncleanExits exits) {
        OwnWindows own = toTree(wiring, shell, disposer, info);
        About about = own.about();
        Gui gui = shell.gui();
        KronoGui krono = shell.krono();
        Appearance appearance = shell.appearance();

        // ---- WINDOW: the device and the window exist. Main-thread from here on. -------------------------
        shell.phase(Phase.WINDOW);
        // The framework's own, and not handed out: every window it opens is remembered through Windows, by name.
        WindowMemory memory = new WindowMemory(shell.settings());
        // The application's, if the wiring handed one back by TREE; the framework's, on tactroller, if not.
        InputBackend input = shell.openInput();
        // The mark goes on the process before the first window exists, so every window this application opens
        // is shown wearing it rather than corrected into it a frame later. See Mark for why the same mark is
        // then named on the window's own config as well. The application's if it named one, the
        // framework's if not: see Mark.
        installAppId(wiring.appId());
        Icon mark = Mark.of(wiring);
        installMark(mark);
        shell.windowMark(Mark.window(wiring, mark));
        installBackgroundMark(Mark.background(wiring));
        // Placement is read before the window exists, so the window is created where it was left rather than
        // appearing and then moving -- and clamped on the way, because the desk may have changed shape.
        WindowConfig main = mainWindow(memory, info, appearance, mark).hidden(wiring.startsHidden());
        // FrameworkShader rather than the core set, so the effects the framework's own widgets ask for are drawn; the
        // one for the application's fonts, whose atlas type decides its text source.
        GuiApp app = disposer.register(new GuiApp(main, windows,
                wiring.computeQueue() ? GuiApp.Compute.OWN_QUEUE : GuiApp.Compute.SHARED, shell.fonts(),
                FrameworkShader.of(shell.fonts())));
        shell.app(app);
        wiring.window(shell);

        // ---- ATTACH: everything that needed the handle. -------------------------------------------------
        shell.phase(Phase.ATTACH);
        input.attach(app.windowHandle());
        // The bridge and the pointer lock together: the lock has to be reconciled ahead of each frame's
        // snapshot, and one hook doing both in order is what keeps that from resting on registration order.
        // Until this call existed, Gui.onPointerLock had no listener anywhere on the stack, so every
        // dragLocksPointer declaration -- the designer's viewport among them -- was stated and never carried
        // out. See PointerLock.
        input.bridge(gui, shell.pointerLock());
        app.input(TactrollerInputBackend.perWindow(shell.pointerLock()));
        // Held rather than discarded once installed: a clipboard belongs to a Gui, so every other window is bound
        // too -- the named ones at their claim, below, and a Gui the application built itself through
        // Shell.clipboard. The application's, if the wiring handed one back by WINDOW.
        shell.openClipboard().installOn(gui);
        // The dialogs: Modals, for the questions, and the Dialogs every part was handed, below. Installed here, with
        // the window, because a dialog is a window parented to this one; a question asked earlier was held for it.
        //
        // Handed this application's appearance, and not for tidiness: Modals builds a Gui of its own, and a
        // fresh Gui is Theme.DARK, so a dialog installed without it draws dark inside a light application. It
        // is the same seam every other window we open goes through -- see Appearance.applyTo, which names this
        // as the case it was written for.
        //
        // And the bus: the dialogs' tree is on the application's, under a name of its own (Windows.DIALOGS), as every
        // window's is, so the Inspector and a recorded run see a dialog like any other tree. A tree's own topics are
        // named by it, and navigation is judged where it is published, so a hidden dialog tree collects nothing.
        // The look in force when each dialog is built, not the one at install: a person who chose the other look has
        // every later dialog in it too. Read from the shell, which a choice updates (ThemeChoice).
        Modals modals = disposer.register(Modals.install(app, shell.bus(), Windows.DIALOGS,
                dialog -> shell.appearance().applyTo(dialog)));
        // And the Dialogs every part was handed, unless the application handed back its own: from here on a
        // question goes to these, after whatever was asked while there was no window to ask it in.
        if (!shell.dialogsDecided()) {
            shell.frameworkDialogs(disposer.register(new NativeDialogs(app, modals, shell.beat())));
        }
        // A machine that cannot draw this application fifteen times a second is offered simplified graphics, through
        // whichever Dialogs the application asks with, and answered in the main window's frame. Always on, for the same
        // reason as the stall report below: a slow machine does not throw, it only reads as a bad application. See
        // SlowFrames for when, and what follows.
        app.slowFramesOffer(new SlowFramesPrompt(shell.ownAsks(), shell.gui()));
        // A run before this one did not close. Asked here, through the same dialogs, because this is the first moment
        // anything healthy can: the crash itself could draw nothing. Logged whether or not anyone is asked.
        offerBugReport(shell, info, exits);
        // The window exists at last, so the bar can be given controls that actually work and the instruments
        // that use them. Both in one place, because an instrument without real controls is the exact failure
        // automation.md 7 records: "every other window had a screenshot button that neither worked nor
        // complained". The mark too: the window wears it in the taskbar, and a drawn caption without it is the
        // one place the native frame showed it and ours did not. Here because its sizes are textures, and a
        // texture needs the device.
        //
        // The key button joins every bar's instruments once the application has declared a command, every action having been declared by
        // the end of TREE. The person's own chords are read here and not earlier, so a headless tree sees the
        // defaults, and from here every rebind is written as it happens (Keymap.persist). A store of its own,
        // because the settings store writes back everything it holds and would race the keymap's.
        Keymap keymap = shell.keymap();
        Appearance chrome = appearance;
        if (!keymap.actions().isEmpty()) {
            keymap.persist(AppHome.of(info.name()).settings(KEYS_STORE));
        }
        // The line opens the framework's own window (KeyBindings), declared at the end of TREE: it wears the mark and
        // this same app menu, and follows a choice of look.
        if (own.keys() != null) {
            List<WindowInstrument> tools = new ArrayList<>(chrome.instruments());
            tools.add(own.keys().instrument());
            chrome = chrome.instruments(tools);
        }
        // Light and Dark, for an application that declared both looks: a section of every bar's app menu, after the key
        // bindings, its own rule above it. See ThemeChoice for why the menu and not a button.
        if (shell.themes() != null) {
            List<WindowInstrument> tools = new ArrayList<>(chrome.instruments());
            tools.add(shell.themes().instrument());
            chrome = chrome.instruments(tools);
        }
        if (chrome.drawsOwnFrame()) {
            // The mark's drawing when it has one, sharp at every scale; else the icon's rasters, nearest the scale.
            dev.vexelray.gui.core.ImageSdg drawing = Mark.drawing(wiring);
            TitleBar bar = shell.titleBar().controls(app.controls()).instruments(chrome.instruments());
            if (drawing != null) {
                bar.icon(drawing);
            } else {
                bar.icon(app, mark);
            }
        }
        if (memory.maximized(MAIN)) {
            // Maximizing puts a window on screen, so one created hidden is maximized when it is first shown.
            if (wiring.startsHidden()) {
                shell.windows().main().maximizeWhenShown();
            } else {
                app.window().maximize();
            }
        }
        // Watched with its tree, so the UI zoom is remembered too: Ctrl+= is the same kind of decision as
        // dragging the window bigger, and losing it on quit is the same loss.
        memory.watch(MAIN, app.window(), gui);
        // Every other window the wiring declared, claimed by the framework rather than by a recipe that would have
        // had to take the GuiApp to do it: remembered under its name, wearing the window mark, commanded by its
        // own bar and bound to the clipboard. Before the wiring's ATTACH, so a part built there finds them claimed.
        // Wearing the same instruments as the main bar, the key button among them: a person rebinds from whichever window
        // they are in, and the editor it opens is the one window however many bars it is clicked on.
        shell.windows().claim(app, memory, shell.clipboard(), shell.windowMark(), chrome);
        // A window that stands on its own says whose it is in its lockup: the mark, then the name as a logo. In the
        // theme's type unless the application gave its own logo while building its tree, which is identity and so the
        // application's to give. A satellite (About, settings) wears the mark alone, which is its app menu, and its
        // title after it: it belongs to the main window, which already says the name, and the name before a title
        // like "About <name>" said it twice.
        if (chrome.drawsOwnFrame()) {
            String name = About.name(info, shell.build());
            List<TitleBar> bars = new ArrayList<>();
            bars.add(shell.titleBar());
            for (Window w : shell.windows().declared()) {
                if (!w.satellite()) {
                    bars.add(w.titleBar());
                }
            }
            for (TitleBar bar : bars) {
                if (bar.wordmark() == null) {
                    bar.wordmark(name);
                }
            }
        }
        // Every bar's app menu opens with About, as the native caption's icon opens the system menu. Here, once
        // every bar wears its mark, and with the logo uploaded, since its sizes are textures too.
        if (about != null) {
            about.attach(app, mark);
            String tip = "About " + About.name(info, shell.build());
            Runnable open = about.window()::show;
            WidgetSeams host = WidgetSeams.get();   // the host's door: opening About is the framework's own code
            host.onMark(shell.titleBar(), tip, open);
            for (Window w : shell.windows().declared()) {
                host.onMark(w.titleBar(), tip, open);
            }
        }

        // The frame, in stage order. See FrameStage for why input precedes the clock.
        shell.hooks()
                .add(FrameStage.INPUT, input::pump)
                .add(FrameStage.CLOCK, krono::tick)
                .add(FrameStage.SETTLE, memory::poll);
        // Single-thread mode (T1.7): the logic's tick runs here, after input is published and the clock has ticked,
        // before the frame drains the widgets' mailboxes, so what it writes is drawn in this frame. APP is the
        // framework's stage for exactly this, draining what arrived, and no application reaches it.
        if (shell.logicOnMain()) {
            shell.hooks().add(FrameStage.APP, shell::runLogicOnMain);
        }

        // The two deadlines the framework itself holds. An application's own are added by its wiring, which is
        // the point of the seam: the clock knows about animations, and it does not know that the window
        // placement is 700ms from being written.
        shell.deadline(() -> krono.kron().sleepTimeout().nanos());
        shell.deadline(memory::nanosUntilSettle);

        // And the clock's wake, without which the parking below is a hang rather than a saving: a timeline's tick is
        // not OS input, so it has to nudge the message queue. A tree's own wake is GuiApp's: it wires every tree it
        // presents (wireAllWakes, each iteration), so a second wiring here would only say the same thing again.
        shell.wake(krono.kron()::onWork);

        wiring.attach(shell);
        // Every window is declared and every part built, so an address that reaches nothing is said now.
        FlowAddress.report(shell.flowAddresses(), shell);

        // ---- RUN ----------------------------------------------------------------------------------------
        shell.phase(Phase.RUN);
        // Before the seal, because the seal is what freezes the walk this measures. Always on: the failure it
        // names does not throw and writes nothing to a log -- the window simply stops, which reads as "the
        // application is slow" and sends nobody to the right file. See Stalls for what it deliberately is not.
        shell.hooks().onOverrun(Stalls.thresholdNanos(), Stalls::stalled);
        // A hook that throws is stopped and reported rather than taking the loop -- and the application, and
        // whatever the user had not saved -- down with it. See FrameHooks.run for the ruling and why.
        shell.hooks().onFailure(HookFailures::failed);
        shell.hooks().seal();
        shell.pacing().seal();
        // The logic lane starts here and not in a constructor: a mailbox must not be delivered to before its
        // publishers exist, and the wiring has only just finished making them. Its wake is connected on the way, so
        // a tick that delivered nudges the loop without the wiring saying so. See Logic, which the generated wiring
        // reaches through Inboxes.
        shell.start();

        if (Launch.SESSION.equals(launch.mode())) {
            // Render on demand: park until something says a frame is due. Through the shell, which tells the main
            // thread's beat the loop is parking, so the watchdog takes a quiet window for idle and not for a wedge.
            app.pacing(shell::nanosUntilNextFrame)
                    .idleRefresh(IDLE_REFRESH_NANOS)
                    .maxFrameRateToDisplay(MAX_FRAME_NANOS);
        }
        // A fixed-frame run deliberately does none of the above: it is a script's mode, and parking to save
        // power in a run that exists to finish as fast as it can would only make it take longer.
        try {
            LOG.info("running: {} ({})", info.name(), launch.mode());
            // The frame hook beats before the stages run, which is what the watchdog watches the main thread by.
            shell.loopStarting(app);
            app.run(gui, launch.frames(), shell::frame);
            LOG.info("stopped: {}", info.name());
        } finally {
            // Teardown from here, which the shutdown bound watches, not the main thread's.
            shell.loopEnded();
            try {
                // The main window's close listeners: the loop is over, and nothing is closed yet.
                shell.windows().ended();
            } finally {
                // The debounce has no next frame to fire on once the loop is over, so the last move of the
                // session is written here or not at all.
                memory.save();
            }
        }
    }

    /** The main window's config: where it was left, how it is decorated, and the mark it wears. */
    private static WindowConfig mainWindow(WindowMemory memory, AppInfo info, Appearance appearance, Icon mark) {
        WindowConfig config = memory.config(MAIN, info.title(), info.width(), info.height())
                .decorations(appearance.decorations()).snaps(appearance.snaps());
        // Named on the window as well as on the process. Redundant for exactly as long as this application is
        // the process; see Mark for the arrangement where it stops being.
        return mark == null ? config : config.icon(mark);
    }

    /**
     * Put the application's mark on the process, for every window it opens.
     *
     * <p>Not fatal. A mark that cannot be set costs the application its icon and nothing else, and a window
     * under the OS default is still a window — so this reports and carries on rather than taking the process
     * down on the way up.
     */
    /**
     * This run's marker, and the earlier runs that left one: from here a run that is not closed has crashed, been halted
     * or been killed, and the next start offers a bug report for it (UncleanExits, BugReportPrompt). After the
     * stale-module check, whose exit says everything a report would.
     *
     * <p><b>Only in a run somebody would be asked in.</b> An automation run ends by its driver killing it ({@code ottermate
     * --launch} does, process tree and all), so its marker would be offered to the next person to open the application
     * as a crash of theirs. A driven run neither writes one nor claims one: a person's crash waits for the person.
     *
     * <p><b>A stop the person asked for is a close.</b> Ctrl+C, a closed console and a logoff run the shutdown hooks,
     * which take the marker away, unless an exception stopped the run ({@link #said}). A halt, a native fault and a kill
     * run no hooks, and stay.
     */
    private static UncleanExits unclean() {
        sibarum.probe.LogConfig config = sibarum.probe.Logging.config();
        if (!BugReportPrompt.asks(config.mode())) {
            return UncleanExits.NONE;
        }
        UncleanExits exits = UncleanExits.begin(config);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (reported == null) {
                exits.closed();
            }
        }, "vexel-unclean-exit"));
        return exits;
    }

    /** Say that earlier runs did not close, and offer a report for them. */
    private static void offerBugReport(Shell shell, AppInfo info, UncleanExits exits) {
        if (exits.ended().isEmpty()) {
            return;
        }
        sibarum.probe.LogConfig config = sibarum.probe.Logging.config();
        for (UncleanExits.Ended e : exits.ended()) {
            LOG.warn("an earlier run, process {} started {}, did not close: it crashed, was halted or was killed; its"
                    + " records are earlier in {}, and a bug report is offered", e.pid(), e.started(),
                    config.logFile());
        }
        BuildInfo build = shell.build();
        String name = About.name(info, build);
        String issues = build.issues().getOrDefault(build.group() + ":" + build.artifact(), "");
        new BugReportPrompt(shell, new BugReportPrompt.Contents(info.name(), name,
                About.summary(name, build), issues, config.mode().name(), config.logFile(), exits.ended())).offer();
    }

    /**
     * Point native standard error at {@code file} through the platform, when the process has none, and say whether it
     * did: what the runtime's {@link Logs} asks of a host, since naming an OS binding is the GUI's to do (D13).
     */
    private static boolean redirectStandardError(java.nio.file.Path file) {
        return NativePlatform.current().redirectStandardError(file);
    }

    private static void installMark(Icon icon) {
        if (icon == null) {
            return;
        }
        try {
            NativePlatform.current().setApplicationIcon(icon);
        } catch (RuntimeException e) {
            Diagnostics.dropped("VexelApplication.installMark", "the application's icon",
                    e + "; its windows wear the OS default instead");
        }
    }

    /**
     * After a rename, what the application kept under a former name becomes its own: the first former name with a
     * settings directory moves to the current name's, before anything opens it, and only while the current one does
     * not exist. Not fatal: a directory that cannot be moved costs the user their settings, reported, and nothing else.
     */
    private static void adoptFormerHome(String name, List<String> formerNames) {
        AppHome home = AppHome.of(name);
        for (String former : formerNames) {
            try {
                if (home.adopt(former)) {
                    LOG.info("renamed: the settings of {} are now {}'s ({})", former, name, home.dir());
                    return;
                }
            } catch (RuntimeException e) {
                Diagnostics.dropped("VexelApplication.adoptFormerHome", "the settings kept under " + former,
                        e + "; " + name + " starts with its own");
                return;
            }
        }
    }

    /**
     * Name the process's windows after the application, so the desktop shows them under its desktop entry and icon.
     * Before the first window, since a desktop decides whose a window is when it appears. Not fatal, for the reason
     * {@link #installMark} is not.
     */
    private static void installAppId(String id) {
        if (id == null) {
            return;
        }
        try {
            NativePlatform.current().setApplicationId(id);
        } catch (RuntimeException e) {
            Diagnostics.dropped("VexelApplication.installAppId", "the application id",
                    e + "; the desktop cannot match its windows to its desktop entry");
        }
    }

    /**
     * Put the application's background mark on the process: what a hidden window wears, and a background run's
     * notification-area icon while every window is hidden. Not fatal, for the reason {@link #installMark} is not.
     */
    private static void installBackgroundMark(Icon icon) {
        if (icon == null) {
            return;
        }
        try {
            NativePlatform.current().setBackgroundIcon(icon);
        } catch (RuntimeException e) {
            Diagnostics.dropped("VexelApplication.installBackgroundMark", "the application's background icon",
                    e + "; a hidden window keeps its own mark instead");
        }
    }
}
