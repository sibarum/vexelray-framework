package dev.vexelray.scheduler.app;

/**
 * What {@link SchedulerApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class SchedulerAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "vexelray-scheduler-app", "Scheduler", 1440, 900,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.vexelray.scheduler.app.Recipes recipes = new dev.vexelray.scheduler.app.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.vexelray.scheduler.app.Model model;
    private dev.vexelray.scheduler.app.Ui ui;
    private dev.vexelray.scheduler.app.Screen screen;
    private dev.vexelray.scheduler.app.Revise revise;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.vexelray.scheduler", "vexelray-scheduler-app", "0.1.0-SNAPSHOT",
                "30290b480b58be3ba49861506eedabd67255de9a+dirty.510c1e7843b8",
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
                "Scheduler", "<built>",
                "https://github.com/sibarum/vexelray-dist/releases/download/vexelray-scheduler-app-v0.1.0-SNAPSHOT/THIRD-PARTY-NOTICES.txt",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.vexelray.scheduler.vexelray-scheduler-app";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part job dev.vexelray.scheduler.app.Revise lane=job\n"
            + "part view dev.vexelray.scheduler.app.Screen lane=gui\n"
            + "hears dev.vexelray.scheduler.app.Revise topic=dev.vexelray.scheduler.app.Messages.Edit by=request\n"
            + "hears dev.vexelray.scheduler.app.Screen#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.scheduler.app.Screen#seen topic=dev.vexelray.scheduler.app.Messages.Seen by=mailbox capacity=64\n"
            + "hears dev.vexelray.scheduler.app.Screen#zoom topic=dev.vexelray.scheduler.app.Messages.Zoom by=mailbox capacity=64\n"
            + "sends dev.vexelray.scheduler.app.Revise topic=dev.vexelray.scheduler.app.Messages.Seen\n"
            + "sends dev.vexelray.scheduler.app.Screen topic=dev.vexelray.scheduler.app.Messages.Edit\n"
            + "sends dev.vexelray.scheduler.app.Screen topic=dev.vexelray.scheduler.app.Messages.Zoom\n"
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.scheduler.app.Messages.Edit kind=" + (dev.vexelray.scheduler.app.Messages.Edit.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.scheduler.app.Messages.Edit.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.scheduler.app.Messages.Seen kind=" + (dev.vexelray.scheduler.app.Messages.Seen.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.scheduler.app.Messages.Seen.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.scheduler.app.Messages.Zoom kind=" + (dev.vexelray.scheduler.app.Messages.Zoom.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.scheduler.app.Messages.Zoom.TOPIC.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.scheduler.app.Messages.Edit.TOPIC,
                dev.vexelray.scheduler.app.Messages.Seen.TOPIC,
                dev.vexelray.scheduler.app.Messages.Zoom.TOPIC);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new SchedulerAppWiring();
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of();
    }

    @Override
    public String icon() {
        return "/vexelray-scheduler-app.ico";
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
    dev.vexelray.scheduler.app.Model model() {
        return model;
    }

    /** The {@code ui} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.scheduler.app.Ui ui() {
        return ui;
    }

    /** The {@code screen} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.scheduler.app.Screen screen() {
        return screen;
    }

    /** The {@code revise} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.scheduler.app.Revise revise() {
        return revise;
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
            dev.vexelray.framework.shell.Absences.provided("Recipes.model", "Model", "Recipes.ui", "Revise");
        }
        revise = new dev.vexelray.scheduler.app.Revise(model);
        if (revise != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.scheduler.app.Revise", dev.vexelray.scheduler.app.Messages.Edit.TOPIC, revise::run, dev.vexelray.scheduler.app.Messages.Seen.TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), model, shell.titleBar());
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "Screen");
        }
        screen = new dev.vexelray.scheduler.app.Screen(shell.gui(), shell.keymap(), ui, shell.senders().to(dev.vexelray.scheduler.app.Messages.Edit.TOPIC), shell.senders().to(dev.vexelray.scheduler.app.Messages.Zoom.TOPIC));
        if (screen != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.scheduler.app.Screen#seen", dev.vexelray.scheduler.app.Messages.Seen.TOPIC, screen::seen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.scheduler.app.Screen#pressed", dev.vexelray.gui.widget.Button.PRESSED, screen::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.scheduler.app.Screen#zoom", dev.vexelray.scheduler.app.Messages.Zoom.TOPIC, screen::zoom, 64);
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
