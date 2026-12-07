package dev.sibarum.inspector;

/**
 * What {@link InspectorApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class InspectorAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "vexelray-inspector", "VexelRay Inspector", 1180, 720,
            java.util.Set.of("attach", "replay", "launch"));

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.sibarum.inspector.Recipes recipes = new dev.sibarum.inspector.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.sibarum.inspector.Ui ui;
    private dev.sibarum.inspector.GraphWindow graphWindow;
    private dev.sibarum.inspector.CursorWindow cursorWindow;
    private dev.sibarum.inspector.TopicsWindow topicsWindow;
    private dev.sibarum.inspector.ReplayWindow replayWindow;
    private dev.sibarum.inspector.EventsWindow eventsWindow;
    private dev.sibarum.inspector.core.Bench bench;
    private dev.sibarum.inspector.core.Rerun rerun;
    private dev.sibarum.inspector.CursorView cursorView;
    private dev.sibarum.inspector.EventsView eventsView;
    private dev.sibarum.inspector.GraphView graphView;
    private dev.sibarum.inspector.ReplayView replayView;
    private dev.sibarum.inspector.TopicsView topicsView;
    private dev.sibarum.inspector.View view;
    private dev.sibarum.inspector.core.ListRuns listRuns;
    private dev.sibarum.inspector.core.AskReplay askReplay;
    private dev.sibarum.inspector.core.SaveExport saveExport;
    private dev.sibarum.inspector.core.LinkRows linkRows;
    private dev.sibarum.inspector.core.RecordingRows recordingRows;
    private dev.sibarum.inspector.core.Child child;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.sibarum", "vexelray-inspector-gui", "0.2.1-SNAPSHOT",
                "774547271529dc51bc3de18c15fb506012e836f2",
                java.util.List.of(
                        "dev.sibarum:vexelray-inspector-core:0.2.1-SNAPSHOT@774547271529dc51bc3de18c15fb506012e836f2",
                        "dev.sibarum:vexelray-inspector-windows:0.2.1-SNAPSHOT@774547271529dc51bc3de18c15fb506012e836f2",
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
                "VexelRay Inspector", "<built>",
                "",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.sibarum.vexelray-inspector-gui";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component dev.sibarum.inspector.core.Bench lane=logic timer\n"
            + "part component dev.sibarum.inspector.core.Rerun lane=logic\n"
            + "part job dev.sibarum.inspector.core.AskReplay lane=job\n"
            + "part job dev.sibarum.inspector.core.ListRuns lane=job\n"
            + "part job dev.sibarum.inspector.core.SaveExport lane=job\n"
            + "part source dev.sibarum.inspector.core.Child lane=own\n"
            + "part source dev.sibarum.inspector.core.LinkRows lane=own\n"
            + "part source dev.sibarum.inspector.core.RecordingRows lane=own\n"
            + "part view dev.sibarum.inspector.CursorView lane=gui\n"
            + "part view dev.sibarum.inspector.EventsView lane=gui\n"
            + "part view dev.sibarum.inspector.GraphView lane=gui\n"
            + "part view dev.sibarum.inspector.ReplayView lane=gui\n"
            + "part view dev.sibarum.inspector.TopicsView lane=gui\n"
            + "part view dev.sibarum.inspector.View lane=gui\n"
            + "hears dev.sibarum.inspector.CursorView#details topic=dev.sibarum.inspector.core.Messages.Details by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.CursorView#paused topic=dev.sibarum.inspector.core.Messages.Paused by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.CursorView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.EventsView#chosen topic=dev.vexelray.gui.widget.ListView.Chosen by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.EventsView#clicked topic=dev.vexelray.gui.widget.ListView.Clicked by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.EventsView#closed topic=dev.vexelray.framework.core.WindowClosed by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.EventsView#opened topic=dev.vexelray.framework.core.WindowOpened by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.EventsView#paused topic=dev.sibarum.inspector.core.Messages.Paused by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.EventsView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.EventsView#slice topic=dev.sibarum.inspector.core.Messages.EventSlice by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.EventsView#traced topic=dev.sibarum.inspector.core.Messages.Traced by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.GraphView#flows topic=dev.sibarum.inspector.core.Messages.Flows by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.GraphView#paused topic=dev.sibarum.inspector.core.Messages.Paused by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.GraphView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.GraphView#shifted topic=dev.vexelray.framework.core.ThemeShifted by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.GraphView#timeline topic=dev.sibarum.inspector.core.Messages.Timeline by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.GraphView#traced topic=dev.sibarum.inspector.core.Messages.Traced by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.ReplayView#chosen topic=dev.vexelray.gui.widget.ListView.Chosen by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.ReplayView#clicked topic=dev.vexelray.gui.widget.ListView.Clicked by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.ReplayView#paused topic=dev.sibarum.inspector.core.Messages.Paused by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.ReplayView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.ReplayView#replayed topic=dev.sibarum.inspector.core.Messages.ReplayReport by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.TopicsView#chosen topic=dev.vexelray.gui.widget.ListView.Chosen by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.TopicsView#flows topic=dev.sibarum.inspector.core.Messages.Flows by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.TopicsView#paused topic=dev.sibarum.inspector.core.Messages.Paused by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.TopicsView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.TopicsView#sorted topic=dev.vexelray.gui.widget.Table.Sorted by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.TopicsView#traced topic=dev.sibarum.inspector.core.Messages.Traced by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#chosen topic=dev.vexelray.gui.widget.ListView.Chosen by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#copyKey topic=dev.sibarum.inspector.Keys.CopyKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#details topic=dev.sibarum.inspector.core.Messages.Details by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#eventKey topic=dev.sibarum.inspector.Keys.EventKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#exportKey topic=dev.sibarum.inspector.Keys.ExportKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#flows topic=dev.sibarum.inspector.core.Messages.Flows by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#followKey topic=dev.sibarum.inspector.Keys.FollowKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#ledger topic=dev.sibarum.inspector.core.Messages.LedgerAt by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#pauseKey topic=dev.sibarum.inspector.Keys.PauseKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#paused topic=dev.sibarum.inspector.core.Messages.Paused by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#picked topic=dev.vexelray.gui.widget.Select.Committed by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#readouts topic=dev.sibarum.inspector.core.Messages.Readouts by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#replayed topic=dev.sibarum.inspector.core.Messages.ReplayReport by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#rowClicked topic=dev.vexelray.gui.widget.ListView.Clicked by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#rowKey topic=dev.sibarum.inspector.Keys.RowKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#rowsAround topic=dev.sibarum.inspector.core.Messages.RowsAround by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#runPanel topic=dev.sibarum.inspector.core.Messages.RunPanel by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#shifted topic=dev.vexelray.framework.core.ThemeShifted by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#sorted topic=dev.vexelray.gui.widget.Table.Sorted by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#stepKey topic=dev.sibarum.inspector.Keys.StepKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#timeline topic=dev.sibarum.inspector.core.Messages.Timeline by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#traced topic=dev.sibarum.inspector.core.Messages.Traced by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#typeKey topic=dev.sibarum.inspector.Keys.TypeKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.View#zoomKey topic=dev.sibarum.inspector.Keys.ZoomKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.inspector.core.AskReplay topic=dev.sibarum.inspector.core.Messages.AskReplay by=request\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.ChildExited by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Choose by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.ClearRange by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Detached by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.ExportFrame by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Exported by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Follow by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.GoTo by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.GoToRow by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.GoToTick by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Leave by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.PageEvents by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Pause by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Rows by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Runs by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Seek by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.SelectRange by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Step by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.StepEvent by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.StepRow by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.vexelray.framework.core.Picked by=inbox\n"
            + "hears dev.sibarum.inspector.core.Bench topic=dev.vexelray.framework.core.WindowOpened by=inbox\n"
            + "hears dev.sibarum.inspector.core.Child topic=dev.sibarum.inspector.core.Messages.LaunchChild by=start\n"
            + "hears dev.sibarum.inspector.core.LinkRows topic=dev.sibarum.inspector.core.Messages.Attach by=start\n"
            + "hears dev.sibarum.inspector.core.LinkRows topic=dev.sibarum.inspector.core.Messages.Detach by=stop\n"
            + "hears dev.sibarum.inspector.core.ListRuns topic=dev.sibarum.inspector.core.Messages.FindRuns by=request\n"
            + "hears dev.sibarum.inspector.core.RecordingRows topic=dev.sibarum.inspector.core.Messages.Detach by=stop\n"
            + "hears dev.sibarum.inspector.core.RecordingRows topic=dev.sibarum.inspector.core.Messages.Replay by=start\n"
            + "hears dev.sibarum.inspector.core.Rerun topic=dev.sibarum.inspector.core.Messages.Replayed by=inbox\n"
            + "hears dev.sibarum.inspector.core.Rerun topic=dev.sibarum.inspector.core.Messages.RunAgain by=inbox\n"
            + "hears dev.sibarum.inspector.core.Rerun topic=dev.sibarum.inspector.core.Messages.RunPanel by=inbox\n"
            + "hears dev.sibarum.inspector.core.SaveExport topic=dev.sibarum.inspector.core.Messages.WriteExport by=request\n"
            + "sends dev.sibarum.inspector.CursorView topic=dev.sibarum.inspector.Keys.PauseKey\n"
            + "sends dev.sibarum.inspector.EventsView topic=dev.sibarum.inspector.Keys.PauseKey\n"
            + "sends dev.sibarum.inspector.EventsView topic=dev.sibarum.inspector.core.Messages.GoToRow\n"
            + "sends dev.sibarum.inspector.EventsView topic=dev.sibarum.inspector.core.Messages.PageEvents\n"
            + "sends dev.sibarum.inspector.GraphView topic=dev.sibarum.inspector.Keys.PauseKey\n"
            + "sends dev.sibarum.inspector.ReplayView topic=dev.sibarum.inspector.Keys.PauseKey\n"
            + "sends dev.sibarum.inspector.ReplayView topic=dev.sibarum.inspector.core.Messages.GoToTick\n"
            + "sends dev.sibarum.inspector.TopicsView topic=dev.sibarum.inspector.Keys.PauseKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.Keys.CopyKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.Keys.EventKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.Keys.ExportKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.Keys.FollowKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.Keys.PauseKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.Keys.RowKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.Keys.StepKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.Keys.TypeKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.Keys.ZoomKey\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.Choose\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.ClearRange\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.ExportFrame\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.Follow\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.GoTo\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.GoToRow\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.GoToTick\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.Leave\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.Pause\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.RunAgain\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.Seek\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.SelectRange\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.Step\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.StepEvent\n"
            + "sends dev.sibarum.inspector.View topic=dev.sibarum.inspector.core.Messages.StepRow\n"
            + "sends dev.sibarum.inspector.View topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.sibarum.inspector.core.AskReplay topic=dev.sibarum.inspector.core.Messages.Replayed\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Attach\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Detach\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Details\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.EventSlice\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.FindRuns\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Flows\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.LaunchChild\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.LedgerAt\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Paused\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Readouts\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Replay\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.RowsAround\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.RunPanel\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Timeline\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.Traced\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.sibarum.inspector.core.Messages.WriteExport\n"
            + "sends dev.sibarum.inspector.core.Bench topic=dev.vexelray.framework.core.PickFile\n"
            + "sends dev.sibarum.inspector.core.Child topic=dev.sibarum.inspector.core.Messages.ChildExited\n"
            + "sends dev.sibarum.inspector.core.Child topic=dev.sibarum.inspector.core.Messages.Choose\n"
            + "sends dev.sibarum.inspector.core.LinkRows topic=dev.sibarum.inspector.core.Messages.Detached\n"
            + "sends dev.sibarum.inspector.core.LinkRows topic=dev.sibarum.inspector.core.Messages.Rows\n"
            + "sends dev.sibarum.inspector.core.ListRuns topic=dev.sibarum.inspector.core.Messages.Runs\n"
            + "sends dev.sibarum.inspector.core.RecordingRows topic=dev.sibarum.inspector.core.Messages.Detached\n"
            + "sends dev.sibarum.inspector.core.RecordingRows topic=dev.sibarum.inspector.core.Messages.Rows\n"
            + "sends dev.sibarum.inspector.core.Rerun topic=dev.sibarum.inspector.core.Messages.AskReplay\n"
            + "sends dev.sibarum.inspector.core.Rerun topic=dev.sibarum.inspector.core.Messages.ReplayReport\n"
            + "sends dev.sibarum.inspector.core.SaveExport topic=dev.sibarum.inspector.core.Messages.Exported\n"
            + "topic dev.sibarum.inspector.Keys.CopyKey kind=" + (dev.sibarum.inspector.Keys.CopyKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.Keys.CopyKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.Keys.EventKey kind=" + (dev.sibarum.inspector.Keys.EventKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.Keys.EventKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.Keys.ExportKey kind=" + (dev.sibarum.inspector.Keys.ExportKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.Keys.ExportKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.Keys.FollowKey kind=" + (dev.sibarum.inspector.Keys.FollowKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.Keys.FollowKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.Keys.PauseKey kind=" + (dev.sibarum.inspector.Keys.PauseKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.Keys.PauseKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.Keys.RowKey kind=" + (dev.sibarum.inspector.Keys.RowKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.Keys.RowKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.Keys.StepKey kind=" + (dev.sibarum.inspector.Keys.StepKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.Keys.StepKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.Keys.TypeKey kind=" + (dev.sibarum.inspector.Keys.TypeKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.Keys.TypeKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.Keys.ZoomKey kind=" + (dev.sibarum.inspector.Keys.ZoomKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.Keys.ZoomKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.AskReplay kind=" + (dev.sibarum.inspector.core.Messages.ASK_REPLAY_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.ASK_REPLAY_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Attach kind=" + (dev.sibarum.inspector.core.Messages.ATTACH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.ATTACH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.ChildExited kind=" + (dev.sibarum.inspector.core.Messages.CHILD_EXITED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.CHILD_EXITED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Choose kind=" + (dev.sibarum.inspector.core.Messages.CHOOSE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.CHOOSE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.ClearRange kind=" + (dev.sibarum.inspector.core.Messages.CLEAR_RANGE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.CLEAR_RANGE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Detach kind=" + (dev.sibarum.inspector.core.Messages.DETACH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.DETACH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Detached kind=" + (dev.sibarum.inspector.core.Messages.DETACHED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.DETACHED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Details kind=" + (dev.sibarum.inspector.core.Messages.DETAILS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.DETAILS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.EventSlice kind=" + (dev.sibarum.inspector.core.Messages.EVENT_SLICE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.EVENT_SLICE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.ExportFrame kind=" + (dev.sibarum.inspector.core.Messages.EXPORT_FRAME_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.EXPORT_FRAME_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Exported kind=" + (dev.sibarum.inspector.core.Messages.EXPORTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.EXPORTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.FindRuns kind=" + (dev.sibarum.inspector.core.Messages.FIND_RUNS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.FIND_RUNS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Flows kind=" + (dev.sibarum.inspector.core.Messages.FLOWS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.FLOWS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Follow kind=" + (dev.sibarum.inspector.core.Messages.FOLLOW_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.FOLLOW_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.GoTo kind=" + (dev.sibarum.inspector.core.Messages.GO_TO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.GO_TO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.GoToRow kind=" + (dev.sibarum.inspector.core.Messages.GO_TO_ROW_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.GO_TO_ROW_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.GoToTick kind=" + (dev.sibarum.inspector.core.Messages.GO_TO_TICK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.GO_TO_TICK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.LaunchChild kind=" + (dev.sibarum.inspector.core.Messages.LAUNCH_CHILD_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.LAUNCH_CHILD_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Leave kind=" + (dev.sibarum.inspector.core.Messages.LEAVE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.LEAVE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.LedgerAt kind=" + (dev.sibarum.inspector.core.Messages.LEDGER_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.LEDGER_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.PageEvents kind=" + (dev.sibarum.inspector.core.Messages.PAGE_EVENTS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.PAGE_EVENTS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Pause kind=" + (dev.sibarum.inspector.core.Messages.PAUSE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.PAUSE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Paused kind=" + (dev.sibarum.inspector.core.Messages.PAUSED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.PAUSED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Readouts kind=" + (dev.sibarum.inspector.core.Messages.READOUTS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.READOUTS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Replay kind=" + (dev.sibarum.inspector.core.Messages.REPLAY_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.REPLAY_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.ReplayReport kind=" + (dev.sibarum.inspector.core.Messages.REPLAY_REPORT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.REPLAY_REPORT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Replayed kind=" + (dev.sibarum.inspector.core.Messages.REPLAYED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.REPLAYED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Rows kind=" + (dev.sibarum.inspector.core.Messages.ROWS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.ROWS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.RowsAround kind=" + (dev.sibarum.inspector.core.Messages.ROWS_AROUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.ROWS_AROUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.RunAgain kind=" + (dev.sibarum.inspector.core.Messages.RUN_AGAIN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.RUN_AGAIN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.RunPanel kind=" + (dev.sibarum.inspector.core.Messages.RUN_PANEL_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.RUN_PANEL_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Runs kind=" + (dev.sibarum.inspector.core.Messages.RUNS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.RUNS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Seek kind=" + (dev.sibarum.inspector.core.Messages.SEEK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.SEEK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.SelectRange kind=" + (dev.sibarum.inspector.core.Messages.SELECT_RANGE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.SELECT_RANGE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Step kind=" + (dev.sibarum.inspector.core.Messages.STEP_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.STEP_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.StepEvent kind=" + (dev.sibarum.inspector.core.Messages.STEP_EVENT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.STEP_EVENT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.StepRow kind=" + (dev.sibarum.inspector.core.Messages.STEP_ROW_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.STEP_ROW_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Timeline kind=" + (dev.sibarum.inspector.core.Messages.TIMELINE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.TIMELINE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.Traced kind=" + (dev.sibarum.inspector.core.Messages.TRACED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.TRACED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.inspector.core.Messages.WriteExport kind=" + (dev.sibarum.inspector.core.Messages.WRITE_EXPORT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.inspector.core.Messages.WRITE_EXPORT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.PickFile kind=" + (dev.vexelray.framework.core.PickFile.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.PickFile.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Picked kind=" + (dev.vexelray.framework.core.Picked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Picked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.ThemeShifted kind=" + (dev.vexelray.framework.core.ThemeShifted.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.ThemeShifted.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowClosed kind=" + (dev.vexelray.framework.core.WindowClosed.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowClosed.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowCommand kind=" + (dev.vexelray.framework.core.WindowCommand.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowCommand.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Chosen kind=" + (dev.vexelray.gui.widget.ListView.CHOSEN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.CHOSEN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Clicked kind=" + (dev.vexelray.gui.widget.ListView.CLICKED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.CLICKED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Select.Committed kind=" + (dev.vexelray.gui.widget.Select.COMMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Select.COMMITTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Table.Sorted kind=" + (dev.vexelray.gui.widget.Table.SORTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Table.SORTED.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.sibarum.inspector.Keys.CopyKey.TOPIC,
                dev.sibarum.inspector.Keys.EventKey.TOPIC,
                dev.sibarum.inspector.Keys.ExportKey.TOPIC,
                dev.sibarum.inspector.Keys.FollowKey.TOPIC,
                dev.sibarum.inspector.Keys.PauseKey.TOPIC,
                dev.sibarum.inspector.Keys.RowKey.TOPIC,
                dev.sibarum.inspector.Keys.StepKey.TOPIC,
                dev.sibarum.inspector.Keys.TypeKey.TOPIC,
                dev.sibarum.inspector.Keys.ZoomKey.TOPIC,
                dev.sibarum.inspector.core.Messages.ASK_REPLAY_TOPIC,
                dev.sibarum.inspector.core.Messages.ATTACH_TOPIC,
                dev.sibarum.inspector.core.Messages.CHILD_EXITED_TOPIC,
                dev.sibarum.inspector.core.Messages.CHOOSE_TOPIC,
                dev.sibarum.inspector.core.Messages.CLEAR_RANGE_TOPIC,
                dev.sibarum.inspector.core.Messages.DETACH_TOPIC,
                dev.sibarum.inspector.core.Messages.DETACHED_TOPIC,
                dev.sibarum.inspector.core.Messages.DETAILS_TOPIC,
                dev.sibarum.inspector.core.Messages.EVENT_SLICE_TOPIC,
                dev.sibarum.inspector.core.Messages.EXPORT_FRAME_TOPIC,
                dev.sibarum.inspector.core.Messages.EXPORTED_TOPIC,
                dev.sibarum.inspector.core.Messages.FIND_RUNS_TOPIC,
                dev.sibarum.inspector.core.Messages.FLOWS_TOPIC,
                dev.sibarum.inspector.core.Messages.FOLLOW_TOPIC,
                dev.sibarum.inspector.core.Messages.GO_TO_TOPIC,
                dev.sibarum.inspector.core.Messages.GO_TO_ROW_TOPIC,
                dev.sibarum.inspector.core.Messages.GO_TO_TICK_TOPIC,
                dev.sibarum.inspector.core.Messages.LAUNCH_CHILD_TOPIC,
                dev.sibarum.inspector.core.Messages.LEAVE_TOPIC,
                dev.sibarum.inspector.core.Messages.LEDGER_TOPIC,
                dev.sibarum.inspector.core.Messages.PAGE_EVENTS_TOPIC,
                dev.sibarum.inspector.core.Messages.PAUSE_TOPIC,
                dev.sibarum.inspector.core.Messages.PAUSED_TOPIC,
                dev.sibarum.inspector.core.Messages.READOUTS_TOPIC,
                dev.sibarum.inspector.core.Messages.REPLAY_TOPIC,
                dev.sibarum.inspector.core.Messages.REPLAY_REPORT_TOPIC,
                dev.sibarum.inspector.core.Messages.REPLAYED_TOPIC,
                dev.sibarum.inspector.core.Messages.ROWS_TOPIC,
                dev.sibarum.inspector.core.Messages.ROWS_AROUND_TOPIC,
                dev.sibarum.inspector.core.Messages.RUN_AGAIN_TOPIC,
                dev.sibarum.inspector.core.Messages.RUN_PANEL_TOPIC,
                dev.sibarum.inspector.core.Messages.RUNS_TOPIC,
                dev.sibarum.inspector.core.Messages.SEEK_TOPIC,
                dev.sibarum.inspector.core.Messages.SELECT_RANGE_TOPIC,
                dev.sibarum.inspector.core.Messages.STEP_TOPIC,
                dev.sibarum.inspector.core.Messages.STEP_EVENT_TOPIC,
                dev.sibarum.inspector.core.Messages.STEP_ROW_TOPIC,
                dev.sibarum.inspector.core.Messages.TIMELINE_TOPIC,
                dev.sibarum.inspector.core.Messages.TRACED_TOPIC,
                dev.sibarum.inspector.core.Messages.WRITE_EXPORT_TOPIC,
                dev.vexelray.framework.core.PickFile.TOPIC,
                dev.vexelray.framework.core.Picked.TOPIC,
                dev.vexelray.framework.core.ThemeShifted.TOPIC,
                dev.vexelray.framework.core.WindowClosed.TOPIC,
                dev.vexelray.framework.core.WindowCommand.TOPIC,
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.ListView.CHOSEN,
                dev.vexelray.gui.widget.ListView.CLICKED,
                dev.vexelray.gui.widget.Select.COMMITTED,
                dev.vexelray.gui.widget.Table.SORTED);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new InspectorAppWiring();
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of();
    }

    @Override
    public java.util.List<String> formerNames() {
        return java.util.List.of("inspector");
    }

    @Override
    public String icon() {
        return "/vexelray-inspector.ico";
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
    dev.sibarum.inspector.Ui ui() {
        return ui;
    }

    /** The {@code graphWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.GraphWindow graphWindow() {
        return graphWindow;
    }

    /** The {@code cursorWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.CursorWindow cursorWindow() {
        return cursorWindow;
    }

    /** The {@code topicsWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.TopicsWindow topicsWindow() {
        return topicsWindow;
    }

    /** The {@code replayWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.ReplayWindow replayWindow() {
        return replayWindow;
    }

    /** The {@code eventsWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.EventsWindow eventsWindow() {
        return eventsWindow;
    }

    /** The {@code bench} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.core.Bench bench() {
        return bench;
    }

    /** The {@code rerun} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.core.Rerun rerun() {
        return rerun;
    }

    /** The {@code cursorView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.CursorView cursorView() {
        return cursorView;
    }

    /** The {@code eventsView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.EventsView eventsView() {
        return eventsView;
    }

    /** The {@code graphView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.GraphView graphView() {
        return graphView;
    }

    /** The {@code replayView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.ReplayView replayView() {
        return replayView;
    }

    /** The {@code topicsView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.TopicsView topicsView() {
        return topicsView;
    }

    /** The {@code view} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.View view() {
        return view;
    }

    /** The {@code listRuns} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.core.ListRuns listRuns() {
        return listRuns;
    }

    /** The {@code askReplay} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.core.AskReplay askReplay() {
        return askReplay;
    }

    /** The {@code saveExport} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.core.SaveExport saveExport() {
        return saveExport;
    }

    /** The {@code linkRows} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.core.LinkRows linkRows() {
        return linkRows;
    }

    /** The {@code recordingRows} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.core.RecordingRows recordingRows() {
        return recordingRows;
    }

    /** The {@code child} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.inspector.core.Child child() {
        return child;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
        bench = new dev.sibarum.inspector.core.Bench(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.sibarum.inspector.core.Bench", "<default>", dev.vexelray.framework.core.WindowOpened.TOPIC, dev.sibarum.inspector.core.Messages.RUNS_TOPIC, dev.sibarum.inspector.core.Messages.ROWS_TOPIC, dev.sibarum.inspector.core.Messages.DETACHED_TOPIC, dev.sibarum.inspector.core.Messages.CHILD_EXITED_TOPIC, dev.sibarum.inspector.core.Messages.CHOOSE_TOPIC, dev.sibarum.inspector.core.Messages.LEAVE_TOPIC, dev.sibarum.inspector.core.Messages.PAUSE_TOPIC, dev.sibarum.inspector.core.Messages.FOLLOW_TOPIC, dev.sibarum.inspector.core.Messages.STEP_TOPIC, dev.sibarum.inspector.core.Messages.STEP_EVENT_TOPIC, dev.sibarum.inspector.core.Messages.GO_TO_TOPIC, dev.sibarum.inspector.core.Messages.SEEK_TOPIC, dev.sibarum.inspector.core.Messages.STEP_ROW_TOPIC, dev.sibarum.inspector.core.Messages.GO_TO_ROW_TOPIC, dev.sibarum.inspector.core.Messages.GO_TO_TICK_TOPIC, dev.sibarum.inspector.core.Messages.SELECT_RANGE_TOPIC, dev.sibarum.inspector.core.Messages.CLEAR_RANGE_TOPIC, dev.sibarum.inspector.core.Messages.EXPORT_FRAME_TOPIC, dev.vexelray.framework.core.Picked.TOPIC, dev.sibarum.inspector.core.Messages.EXPORTED_TOPIC, dev.sibarum.inspector.core.Messages.PAGE_EVENTS_TOPIC), shell.timer(), shell.setting("attach", ""), shell.setting("replay", ""), shell.setting("launch", ""));
        rerun = new dev.sibarum.inspector.core.Rerun(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.sibarum.inspector.core.Rerun", "<default>", dev.sibarum.inspector.core.Messages.RUN_PANEL_TOPIC, dev.sibarum.inspector.core.Messages.RUN_AGAIN_TOPIC, dev.sibarum.inspector.core.Messages.REPLAYED_TOPIC));
        listRuns = new dev.sibarum.inspector.core.ListRuns();
        if (listRuns != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.inspector.core.ListRuns", dev.sibarum.inspector.core.Messages.FIND_RUNS_TOPIC, listRuns::run, dev.sibarum.inspector.core.Messages.RUNS_TOPIC);
        }
        askReplay = new dev.sibarum.inspector.core.AskReplay();
        if (askReplay != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.inspector.core.AskReplay", dev.sibarum.inspector.core.Messages.ASK_REPLAY_TOPIC, askReplay::run, dev.sibarum.inspector.core.Messages.REPLAYED_TOPIC);
        }
        saveExport = new dev.sibarum.inspector.core.SaveExport();
        if (saveExport != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.inspector.core.SaveExport", dev.sibarum.inspector.core.Messages.WRITE_EXPORT_TOPIC, saveExport::run, dev.sibarum.inspector.core.Messages.EXPORTED_TOPIC);
        }
        linkRows = new dev.sibarum.inspector.core.LinkRows(dev.vexelray.framework.shell.Sources.sender(shell, "dev.sibarum.inspector.core.LinkRows", dev.sibarum.inspector.core.Messages.ROWS_TOPIC));
        if (linkRows != null) {
            dev.vexelray.framework.shell.Sources.run(shell, "dev.sibarum.inspector.core.LinkRows", "link-rows", dev.sibarum.inspector.core.Messages.ATTACH_TOPIC, (request, closer) -> linkRows.run(request), dev.sibarum.inspector.core.Messages.DETACHED_TOPIC, dev.sibarum.inspector.core.Messages.DETACH_TOPIC);
        }
        recordingRows = new dev.sibarum.inspector.core.RecordingRows(dev.vexelray.framework.shell.Sources.sender(shell, "dev.sibarum.inspector.core.RecordingRows", dev.sibarum.inspector.core.Messages.ROWS_TOPIC));
        if (recordingRows != null) {
            dev.vexelray.framework.shell.Sources.run(shell, "dev.sibarum.inspector.core.RecordingRows", "recording-rows", dev.sibarum.inspector.core.Messages.REPLAY_TOPIC, (request, closer) -> recordingRows.run(request), dev.sibarum.inspector.core.Messages.DETACHED_TOPIC, dev.sibarum.inspector.core.Messages.DETACH_TOPIC);
        }
        child = new dev.sibarum.inspector.core.Child(dev.vexelray.framework.shell.Sources.sender(shell, "dev.sibarum.inspector.core.Child", dev.sibarum.inspector.core.Messages.CHOOSE_TOPIC));
        if (child != null) {
            dev.vexelray.framework.shell.Sources.run(shell, "dev.sibarum.inspector.core.Child", "child", dev.sibarum.inspector.core.Messages.LAUNCH_CHILD_TOPIC, (request, closer) -> child.run(request), dev.sibarum.inspector.core.Messages.CHILD_EXITED_TOPIC, null);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), shell.titleBar());
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "View");
        }
        graphWindow = recipes.graphWindow(shell.windows());
        if (graphWindow == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.graphWindow", "GraphWindow", "GraphView");
        }
        cursorWindow = recipes.cursorWindow(shell.windows());
        if (cursorWindow == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.cursorWindow", "CursorWindow", "CursorView");
        }
        topicsWindow = recipes.topicsWindow(shell.windows());
        if (topicsWindow == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.topicsWindow", "TopicsWindow", "TopicsView");
        }
        replayWindow = recipes.replayWindow(shell.windows());
        if (replayWindow == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.replayWindow", "ReplayWindow", "ReplayView");
        }
        eventsWindow = recipes.eventsWindow(shell.windows());
        if (eventsWindow == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.eventsWindow", "EventsWindow", "EventsView");
        }
        cursorView = new dev.sibarum.inspector.CursorView(cursorWindow, shell.senders().to(dev.sibarum.inspector.Keys.PauseKey.TOPIC));
        if (cursorView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.CursorView#details", dev.sibarum.inspector.core.Messages.DETAILS_TOPIC, cursorView::details, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.CursorView#paused", dev.sibarum.inspector.core.Messages.PAUSED_TOPIC, cursorView::paused, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.CursorView#pressed", dev.vexelray.gui.widget.Button.PRESSED, cursorView::pressed, 64);
        }
        eventsView = new dev.sibarum.inspector.EventsView(eventsWindow, shell.senders().to(dev.sibarum.inspector.Keys.PauseKey.TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.GO_TO_ROW_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.PAGE_EVENTS_TOPIC));
        if (eventsView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.EventsView#slice", dev.sibarum.inspector.core.Messages.EVENT_SLICE_TOPIC, eventsView::slice, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.EventsView#opened", dev.vexelray.framework.core.WindowOpened.TOPIC, eventsView::opened, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.EventsView#closed", dev.vexelray.framework.core.WindowClosed.TOPIC, eventsView::closed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.EventsView#traced", dev.sibarum.inspector.core.Messages.TRACED_TOPIC, eventsView::traced, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.EventsView#clicked", dev.vexelray.gui.widget.ListView.CLICKED, eventsView::clicked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.EventsView#chosen", dev.vexelray.gui.widget.ListView.CHOSEN, eventsView::chosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.EventsView#paused", dev.sibarum.inspector.core.Messages.PAUSED_TOPIC, eventsView::paused, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.EventsView#pressed", dev.vexelray.gui.widget.Button.PRESSED, eventsView::pressed, 64);
        }
        graphView = new dev.sibarum.inspector.GraphView(graphWindow, shell.senders().to(dev.sibarum.inspector.Keys.PauseKey.TOPIC));
        if (graphView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.GraphView#shifted", dev.vexelray.framework.core.ThemeShifted.TOPIC, graphView::shifted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.GraphView#flows", dev.sibarum.inspector.core.Messages.FLOWS_TOPIC, graphView::flows, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.GraphView#traced", dev.sibarum.inspector.core.Messages.TRACED_TOPIC, graphView::traced, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.GraphView#timeline", dev.sibarum.inspector.core.Messages.TIMELINE_TOPIC, graphView::timeline, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.GraphView#paused", dev.sibarum.inspector.core.Messages.PAUSED_TOPIC, graphView::paused, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.GraphView#pressed", dev.vexelray.gui.widget.Button.PRESSED, graphView::pressed, 64);
            dev.vexelray.framework.shell.Views.draw(dev.vexelray.framework.shell.Views.tree(shell, "graph"), (frame, out) -> dev.sibarum.inspector.GraphView.draw(graphView.state, frame, out));
        }
        replayView = new dev.sibarum.inspector.ReplayView(replayWindow, shell.senders().to(dev.sibarum.inspector.Keys.PauseKey.TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.GO_TO_TICK_TOPIC));
        if (replayView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.ReplayView#replayed", dev.sibarum.inspector.core.Messages.REPLAY_REPORT_TOPIC, replayView::replayed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.ReplayView#clicked", dev.vexelray.gui.widget.ListView.CLICKED, replayView::clicked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.ReplayView#chosen", dev.vexelray.gui.widget.ListView.CHOSEN, replayView::chosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.ReplayView#paused", dev.sibarum.inspector.core.Messages.PAUSED_TOPIC, replayView::paused, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.ReplayView#pressed", dev.vexelray.gui.widget.Button.PRESSED, replayView::pressed, 64);
        }
        topicsView = new dev.sibarum.inspector.TopicsView(topicsWindow, shell.senders().to(dev.sibarum.inspector.Keys.PauseKey.TOPIC));
        if (topicsView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.TopicsView#flows", dev.sibarum.inspector.core.Messages.FLOWS_TOPIC, topicsView::flows, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.TopicsView#traced", dev.sibarum.inspector.core.Messages.TRACED_TOPIC, topicsView::traced, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.TopicsView#chosen", dev.vexelray.gui.widget.ListView.CHOSEN, topicsView::chosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.TopicsView#sorted", dev.vexelray.gui.widget.Table.SORTED, topicsView::sorted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.TopicsView#paused", dev.sibarum.inspector.core.Messages.PAUSED_TOPIC, topicsView::paused, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.TopicsView#pressed", dev.vexelray.gui.widget.Button.PRESSED, topicsView::pressed, 64);
        }
        view = new dev.sibarum.inspector.View(shell.gui(), shell.keymap(), ui, shell.senders().to(dev.sibarum.inspector.Keys.PauseKey.TOPIC), shell.senders().to(dev.sibarum.inspector.Keys.FollowKey.TOPIC), shell.senders().to(dev.sibarum.inspector.Keys.EventKey.TOPIC), shell.senders().to(dev.sibarum.inspector.Keys.StepKey.TOPIC), shell.senders().to(dev.sibarum.inspector.Keys.ZoomKey.TOPIC), shell.senders().to(dev.sibarum.inspector.Keys.RowKey.TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.PAUSE_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.FOLLOW_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.STEP_EVENT_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.STEP_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.GO_TO_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.SEEK_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.CHOOSE_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.LEAVE_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.STEP_ROW_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.GO_TO_ROW_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.RUN_AGAIN_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.GO_TO_TICK_TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.SELECT_RANGE_TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.CLEAR_RANGE_TOPIC), shell.senders().to(dev.sibarum.inspector.Keys.CopyKey.TOPIC), shell.senders().to(dev.sibarum.inspector.Keys.ExportKey.TOPIC), shell.senders().to(dev.sibarum.inspector.core.Messages.EXPORT_FRAME_TOPIC), shell.senders().to(dev.sibarum.inspector.Keys.TypeKey.TOPIC));
        if (view != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#pauseKey", dev.sibarum.inspector.Keys.PauseKey.TOPIC, view::pauseKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#paused", dev.sibarum.inspector.core.Messages.PAUSED_TOPIC, view::paused, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#followKey", dev.sibarum.inspector.Keys.FollowKey.TOPIC, view::followKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#pressed", dev.vexelray.gui.widget.Button.PRESSED, view::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#picked", dev.vexelray.gui.widget.Select.COMMITTED, view::picked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#exportKey", dev.sibarum.inspector.Keys.ExportKey.TOPIC, view::exportKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#stepKey", dev.sibarum.inspector.Keys.StepKey.TOPIC, view::stepKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#eventKey", dev.sibarum.inspector.Keys.EventKey.TOPIC, view::eventKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#rowKey", dev.sibarum.inspector.Keys.RowKey.TOPIC, view::rowKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#rowClicked", dev.vexelray.gui.widget.ListView.CLICKED, view::rowClicked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#sorted", dev.vexelray.gui.widget.Table.SORTED, view::sorted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#chosen", dev.vexelray.gui.widget.ListView.CHOSEN, view::chosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#copyKey", dev.sibarum.inspector.Keys.CopyKey.TOPIC, view::copyKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#typeKey", dev.sibarum.inspector.Keys.TypeKey.TOPIC, view::typeKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#zoomKey", dev.sibarum.inspector.Keys.ZoomKey.TOPIC, view::zoomKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#timeline", dev.sibarum.inspector.core.Messages.TIMELINE_TOPIC, view::timeline, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#details", dev.sibarum.inspector.core.Messages.DETAILS_TOPIC, view::details, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#traced", dev.sibarum.inspector.core.Messages.TRACED_TOPIC, view::traced, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#runPanel", dev.sibarum.inspector.core.Messages.RUN_PANEL_TOPIC, view::runPanel, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#readouts", dev.sibarum.inspector.core.Messages.READOUTS_TOPIC, view::readouts, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#rowsAround", dev.sibarum.inspector.core.Messages.ROWS_AROUND_TOPIC, view::rowsAround, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#ledger", dev.sibarum.inspector.core.Messages.LEDGER_TOPIC, view::ledger, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#replayed", dev.sibarum.inspector.core.Messages.REPLAY_REPORT_TOPIC, view::replayed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#shifted", dev.vexelray.framework.core.ThemeShifted.TOPIC, view::shifted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.inspector.View#flows", dev.sibarum.inspector.core.Messages.FLOWS_TOPIC, view::flows, 64);
            dev.vexelray.framework.shell.Views.draw(shell.gui(), (frame, out) -> dev.sibarum.inspector.View.draw(view.state, frame, out));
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
