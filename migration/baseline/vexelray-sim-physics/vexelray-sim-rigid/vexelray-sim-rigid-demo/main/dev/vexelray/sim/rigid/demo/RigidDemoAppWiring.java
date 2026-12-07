package dev.vexelray.sim.rigid.demo;

/**
 * What {@link RigidDemoApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class RigidDemoAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "rigid-sim", "Rigid experiments", 1280, 820,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.vexelray.sim.rigid.demo.Recipes recipes = new dev.vexelray.sim.rigid.demo.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.vexelray.sim.rigid.demo.Physics physics;
    private dev.vexelray.sim.rigid.demo.Screen screen;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.vexelray.sim", "vexelray-sim-rigid-demo", "0.1.4-SNAPSHOT",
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
                "Rigid Sim", "<built>",
                "https://github.com/sibarum/vexelray-dist/releases/download/rigid-sim-v0.1.4-SNAPSHOT/THIRD-PARTY-NOTICES.txt",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.vexelray.sim.vexelray-sim-rigid-demo";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component dev.vexelray.sim.rigid.demo.Physics lane=physics timer\n"
            + "part view dev.vexelray.sim.rigid.demo.Screen lane=gui\n"
            + "hears dev.vexelray.sim.rigid.demo.Physics#build topic=dev.vexelray.sim.rigid.demo.Messages.Build by=mailbox capacity=8\n"
            + "hears dev.vexelray.sim.rigid.demo.Physics#pace topic=dev.vexelray.sim.rigid.demo.Messages.Pace by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.rigid.demo.Physics#relax topic=dev.vexelray.sim.rigid.demo.Messages.Relax by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.rigid.demo.Physics#showing topic=dev.vexelray.sim.rigid.demo.Messages.Showing by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.rigid.demo.Physics#step topic=dev.vexelray.sim.rigid.demo.Messages.Next by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.rigid.demo.Screen#edited topic=dev.vexelray.gui.widget.Inspector.Edited by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.rigid.demo.Screen#opened topic=dev.vexelray.framework.core.WindowOpened by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.rigid.demo.Screen#press topic=dev.vexelray.sim.rigid.demo.Messages.Press by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.rigid.demo.Screen#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.rigid.demo.Screen#report topic=dev.vexelray.sim.rigid.demo.Messages.Report by=mailbox capacity=64\n"
            + "hears dev.vexelray.sim.rigid.demo.Screen#shown topic=dev.vexelray.sim.rigid.demo.Messages.Shown by=mailbox capacity=64\n"
            + "sends dev.vexelray.sim.rigid.demo.Physics topic=dev.vexelray.sim.rigid.demo.Messages.Report\n"
            + "sends dev.vexelray.sim.rigid.demo.Physics topic=dev.vexelray.sim.rigid.demo.Messages.Shown\n"
            + "sends dev.vexelray.sim.rigid.demo.Screen topic=dev.vexelray.gui.widget.Inspector.Values\n"
            + "sends dev.vexelray.sim.rigid.demo.Screen topic=dev.vexelray.sim.rigid.demo.Messages.Build\n"
            + "sends dev.vexelray.sim.rigid.demo.Screen topic=dev.vexelray.sim.rigid.demo.Messages.Pace\n"
            + "sends dev.vexelray.sim.rigid.demo.Screen topic=dev.vexelray.sim.rigid.demo.Messages.Press\n"
            + "sends dev.vexelray.sim.rigid.demo.Screen topic=dev.vexelray.sim.rigid.demo.Messages.Relax\n"
            + "sends dev.vexelray.sim.rigid.demo.Screen topic=dev.vexelray.sim.rigid.demo.Messages.Showing\n"
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Inspector.Edited kind=" + (dev.vexelray.gui.widget.Inspector.EDITED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Inspector.EDITED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Inspector.Values kind=" + (dev.vexelray.gui.widget.Inspector.VALUES.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Inspector.VALUES.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.rigid.demo.Messages.Build kind=" + (dev.vexelray.sim.rigid.demo.Messages.BUILD_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.rigid.demo.Messages.BUILD_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.rigid.demo.Messages.Next kind=" + (dev.vexelray.sim.rigid.demo.Messages.NEXT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.rigid.demo.Messages.NEXT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.rigid.demo.Messages.Pace kind=" + (dev.vexelray.sim.rigid.demo.Messages.PACE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.rigid.demo.Messages.PACE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.rigid.demo.Messages.Press kind=" + (dev.vexelray.sim.rigid.demo.Messages.PRESS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.rigid.demo.Messages.PRESS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.rigid.demo.Messages.Relax kind=" + (dev.vexelray.sim.rigid.demo.Messages.RELAX_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.rigid.demo.Messages.RELAX_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.rigid.demo.Messages.Report kind=" + (dev.vexelray.sim.rigid.demo.Messages.REPORT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.rigid.demo.Messages.REPORT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.rigid.demo.Messages.Showing kind=" + (dev.vexelray.sim.rigid.demo.Messages.SHOWING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.rigid.demo.Messages.SHOWING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.sim.rigid.demo.Messages.Shown kind=" + (dev.vexelray.sim.rigid.demo.Messages.SHOWN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.sim.rigid.demo.Messages.SHOWN_TOPIC.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.Inspector.EDITED,
                dev.vexelray.gui.widget.Inspector.VALUES,
                dev.vexelray.sim.rigid.demo.Messages.BUILD_TOPIC,
                dev.vexelray.sim.rigid.demo.Messages.NEXT_TOPIC,
                dev.vexelray.sim.rigid.demo.Messages.PACE_TOPIC,
                dev.vexelray.sim.rigid.demo.Messages.PRESS_TOPIC,
                dev.vexelray.sim.rigid.demo.Messages.RELAX_TOPIC,
                dev.vexelray.sim.rigid.demo.Messages.REPORT_TOPIC,
                dev.vexelray.sim.rigid.demo.Messages.SHOWING_TOPIC,
                dev.vexelray.sim.rigid.demo.Messages.SHOWN_TOPIC);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new RigidDemoAppWiring();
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
    public java.util.List<String> formerNames() {
        return java.util.List.of("vexelray-sim-rigid-demo");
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
    dev.vexelray.sim.rigid.demo.Physics physics() {
        return physics;
    }

    /** The {@code screen} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.sim.rigid.demo.Screen screen() {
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
        screen = new dev.vexelray.sim.rigid.demo.Screen(shell.gui(), shell.keymap(), shell.titleBar(), shell.senders().to(dev.vexelray.sim.rigid.demo.Messages.BUILD_TOPIC), shell.senders().to(dev.vexelray.sim.rigid.demo.Messages.RELAX_TOPIC), shell.senders().to(dev.vexelray.sim.rigid.demo.Messages.PACE_TOPIC), shell.senders().to(dev.vexelray.sim.rigid.demo.Messages.SHOWING_TOPIC), shell.senders().to(dev.vexelray.gui.widget.Inspector.VALUES), shell.senders().to(dev.vexelray.sim.rigid.demo.Messages.PRESS_TOPIC));
        if (screen != null) {
            shell.disposer().register(screen);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.rigid.demo.Screen#opened", dev.vexelray.framework.core.WindowOpened.TOPIC, screen::opened, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.rigid.demo.Screen#press", dev.vexelray.sim.rigid.demo.Messages.PRESS_TOPIC, screen::press, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.rigid.demo.Screen#pressed", dev.vexelray.gui.widget.Button.PRESSED, screen::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.rigid.demo.Screen#edited", dev.vexelray.gui.widget.Inspector.EDITED, screen::edited, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.rigid.demo.Screen#shown", dev.vexelray.sim.rigid.demo.Messages.SHOWN_TOPIC, screen::shown, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.sim.rigid.demo.Screen#report", dev.vexelray.sim.rigid.demo.Messages.REPORT_TOPIC, screen::report, 64);
            dev.vexelray.framework.shell.Views.draw(shell.gui(), (frame, out) -> dev.vexelray.sim.rigid.demo.Screen.draw(screen.scene, frame, out));
        }
    }

    @Override
    public void window(dev.vexelray.framework.shell.Shell shell) {
        physics = new dev.vexelray.sim.rigid.demo.Physics(shell.computeQueue(), shell.feeds(), shell.timer(), dev.vexelray.framework.shell.Inboxes.sender(shell, "dev.vexelray.sim.rigid.demo.Physics", "physics", dev.vexelray.sim.rigid.demo.Messages.SHOWN_TOPIC), dev.vexelray.framework.shell.Inboxes.sender(shell, "dev.vexelray.sim.rigid.demo.Physics", "physics", dev.vexelray.sim.rigid.demo.Messages.REPORT_TOPIC));
        if (physics != null) {
            shell.disposer().register(physics);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.rigid.demo.Physics", "physics", "dev.vexelray.sim.rigid.demo.Physics#build", dev.vexelray.sim.rigid.demo.Messages.BUILD_TOPIC, physics::build, 8);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.rigid.demo.Physics", "physics", "dev.vexelray.sim.rigid.demo.Physics#relax", dev.vexelray.sim.rigid.demo.Messages.RELAX_TOPIC, physics::relax, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.rigid.demo.Physics", "physics", "dev.vexelray.sim.rigid.demo.Physics#pace", dev.vexelray.sim.rigid.demo.Messages.PACE_TOPIC, physics::pace, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.rigid.demo.Physics", "physics", "dev.vexelray.sim.rigid.demo.Physics#showing", dev.vexelray.sim.rigid.demo.Messages.SHOWING_TOPIC, physics::showing, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.vexelray.sim.rigid.demo.Physics", "physics", "dev.vexelray.sim.rigid.demo.Physics#step", dev.vexelray.sim.rigid.demo.Messages.NEXT_TOPIC, physics::step, 64);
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
