package dev.vexelray.demo.calculator;

/**
 * What {@link CalculatorApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class CalculatorAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "calculator", "Calculator", 480, 640,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.vexelray.demo.calculator.Recipes recipes = new dev.vexelray.demo.calculator.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.vexelray.demo.calculator.Model model;
    private dev.vexelray.demo.calculator.Ui ui;
    private dev.vexelray.demo.calculator.SettingsWindow settingsWindow;
    private dev.vexelray.demo.calculator.PlotExplorer plotExplorer;
    private dev.vexelray.demo.calculator.Screen screen;
    private dev.vexelray.demo.calculator.ChangeMode changeMode;
    private dev.vexelray.demo.calculator.Evaluate evaluate;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.vexelray.demo", "calculator-vexel-demo", "0.2.0-SNAPSHOT",
                "2c8e2f4b5e2f4b9870433fd384878c694039e265",
                java.util.List.of(
                        "dev.supirvast:vast:0.2.4-SNAPSHOT@2daab7937d2fb61095f04767dd216f4fd7e890c9",
                        "dev.supirvast:vastir:0.2.4-SNAPSHOT@2daab7937d2fb61095f04767dd216f4fd7e890c9",
                        "dev.supirvast:vastir-ffi:0.2.4-SNAPSHOT@2daab7937d2fb61095f04767dd216f4fd7e890c9",
                        "dev.supirvast:vastir-tools:0.2.4-SNAPSHOT@2daab7937d2fb61095f04767dd216f4fd7e890c9",
                        "dev.supirvast:vastir-tools-windows:0.2.4-SNAPSHOT@2daab7937d2fb61095f04767dd216f4fd7e890c9",
                        "dev.supirvast:vastir-vulkan:0.2.4-SNAPSHOT@2daab7937d2fb61095f04767dd216f4fd7e890c9",
                        "dev.supirvast:vastir-vulkan-windows:0.2.4-SNAPSHOT@2daab7937d2fb61095f04767dd216f4fd7e890c9",
                        "dev.vexelray:vexelray-canvas:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-core:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-diagnostics:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-engine-api:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-engine-embedded:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-engine-vulkan-api:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-ir:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-os-api:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-os-windows:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-present-dxgi:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-shadelets:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-shader:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-text:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-vulkan:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray.framework:vexelray-framework-api:0.2.1-SNAPSHOT@5bbb48ebad1f61e3d18916e6d82a15c37a063a4a+dirty.b3d5b45d2259",
                        "dev.vexelray.framework:vexelray-framework-automation:0.2.1-SNAPSHOT@5bbb48ebad1f61e3d18916e6d82a15c37a063a4a+dirty.b3d5b45d2259",
                        "dev.vexelray.framework:vexelray-framework-core:0.2.1-SNAPSHOT@5bbb48ebad1f61e3d18916e6d82a15c37a063a4a+dirty.b3d5b45d2259",
                        "dev.vexelray.framework:vexelray-framework-shell:0.2.1-SNAPSHOT@5bbb48ebad1f61e3d18916e6d82a15c37a063a4a+dirty.b3d5b45d2259",
                        "dev.vexelray.gui:vexelray-gui-automation:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-automation-window:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-core:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-draw:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-icons:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-inspector-link:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-keymap:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-krono:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-nfd:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-nfd-api:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-nfd-windows:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-recorder:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-scroll:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-typeset:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
                        "dev.vexelray.gui:vexelray-gui-widget:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479+dirty.70655da60076",
                        "sibarum.atchung:atchung-core:1.5-SNAPSHOT@3c4fdb04d5b61ee6b9981eba1f00db656236cd7e",
                        "sibarum.atchung:atchung-probe:1.5-SNAPSHOT@3c4fdb04d5b61ee6b9981eba1f00db656236cd7e",
                        "sibarum.dxgi:dxgi-bridge:0.1.4-SNAPSHOT@884433ef550da582e828499acbd2efcdccaf3291",
                        "sibarum.intrabuf:intrabuf-runtime:0.1.4-SNAPSHOT@a233b58fb893c8a443d1584a32e4ff38f38c13d6",
                        "sibarum.kronometer:kronometer-anim:1.4-SNAPSHOT@2fae3934f2925775988696f6b6b21fdb06b51b15",
                        "sibarum.kronometer:kronometer-atchung:1.4-SNAPSHOT@2fae3934f2925775988696f6b6b21fdb06b51b15",
                        "sibarum.kronometer:kronometer-core:1.4-SNAPSHOT@2fae3934f2925775988696f6b6b21fdb06b51b15",
                        "sibarum.tactroller:tactroller-api:1.4-SNAPSHOT@b12cfe8cc77304de534b2102c0d3d7fa4b88d23e",
                        "sibarum.tactroller:tactroller-atchung:1.4-SNAPSHOT@b12cfe8cc77304de534b2102c0d3d7fa4b88d23e",
                        "sibarum.tactroller:tactroller-clipboard:1.4-SNAPSHOT@b12cfe8cc77304de534b2102c0d3d7fa4b88d23e",
                        "sibarum.tactroller:tactroller-clipboard-api:1.4-SNAPSHOT@b12cfe8cc77304de534b2102c0d3d7fa4b88d23e",
                        "sibarum.tactroller:tactroller-clipboard-windows:1.4-SNAPSHOT@b12cfe8cc77304de534b2102c0d3d7fa4b88d23e",
                        "sibarum.tactroller:tactroller-windows:1.4-SNAPSHOT@b12cfe8cc77304de534b2102c0d3d7fa4b88d23e"),
                "Calculator", "<built>",
                "https://github.com/sibarum/vexelray-dist/releases/download/calculator-v0.2.0-SNAPSHOT/THIRD-PARTY-NOTICES.txt",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.vexelray.demo.calculator-vexel-demo";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part job dev.vexelray.demo.calculator.ChangeMode lane=job\n"
            + "part job dev.vexelray.demo.calculator.Evaluate lane=job\n"
            + "part view dev.vexelray.demo.calculator.Screen lane=gui\n"
            + "hears dev.vexelray.demo.calculator.ChangeMode topic=dev.vexelray.demo.calculator.Messages.SetMode by=request\n"
            + "hears dev.vexelray.demo.calculator.Evaluate topic=dev.vexelray.demo.calculator.Messages.Enter by=request\n"
            + "hears dev.vexelray.demo.calculator.Screen#act topic=dev.vexelray.demo.calculator.Messages.Act by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.calculator.Screen#closed topic=dev.vexelray.framework.core.WindowClosed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.calculator.Screen#committed topic=dev.vexelray.gui.widget.Select.Committed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.calculator.Screen#entered topic=dev.vexelray.demo.calculator.Messages.Entered by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.calculator.Screen#modeSet topic=dev.vexelray.demo.calculator.Messages.ModeSet by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.calculator.Screen#modifiers topic=dev.vexelray.framework.core.Modifiers by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.calculator.Screen#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.calculator.Screen#segment topic=dev.vexelray.gui.widget.Segment.Changed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.calculator.Screen#submitted topic=dev.vexelray.gui.widget.TextField.Submitted by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.calculator.Screen#toggled topic=dev.vexelray.gui.widget.Button.Toggled by=mailbox capacity=64\n"
            + "sends dev.vexelray.demo.calculator.ChangeMode topic=dev.vexelray.demo.calculator.Messages.ModeSet\n"
            + "sends dev.vexelray.demo.calculator.Evaluate topic=dev.vexelray.demo.calculator.Messages.Entered\n"
            + "sends dev.vexelray.demo.calculator.Screen topic=dev.vexelray.demo.calculator.Messages.Act\n"
            + "sends dev.vexelray.demo.calculator.Screen topic=dev.vexelray.demo.calculator.Messages.Enter\n"
            + "sends dev.vexelray.demo.calculator.Screen topic=dev.vexelray.demo.calculator.Messages.SetMode\n"
            + "sends dev.vexelray.demo.calculator.Screen topic=dev.vexelray.framework.core.WindowCommand\n"
            + "topic dev.vexelray.demo.calculator.Messages.Act kind=" + (dev.vexelray.demo.calculator.Messages.Act.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.calculator.Messages.Act.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.calculator.Messages.Enter kind=" + (dev.vexelray.demo.calculator.Messages.Enter.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.calculator.Messages.Enter.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.calculator.Messages.Entered kind=" + (dev.vexelray.demo.calculator.Messages.Entered.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.calculator.Messages.Entered.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.calculator.Messages.ModeSet kind=" + (dev.vexelray.demo.calculator.Messages.ModeSet.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.calculator.Messages.ModeSet.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.calculator.Messages.SetMode kind=" + (dev.vexelray.demo.calculator.Messages.SetMode.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.calculator.Messages.SetMode.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Modifiers kind=" + (dev.vexelray.framework.core.Modifiers.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Modifiers.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowClosed kind=" + (dev.vexelray.framework.core.WindowClosed.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowClosed.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowCommand kind=" + (dev.vexelray.framework.core.WindowCommand.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowCommand.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Toggled kind=" + (dev.vexelray.gui.widget.Button.TOGGLED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.TOGGLED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Segment.Changed kind=" + (dev.vexelray.gui.widget.Segment.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Segment.CHANGED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Select.Committed kind=" + (dev.vexelray.gui.widget.Select.COMMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Select.COMMITTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Submitted kind=" + (dev.vexelray.gui.widget.TextField.SUBMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.SUBMITTED.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.vexelray.demo.calculator.Messages.Act.TOPIC,
                dev.vexelray.demo.calculator.Messages.Enter.TOPIC,
                dev.vexelray.demo.calculator.Messages.Entered.TOPIC,
                dev.vexelray.demo.calculator.Messages.ModeSet.TOPIC,
                dev.vexelray.demo.calculator.Messages.SetMode.TOPIC,
                dev.vexelray.framework.core.Modifiers.TOPIC,
                dev.vexelray.framework.core.WindowClosed.TOPIC,
                dev.vexelray.framework.core.WindowCommand.TOPIC,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.Button.TOGGLED,
                dev.vexelray.gui.widget.Segment.CHANGED,
                dev.vexelray.gui.widget.Select.COMMITTED,
                dev.vexelray.gui.widget.TextField.SUBMITTED);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new CalculatorAppWiring();
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of();
    }

    @Override
    public java.util.List<String> formerNames() {
        return java.util.List.of("calculator-vexel-demo");
    }

    @Override
    public String icon() {
        return "/calculator.ico";
    }

    /** The {@code driver} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.automation.Driver driver() {
        return driver;
    }

    /** The {@code look} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.shell.Appearance look() {
        return look;
    }

    /** The {@code model} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.calculator.Model model() {
        return model;
    }

    /** The {@code ui} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.calculator.Ui ui() {
        return ui;
    }

    /** The {@code settingsWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.calculator.SettingsWindow settingsWindow() {
        return settingsWindow;
    }

    /** The {@code plotExplorer} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.calculator.PlotExplorer plotExplorer() {
        return plotExplorer;
    }

    /** The {@code screen} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.calculator.Screen screen() {
        return screen;
    }

    /** The {@code changeMode} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.calculator.ChangeMode changeMode() {
        return changeMode;
    }

    /** The {@code evaluate} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.calculator.Evaluate evaluate() {
        return evaluate;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
        model = recipes.model();
        if (model == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.model", "Model", "Recipes.ui", "Recipes.settingsWindow", "Recipes.plotExplorer", "Screen", "ChangeMode", "Evaluate");
        }
        changeMode = new dev.vexelray.demo.calculator.ChangeMode(model);
        if (changeMode != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.calculator.ChangeMode", dev.vexelray.demo.calculator.Messages.SetMode.TOPIC, changeMode::run, dev.vexelray.demo.calculator.Messages.ModeSet.TOPIC);
        }
        evaluate = new dev.vexelray.demo.calculator.Evaluate(model);
        if (evaluate != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.calculator.Evaluate", dev.vexelray.demo.calculator.Messages.Enter.TOPIC, evaluate::run, dev.vexelray.demo.calculator.Messages.Entered.TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), model, shell.titleBar());
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "Screen");
        }
        settingsWindow = recipes.settingsWindow(shell.windows(), model);
        if (settingsWindow != null) {
            shell.disposer().register(settingsWindow);
        } else {
            dev.vexelray.framework.shell.Absences.provided("Recipes.settingsWindow", "SettingsWindow", "Screen");
        }
        plotExplorer = recipes.plotExplorer(shell.windows(), model);
        if (plotExplorer != null) {
            shell.disposer().register(plotExplorer);
        } else {
            dev.vexelray.framework.shell.Absences.provided("Recipes.plotExplorer", "PlotExplorer", "Screen");
        }
        screen = new dev.vexelray.demo.calculator.Screen(shell.gui(), shell.keymap(), model, ui, settingsWindow, plotExplorer, shell.senders().to(dev.vexelray.demo.calculator.Messages.Enter.TOPIC), shell.senders().to(dev.vexelray.demo.calculator.Messages.SetMode.TOPIC), shell.senders().to(dev.vexelray.demo.calculator.Messages.Act.TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC));
        if (screen != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#entered", dev.vexelray.demo.calculator.Messages.Entered.TOPIC, screen::entered, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#modeSet", dev.vexelray.demo.calculator.Messages.ModeSet.TOPIC, screen::modeSet, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#submitted", dev.vexelray.gui.widget.TextField.SUBMITTED, screen::submitted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#pressed", dev.vexelray.gui.widget.Button.PRESSED, screen::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#toggled", dev.vexelray.gui.widget.Button.TOGGLED, screen::toggled, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#segment", dev.vexelray.gui.widget.Segment.CHANGED, screen::segment, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#committed", dev.vexelray.gui.widget.Select.COMMITTED, screen::committed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#act", dev.vexelray.demo.calculator.Messages.Act.TOPIC, screen::act, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#modifiers", dev.vexelray.framework.core.Modifiers.TOPIC, screen::modifiers, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.calculator.Screen#closed", dev.vexelray.framework.core.WindowClosed.TOPIC, screen::closed, 64);
        }
    }

    @Override
    public void attach(dev.vexelray.framework.shell.Shell shell) {
        driver = automationStarter.driver(shell);
        if (driver != null) {
            shell.disposer().register(driver);
        } else {
            dev.vexelray.framework.shell.Absences.provided("AutomationStarter.driver", "Driver");
        }
    }
}
