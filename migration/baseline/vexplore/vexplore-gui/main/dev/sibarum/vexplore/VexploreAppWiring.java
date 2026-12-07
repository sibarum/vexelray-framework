package dev.sibarum.vexplore;

/**
 * What {@link VexploreApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class VexploreAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "vexplore", "Vexplore", 1440, 900,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.sibarum.vexplore.Recipes recipes = new dev.sibarum.vexplore.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.sibarum.vexplore.Ui ui;
    private dev.sibarum.vexplore.core.Explorer explorer;
    private dev.sibarum.vexplore.View view;
    private dev.sibarum.vexplore.core.ListFolder listFolder;
    private dev.sibarum.vexplore.core.ListPlaces listPlaces;
    private dev.sibarum.vexplore.core.FindPath findPath;
    private dev.sibarum.vexplore.core.PlanAction planAction;
    private dev.sibarum.vexplore.core.ReadPreview readPreview;
    private dev.sibarum.vexplore.core.SuggestDestinations suggestDestinations;
    private dev.sibarum.vexplore.core.ReadSession readSession;
    private dev.sibarum.vexplore.core.WriteSession writeSession;
    private dev.sibarum.vexplore.core.RunAction runAction;
    private dev.sibarum.vexplore.core.WatchFolder watchFolder;
    private dev.sibarum.vexplore.core.CheckSame checkSame;
    private dev.sibarum.vexplore.HandOff handOff;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.sibarum", "vexplore-gui", "0.2.1-SNAPSHOT",
                "a68d0e24d98c181075a48e157d330ebfb9f81aa4+dirty.70ab9d627a0f",
                java.util.List.of(
                        "dev.sibarum:vexplore-core:0.2.1-SNAPSHOT@a68d0e24d98c181075a48e157d330ebfb9f81aa4+dirty.70ab9d627a0f",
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
                        "dev.vexelray.gui:vexelray-gui-file-icons:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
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
                        "sibarum.imagelib:imagelib-wrapper:0.1.4-SNAPSHOT@6561aac4bed3129c332fc67f93443657b10a281a",
                        "sibarum.imagelib:imagelib-wrapper-api:0.1.4-SNAPSHOT@6561aac4bed3129c332fc67f93443657b10a281a",
                        "sibarum.imagelib:imagelib-wrapper-windows:0.1.4-SNAPSHOT@6561aac4bed3129c332fc67f93443657b10a281a",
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
                "Vexplore", "<built>",
                "",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.sibarum.vexplore-gui";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component dev.sibarum.vexplore.core.Explorer lane=logic\n"
            + "part job dev.sibarum.vexplore.HandOff lane=job\n"
            + "part job dev.sibarum.vexplore.core.FindPath lane=job\n"
            + "part job dev.sibarum.vexplore.core.ListFolder lane=job\n"
            + "part job dev.sibarum.vexplore.core.ListPlaces lane=job\n"
            + "part job dev.sibarum.vexplore.core.PlanAction lane=job\n"
            + "part job dev.sibarum.vexplore.core.ReadPreview lane=job\n"
            + "part job dev.sibarum.vexplore.core.ReadSession lane=job\n"
            + "part job dev.sibarum.vexplore.core.SuggestDestinations lane=job\n"
            + "part job dev.sibarum.vexplore.core.WriteSession lane=job\n"
            + "part source dev.sibarum.vexplore.core.CheckSame lane=own\n"
            + "part source dev.sibarum.vexplore.core.RunAction lane=own\n"
            + "part source dev.sibarum.vexplore.core.WatchFolder lane=own\n"
            + "part view dev.sibarum.vexplore.View lane=gui\n"
            + "hears dev.sibarum.vexplore.HandOff topic=dev.sibarum.vexplore.core.Messages.Handing by=request\n"
            + "hears dev.sibarum.vexplore.View#chipToggled topic=dev.vexelray.gui.widget.Button.Toggled by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#compared topic=dev.sibarum.vexplore.core.Messages.Compared by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#conflict topic=dev.sibarum.vexplore.core.Messages.Conflict by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#crumbNavigated topic=dev.vexelray.gui.widget.Breadcrumb.Navigated by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#docked topic=dev.sibarum.vexplore.core.Messages.Docked by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#fieldSubmitted topic=dev.vexelray.gui.widget.TextField.Submitted by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#folderPicked topic=dev.vexelray.framework.core.Picked by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#fresh topic=dev.sibarum.vexplore.core.Messages.Fresh by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#intent topic=dev.sibarum.vexplore.Intent by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#landed topic=dev.vexelray.gui.widget.ListView.Landed by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#listSelected topic=dev.vexelray.gui.widget.Table.Selected by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#listSorted topic=dev.vexelray.gui.widget.Table.Sorted by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#marks topic=dev.sibarum.vexplore.core.Messages.Marks by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#naming topic=dev.sibarum.vexplore.core.Messages.Naming by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#offers topic=dev.sibarum.vexplore.core.Messages.Offers by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#opened topic=dev.vexelray.framework.core.WindowOpened by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#pair topic=dev.sibarum.vexplore.core.Messages.Pair by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#places topic=dev.sibarum.vexplore.core.Messages.Places by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#queue topic=dev.sibarum.vexplore.core.Messages.Queue by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#recorded topic=dev.sibarum.vexplore.core.Messages.Recorded by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#rowActivated topic=dev.vexelray.gui.widget.ListView.Activated by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#rowClicked topic=dev.vexelray.gui.widget.ListView.Clicked by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#rowMenu topic=dev.vexelray.gui.widget.ListView.Chosen by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#shown topic=dev.sibarum.vexplore.core.Messages.Shown by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#status topic=dev.sibarum.vexplore.core.Messages.Status by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#suggested topic=dev.sibarum.vexplore.core.Messages.Suggested by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.View#summary topic=dev.sibarum.vexplore.core.Messages.Summary by=mailbox capacity=64\n"
            + "hears dev.sibarum.vexplore.core.CheckSame topic=dev.sibarum.vexplore.core.Messages.Check by=start\n"
            + "hears dev.sibarum.vexplore.core.CheckSame topic=dev.sibarum.vexplore.core.Messages.StopCheck by=stop\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Accept by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Activated by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Back by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Carry by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Checked by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Checking by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Chosen by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Destinations by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Destine by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Dropped by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.ForgetMark by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Found by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Freshness by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Go by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.HandedOff by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Hold by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Listed by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Menu by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Navigate by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.OpenWith by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Ordered by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Picked by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Planned by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Previewed by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Progress by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Ran by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.RecallMark by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Recalled by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Redo by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Rename by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Resolve by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Stirred by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Swap by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.TwoFolders by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Undo by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Unqueue by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Unwatched by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Use by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.vexelray.framework.core.Modifiers by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.vexelray.framework.core.Opened by=inbox\n"
            + "hears dev.sibarum.vexplore.core.Explorer topic=dev.vexelray.framework.core.WindowOpened by=inbox\n"
            + "hears dev.sibarum.vexplore.core.FindPath topic=dev.sibarum.vexplore.core.Messages.Find by=request\n"
            + "hears dev.sibarum.vexplore.core.ListFolder topic=dev.sibarum.vexplore.core.Messages.Listing by=request\n"
            + "hears dev.sibarum.vexplore.core.ListPlaces topic=dev.sibarum.vexplore.core.Messages.PlacesWanted by=request\n"
            + "hears dev.sibarum.vexplore.core.PlanAction topic=dev.sibarum.vexplore.core.Messages.Planning by=request\n"
            + "hears dev.sibarum.vexplore.core.ReadPreview topic=dev.sibarum.vexplore.core.Messages.Previewing by=request\n"
            + "hears dev.sibarum.vexplore.core.ReadSession topic=dev.sibarum.vexplore.core.Messages.Recall by=request\n"
            + "hears dev.sibarum.vexplore.core.RunAction topic=dev.sibarum.vexplore.core.Messages.Run by=start\n"
            + "hears dev.sibarum.vexplore.core.RunAction topic=dev.sibarum.vexplore.core.Messages.Stop by=stop\n"
            + "hears dev.sibarum.vexplore.core.SuggestDestinations topic=dev.sibarum.vexplore.core.Messages.Destining by=request\n"
            + "hears dev.sibarum.vexplore.core.WatchFolder topic=dev.sibarum.vexplore.core.Messages.Unwatch by=stop\n"
            + "hears dev.sibarum.vexplore.core.WatchFolder topic=dev.sibarum.vexplore.core.Messages.Watch by=start\n"
            + "hears dev.sibarum.vexplore.core.WriteSession topic=dev.sibarum.vexplore.core.Messages.Remember by=request\n"
            + "sends dev.sibarum.vexplore.HandOff topic=dev.sibarum.vexplore.core.Messages.HandedOff\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.Intent\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Accept\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Activated\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Back\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Carry\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Chosen\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Destine\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Dropped\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.ForgetMark\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Go\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Hold\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Menu\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Navigate\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.OpenWith\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Ordered\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Picked\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.PlacesWanted\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.RecallMark\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Redo\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Rename\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Resolve\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Stop\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Swap\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.TwoFolders\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Undo\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Unqueue\n"
            + "sends dev.sibarum.vexplore.View topic=dev.sibarum.vexplore.core.Messages.Use\n"
            + "sends dev.sibarum.vexplore.View topic=dev.vexelray.framework.core.PickFile\n"
            + "sends dev.sibarum.vexplore.core.CheckSame topic=dev.sibarum.vexplore.core.Messages.Checked\n"
            + "sends dev.sibarum.vexplore.core.CheckSame topic=dev.sibarum.vexplore.core.Messages.Checking\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Check\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Compared\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Conflict\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Destining\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Docked\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Find\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Fresh\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Handing\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Listing\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Marks\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Naming\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Offers\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Pair\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Planning\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Previewing\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Queue\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Recall\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Recorded\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Remember\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Run\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Shown\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Status\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.StopCheck\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Suggested\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Summary\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Unwatch\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.sibarum.vexplore.core.Messages.Watch\n"
            + "sends dev.sibarum.vexplore.core.Explorer topic=dev.vexelray.framework.core.Open\n"
            + "sends dev.sibarum.vexplore.core.FindPath topic=dev.sibarum.vexplore.core.Messages.Found\n"
            + "sends dev.sibarum.vexplore.core.ListFolder topic=dev.sibarum.vexplore.core.Messages.Listed\n"
            + "sends dev.sibarum.vexplore.core.ListPlaces topic=dev.sibarum.vexplore.core.Messages.Places\n"
            + "sends dev.sibarum.vexplore.core.PlanAction topic=dev.sibarum.vexplore.core.Messages.Planned\n"
            + "sends dev.sibarum.vexplore.core.ReadPreview topic=dev.sibarum.vexplore.core.Messages.Previewed\n"
            + "sends dev.sibarum.vexplore.core.ReadSession topic=dev.sibarum.vexplore.core.Messages.Recalled\n"
            + "sends dev.sibarum.vexplore.core.RunAction topic=dev.sibarum.vexplore.core.Messages.Progress\n"
            + "sends dev.sibarum.vexplore.core.RunAction topic=dev.sibarum.vexplore.core.Messages.Ran\n"
            + "sends dev.sibarum.vexplore.core.SuggestDestinations topic=dev.sibarum.vexplore.core.Messages.Destinations\n"
            + "sends dev.sibarum.vexplore.core.WatchFolder topic=dev.sibarum.vexplore.core.Messages.Freshness\n"
            + "sends dev.sibarum.vexplore.core.WatchFolder topic=dev.sibarum.vexplore.core.Messages.Stirred\n"
            + "sends dev.sibarum.vexplore.core.WatchFolder topic=dev.sibarum.vexplore.core.Messages.Unwatched\n"
            + "topic dev.sibarum.vexplore.Intent kind=" + (dev.sibarum.vexplore.Intent.INTENTS.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.Intent.INTENTS.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Accept kind=" + (dev.sibarum.vexplore.core.Messages.ACCEPT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.ACCEPT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Activated kind=" + (dev.sibarum.vexplore.core.Messages.ACTIVATED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.ACTIVATED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Back kind=" + (dev.sibarum.vexplore.core.Messages.BACK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.BACK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Carry kind=" + (dev.sibarum.vexplore.core.Messages.CARRY_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.CARRY_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Check kind=" + (dev.sibarum.vexplore.core.Messages.CHECK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.CHECK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Checked kind=" + (dev.sibarum.vexplore.core.Messages.CHECKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.CHECKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Checking kind=" + (dev.sibarum.vexplore.core.Messages.CHECKING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.CHECKING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Chosen kind=" + (dev.sibarum.vexplore.core.Messages.CHOSEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.CHOSEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Compared kind=" + (dev.sibarum.vexplore.core.Messages.COMPARED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.COMPARED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Conflict kind=" + (dev.sibarum.vexplore.core.Messages.CONFLICT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.CONFLICT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Destinations kind=" + (dev.sibarum.vexplore.core.Messages.DESTINATIONS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.DESTINATIONS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Destine kind=" + (dev.sibarum.vexplore.core.Messages.DESTINE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.DESTINE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Destining kind=" + (dev.sibarum.vexplore.core.Messages.DESTINING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.DESTINING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Docked kind=" + (dev.sibarum.vexplore.core.Messages.DOCKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.DOCKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Dropped kind=" + (dev.sibarum.vexplore.core.Messages.DROPPED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.DROPPED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Find kind=" + (dev.sibarum.vexplore.core.Messages.FIND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.FIND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.ForgetMark kind=" + (dev.sibarum.vexplore.core.Messages.FORGET_MARK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.FORGET_MARK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Found kind=" + (dev.sibarum.vexplore.core.Messages.FOUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.FOUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Fresh kind=" + (dev.sibarum.vexplore.core.Messages.FRESH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.FRESH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Freshness kind=" + (dev.sibarum.vexplore.core.Messages.FRESHNESS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.FRESHNESS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Go kind=" + (dev.sibarum.vexplore.core.Messages.GO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.GO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.HandedOff kind=" + (dev.sibarum.vexplore.core.Messages.HANDED_OFF_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.HANDED_OFF_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Handing kind=" + (dev.sibarum.vexplore.core.Messages.HANDING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.HANDING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Hold kind=" + (dev.sibarum.vexplore.core.Messages.HOLD_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.HOLD_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Listed kind=" + (dev.sibarum.vexplore.core.Messages.LISTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.LISTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Listing kind=" + (dev.sibarum.vexplore.core.Messages.LISTING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.LISTING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Marks kind=" + (dev.sibarum.vexplore.core.Messages.MARKS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.MARKS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Menu kind=" + (dev.sibarum.vexplore.core.Messages.MENU_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.MENU_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Naming kind=" + (dev.sibarum.vexplore.core.Messages.NAMING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.NAMING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Navigate kind=" + (dev.sibarum.vexplore.core.Messages.NAVIGATE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.NAVIGATE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Offers kind=" + (dev.sibarum.vexplore.core.Messages.OFFERS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.OFFERS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.OpenWith kind=" + (dev.sibarum.vexplore.core.Messages.OPEN_WITH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.OPEN_WITH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Ordered kind=" + (dev.sibarum.vexplore.core.Messages.ORDERED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.ORDERED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Pair kind=" + (dev.sibarum.vexplore.core.Messages.PAIR_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.PAIR_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Picked kind=" + (dev.sibarum.vexplore.core.Messages.PICKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.PICKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Places kind=" + (dev.sibarum.vexplore.core.Messages.PLACES_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.PLACES_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.PlacesWanted kind=" + (dev.sibarum.vexplore.core.Messages.PLACES_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.PLACES_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Planned kind=" + (dev.sibarum.vexplore.core.Messages.PLANNED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.PLANNED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Planning kind=" + (dev.sibarum.vexplore.core.Messages.PLANNING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.PLANNING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Previewed kind=" + (dev.sibarum.vexplore.core.Messages.PREVIEWED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.PREVIEWED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Previewing kind=" + (dev.sibarum.vexplore.core.Messages.PREVIEWING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.PREVIEWING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Progress kind=" + (dev.sibarum.vexplore.core.Messages.PROGRESS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.PROGRESS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Queue kind=" + (dev.sibarum.vexplore.core.Messages.QUEUE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.QUEUE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Ran kind=" + (dev.sibarum.vexplore.core.Messages.RAN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.RAN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Recall kind=" + (dev.sibarum.vexplore.core.Messages.RECALL_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.RECALL_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.RecallMark kind=" + (dev.sibarum.vexplore.core.Messages.RECALL_MARK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.RECALL_MARK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Recalled kind=" + (dev.sibarum.vexplore.core.Messages.RECALLED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.RECALLED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Recorded kind=" + (dev.sibarum.vexplore.core.Messages.RECORDED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.RECORDED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Redo kind=" + (dev.sibarum.vexplore.core.Messages.REDO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.REDO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Remember kind=" + (dev.sibarum.vexplore.core.Messages.REMEMBER_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.REMEMBER_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Rename kind=" + (dev.sibarum.vexplore.core.Messages.RENAME_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.RENAME_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Resolve kind=" + (dev.sibarum.vexplore.core.Messages.RESOLVE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.RESOLVE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Run kind=" + (dev.sibarum.vexplore.core.Messages.RUN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.RUN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Shown kind=" + (dev.sibarum.vexplore.core.Messages.SHOWN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.SHOWN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Status kind=" + (dev.sibarum.vexplore.core.Messages.STATUS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.STATUS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Stirred kind=" + (dev.sibarum.vexplore.core.Messages.STIRRED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.STIRRED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Stop kind=" + (dev.sibarum.vexplore.core.Messages.STOP_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.STOP_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.StopCheck kind=" + (dev.sibarum.vexplore.core.Messages.STOP_CHECK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.STOP_CHECK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Suggested kind=" + (dev.sibarum.vexplore.core.Messages.SUGGESTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.SUGGESTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Summary kind=" + (dev.sibarum.vexplore.core.Messages.SUMMARY_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.SUMMARY_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Swap kind=" + (dev.sibarum.vexplore.core.Messages.SWAP_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.SWAP_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.TwoFolders kind=" + (dev.sibarum.vexplore.core.Messages.TWO_FOLDERS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.TWO_FOLDERS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Undo kind=" + (dev.sibarum.vexplore.core.Messages.UNDO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.UNDO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Unqueue kind=" + (dev.sibarum.vexplore.core.Messages.UNQUEUE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.UNQUEUE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Unwatch kind=" + (dev.sibarum.vexplore.core.Messages.UNWATCH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.UNWATCH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Unwatched kind=" + (dev.sibarum.vexplore.core.Messages.UNWATCHED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.UNWATCHED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Use kind=" + (dev.sibarum.vexplore.core.Messages.USE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.USE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.vexplore.core.Messages.Watch kind=" + (dev.sibarum.vexplore.core.Messages.WATCH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.vexplore.core.Messages.WATCH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Modifiers kind=" + (dev.vexelray.framework.core.Modifiers.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Modifiers.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Open kind=" + (dev.vexelray.framework.core.Open.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Open.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Opened kind=" + (dev.vexelray.framework.core.Opened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Opened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.PickFile kind=" + (dev.vexelray.framework.core.PickFile.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.PickFile.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Picked kind=" + (dev.vexelray.framework.core.Picked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Picked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Breadcrumb.Navigated kind=" + (dev.vexelray.gui.widget.Breadcrumb.NAVIGATED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Breadcrumb.NAVIGATED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Toggled kind=" + (dev.vexelray.gui.widget.Button.TOGGLED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.TOGGLED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Activated kind=" + (dev.vexelray.gui.widget.ListView.ACTIVATED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.ACTIVATED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Chosen kind=" + (dev.vexelray.gui.widget.ListView.CHOSEN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.CHOSEN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Clicked kind=" + (dev.vexelray.gui.widget.ListView.CLICKED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.CLICKED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Landed kind=" + (dev.vexelray.gui.widget.ListView.LANDED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.LANDED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Table.Selected kind=" + (dev.vexelray.gui.widget.Table.SELECTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Table.SELECTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Table.Sorted kind=" + (dev.vexelray.gui.widget.Table.SORTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Table.SORTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Submitted kind=" + (dev.vexelray.gui.widget.TextField.SUBMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.SUBMITTED.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.sibarum.vexplore.Intent.INTENTS,
                dev.sibarum.vexplore.core.Messages.ACCEPT_TOPIC,
                dev.sibarum.vexplore.core.Messages.ACTIVATED_TOPIC,
                dev.sibarum.vexplore.core.Messages.BACK_TOPIC,
                dev.sibarum.vexplore.core.Messages.CARRY_TOPIC,
                dev.sibarum.vexplore.core.Messages.CHECK_TOPIC,
                dev.sibarum.vexplore.core.Messages.CHECKED_TOPIC,
                dev.sibarum.vexplore.core.Messages.CHECKING_TOPIC,
                dev.sibarum.vexplore.core.Messages.CHOSEN_TOPIC,
                dev.sibarum.vexplore.core.Messages.COMPARED_TOPIC,
                dev.sibarum.vexplore.core.Messages.CONFLICT_TOPIC,
                dev.sibarum.vexplore.core.Messages.DESTINATIONS_TOPIC,
                dev.sibarum.vexplore.core.Messages.DESTINE_TOPIC,
                dev.sibarum.vexplore.core.Messages.DESTINING_TOPIC,
                dev.sibarum.vexplore.core.Messages.DOCKED_TOPIC,
                dev.sibarum.vexplore.core.Messages.DROPPED_TOPIC,
                dev.sibarum.vexplore.core.Messages.FIND_TOPIC,
                dev.sibarum.vexplore.core.Messages.FORGET_MARK_TOPIC,
                dev.sibarum.vexplore.core.Messages.FOUND_TOPIC,
                dev.sibarum.vexplore.core.Messages.FRESH_TOPIC,
                dev.sibarum.vexplore.core.Messages.FRESHNESS_TOPIC,
                dev.sibarum.vexplore.core.Messages.GO_TOPIC,
                dev.sibarum.vexplore.core.Messages.HANDED_OFF_TOPIC,
                dev.sibarum.vexplore.core.Messages.HANDING_TOPIC,
                dev.sibarum.vexplore.core.Messages.HOLD_TOPIC,
                dev.sibarum.vexplore.core.Messages.LISTED_TOPIC,
                dev.sibarum.vexplore.core.Messages.LISTING_TOPIC,
                dev.sibarum.vexplore.core.Messages.MARKS_TOPIC,
                dev.sibarum.vexplore.core.Messages.MENU_TOPIC,
                dev.sibarum.vexplore.core.Messages.NAMING_TOPIC,
                dev.sibarum.vexplore.core.Messages.NAVIGATE_TOPIC,
                dev.sibarum.vexplore.core.Messages.OFFERS_TOPIC,
                dev.sibarum.vexplore.core.Messages.OPEN_WITH_TOPIC,
                dev.sibarum.vexplore.core.Messages.ORDERED_TOPIC,
                dev.sibarum.vexplore.core.Messages.PAIR_TOPIC,
                dev.sibarum.vexplore.core.Messages.PICKED_TOPIC,
                dev.sibarum.vexplore.core.Messages.PLACES_TOPIC,
                dev.sibarum.vexplore.core.Messages.PLACES_WANTED_TOPIC,
                dev.sibarum.vexplore.core.Messages.PLANNED_TOPIC,
                dev.sibarum.vexplore.core.Messages.PLANNING_TOPIC,
                dev.sibarum.vexplore.core.Messages.PREVIEWED_TOPIC,
                dev.sibarum.vexplore.core.Messages.PREVIEWING_TOPIC,
                dev.sibarum.vexplore.core.Messages.PROGRESS_TOPIC,
                dev.sibarum.vexplore.core.Messages.QUEUE_TOPIC,
                dev.sibarum.vexplore.core.Messages.RAN_TOPIC,
                dev.sibarum.vexplore.core.Messages.RECALL_TOPIC,
                dev.sibarum.vexplore.core.Messages.RECALL_MARK_TOPIC,
                dev.sibarum.vexplore.core.Messages.RECALLED_TOPIC,
                dev.sibarum.vexplore.core.Messages.RECORDED_TOPIC,
                dev.sibarum.vexplore.core.Messages.REDO_TOPIC,
                dev.sibarum.vexplore.core.Messages.REMEMBER_TOPIC,
                dev.sibarum.vexplore.core.Messages.RENAME_TOPIC,
                dev.sibarum.vexplore.core.Messages.RESOLVE_TOPIC,
                dev.sibarum.vexplore.core.Messages.RUN_TOPIC,
                dev.sibarum.vexplore.core.Messages.SHOWN_TOPIC,
                dev.sibarum.vexplore.core.Messages.STATUS_TOPIC,
                dev.sibarum.vexplore.core.Messages.STIRRED_TOPIC,
                dev.sibarum.vexplore.core.Messages.STOP_TOPIC,
                dev.sibarum.vexplore.core.Messages.STOP_CHECK_TOPIC,
                dev.sibarum.vexplore.core.Messages.SUGGESTED_TOPIC,
                dev.sibarum.vexplore.core.Messages.SUMMARY_TOPIC,
                dev.sibarum.vexplore.core.Messages.SWAP_TOPIC,
                dev.sibarum.vexplore.core.Messages.TWO_FOLDERS_TOPIC,
                dev.sibarum.vexplore.core.Messages.UNDO_TOPIC,
                dev.sibarum.vexplore.core.Messages.UNQUEUE_TOPIC,
                dev.sibarum.vexplore.core.Messages.UNWATCH_TOPIC,
                dev.sibarum.vexplore.core.Messages.UNWATCHED_TOPIC,
                dev.sibarum.vexplore.core.Messages.USE_TOPIC,
                dev.sibarum.vexplore.core.Messages.WATCH_TOPIC,
                dev.vexelray.framework.core.Modifiers.TOPIC,
                dev.vexelray.framework.core.Open.TOPIC,
                dev.vexelray.framework.core.Opened.TOPIC,
                dev.vexelray.framework.core.PickFile.TOPIC,
                dev.vexelray.framework.core.Picked.TOPIC,
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.widget.Breadcrumb.NAVIGATED,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.Button.TOGGLED,
                dev.vexelray.gui.widget.ListView.ACTIVATED,
                dev.vexelray.gui.widget.ListView.CHOSEN,
                dev.vexelray.gui.widget.ListView.CLICKED,
                dev.vexelray.gui.widget.ListView.LANDED,
                dev.vexelray.gui.widget.Table.SELECTED,
                dev.vexelray.gui.widget.Table.SORTED,
                dev.vexelray.gui.widget.TextField.SUBMITTED);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new VexploreAppWiring();
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of();
    }

    @Override
    public String icon() {
        return "/vexplore.ico";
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
    dev.sibarum.vexplore.Ui ui() {
        return ui;
    }

    /** The {@code explorer} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.Explorer explorer() {
        return explorer;
    }

    /** The {@code view} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.View view() {
        return view;
    }

    /** The {@code listFolder} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.ListFolder listFolder() {
        return listFolder;
    }

    /** The {@code listPlaces} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.ListPlaces listPlaces() {
        return listPlaces;
    }

    /** The {@code findPath} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.FindPath findPath() {
        return findPath;
    }

    /** The {@code planAction} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.PlanAction planAction() {
        return planAction;
    }

    /** The {@code readPreview} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.ReadPreview readPreview() {
        return readPreview;
    }

    /** The {@code suggestDestinations} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.SuggestDestinations suggestDestinations() {
        return suggestDestinations;
    }

    /** The {@code readSession} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.ReadSession readSession() {
        return readSession;
    }

    /** The {@code writeSession} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.WriteSession writeSession() {
        return writeSession;
    }

    /** The {@code runAction} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.RunAction runAction() {
        return runAction;
    }

    /** The {@code watchFolder} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.WatchFolder watchFolder() {
        return watchFolder;
    }

    /** The {@code checkSame} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.core.CheckSame checkSame() {
        return checkSame;
    }

    /** The {@code handOff} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.vexplore.HandOff handOff() {
        return handOff;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
        explorer = new dev.sibarum.vexplore.core.Explorer(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.sibarum.vexplore.core.Explorer", "<default>", dev.vexelray.framework.core.WindowOpened.TOPIC, dev.sibarum.vexplore.core.Messages.RECALLED_TOPIC, dev.sibarum.vexplore.core.Messages.GO_TOPIC, dev.sibarum.vexplore.core.Messages.FOUND_TOPIC, dev.sibarum.vexplore.core.Messages.NAVIGATE_TOPIC, dev.sibarum.vexplore.core.Messages.LISTED_TOPIC, dev.sibarum.vexplore.core.Messages.CHOSEN_TOPIC, dev.sibarum.vexplore.core.Messages.ACTIVATED_TOPIC, dev.vexelray.framework.core.Opened.TOPIC, dev.vexelray.framework.core.Modifiers.TOPIC, dev.sibarum.vexplore.core.Messages.ORDERED_TOPIC, dev.sibarum.vexplore.core.Messages.PICKED_TOPIC, dev.sibarum.vexplore.core.Messages.CARRY_TOPIC, dev.sibarum.vexplore.core.Messages.PROGRESS_TOPIC, dev.sibarum.vexplore.core.Messages.RAN_TOPIC, dev.sibarum.vexplore.core.Messages.UNDO_TOPIC, dev.sibarum.vexplore.core.Messages.REDO_TOPIC, dev.sibarum.vexplore.core.Messages.DESTINATIONS_TOPIC, dev.sibarum.vexplore.core.Messages.DESTINE_TOPIC, dev.sibarum.vexplore.core.Messages.PLANNED_TOPIC, dev.sibarum.vexplore.core.Messages.RENAME_TOPIC, dev.sibarum.vexplore.core.Messages.RECALL_MARK_TOPIC, dev.sibarum.vexplore.core.Messages.FORGET_MARK_TOPIC, dev.sibarum.vexplore.core.Messages.PREVIEWED_TOPIC, dev.sibarum.vexplore.core.Messages.OPEN_WITH_TOPIC, dev.sibarum.vexplore.core.Messages.HANDED_OFF_TOPIC, dev.sibarum.vexplore.core.Messages.MENU_TOPIC, dev.sibarum.vexplore.core.Messages.STIRRED_TOPIC, dev.sibarum.vexplore.core.Messages.UNWATCHED_TOPIC, dev.sibarum.vexplore.core.Messages.FRESHNESS_TOPIC, dev.sibarum.vexplore.core.Messages.USE_TOPIC, dev.sibarum.vexplore.core.Messages.TWO_FOLDERS_TOPIC, dev.sibarum.vexplore.core.Messages.SWAP_TOPIC, dev.sibarum.vexplore.core.Messages.BACK_TOPIC, dev.sibarum.vexplore.core.Messages.DROPPED_TOPIC, dev.sibarum.vexplore.core.Messages.ACCEPT_TOPIC, dev.sibarum.vexplore.core.Messages.CHECKING_TOPIC, dev.sibarum.vexplore.core.Messages.CHECKED_TOPIC, dev.sibarum.vexplore.core.Messages.RESOLVE_TOPIC, dev.sibarum.vexplore.core.Messages.UNQUEUE_TOPIC, dev.sibarum.vexplore.core.Messages.HOLD_TOPIC));
        listFolder = new dev.sibarum.vexplore.core.ListFolder();
        if (listFolder != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.vexplore.core.ListFolder", dev.sibarum.vexplore.core.Messages.LISTING_TOPIC, listFolder::run, dev.sibarum.vexplore.core.Messages.LISTED_TOPIC);
        }
        listPlaces = new dev.sibarum.vexplore.core.ListPlaces();
        if (listPlaces != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.vexplore.core.ListPlaces", dev.sibarum.vexplore.core.Messages.PLACES_WANTED_TOPIC, listPlaces::run, dev.sibarum.vexplore.core.Messages.PLACES_TOPIC);
        }
        findPath = new dev.sibarum.vexplore.core.FindPath();
        if (findPath != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.vexplore.core.FindPath", dev.sibarum.vexplore.core.Messages.FIND_TOPIC, findPath::run, dev.sibarum.vexplore.core.Messages.FOUND_TOPIC);
        }
        planAction = new dev.sibarum.vexplore.core.PlanAction();
        if (planAction != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.vexplore.core.PlanAction", dev.sibarum.vexplore.core.Messages.PLANNING_TOPIC, planAction::run, dev.sibarum.vexplore.core.Messages.PLANNED_TOPIC);
        }
        readPreview = new dev.sibarum.vexplore.core.ReadPreview();
        if (readPreview != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.vexplore.core.ReadPreview", dev.sibarum.vexplore.core.Messages.PREVIEWING_TOPIC, readPreview::run, dev.sibarum.vexplore.core.Messages.PREVIEWED_TOPIC);
        }
        suggestDestinations = new dev.sibarum.vexplore.core.SuggestDestinations();
        if (suggestDestinations != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.vexplore.core.SuggestDestinations", dev.sibarum.vexplore.core.Messages.DESTINING_TOPIC, suggestDestinations::run, dev.sibarum.vexplore.core.Messages.DESTINATIONS_TOPIC);
        }
        readSession = new dev.sibarum.vexplore.core.ReadSession(shell.settings(), shell.launch());
        if (readSession != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.vexplore.core.ReadSession", dev.sibarum.vexplore.core.Messages.RECALL_TOPIC, readSession::run, dev.sibarum.vexplore.core.Messages.RECALLED_TOPIC);
        }
        writeSession = new dev.sibarum.vexplore.core.WriteSession(shell.settings());
        if (writeSession != null) {
            dev.vexelray.framework.shell.Jobs.effect(shell, "dev.sibarum.vexplore.core.WriteSession", dev.sibarum.vexplore.core.Messages.REMEMBER_TOPIC, writeSession::run);
        }
        runAction = new dev.sibarum.vexplore.core.RunAction(dev.vexelray.framework.shell.Sources.sender(shell, "dev.sibarum.vexplore.core.RunAction", dev.sibarum.vexplore.core.Messages.PROGRESS_TOPIC));
        if (runAction != null) {
            dev.vexelray.framework.shell.Sources.run(shell, "dev.sibarum.vexplore.core.RunAction", "run-action", dev.sibarum.vexplore.core.Messages.RUN_TOPIC, (request, closer) -> runAction.run(request), dev.sibarum.vexplore.core.Messages.RAN_TOPIC, dev.sibarum.vexplore.core.Messages.STOP_TOPIC);
        }
        watchFolder = new dev.sibarum.vexplore.core.WatchFolder(dev.vexelray.framework.shell.Sources.sender(shell, "dev.sibarum.vexplore.core.WatchFolder", dev.sibarum.vexplore.core.Messages.STIRRED_TOPIC), dev.vexelray.framework.shell.Sources.sender(shell, "dev.sibarum.vexplore.core.WatchFolder", dev.sibarum.vexplore.core.Messages.FRESHNESS_TOPIC));
        if (watchFolder != null) {
            dev.vexelray.framework.shell.Sources.run(shell, "dev.sibarum.vexplore.core.WatchFolder", "watch-folder", dev.sibarum.vexplore.core.Messages.WATCH_TOPIC, (request, closer) -> watchFolder.run(request), dev.sibarum.vexplore.core.Messages.UNWATCHED_TOPIC, dev.sibarum.vexplore.core.Messages.UNWATCH_TOPIC);
        }
        checkSame = new dev.sibarum.vexplore.core.CheckSame(dev.vexelray.framework.shell.Sources.sender(shell, "dev.sibarum.vexplore.core.CheckSame", dev.sibarum.vexplore.core.Messages.CHECKING_TOPIC));
        if (checkSame != null) {
            dev.vexelray.framework.shell.Sources.run(shell, "dev.sibarum.vexplore.core.CheckSame", "check-same", dev.sibarum.vexplore.core.Messages.CHECK_TOPIC, (request, closer) -> checkSame.run(request), dev.sibarum.vexplore.core.Messages.CHECKED_TOPIC, dev.sibarum.vexplore.core.Messages.STOP_CHECK_TOPIC);
        }
        handOff = new dev.sibarum.vexplore.HandOff();
        if (handOff != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.vexplore.HandOff", dev.sibarum.vexplore.core.Messages.HANDING_TOPIC, handOff::run, dev.sibarum.vexplore.core.Messages.HANDED_OFF_TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), shell.titleBar());
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "View");
        }
        view = new dev.sibarum.vexplore.View(shell.gui(), shell.keymap(), ui, shell.senders().to(dev.sibarum.vexplore.core.Messages.GO_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.NAVIGATE_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.CHOSEN_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.ORDERED_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.ACTIVATED_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.PICKED_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.CARRY_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.STOP_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.UNDO_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.REDO_TOPIC), shell.senders().to(dev.vexelray.framework.core.PickFile.TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.DESTINE_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.RENAME_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.RECALL_MARK_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.FORGET_MARK_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.OPEN_WITH_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.MENU_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.USE_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.TWO_FOLDERS_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.SWAP_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.PLACES_WANTED_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.BACK_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.DROPPED_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.ACCEPT_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.RESOLVE_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.UNQUEUE_TOPIC), shell.senders().to(dev.sibarum.vexplore.core.Messages.HOLD_TOPIC), shell.senders().to(dev.sibarum.vexplore.Intent.INTENTS));
        if (view != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#intent", dev.sibarum.vexplore.Intent.INTENTS, view::intent, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#shown", dev.sibarum.vexplore.core.Messages.SHOWN_TOPIC, view::shown, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#pair", dev.sibarum.vexplore.core.Messages.PAIR_TOPIC, view::pair, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#summary", dev.sibarum.vexplore.core.Messages.SUMMARY_TOPIC, view::summary, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#status", dev.sibarum.vexplore.core.Messages.STATUS_TOPIC, view::status, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#suggested", dev.sibarum.vexplore.core.Messages.SUGGESTED_TOPIC, view::suggested, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#offers", dev.sibarum.vexplore.core.Messages.OFFERS_TOPIC, view::offers, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#queue", dev.sibarum.vexplore.core.Messages.QUEUE_TOPIC, view::queue, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#conflict", dev.sibarum.vexplore.core.Messages.CONFLICT_TOPIC, view::conflict, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#opened", dev.vexelray.framework.core.WindowOpened.TOPIC, view::opened, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#places", dev.sibarum.vexplore.core.Messages.PLACES_TOPIC, view::places, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#fieldSubmitted", dev.vexelray.gui.widget.TextField.SUBMITTED, view::fieldSubmitted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#crumbNavigated", dev.vexelray.gui.widget.Breadcrumb.NAVIGATED, view::crumbNavigated, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#listSelected", dev.vexelray.gui.widget.Table.SELECTED, view::listSelected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#listSorted", dev.vexelray.gui.widget.Table.SORTED, view::listSorted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#rowActivated", dev.vexelray.gui.widget.ListView.ACTIVATED, view::rowActivated, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#rowClicked", dev.vexelray.gui.widget.ListView.CLICKED, view::rowClicked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#landed", dev.vexelray.gui.widget.ListView.LANDED, view::landed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#rowMenu", dev.vexelray.gui.widget.ListView.CHOSEN, view::rowMenu, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#chipToggled", dev.vexelray.gui.widget.Button.TOGGLED, view::chipToggled, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#pressed", dev.vexelray.gui.widget.Button.PRESSED, view::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#docked", dev.sibarum.vexplore.core.Messages.DOCKED_TOPIC, view::docked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#fresh", dev.sibarum.vexplore.core.Messages.FRESH_TOPIC, view::fresh, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#marks", dev.sibarum.vexplore.core.Messages.MARKS_TOPIC, view::marks, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#naming", dev.sibarum.vexplore.core.Messages.NAMING_TOPIC, view::naming, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#folderPicked", dev.vexelray.framework.core.Picked.TOPIC, view::folderPicked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#compared", dev.sibarum.vexplore.core.Messages.COMPARED_TOPIC, view::compared, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.vexplore.View#recorded", dev.sibarum.vexplore.core.Messages.RECORDED_TOPIC, view::recorded, 64);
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
