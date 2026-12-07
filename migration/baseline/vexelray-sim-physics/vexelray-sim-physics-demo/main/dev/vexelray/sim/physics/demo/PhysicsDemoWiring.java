package dev.vexelray.sim.physics.demo;

/**
 * What {@link PhysicsDemo} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class PhysicsDemoWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "physics-sim", "Physics experiments", 1280, 820,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.vexelray.sim.physics.demo.Recipes recipes = new dev.vexelray.sim.physics.demo.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.vexelray.sim.physics.demo.Physics physics;
    private dev.vexelray.sim.physics.demo.Screen screen;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.vexelray.sim", "vexelray-sim-physics-demo", "0.1.4-SNAPSHOT",
                "29b51915ab882b9419b8de699ea404e9c472c9b4",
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
                        "dev.vexelray:vexelray-surface:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
                        "dev.vexelray:vexelray-technique-sdf:0.2.1-SNAPSHOT@6e1d0eb9a3392c1b516bacdb9611d7386a6542a5",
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
                "Physics Sim", "<built>",
                "https://github.com/sibarum/vexelray-dist/releases/download/physics-sim-v0.1.4-SNAPSHOT/THIRD-PARTY-NOTICES.txt",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.vexelray.sim.vexelray-sim-physics-demo";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component dev.vexelray.sim.physics.demo.Physics lane=physics timer\n"
            + "part view dev.vexelray.sim.physics.demo.Screen lane=gui\n"
            + "hears dev.vexelray.sim.physics.demo.Physics#air topic=dev.vexelray.sim.physics.demo.Messages.Air by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Physics#clock topic=dev.vexelray.sim.physics.demo.Messages.Clock by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Physics#light topic=dev.vexelray.sim.physics.demo.Messages.Light by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Physics#push topic=dev.vexelray.sim.physics.demo.Messages.Push by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Physics#showing topic=dev.vexelray.sim.physics.demo.Messages.Showing by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Physics#start topic=dev.vexelray.sim.physics.demo.Messages.Start by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Physics#step topic=dev.vexelray.sim.physics.demo.Messages.Next by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Screen#edited topic=dev.vexelray.gui.widget.Inspector.Edited by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Screen#held topic=dev.vexelray.gui.core.input.Hold by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Screen#opened topic=dev.vexelray.framework.core.WindowOpened by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Screen#press topic=dev.vexelray.sim.physics.demo.Messages.Press by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Screen#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Screen#report topic=dev.vexelray.sim.physics.demo.Messages.Report by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.physics.demo.Screen#shown topic=dev.vexelray.sim.physics.demo.Messages.Shown by=mailbox capacity=64\n"
            + "sends dev.vexelray.sim.physics.demo.Physics topic=dev.vexelray.sim.physics.demo.Messages.Report\n"
            + "sends dev.vexelray.sim.physics.demo.Physics topic=dev.vexelray.sim.physics.demo.Messages.Shown\n"
            + "sends dev.vexelray.sim.physics.demo.Screen topic=dev.vexelray.gui.widget.Inspector.Values\n"
            + "sends dev.vexelray.sim.physics.demo.Screen topic=dev.vexelray.sim.physics.demo.Messages.Air\n"
            + "sends dev.vexelray.sim.physics.demo.Screen topic=dev.vexelray.sim.physics.demo.Messages.Clock\n"
            + "sends dev.vexelray.sim.physics.demo.Screen topic=dev.vexelray.sim.physics.demo.Messages.Light\n"
            + "sends dev.vexelray.sim.physics.demo.Screen topic=dev.vexelray.sim.physics.demo.Messages.Press\n"
            + "sends dev.vexelray.sim.physics.demo.Screen topic=dev.vexelray.sim.physics.demo.Messages.Push\n"
            + "sends dev.vexelray.sim.physics.demo.Screen topic=dev.vexelray.sim.physics.demo.Messages.Showing\n"
            + "sends dev.vexelray.sim.physics.demo.Screen topic=dev.vexelray.sim.physics.demo.Messages.Start\n"
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.core.input.Hold kind=" + (dev.vexelray.gui.core.input.Hold.HELD.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.core.input.Hold.HELD.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Inspector.Edited kind=" + (dev.vexelray.gui.widget.Inspector.EDITED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Inspector.EDITED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Inspector.Values kind=" + (dev.vexelray.gui.widget.Inspector.VALUES.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Inspector.VALUES.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Air kind=" + (dev.vexelray.sim.physics.demo.Messages.AIR_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.AIR_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Clock kind=" + (dev.vexelray.sim.physics.demo.Messages.CLOCK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.CLOCK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Light kind=" + (dev.vexelray.sim.physics.demo.Messages.LIGHT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.LIGHT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Next kind=" + (dev.vexelray.sim.physics.demo.Messages.NEXT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.NEXT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Press kind=" + (dev.vexelray.sim.physics.demo.Messages.PRESS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.PRESS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Push kind=" + (dev.vexelray.sim.physics.demo.Messages.PUSH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.PUSH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Report kind=" + (dev.vexelray.sim.physics.demo.Messages.REPORT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.REPORT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Showing kind=" + (dev.vexelray.sim.physics.demo.Messages.SHOWING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.SHOWING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Shown kind=" + (dev.vexelray.sim.physics.demo.Messages.SHOWN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.SHOWN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.physics.demo.Messages.Start kind=" + (dev.vexelray.sim.physics.demo.Messages.START_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.physics.demo.Messages.START_TOPIC.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.core.input.Hold.HELD,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.Inspector.EDITED,
                dev.vexelray.gui.widget.Inspector.VALUES,
                dev.vexelray.sim.physics.demo.Messages.AIR_TOPIC,
                dev.vexelray.sim.physics.demo.Messages.CLOCK_TOPIC,
                dev.vexelray.sim.physics.demo.Messages.LIGHT_TOPIC,
                dev.vexelray.sim.physics.demo.Messages.NEXT_TOPIC,
                dev.vexelray.sim.physics.demo.Messages.PRESS_TOPIC,
                dev.vexelray.sim.physics.demo.Messages.PUSH_TOPIC,
                dev.vexelray.sim.physics.demo.Messages.REPORT_TOPIC,
                dev.vexelray.sim.physics.demo.Messages.SHOWING_TOPIC,
                dev.vexelray.sim.physics.demo.Messages.SHOWN_TOPIC,
                dev.vexelray.sim.physics.demo.Messages.START_TOPIC);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new PhysicsDemoWiring();
    }

    @Override
    public boolean computeQueue() {
        return true;
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of();
    }

    @Override
    public String icon() {
        return "/physics-sim.ico";
    }

    /** The {@code driver} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.automation.Driver driver() {
        return driver;
    }

    /** The {@code look} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.shell.Appearance look() {
        return look;
    }

    /** The {@code physics} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.sim.physics.demo.Physics physics() {
        return physics;
    }

    /** The {@code screen} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.sim.physics.demo.Screen screen() {
        return screen;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        screen = new dev.vexelray.sim.physics.demo.Screen(shell.gui(), shell.keymap(), shell.titleBar(), shell.senders().to(dev.vexelray.sim.physics.demo.Messages.START_TOPIC), shell.senders().to(dev.vexelray.sim.physics.demo.Messages.CLOCK_TOPIC), shell.senders().to(dev.vexelray.sim.physics.demo.Messages.LIGHT_TOPIC), shell.senders().to(dev.vexelray.sim.physics.demo.Messages.PUSH_TOPIC), shell.senders().to(dev.vexelray.sim.physics.demo.Messages.AIR_TOPIC), shell.senders().to(dev.vexelray.sim.physics.demo.Messages.SHOWING_TOPIC), shell.senders().to(dev.vexelray.gui.widget.Inspector.VALUES), shell.senders().to(dev.vexelray.sim.physics.demo.Messages.PRESS_TOPIC));
        if (screen != null) {
            shell.disposer().register(screen);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.physics.demo.Screen#opened", dev.vexelray.framework.core.WindowOpened.TOPIC, screen::opened, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.physics.demo.Screen#press", dev.vexelray.sim.physics.demo.Messages.PRESS_TOPIC, screen::press, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.physics.demo.Screen#pressed", dev.vexelray.gui.widget.Button.PRESSED, screen::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.physics.demo.Screen#held", dev.vexelray.gui.core.input.Hold.HELD, screen::held, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.physics.demo.Screen#edited", dev.vexelray.gui.widget.Inspector.EDITED, screen::edited, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.physics.demo.Screen#shown", dev.vexelray.sim.physics.demo.Messages.SHOWN_TOPIC, screen::shown, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.physics.demo.Screen#report", dev.vexelray.sim.physics.demo.Messages.REPORT_TOPIC, screen::report, 64);
        }
    }

    @Override
    public void window(dev.vexelray.framework.shell.Shell shell) {
        physics = new dev.vexelray.sim.physics.demo.Physics(shell.computeQueue(), shell.feeds(), shell.timer(), dev.vexelray.framework.shell.Inboxes.sender(shell, "dev.vexelray.sim.physics.demo.Physics", "physics", dev.vexelray.sim.physics.demo.Messages.SHOWN_TOPIC), dev.vexelray.framework.shell.Inboxes.sender(shell, "dev.vexelray.sim.physics.demo.Physics", "physics", dev.vexelray.sim.physics.demo.Messages.REPORT_TOPIC));
        if (physics != null) {
            shell.disposer().register(physics);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.physics.demo.Physics", "physics", "dev.vexelray.sim.physics.demo.Physics#start", dev.vexelray.sim.physics.demo.Messages.START_TOPIC, physics::start, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.physics.demo.Physics", "physics", "dev.vexelray.sim.physics.demo.Physics#push", dev.vexelray.sim.physics.demo.Messages.PUSH_TOPIC, physics::push, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.physics.demo.Physics", "physics", "dev.vexelray.sim.physics.demo.Physics#air", dev.vexelray.sim.physics.demo.Messages.AIR_TOPIC, physics::air, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.physics.demo.Physics", "physics", "dev.vexelray.sim.physics.demo.Physics#light", dev.vexelray.sim.physics.demo.Messages.LIGHT_TOPIC, physics::light, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.physics.demo.Physics", "physics", "dev.vexelray.sim.physics.demo.Physics#clock", dev.vexelray.sim.physics.demo.Messages.CLOCK_TOPIC, physics::clock, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.physics.demo.Physics", "physics", "dev.vexelray.sim.physics.demo.Physics#step", dev.vexelray.sim.physics.demo.Messages.NEXT_TOPIC, physics::step, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.physics.demo.Physics", "physics", "dev.vexelray.sim.physics.demo.Physics#showing", dev.vexelray.sim.physics.demo.Messages.SHOWING_TOPIC, physics::showing, 64);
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
