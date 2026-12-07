package dev.vexelray.demo.cruncher;

/**
 * What {@link CruncherApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class CruncherAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "vexelray-cruncher", "Cruncher", 1180, 720,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.vexelray.demo.cruncher.Recipes recipes = new dev.vexelray.demo.cruncher.Recipes();
    private final dev.vexelray.demo.cruncher.examples.Examples examples2 = new dev.vexelray.demo.cruncher.examples.Examples();
    private final dev.vexelray.demo.cruncher.examples.later.LaterParts laterParts = new dev.vexelray.demo.cruncher.examples.later.LaterParts();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.vexelray.demo.cruncher.Ui ui;
    private dev.vexelray.demo.cruncher.examples.ExamplesWindow examples;
    private dev.vexelray.demo.cruncher.examples.ExamplesList page;
    private dev.vexelray.demo.cruncher.examples.later.LaterPanel later;
    private dev.vexelray.demo.cruncher.examples.Example laterExample;
    private dev.vexelray.demo.cruncher.core.Pipeline pipeline;
    private dev.vexelray.demo.cruncher.View view;
    private dev.vexelray.demo.cruncher.examples.ExamplesView examplesView;
    private dev.vexelray.demo.cruncher.examples.later.LaterView laterView;
    private dev.vexelray.demo.cruncher.core.examples.later.Later later2;
    private dev.vexelray.demo.cruncher.core.Sampling sampling;
    private dev.vexelray.demo.cruncher.core.Evaluating evaluating;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.vexelray.demo", "vexelray-cruncher-gui", "0.2.1-SNAPSHOT",
                "3ceb08456b24ab532b43e5d0d406d93c4e56fffc",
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
                        "dev.vexelray.demo:vexelray-cruncher-core:0.2.1-SNAPSHOT@3ceb08456b24ab532b43e5d0d406d93c4e56fffc",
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
                        "dev.vexelray.gui:vexelray-gui-plot:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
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
                "vexelray-cruncher-gui", "<built>",
                "",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.vexelray.demo.vexelray-cruncher-gui";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component dev.vexelray.demo.cruncher.core.Pipeline lane=logic\n"
            + "part component dev.vexelray.demo.cruncher.core.examples.later.Later lane=logic\n"
            + "part job dev.vexelray.demo.cruncher.core.Evaluating lane=job\n"
            + "part job dev.vexelray.demo.cruncher.core.Sampling lane=job\n"
            + "part view dev.vexelray.demo.cruncher.View lane=gui\n"
            + "part view dev.vexelray.demo.cruncher.examples.ExamplesView lane=gui\n"
            + "part view dev.vexelray.demo.cruncher.examples.later.LaterView lane=gui\n"
            + "hears dev.vexelray.demo.cruncher.View#board topic=dev.vexelray.demo.cruncher.core.Messages.Board by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.cruncher.View#intent topic=dev.vexelray.demo.cruncher.Intent by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.cruncher.View#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.cruncher.View#toggled topic=dev.vexelray.gui.widget.Toggle.Changed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.cruncher.View#typed topic=dev.vexelray.gui.widget.TextField.Changed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.cruncher.core.Evaluating topic=dev.vexelray.demo.cruncher.core.Messages.Evaluate by=request\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Add by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Disconnect by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Edit by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Evaluated by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Feed by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Focus by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.InsertBetween by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Rewire by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Sampled by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.ShowPreview by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Step by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Unfocus by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Zoom by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.framework.core.WindowOpened by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.Sampling topic=dev.vexelray.demo.cruncher.core.Messages.Sample by=request\n"
            + "hears dev.vexelray.demo.cruncher.core.examples.later.Later topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.NeverMind by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.examples.later.Later topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.RemindMe by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.core.examples.later.Later topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.Typed by=inbox\n"
            + "hears dev.vexelray.demo.cruncher.examples.ExamplesView#chosen topic=dev.vexelray.gui.widget.ListView.Selected by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.cruncher.examples.later.LaterView#changed topic=dev.vexelray.gui.widget.TextField.Changed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.cruncher.examples.later.LaterView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.cruncher.examples.later.LaterView#reminders topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.Reminders by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.cruncher.examples.later.LaterView#settled topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.Settled by=mailbox capacity=64\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.Intent\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.Add\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.Disconnect\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.Edit\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.Feed\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.Focus\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.InsertBetween\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.Rewire\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.ShowPreview\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.Step\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.Unfocus\n"
            + "sends dev.vexelray.demo.cruncher.View topic=dev.vexelray.demo.cruncher.core.Messages.Zoom\n"
            + "sends dev.vexelray.demo.cruncher.core.Evaluating topic=dev.vexelray.demo.cruncher.core.Messages.Evaluated\n"
            + "sends dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Board\n"
            + "sends dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Evaluate\n"
            + "sends dev.vexelray.demo.cruncher.core.Pipeline topic=dev.vexelray.demo.cruncher.core.Messages.Sample\n"
            + "sends dev.vexelray.demo.cruncher.core.Sampling topic=dev.vexelray.demo.cruncher.core.Messages.Sampled\n"
            + "sends dev.vexelray.demo.cruncher.core.examples.later.Later topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.Reminders\n"
            + "sends dev.vexelray.demo.cruncher.core.examples.later.Later topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.Settled\n"
            + "sends dev.vexelray.demo.cruncher.examples.ExamplesView topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.vexelray.demo.cruncher.examples.later.LaterView topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.NeverMind\n"
            + "sends dev.vexelray.demo.cruncher.examples.later.LaterView topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.RemindMe\n"
            + "sends dev.vexelray.demo.cruncher.examples.later.LaterView topic=dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.Typed\n"
            + "topic dev.vexelray.demo.cruncher.Intent kind=" + (dev.vexelray.demo.cruncher.Intent.INTENTS.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.Intent.INTENTS.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Add kind=" + (dev.vexelray.demo.cruncher.core.Messages.ADD_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.ADD_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Board kind=" + (dev.vexelray.demo.cruncher.core.Messages.BOARD_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.BOARD_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Disconnect kind=" + (dev.vexelray.demo.cruncher.core.Messages.DISCONNECT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.DISCONNECT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Edit kind=" + (dev.vexelray.demo.cruncher.core.Messages.EDIT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.EDIT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Evaluate kind=" + (dev.vexelray.demo.cruncher.core.Messages.EVALUATE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.EVALUATE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Evaluated kind=" + (dev.vexelray.demo.cruncher.core.Messages.EVALUATED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.EVALUATED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Feed kind=" + (dev.vexelray.demo.cruncher.core.Messages.FEED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.FEED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Focus kind=" + (dev.vexelray.demo.cruncher.core.Messages.FOCUS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.FOCUS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.InsertBetween kind=" + (dev.vexelray.demo.cruncher.core.Messages.INSERT_BETWEEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.INSERT_BETWEEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Rewire kind=" + (dev.vexelray.demo.cruncher.core.Messages.REWIRE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.REWIRE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Sample kind=" + (dev.vexelray.demo.cruncher.core.Messages.SAMPLE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.SAMPLE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Sampled kind=" + (dev.vexelray.demo.cruncher.core.Messages.SAMPLED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.SAMPLED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.ShowPreview kind=" + (dev.vexelray.demo.cruncher.core.Messages.SHOW_PREVIEW_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.SHOW_PREVIEW_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Step kind=" + (dev.vexelray.demo.cruncher.core.Messages.STEP_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.STEP_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Unfocus kind=" + (dev.vexelray.demo.cruncher.core.Messages.UNFOCUS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.UNFOCUS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.Messages.Zoom kind=" + (dev.vexelray.demo.cruncher.core.Messages.ZOOM_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.Messages.ZOOM_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.NeverMind kind=" + (dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.NEVER_MIND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.NEVER_MIND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.RemindMe kind=" + (dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.REMIND_ME_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.REMIND_ME_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.Reminders kind=" + (dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.REMINDERS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.REMINDERS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.Settled kind=" + (dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.SETTLED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.SETTLED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.Typed kind=" + (dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.TYPED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.TYPED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowCommand kind=" + (dev.vexelray.framework.core.WindowCommand.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowCommand.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Selected kind=" + (dev.vexelray.gui.widget.ListView.SELECTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.SELECTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Changed kind=" + (dev.vexelray.gui.widget.TextField.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.CHANGED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Toggle.Changed kind=" + (dev.vexelray.gui.widget.Toggle.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Toggle.CHANGED.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.vexelray.demo.cruncher.Intent.INTENTS,
                dev.vexelray.demo.cruncher.core.Messages.ADD_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.BOARD_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.DISCONNECT_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.EDIT_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.EVALUATE_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.EVALUATED_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.FEED_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.FOCUS_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.INSERT_BETWEEN_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.REWIRE_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.SAMPLE_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.SAMPLED_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.SHOW_PREVIEW_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.STEP_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.UNFOCUS_TOPIC,
                dev.vexelray.demo.cruncher.core.Messages.ZOOM_TOPIC,
                dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.NEVER_MIND_TOPIC,
                dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.REMIND_ME_TOPIC,
                dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.REMINDERS_TOPIC,
                dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.SETTLED_TOPIC,
                dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.TYPED_TOPIC,
                dev.vexelray.framework.core.WindowCommand.TOPIC,
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.ListView.SELECTED,
                dev.vexelray.gui.widget.TextField.CHANGED,
                dev.vexelray.gui.widget.Toggle.CHANGED);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new CruncherAppWiring();
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of();
    }

    @Override
    public java.util.List<String> formerNames() {
        return java.util.List.of("calculator", "calculator-vexel-demo");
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

    /** The {@code ui} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.Ui ui() {
        return ui;
    }

    /** The {@code examples} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.examples.ExamplesWindow examples() {
        return examples;
    }

    /** The {@code page} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.examples.ExamplesList page() {
        return page;
    }

    /** The {@code later} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.examples.later.LaterPanel later() {
        return later;
    }

    /** The {@code laterExample} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.examples.Example laterExample() {
        return laterExample;
    }

    /** The {@code pipeline} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.core.Pipeline pipeline() {
        return pipeline;
    }

    /** The {@code view} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.View view() {
        return view;
    }

    /** The {@code examplesView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.examples.ExamplesView examplesView() {
        return examplesView;
    }

    /** The {@code laterView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.examples.later.LaterView laterView() {
        return laterView;
    }

    /** The {@code later2} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.core.examples.later.Later later2() {
        return later2;
    }

    /** The {@code sampling} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.core.Sampling sampling() {
        return sampling;
    }

    /** The {@code evaluating} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.cruncher.core.Evaluating evaluating() {
        return evaluating;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
        pipeline = new dev.vexelray.demo.cruncher.core.Pipeline(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.vexelray.demo.cruncher.core.Pipeline", "<default>", dev.vexelray.framework.core.WindowOpened.TOPIC, dev.vexelray.demo.cruncher.core.Messages.FOCUS_TOPIC, dev.vexelray.demo.cruncher.core.Messages.STEP_TOPIC, dev.vexelray.demo.cruncher.core.Messages.UNFOCUS_TOPIC, dev.vexelray.demo.cruncher.core.Messages.ZOOM_TOPIC, dev.vexelray.demo.cruncher.core.Messages.EDIT_TOPIC, dev.vexelray.demo.cruncher.core.Messages.SAMPLED_TOPIC, dev.vexelray.demo.cruncher.core.Messages.SHOW_PREVIEW_TOPIC, dev.vexelray.demo.cruncher.core.Messages.ADD_TOPIC, dev.vexelray.demo.cruncher.core.Messages.FEED_TOPIC, dev.vexelray.demo.cruncher.core.Messages.EVALUATED_TOPIC, dev.vexelray.demo.cruncher.core.Messages.REWIRE_TOPIC, dev.vexelray.demo.cruncher.core.Messages.DISCONNECT_TOPIC, dev.vexelray.demo.cruncher.core.Messages.INSERT_BETWEEN_TOPIC));
        later2 = new dev.vexelray.demo.cruncher.core.examples.later.Later(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.vexelray.demo.cruncher.core.examples.later.Later", "<default>", dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.TYPED_TOPIC, dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.REMIND_ME_TOPIC, dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.NEVER_MIND_TOPIC));
        sampling = new dev.vexelray.demo.cruncher.core.Sampling();
        if (sampling != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.cruncher.core.Sampling", dev.vexelray.demo.cruncher.core.Messages.SAMPLE_TOPIC, sampling::run, dev.vexelray.demo.cruncher.core.Messages.SAMPLED_TOPIC);
        }
        evaluating = new dev.vexelray.demo.cruncher.core.Evaluating();
        if (evaluating != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.cruncher.core.Evaluating", dev.vexelray.demo.cruncher.core.Messages.EVALUATE_TOPIC, evaluating::run, dev.vexelray.demo.cruncher.core.Messages.EVALUATED_TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), shell.titleBar());
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "View");
        }
        examples = examples2.examples(shell.windows());
        if (examples == null) {
            dev.vexelray.framework.shell.Absences.provided("Examples.examples", "ExamplesWindow", "Examples.page", "LaterParts.later");
        }
        later = laterParts.later(examples);
        if (later == null) {
            dev.vexelray.framework.shell.Absences.provided("LaterParts.later", "LaterPanel", "LaterParts.laterExample", "LaterView");
        }
        laterExample = laterParts.laterExample(later);
        if (laterExample == null) {
            dev.vexelray.framework.shell.Absences.provided("LaterParts.laterExample", "Example");
        }
        page = examples2.page(examples, dev.vexelray.framework.api.All.<dev.vexelray.demo.cruncher.examples.Example>of(laterExample));
        if (page == null) {
            dev.vexelray.framework.shell.Absences.provided("Examples.page", "ExamplesList", "ExamplesView");
        }
        view = new dev.vexelray.demo.cruncher.View(shell.gui(), shell.keymap(), ui, shell.senders().to(dev.vexelray.demo.cruncher.Intent.INTENTS), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.FOCUS_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.STEP_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.UNFOCUS_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.ZOOM_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.EDIT_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.SHOW_PREVIEW_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.ADD_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.FEED_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.REWIRE_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.DISCONNECT_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.Messages.INSERT_BETWEEN_TOPIC));
        if (view != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.View#board", dev.vexelray.demo.cruncher.core.Messages.BOARD_TOPIC, view::board, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.View#typed", dev.vexelray.gui.widget.TextField.CHANGED, view::typed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.View#pressed", dev.vexelray.gui.widget.Button.PRESSED, view::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.View#toggled", dev.vexelray.gui.widget.Toggle.CHANGED, view::toggled, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.View#intent", dev.vexelray.demo.cruncher.Intent.INTENTS, view::intent, 64);
        }
        examplesView = new dev.vexelray.demo.cruncher.examples.ExamplesView(page, shell.keymap(), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC));
        if (examplesView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.examples.ExamplesView#chosen", dev.vexelray.gui.widget.ListView.SELECTED, examplesView::chosen, 64);
        }
        laterView = new dev.vexelray.demo.cruncher.examples.later.LaterView(later, shell.senders().to(dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.TYPED_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.REMIND_ME_TOPIC), shell.senders().to(dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.NEVER_MIND_TOPIC));
        if (laterView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.examples.later.LaterView#changed", dev.vexelray.gui.widget.TextField.CHANGED, laterView::changed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.examples.later.LaterView#pressed", dev.vexelray.gui.widget.Button.PRESSED, laterView::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.examples.later.LaterView#settled", dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.SETTLED_TOPIC, laterView::settled, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.cruncher.examples.later.LaterView#reminders", dev.vexelray.demo.cruncher.core.examples.later.LaterMessages.REMINDERS_TOPIC, laterView::reminders, 64);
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
