package dev.vexelray.fourmat;

/**
 * What {@link FourMatApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class FourMatAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "vex-4mat", "4mat", 1180, 720,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.vexelray.fourmat.Recipes recipes = new dev.vexelray.fourmat.Recipes();
    private final dev.vexelray.fourmat.examples.Examples examples2 = new dev.vexelray.fourmat.examples.Examples();
    private final dev.vexelray.fourmat.examples.later.LaterParts laterParts = new dev.vexelray.fourmat.examples.later.LaterParts();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.vexelray.fourmat.Ui ui;
    private dev.vexelray.fourmat.examples.ExamplesWindow examples;
    private dev.vexelray.fourmat.examples.ExamplesList page;
    private dev.vexelray.fourmat.examples.later.LaterPanel later;
    private dev.vexelray.fourmat.examples.Example laterExample;
    private dev.vexelray.fourmat.core.Editor editor;
    private dev.vexelray.fourmat.View view;
    private dev.vexelray.fourmat.examples.ExamplesView examplesView;
    private dev.vexelray.fourmat.examples.later.LaterView laterView;
    private dev.vexelray.fourmat.core.examples.later.Later later2;
    private dev.vexelray.fourmat.core.ReadFile readFile;
    private dev.vexelray.fourmat.core.WriteFile writeFile;
    private dev.vexelray.fourmat.core.FindPath findPath;
    private dev.vexelray.fourmat.core.CreateFile createFile;
    private dev.vexelray.fourmat.core.ReadSession readSession;
    private dev.vexelray.fourmat.core.ListFolder listFolder;
    private dev.vexelray.fourmat.core.MarkText markText;
    private dev.vexelray.fourmat.core.WriteSession writeSession;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.vexelray.fourmat", "vex-4mat-gui", "0.2.0-SNAPSHOT",
                "172fd57b9cb417959d3b2829ee85ad54e128030e",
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
                        "dev.vexelray.fourmat:vex-4mat-core:0.2.0-SNAPSHOT@172fd57b9cb417959d3b2829ee85ad54e128030e",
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
                "4mat", "<built>",
                "",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.vexelray.fourmat.vex-4mat-gui";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component dev.vexelray.fourmat.core.Editor lane=logic\n"
            + "part component dev.vexelray.fourmat.core.examples.later.Later lane=logic\n"
            + "part job dev.vexelray.fourmat.core.CreateFile lane=job\n"
            + "part job dev.vexelray.fourmat.core.FindPath lane=job\n"
            + "part job dev.vexelray.fourmat.core.ListFolder lane=job\n"
            + "part job dev.vexelray.fourmat.core.MarkText lane=job\n"
            + "part job dev.vexelray.fourmat.core.ReadFile lane=job\n"
            + "part job dev.vexelray.fourmat.core.ReadSession lane=job\n"
            + "part job dev.vexelray.fourmat.core.WriteFile lane=job\n"
            + "part job dev.vexelray.fourmat.core.WriteSession lane=job\n"
            + "part view dev.vexelray.fourmat.View lane=gui\n"
            + "part view dev.vexelray.fourmat.examples.ExamplesView lane=gui\n"
            + "part view dev.vexelray.fourmat.examples.later.LaterView lane=gui\n"
            + "hears dev.vexelray.fourmat.View#addTab topic=dev.vexelray.fourmat.core.Messages.AddTab by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#caption topic=dev.vexelray.fourmat.core.Messages.Caption by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#closeTabs topic=dev.vexelray.fourmat.core.Messages.CloseTabs by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#fieldCaret topic=dev.vexelray.gui.widget.TextField.Caret by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#fieldChanged topic=dev.vexelray.gui.widget.TextField.Changed by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#fieldSubmitted topic=dev.vexelray.gui.widget.TextField.Submitted by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#flush topic=dev.vexelray.fourmat.core.Messages.Flush by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#frontTab topic=dev.vexelray.fourmat.core.Messages.FrontTab by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#intent topic=dev.vexelray.fourmat.Intent by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#listed topic=dev.vexelray.fourmat.core.Messages.Listed by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#marked topic=dev.vexelray.fourmat.core.Messages.Marked by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#retitle topic=dev.vexelray.fourmat.core.Messages.Retitle by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#saveFailed topic=dev.vexelray.fourmat.core.Messages.SaveFailed by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#showFolder topic=dev.vexelray.fourmat.core.Messages.ShowFolder by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#status topic=dev.vexelray.fourmat.core.Messages.Status by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#tabChosen topic=dev.vexelray.gui.widget.Tabs.Chosen by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#tabSelected topic=dev.vexelray.gui.widget.Tabs.Selected by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#treeActivated topic=dev.vexelray.gui.widget.TreeView.Activated by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#treeChosen topic=dev.vexelray.gui.widget.TreeView.Chosen by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#treeRevealed topic=dev.vexelray.gui.widget.TreeView.Revealed by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#treeSelected topic=dev.vexelray.gui.widget.TreeView.Selected by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.View#treeWanted topic=dev.vexelray.gui.widget.TreeView.ChildrenWanted by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.core.CreateFile topic=dev.vexelray.fourmat.core.Messages.Create by=request\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Close by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Created by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Edited by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.FileRead by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Found by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Fronted by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Go by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Open by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Recalled by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Save by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Written by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.framework.core.Answer by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.framework.core.CloseRequested by=inbox\n"
            + "hears dev.vexelray.fourmat.core.Editor topic=dev.vexelray.framework.core.WindowOpened by=inbox\n"
            + "hears dev.vexelray.fourmat.core.FindPath topic=dev.vexelray.fourmat.core.Messages.Find by=request\n"
            + "hears dev.vexelray.fourmat.core.ListFolder topic=dev.vexelray.fourmat.core.Messages.Listing by=request\n"
            + "hears dev.vexelray.fourmat.core.MarkText topic=dev.vexelray.fourmat.core.Messages.Mark by=request\n"
            + "hears dev.vexelray.fourmat.core.ReadFile topic=dev.vexelray.fourmat.core.Messages.Read by=request\n"
            + "hears dev.vexelray.fourmat.core.ReadSession topic=dev.vexelray.fourmat.core.Messages.Recall by=request\n"
            + "hears dev.vexelray.fourmat.core.WriteFile topic=dev.vexelray.fourmat.core.Messages.Write by=request\n"
            + "hears dev.vexelray.fourmat.core.WriteSession topic=dev.vexelray.fourmat.core.Messages.Remember by=request\n"
            + "hears dev.vexelray.fourmat.core.examples.later.Later topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.NeverMind by=inbox\n"
            + "hears dev.vexelray.fourmat.core.examples.later.Later topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.RemindMe by=inbox\n"
            + "hears dev.vexelray.fourmat.core.examples.later.Later topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.Typed by=inbox\n"
            + "hears dev.vexelray.fourmat.examples.ExamplesView#chosen topic=dev.vexelray.gui.widget.ListView.Selected by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.examples.later.LaterView#changed topic=dev.vexelray.gui.widget.TextField.Changed by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.examples.later.LaterView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.examples.later.LaterView#reminders topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.Reminders by=mailbox capacity=64\n"
            + "hears dev.vexelray.fourmat.examples.later.LaterView#settled topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.Settled by=mailbox capacity=64\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.fourmat.Intent\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.fourmat.core.Messages.Close\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.fourmat.core.Messages.Edited\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.fourmat.core.Messages.Fronted\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.fourmat.core.Messages.Go\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.fourmat.core.Messages.Listing\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.fourmat.core.Messages.Mark\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.fourmat.core.Messages.Open\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.fourmat.core.Messages.Save\n"
            + "sends dev.vexelray.fourmat.View topic=dev.vexelray.gui.widget.TreeView.Children\n"
            + "sends dev.vexelray.fourmat.core.CreateFile topic=dev.vexelray.fourmat.core.Messages.Created\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.AddTab\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Caption\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.CloseTabs\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Create\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Find\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Flush\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.FrontTab\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Read\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Recall\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Remember\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Retitle\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.SaveFailed\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.ShowFolder\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Status\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.fourmat.core.Messages.Write\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.framework.core.Ask\n"
            + "sends dev.vexelray.fourmat.core.Editor topic=dev.vexelray.framework.core.CloseAnswer\n"
            + "sends dev.vexelray.fourmat.core.FindPath topic=dev.vexelray.fourmat.core.Messages.Found\n"
            + "sends dev.vexelray.fourmat.core.ListFolder topic=dev.vexelray.fourmat.core.Messages.Listed\n"
            + "sends dev.vexelray.fourmat.core.MarkText topic=dev.vexelray.fourmat.core.Messages.Marked\n"
            + "sends dev.vexelray.fourmat.core.ReadFile topic=dev.vexelray.fourmat.core.Messages.FileRead\n"
            + "sends dev.vexelray.fourmat.core.ReadSession topic=dev.vexelray.fourmat.core.Messages.Recalled\n"
            + "sends dev.vexelray.fourmat.core.WriteFile topic=dev.vexelray.fourmat.core.Messages.Written\n"
            + "sends dev.vexelray.fourmat.core.examples.later.Later topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.Reminders\n"
            + "sends dev.vexelray.fourmat.core.examples.later.Later topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.Settled\n"
            + "sends dev.vexelray.fourmat.examples.ExamplesView topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.vexelray.fourmat.examples.later.LaterView topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.NeverMind\n"
            + "sends dev.vexelray.fourmat.examples.later.LaterView topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.RemindMe\n"
            + "sends dev.vexelray.fourmat.examples.later.LaterView topic=dev.vexelray.fourmat.core.examples.later.LaterMessages.Typed\n"
            + "topic dev.vexelray.fourmat.Intent kind=" + (dev.vexelray.fourmat.Intent.INTENTS.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.Intent.INTENTS.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.AddTab kind=" + (dev.vexelray.fourmat.core.Messages.ADD_TAB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.ADD_TAB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Caption kind=" + (dev.vexelray.fourmat.core.Messages.CAPTION_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.CAPTION_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Close kind=" + (dev.vexelray.fourmat.core.Messages.CLOSE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.CLOSE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.CloseTabs kind=" + (dev.vexelray.fourmat.core.Messages.CLOSE_TABS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.CLOSE_TABS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Create kind=" + (dev.vexelray.fourmat.core.Messages.CREATE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.CREATE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Created kind=" + (dev.vexelray.fourmat.core.Messages.CREATED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.CREATED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Edited kind=" + (dev.vexelray.fourmat.core.Messages.EDITED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.EDITED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.FileRead kind=" + (dev.vexelray.fourmat.core.Messages.FILE_READ_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.FILE_READ_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Find kind=" + (dev.vexelray.fourmat.core.Messages.FIND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.FIND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Flush kind=" + (dev.vexelray.fourmat.core.Messages.FLUSH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.FLUSH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Found kind=" + (dev.vexelray.fourmat.core.Messages.FOUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.FOUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.FrontTab kind=" + (dev.vexelray.fourmat.core.Messages.FRONT_TAB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.FRONT_TAB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Fronted kind=" + (dev.vexelray.fourmat.core.Messages.FRONTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.FRONTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Go kind=" + (dev.vexelray.fourmat.core.Messages.GO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.GO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Listed kind=" + (dev.vexelray.fourmat.core.Messages.LISTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.LISTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Listing kind=" + (dev.vexelray.fourmat.core.Messages.LISTING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.LISTING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Mark kind=" + (dev.vexelray.fourmat.core.Messages.MARK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.MARK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Marked kind=" + (dev.vexelray.fourmat.core.Messages.MARKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.MARKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Open kind=" + (dev.vexelray.fourmat.core.Messages.OPEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.OPEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Read kind=" + (dev.vexelray.fourmat.core.Messages.READ_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.READ_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Recall kind=" + (dev.vexelray.fourmat.core.Messages.RECALL_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.RECALL_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Recalled kind=" + (dev.vexelray.fourmat.core.Messages.RECALLED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.RECALLED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Remember kind=" + (dev.vexelray.fourmat.core.Messages.REMEMBER_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.REMEMBER_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Retitle kind=" + (dev.vexelray.fourmat.core.Messages.RETITLE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.RETITLE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Save kind=" + (dev.vexelray.fourmat.core.Messages.SAVE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.SAVE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.SaveFailed kind=" + (dev.vexelray.fourmat.core.Messages.SAVE_FAILED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.SAVE_FAILED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.ShowFolder kind=" + (dev.vexelray.fourmat.core.Messages.SHOW_FOLDER_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.SHOW_FOLDER_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Status kind=" + (dev.vexelray.fourmat.core.Messages.STATUS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.STATUS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Write kind=" + (dev.vexelray.fourmat.core.Messages.WRITE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.WRITE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.Messages.Written kind=" + (dev.vexelray.fourmat.core.Messages.WRITTEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.Messages.WRITTEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.examples.later.LaterMessages.NeverMind kind=" + (dev.vexelray.fourmat.core.examples.later.LaterMessages.NEVER_MIND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.examples.later.LaterMessages.NEVER_MIND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.examples.later.LaterMessages.RemindMe kind=" + (dev.vexelray.fourmat.core.examples.later.LaterMessages.REMIND_ME_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.examples.later.LaterMessages.REMIND_ME_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.examples.later.LaterMessages.Reminders kind=" + (dev.vexelray.fourmat.core.examples.later.LaterMessages.REMINDERS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.examples.later.LaterMessages.REMINDERS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.examples.later.LaterMessages.Settled kind=" + (dev.vexelray.fourmat.core.examples.later.LaterMessages.SETTLED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.examples.later.LaterMessages.SETTLED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.fourmat.core.examples.later.LaterMessages.Typed kind=" + (dev.vexelray.fourmat.core.examples.later.LaterMessages.TYPED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.fourmat.core.examples.later.LaterMessages.TYPED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Answer kind=" + (dev.vexelray.framework.core.Answer.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Answer.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Ask kind=" + (dev.vexelray.framework.core.Ask.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Ask.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.CloseAnswer kind=" + (dev.vexelray.framework.core.CloseAnswer.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.CloseAnswer.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.CloseRequested kind=" + (dev.vexelray.framework.core.CloseRequested.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.CloseRequested.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowCommand kind=" + (dev.vexelray.framework.core.WindowCommand.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowCommand.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Selected kind=" + (dev.vexelray.gui.widget.ListView.SELECTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.SELECTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Tabs.Chosen kind=" + (dev.vexelray.gui.widget.Tabs.CHOSEN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Tabs.CHOSEN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Tabs.Selected kind=" + (dev.vexelray.gui.widget.Tabs.SELECTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Tabs.SELECTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Caret kind=" + (dev.vexelray.gui.widget.TextField.CARET.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.CARET.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Changed kind=" + (dev.vexelray.gui.widget.TextField.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.CHANGED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Submitted kind=" + (dev.vexelray.gui.widget.TextField.SUBMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.SUBMITTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Activated kind=" + (dev.vexelray.gui.widget.TreeView.ACTIVATED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.ACTIVATED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Children kind=" + (dev.vexelray.gui.widget.TreeView.CHILDREN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.CHILDREN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.ChildrenWanted kind=" + (dev.vexelray.gui.widget.TreeView.CHILDREN_WANTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.CHILDREN_WANTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Chosen kind=" + (dev.vexelray.gui.widget.TreeView.CHOSEN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.CHOSEN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Revealed kind=" + (dev.vexelray.gui.widget.TreeView.REVEALED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.REVEALED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Selected kind=" + (dev.vexelray.gui.widget.TreeView.SELECTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.SELECTED.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.vexelray.fourmat.Intent.INTENTS,
                dev.vexelray.fourmat.core.Messages.ADD_TAB_TOPIC,
                dev.vexelray.fourmat.core.Messages.CAPTION_TOPIC,
                dev.vexelray.fourmat.core.Messages.CLOSE_TOPIC,
                dev.vexelray.fourmat.core.Messages.CLOSE_TABS_TOPIC,
                dev.vexelray.fourmat.core.Messages.CREATE_TOPIC,
                dev.vexelray.fourmat.core.Messages.CREATED_TOPIC,
                dev.vexelray.fourmat.core.Messages.EDITED_TOPIC,
                dev.vexelray.fourmat.core.Messages.FILE_READ_TOPIC,
                dev.vexelray.fourmat.core.Messages.FIND_TOPIC,
                dev.vexelray.fourmat.core.Messages.FLUSH_TOPIC,
                dev.vexelray.fourmat.core.Messages.FOUND_TOPIC,
                dev.vexelray.fourmat.core.Messages.FRONT_TAB_TOPIC,
                dev.vexelray.fourmat.core.Messages.FRONTED_TOPIC,
                dev.vexelray.fourmat.core.Messages.GO_TOPIC,
                dev.vexelray.fourmat.core.Messages.LISTED_TOPIC,
                dev.vexelray.fourmat.core.Messages.LISTING_TOPIC,
                dev.vexelray.fourmat.core.Messages.MARK_TOPIC,
                dev.vexelray.fourmat.core.Messages.MARKED_TOPIC,
                dev.vexelray.fourmat.core.Messages.OPEN_TOPIC,
                dev.vexelray.fourmat.core.Messages.READ_TOPIC,
                dev.vexelray.fourmat.core.Messages.RECALL_TOPIC,
                dev.vexelray.fourmat.core.Messages.RECALLED_TOPIC,
                dev.vexelray.fourmat.core.Messages.REMEMBER_TOPIC,
                dev.vexelray.fourmat.core.Messages.RETITLE_TOPIC,
                dev.vexelray.fourmat.core.Messages.SAVE_TOPIC,
                dev.vexelray.fourmat.core.Messages.SAVE_FAILED_TOPIC,
                dev.vexelray.fourmat.core.Messages.SHOW_FOLDER_TOPIC,
                dev.vexelray.fourmat.core.Messages.STATUS_TOPIC,
                dev.vexelray.fourmat.core.Messages.WRITE_TOPIC,
                dev.vexelray.fourmat.core.Messages.WRITTEN_TOPIC,
                dev.vexelray.fourmat.core.examples.later.LaterMessages.NEVER_MIND_TOPIC,
                dev.vexelray.fourmat.core.examples.later.LaterMessages.REMIND_ME_TOPIC,
                dev.vexelray.fourmat.core.examples.later.LaterMessages.REMINDERS_TOPIC,
                dev.vexelray.fourmat.core.examples.later.LaterMessages.SETTLED_TOPIC,
                dev.vexelray.fourmat.core.examples.later.LaterMessages.TYPED_TOPIC,
                dev.vexelray.framework.core.Answer.TOPIC,
                dev.vexelray.framework.core.Ask.TOPIC,
                dev.vexelray.framework.core.CloseAnswer.TOPIC,
                dev.vexelray.framework.core.CloseRequested.TOPIC,
                dev.vexelray.framework.core.WindowCommand.TOPIC,
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.ListView.SELECTED,
                dev.vexelray.gui.widget.Tabs.CHOSEN,
                dev.vexelray.gui.widget.Tabs.SELECTED,
                dev.vexelray.gui.widget.TextField.CARET,
                dev.vexelray.gui.widget.TextField.CHANGED,
                dev.vexelray.gui.widget.TextField.SUBMITTED,
                dev.vexelray.gui.widget.TreeView.ACTIVATED,
                dev.vexelray.gui.widget.TreeView.CHILDREN,
                dev.vexelray.gui.widget.TreeView.CHILDREN_WANTED,
                dev.vexelray.gui.widget.TreeView.CHOSEN,
                dev.vexelray.gui.widget.TreeView.REVEALED,
                dev.vexelray.gui.widget.TreeView.SELECTED);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new FourMatAppWiring();
    }

    @Override
    public java.util.List<String> closeHearers() {
        return java.util.List.of("dev.vexelray.fourmat.core.Editor");
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of("dev.vexelray.fourmat.core.Editor");
    }

    @Override
    public String icon() {
        return "/vex-4mat.ico";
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
    dev.vexelray.fourmat.Ui ui() {
        return ui;
    }

    /** The {@code examples} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.examples.ExamplesWindow examples() {
        return examples;
    }

    /** The {@code page} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.examples.ExamplesList page() {
        return page;
    }

    /** The {@code later} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.examples.later.LaterPanel later() {
        return later;
    }

    /** The {@code laterExample} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.examples.Example laterExample() {
        return laterExample;
    }

    /** The {@code editor} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.Editor editor() {
        return editor;
    }

    /** The {@code view} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.View view() {
        return view;
    }

    /** The {@code examplesView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.examples.ExamplesView examplesView() {
        return examplesView;
    }

    /** The {@code laterView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.examples.later.LaterView laterView() {
        return laterView;
    }

    /** The {@code later2} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.examples.later.Later later2() {
        return later2;
    }

    /** The {@code readFile} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.ReadFile readFile() {
        return readFile;
    }

    /** The {@code writeFile} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.WriteFile writeFile() {
        return writeFile;
    }

    /** The {@code findPath} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.FindPath findPath() {
        return findPath;
    }

    /** The {@code createFile} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.CreateFile createFile() {
        return createFile;
    }

    /** The {@code readSession} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.ReadSession readSession() {
        return readSession;
    }

    /** The {@code listFolder} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.ListFolder listFolder() {
        return listFolder;
    }

    /** The {@code markText} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.MarkText markText() {
        return markText;
    }

    /** The {@code writeSession} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.fourmat.core.WriteSession writeSession() {
        return writeSession;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
        editor = new dev.vexelray.fourmat.core.Editor(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.vexelray.fourmat.core.Editor", "<default>", dev.vexelray.framework.core.WindowOpened.TOPIC, dev.vexelray.fourmat.core.Messages.RECALLED_TOPIC, dev.vexelray.fourmat.core.Messages.GO_TOPIC, dev.vexelray.fourmat.core.Messages.OPEN_TOPIC, dev.vexelray.fourmat.core.Messages.FILE_READ_TOPIC, dev.vexelray.fourmat.core.Messages.FOUND_TOPIC, dev.vexelray.fourmat.core.Messages.CREATED_TOPIC, dev.vexelray.fourmat.core.Messages.FRONTED_TOPIC, dev.vexelray.fourmat.core.Messages.EDITED_TOPIC, dev.vexelray.fourmat.core.Messages.SAVE_TOPIC, dev.vexelray.fourmat.core.Messages.WRITTEN_TOPIC, dev.vexelray.framework.core.Answer.TOPIC, dev.vexelray.fourmat.core.Messages.CLOSE_TOPIC, dev.vexelray.framework.core.CloseRequested.TOPIC));
        later2 = new dev.vexelray.fourmat.core.examples.later.Later(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.vexelray.fourmat.core.examples.later.Later", "<default>", dev.vexelray.fourmat.core.examples.later.LaterMessages.TYPED_TOPIC, dev.vexelray.fourmat.core.examples.later.LaterMessages.REMIND_ME_TOPIC, dev.vexelray.fourmat.core.examples.later.LaterMessages.NEVER_MIND_TOPIC));
        readFile = new dev.vexelray.fourmat.core.ReadFile();
        if (readFile != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.fourmat.core.ReadFile", dev.vexelray.fourmat.core.Messages.READ_TOPIC, readFile::run, dev.vexelray.fourmat.core.Messages.FILE_READ_TOPIC);
        }
        writeFile = new dev.vexelray.fourmat.core.WriteFile();
        if (writeFile != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.fourmat.core.WriteFile", dev.vexelray.fourmat.core.Messages.WRITE_TOPIC, writeFile::run, dev.vexelray.fourmat.core.Messages.WRITTEN_TOPIC);
        }
        findPath = new dev.vexelray.fourmat.core.FindPath();
        if (findPath != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.fourmat.core.FindPath", dev.vexelray.fourmat.core.Messages.FIND_TOPIC, findPath::run, dev.vexelray.fourmat.core.Messages.FOUND_TOPIC);
        }
        createFile = new dev.vexelray.fourmat.core.CreateFile();
        if (createFile != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.fourmat.core.CreateFile", dev.vexelray.fourmat.core.Messages.CREATE_TOPIC, createFile::run, dev.vexelray.fourmat.core.Messages.CREATED_TOPIC);
        }
        readSession = new dev.vexelray.fourmat.core.ReadSession(shell.settings(), shell.launch());
        if (readSession != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.fourmat.core.ReadSession", dev.vexelray.fourmat.core.Messages.RECALL_TOPIC, readSession::run, dev.vexelray.fourmat.core.Messages.RECALLED_TOPIC);
        }
        listFolder = new dev.vexelray.fourmat.core.ListFolder();
        if (listFolder != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.fourmat.core.ListFolder", dev.vexelray.fourmat.core.Messages.LISTING_TOPIC, listFolder::run, dev.vexelray.fourmat.core.Messages.LISTED_TOPIC);
        }
        markText = new dev.vexelray.fourmat.core.MarkText();
        if (markText != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.fourmat.core.MarkText", dev.vexelray.fourmat.core.Messages.MARK_TOPIC, markText::run, dev.vexelray.fourmat.core.Messages.MARKED_TOPIC);
        }
        writeSession = new dev.vexelray.fourmat.core.WriteSession(shell.settings());
        if (writeSession != null) {
            dev.vexelray.framework.shell.Jobs.effect(shell, "dev.vexelray.fourmat.core.WriteSession", dev.vexelray.fourmat.core.Messages.REMEMBER_TOPIC, writeSession::run);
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
        page = examples2.page(examples, dev.vexelray.framework.api.All.<dev.vexelray.fourmat.examples.Example>of(laterExample));
        if (page == null) {
            dev.vexelray.framework.shell.Absences.provided("Examples.page", "ExamplesList", "ExamplesView");
        }
        view = new dev.vexelray.fourmat.View(shell.gui(), shell.keymap(), ui, shell.senders().to(dev.vexelray.fourmat.core.Messages.OPEN_TOPIC), shell.senders().to(dev.vexelray.fourmat.core.Messages.GO_TOPIC), shell.senders().to(dev.vexelray.fourmat.core.Messages.FRONTED_TOPIC), shell.senders().to(dev.vexelray.fourmat.core.Messages.EDITED_TOPIC), shell.senders().to(dev.vexelray.fourmat.core.Messages.CLOSE_TOPIC), shell.senders().to(dev.vexelray.fourmat.core.Messages.SAVE_TOPIC), shell.senders().to(dev.vexelray.fourmat.core.Messages.LISTING_TOPIC), shell.senders().to(dev.vexelray.fourmat.core.Messages.MARK_TOPIC), shell.senders().to(dev.vexelray.gui.widget.TreeView.CHILDREN), shell.senders().to(dev.vexelray.fourmat.Intent.INTENTS));
        if (view != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#intent", dev.vexelray.fourmat.Intent.INTENTS, view::intent, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#showFolder", dev.vexelray.fourmat.core.Messages.SHOW_FOLDER_TOPIC, view::showFolder, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#addTab", dev.vexelray.fourmat.core.Messages.ADD_TAB_TOPIC, view::addTab, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#frontTab", dev.vexelray.fourmat.core.Messages.FRONT_TAB_TOPIC, view::frontTab, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#closeTabs", dev.vexelray.fourmat.core.Messages.CLOSE_TABS_TOPIC, view::closeTabs, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#retitle", dev.vexelray.fourmat.core.Messages.RETITLE_TOPIC, view::retitle, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#caption", dev.vexelray.fourmat.core.Messages.CAPTION_TOPIC, view::caption, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#status", dev.vexelray.fourmat.core.Messages.STATUS_TOPIC, view::status, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#flush", dev.vexelray.fourmat.core.Messages.FLUSH_TOPIC, view::flush, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#saveFailed", dev.vexelray.fourmat.core.Messages.SAVE_FAILED_TOPIC, view::saveFailed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#listed", dev.vexelray.fourmat.core.Messages.LISTED_TOPIC, view::listed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#marked", dev.vexelray.fourmat.core.Messages.MARKED_TOPIC, view::marked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#tabSelected", dev.vexelray.gui.widget.Tabs.SELECTED, view::tabSelected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#tabChosen", dev.vexelray.gui.widget.Tabs.CHOSEN, view::tabChosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#fieldChanged", dev.vexelray.gui.widget.TextField.CHANGED, view::fieldChanged, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#fieldCaret", dev.vexelray.gui.widget.TextField.CARET, view::fieldCaret, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#fieldSubmitted", dev.vexelray.gui.widget.TextField.SUBMITTED, view::fieldSubmitted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#treeWanted", dev.vexelray.gui.widget.TreeView.CHILDREN_WANTED, view::treeWanted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#treeSelected", dev.vexelray.gui.widget.TreeView.SELECTED, view::treeSelected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#treeActivated", dev.vexelray.gui.widget.TreeView.ACTIVATED, view::treeActivated, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#treeChosen", dev.vexelray.gui.widget.TreeView.CHOSEN, view::treeChosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.View#treeRevealed", dev.vexelray.gui.widget.TreeView.REVEALED, view::treeRevealed, 64);
        }
        examplesView = new dev.vexelray.fourmat.examples.ExamplesView(page, shell.keymap(), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC));
        if (examplesView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.examples.ExamplesView#chosen", dev.vexelray.gui.widget.ListView.SELECTED, examplesView::chosen, 64);
        }
        laterView = new dev.vexelray.fourmat.examples.later.LaterView(later, shell.senders().to(dev.vexelray.fourmat.core.examples.later.LaterMessages.TYPED_TOPIC), shell.senders().to(dev.vexelray.fourmat.core.examples.later.LaterMessages.REMIND_ME_TOPIC), shell.senders().to(dev.vexelray.fourmat.core.examples.later.LaterMessages.NEVER_MIND_TOPIC));
        if (laterView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.examples.later.LaterView#changed", dev.vexelray.gui.widget.TextField.CHANGED, laterView::changed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.examples.later.LaterView#pressed", dev.vexelray.gui.widget.Button.PRESSED, laterView::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.examples.later.LaterView#settled", dev.vexelray.fourmat.core.examples.later.LaterMessages.SETTLED_TOPIC, laterView::settled, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.fourmat.examples.later.LaterView#reminders", dev.vexelray.fourmat.core.examples.later.LaterMessages.REMINDERS_TOPIC, laterView::reminders, 64);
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
