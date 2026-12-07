package com.phasearray;

/**
 * What {@link PhaseArrayApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class PhaseArrayAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "phasearray", "PhaseArray", 1180, 720,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final com.phasearray.Recipes recipes = new com.phasearray.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private com.phasearray.Ui ui;
    private com.phasearray.core.Editor editor;
    private com.phasearray.core.Sound sound;
    private com.phasearray.View view;
    private com.phasearray.core.ReadFile readFile;
    private com.phasearray.core.WriteFile writeFile;
    private com.phasearray.core.FindPath findPath;
    private com.phasearray.core.CreateFile createFile;
    private com.phasearray.core.ReadSession readSession;
    private com.phasearray.core.ListFolder listFolder;
    private com.phasearray.core.MarkText markText;
    private com.phasearray.core.WriteSession writeSession;
    private com.phasearray.core.WritePreview writePreview;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "com.phasearray", "phasearray-gui", "0.1.0-SNAPSHOT",
                "0a59bdc0dd3cfb717f06a2763f2a28d4f4630fd2",
                java.util.List.of(
                        "com.phasearray:phasearray-core:0.1.0-SNAPSHOT@0a59bdc0dd3cfb717f06a2763f2a28d4f4630fd2",
                        "dev.supirvast:vast:0.2.4-SNAPSHOT@2daab7937d2fb61095f04767dd216f4fd7e890c9",
                        "dev.supirvast:vastir:0.2.4-SNAPSHOT@2daab7937d2fb61095f04767dd216f4fd7e890c9",
                        "dev.supirvast:vastir-ffi:0.2.3-SNAPSHOT@70150d40ae13db83ba83e233740c3b5e034a93a8",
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
                        "dev.vexelray.audio:vexelray-audio-api:0.2.0-SNAPSHOT@38bf58be6ceb680b818a08878eee79d58feb7b0a+dirty.fff75cd61969",
                        "dev.vexelray.audio:vexelray-audio-windows:0.2.0-SNAPSHOT@38bf58be6ceb680b818a08878eee79d58feb7b0a+dirty.fff75cd61969",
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
                "PhaseArray", "<built>",
                "",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "com.phasearray.phasearray-gui";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component com.phasearray.core.Editor lane=logic\n"
            + "part component com.phasearray.core.Sound lane=sound\n"
            + "part job com.phasearray.core.CreateFile lane=job\n"
            + "part job com.phasearray.core.FindPath lane=job\n"
            + "part job com.phasearray.core.ListFolder lane=job\n"
            + "part job com.phasearray.core.MarkText lane=job\n"
            + "part job com.phasearray.core.ReadFile lane=job\n"
            + "part job com.phasearray.core.ReadSession lane=job\n"
            + "part job com.phasearray.core.WriteFile lane=job\n"
            + "part job com.phasearray.core.WritePreview lane=job\n"
            + "part job com.phasearray.core.WriteSession lane=job\n"
            + "part view com.phasearray.View lane=gui\n"
            + "hears com.phasearray.View#addTab topic=com.phasearray.core.Messages.AddTab by=mailbox capacity=64\n"
            + "hears com.phasearray.View#buttonPressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears com.phasearray.View#caption topic=com.phasearray.core.Messages.Caption by=mailbox capacity=64\n"
            + "hears com.phasearray.View#closeTabs topic=com.phasearray.core.Messages.CloseTabs by=mailbox capacity=64\n"
            + "hears com.phasearray.View#fieldCaret topic=dev.vexelray.gui.widget.TextField.Caret by=mailbox capacity=64\n"
            + "hears com.phasearray.View#fieldChanged topic=dev.vexelray.gui.widget.TextField.Changed by=mailbox capacity=64\n"
            + "hears com.phasearray.View#fieldSubmitted topic=dev.vexelray.gui.widget.TextField.Submitted by=mailbox capacity=64\n"
            + "hears com.phasearray.View#flush topic=com.phasearray.core.Messages.Flush by=mailbox capacity=64\n"
            + "hears com.phasearray.View#frontTab topic=com.phasearray.core.Messages.FrontTab by=mailbox capacity=64\n"
            + "hears com.phasearray.View#intent topic=com.phasearray.Intent by=mailbox capacity=64\n"
            + "hears com.phasearray.View#listed topic=com.phasearray.core.Messages.Listed by=mailbox capacity=64\n"
            + "hears com.phasearray.View#marked topic=com.phasearray.core.Messages.Marked by=mailbox capacity=64\n"
            + "hears com.phasearray.View#retitle topic=com.phasearray.core.Messages.Retitle by=mailbox capacity=64\n"
            + "hears com.phasearray.View#saveFailed topic=com.phasearray.core.Messages.SaveFailed by=mailbox capacity=64\n"
            + "hears com.phasearray.View#showFolder topic=com.phasearray.core.Messages.ShowFolder by=mailbox capacity=64\n"
            + "hears com.phasearray.View#showPatch topic=com.phasearray.core.Messages.ShowPatch by=mailbox capacity=64\n"
            + "hears com.phasearray.View#status topic=com.phasearray.core.Messages.Status by=mailbox capacity=64\n"
            + "hears com.phasearray.View#tabChosen topic=dev.vexelray.gui.widget.Tabs.Chosen by=mailbox capacity=64\n"
            + "hears com.phasearray.View#tabSelected topic=dev.vexelray.gui.widget.Tabs.Selected by=mailbox capacity=64\n"
            + "hears com.phasearray.View#treeActivated topic=dev.vexelray.gui.widget.TreeView.Activated by=mailbox capacity=64\n"
            + "hears com.phasearray.View#treeChosen topic=dev.vexelray.gui.widget.TreeView.Chosen by=mailbox capacity=64\n"
            + "hears com.phasearray.View#treeRevealed topic=dev.vexelray.gui.widget.TreeView.Revealed by=mailbox capacity=64\n"
            + "hears com.phasearray.View#treeSelected topic=dev.vexelray.gui.widget.TreeView.Selected by=mailbox capacity=64\n"
            + "hears com.phasearray.View#treeWanted topic=dev.vexelray.gui.widget.TreeView.ChildrenWanted by=mailbox capacity=64\n"
            + "hears com.phasearray.core.CreateFile topic=com.phasearray.core.Messages.Create by=request\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Close by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Created by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Edited by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.FileRead by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Found by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Fronted by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Go by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Make by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Move by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Open by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Preview by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.PreviewRendered by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Recalled by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Remove by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Rewire by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Save by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.SavePreview by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Sounded by=inbox\n"
            + "hears com.phasearray.core.Editor topic=com.phasearray.core.Messages.Written by=inbox\n"
            + "hears com.phasearray.core.Editor topic=dev.vexelray.framework.core.Answer by=inbox\n"
            + "hears com.phasearray.core.Editor topic=dev.vexelray.framework.core.CloseRequested by=inbox\n"
            + "hears com.phasearray.core.Editor topic=dev.vexelray.framework.core.WindowOpened by=inbox\n"
            + "hears com.phasearray.core.FindPath topic=com.phasearray.core.Messages.Find by=request\n"
            + "hears com.phasearray.core.ListFolder topic=com.phasearray.core.Messages.Listing by=request\n"
            + "hears com.phasearray.core.MarkText topic=com.phasearray.core.Messages.Mark by=request\n"
            + "hears com.phasearray.core.ReadFile topic=com.phasearray.core.Messages.Read by=request\n"
            + "hears com.phasearray.core.ReadSession topic=com.phasearray.core.Messages.Recall by=request\n"
            + "hears com.phasearray.core.Sound#play topic=com.phasearray.core.Messages.Play by=mailbox capacity=64\n"
            + "hears com.phasearray.core.WriteFile topic=com.phasearray.core.Messages.Write by=request\n"
            + "hears com.phasearray.core.WritePreview topic=com.phasearray.core.Messages.RenderPreview by=request\n"
            + "hears com.phasearray.core.WriteSession topic=com.phasearray.core.Messages.Remember by=request\n"
            + "sends com.phasearray.View topic=com.phasearray.Intent\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Close\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Edited\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Fronted\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Go\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Listing\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Make\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Mark\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Move\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Open\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Preview\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Remove\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Rewire\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.Save\n"
            + "sends com.phasearray.View topic=com.phasearray.core.Messages.SavePreview\n"
            + "sends com.phasearray.View topic=dev.vexelray.gui.widget.TreeView.Children\n"
            + "sends com.phasearray.core.CreateFile topic=com.phasearray.core.Messages.Created\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.AddTab\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Caption\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.CloseTabs\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Create\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Find\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Flush\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.FrontTab\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Play\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Read\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Recall\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Remember\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.RenderPreview\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Retitle\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.SaveFailed\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.ShowFolder\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.ShowPatch\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Status\n"
            + "sends com.phasearray.core.Editor topic=com.phasearray.core.Messages.Write\n"
            + "sends com.phasearray.core.Editor topic=dev.vexelray.framework.core.Ask\n"
            + "sends com.phasearray.core.Editor topic=dev.vexelray.framework.core.CloseAnswer\n"
            + "sends com.phasearray.core.FindPath topic=com.phasearray.core.Messages.Found\n"
            + "sends com.phasearray.core.ListFolder topic=com.phasearray.core.Messages.Listed\n"
            + "sends com.phasearray.core.MarkText topic=com.phasearray.core.Messages.Marked\n"
            + "sends com.phasearray.core.ReadFile topic=com.phasearray.core.Messages.FileRead\n"
            + "sends com.phasearray.core.ReadSession topic=com.phasearray.core.Messages.Recalled\n"
            + "sends com.phasearray.core.Sound topic=com.phasearray.core.Messages.Sounded\n"
            + "sends com.phasearray.core.WriteFile topic=com.phasearray.core.Messages.Written\n"
            + "sends com.phasearray.core.WritePreview topic=com.phasearray.core.Messages.PreviewRendered\n"
            + "topic com.phasearray.Intent kind=" + (com.phasearray.Intent.INTENTS.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.Intent.INTENTS.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.AddTab kind=" + (com.phasearray.core.Messages.ADD_TAB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.ADD_TAB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Caption kind=" + (com.phasearray.core.Messages.CAPTION_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.CAPTION_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Close kind=" + (com.phasearray.core.Messages.CLOSE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.CLOSE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.CloseTabs kind=" + (com.phasearray.core.Messages.CLOSE_TABS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.CLOSE_TABS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Create kind=" + (com.phasearray.core.Messages.CREATE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.CREATE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Created kind=" + (com.phasearray.core.Messages.CREATED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.CREATED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Edited kind=" + (com.phasearray.core.Messages.EDITED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.EDITED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.FileRead kind=" + (com.phasearray.core.Messages.FILE_READ_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.FILE_READ_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Find kind=" + (com.phasearray.core.Messages.FIND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.FIND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Flush kind=" + (com.phasearray.core.Messages.FLUSH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.FLUSH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Found kind=" + (com.phasearray.core.Messages.FOUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.FOUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.FrontTab kind=" + (com.phasearray.core.Messages.FRONT_TAB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.FRONT_TAB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Fronted kind=" + (com.phasearray.core.Messages.FRONTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.FRONTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Go kind=" + (com.phasearray.core.Messages.GO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.GO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Listed kind=" + (com.phasearray.core.Messages.LISTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.LISTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Listing kind=" + (com.phasearray.core.Messages.LISTING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.LISTING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Make kind=" + (com.phasearray.core.Messages.MAKE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.MAKE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Mark kind=" + (com.phasearray.core.Messages.MARK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.MARK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Marked kind=" + (com.phasearray.core.Messages.MARKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.MARKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Move kind=" + (com.phasearray.core.Messages.MOVE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.MOVE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Open kind=" + (com.phasearray.core.Messages.OPEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.OPEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Play kind=" + (com.phasearray.core.Messages.PLAY_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.PLAY_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Preview kind=" + (com.phasearray.core.Messages.PREVIEW_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.PREVIEW_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.PreviewRendered kind=" + (com.phasearray.core.Messages.PREVIEW_RENDERED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.PREVIEW_RENDERED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Read kind=" + (com.phasearray.core.Messages.READ_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.READ_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Recall kind=" + (com.phasearray.core.Messages.RECALL_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.RECALL_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Recalled kind=" + (com.phasearray.core.Messages.RECALLED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.RECALLED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Remember kind=" + (com.phasearray.core.Messages.REMEMBER_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.REMEMBER_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Remove kind=" + (com.phasearray.core.Messages.REMOVE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.REMOVE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.RenderPreview kind=" + (com.phasearray.core.Messages.RENDER_PREVIEW_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.RENDER_PREVIEW_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Retitle kind=" + (com.phasearray.core.Messages.RETITLE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.RETITLE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Rewire kind=" + (com.phasearray.core.Messages.REWIRE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.REWIRE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Save kind=" + (com.phasearray.core.Messages.SAVE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.SAVE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.SaveFailed kind=" + (com.phasearray.core.Messages.SAVE_FAILED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.SAVE_FAILED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.SavePreview kind=" + (com.phasearray.core.Messages.SAVE_PREVIEW_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.SAVE_PREVIEW_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.ShowFolder kind=" + (com.phasearray.core.Messages.SHOW_FOLDER_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.SHOW_FOLDER_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.ShowPatch kind=" + (com.phasearray.core.Messages.SHOW_PATCH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.SHOW_PATCH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Sounded kind=" + (com.phasearray.core.Messages.SOUNDED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.SOUNDED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Status kind=" + (com.phasearray.core.Messages.STATUS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.STATUS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Write kind=" + (com.phasearray.core.Messages.WRITE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.WRITE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic com.phasearray.core.Messages.Written kind=" + (com.phasearray.core.Messages.WRITTEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : com.phasearray.core.Messages.WRITTEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Answer kind=" + (dev.vexelray.framework.core.Answer.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Answer.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Ask kind=" + (dev.vexelray.framework.core.Ask.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Ask.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.CloseAnswer kind=" + (dev.vexelray.framework.core.CloseAnswer.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.CloseAnswer.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.CloseRequested kind=" + (dev.vexelray.framework.core.CloseRequested.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.CloseRequested.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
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
                com.phasearray.Intent.INTENTS,
                com.phasearray.core.Messages.ADD_TAB_TOPIC,
                com.phasearray.core.Messages.CAPTION_TOPIC,
                com.phasearray.core.Messages.CLOSE_TOPIC,
                com.phasearray.core.Messages.CLOSE_TABS_TOPIC,
                com.phasearray.core.Messages.CREATE_TOPIC,
                com.phasearray.core.Messages.CREATED_TOPIC,
                com.phasearray.core.Messages.EDITED_TOPIC,
                com.phasearray.core.Messages.FILE_READ_TOPIC,
                com.phasearray.core.Messages.FIND_TOPIC,
                com.phasearray.core.Messages.FLUSH_TOPIC,
                com.phasearray.core.Messages.FOUND_TOPIC,
                com.phasearray.core.Messages.FRONT_TAB_TOPIC,
                com.phasearray.core.Messages.FRONTED_TOPIC,
                com.phasearray.core.Messages.GO_TOPIC,
                com.phasearray.core.Messages.LISTED_TOPIC,
                com.phasearray.core.Messages.LISTING_TOPIC,
                com.phasearray.core.Messages.MAKE_TOPIC,
                com.phasearray.core.Messages.MARK_TOPIC,
                com.phasearray.core.Messages.MARKED_TOPIC,
                com.phasearray.core.Messages.MOVE_TOPIC,
                com.phasearray.core.Messages.OPEN_TOPIC,
                com.phasearray.core.Messages.PLAY_TOPIC,
                com.phasearray.core.Messages.PREVIEW_TOPIC,
                com.phasearray.core.Messages.PREVIEW_RENDERED_TOPIC,
                com.phasearray.core.Messages.READ_TOPIC,
                com.phasearray.core.Messages.RECALL_TOPIC,
                com.phasearray.core.Messages.RECALLED_TOPIC,
                com.phasearray.core.Messages.REMEMBER_TOPIC,
                com.phasearray.core.Messages.REMOVE_TOPIC,
                com.phasearray.core.Messages.RENDER_PREVIEW_TOPIC,
                com.phasearray.core.Messages.RETITLE_TOPIC,
                com.phasearray.core.Messages.REWIRE_TOPIC,
                com.phasearray.core.Messages.SAVE_TOPIC,
                com.phasearray.core.Messages.SAVE_FAILED_TOPIC,
                com.phasearray.core.Messages.SAVE_PREVIEW_TOPIC,
                com.phasearray.core.Messages.SHOW_FOLDER_TOPIC,
                com.phasearray.core.Messages.SHOW_PATCH_TOPIC,
                com.phasearray.core.Messages.SOUNDED_TOPIC,
                com.phasearray.core.Messages.STATUS_TOPIC,
                com.phasearray.core.Messages.WRITE_TOPIC,
                com.phasearray.core.Messages.WRITTEN_TOPIC,
                dev.vexelray.framework.core.Answer.TOPIC,
                dev.vexelray.framework.core.Ask.TOPIC,
                dev.vexelray.framework.core.CloseAnswer.TOPIC,
                dev.vexelray.framework.core.CloseRequested.TOPIC,
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.widget.Button.PRESSED,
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
        return new PhaseArrayAppWiring();
    }

    @Override
    public java.util.List<String> closeHearers() {
        return java.util.List.of("com.phasearray.core.Editor");
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of("com.phasearray.core.Editor");
    }

    @Override
    public String icon() {
        return "/phasearray.ico";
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
    com.phasearray.Ui ui() {
        return ui;
    }

    /** The {@code editor} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.Editor editor() {
        return editor;
    }

    /** The {@code sound} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.Sound sound() {
        return sound;
    }

    /** The {@code view} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.View view() {
        return view;
    }

    /** The {@code readFile} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.ReadFile readFile() {
        return readFile;
    }

    /** The {@code writeFile} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.WriteFile writeFile() {
        return writeFile;
    }

    /** The {@code findPath} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.FindPath findPath() {
        return findPath;
    }

    /** The {@code createFile} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.CreateFile createFile() {
        return createFile;
    }

    /** The {@code readSession} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.ReadSession readSession() {
        return readSession;
    }

    /** The {@code listFolder} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.ListFolder listFolder() {
        return listFolder;
    }

    /** The {@code markText} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.MarkText markText() {
        return markText;
    }

    /** The {@code writeSession} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.WriteSession writeSession() {
        return writeSession;
    }

    /** The {@code writePreview} this wiring built; null before its phase, or in a mode that does not build it. */
    com.phasearray.core.WritePreview writePreview() {
        return writePreview;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
        editor = new com.phasearray.core.Editor(dev.vexelray.framework.shell.Inboxes.of(shell, "com.phasearray.core.Editor", "<default>", dev.vexelray.framework.core.WindowOpened.TOPIC, com.phasearray.core.Messages.RECALLED_TOPIC, com.phasearray.core.Messages.GO_TOPIC, com.phasearray.core.Messages.OPEN_TOPIC, com.phasearray.core.Messages.FILE_READ_TOPIC, com.phasearray.core.Messages.FOUND_TOPIC, com.phasearray.core.Messages.CREATED_TOPIC, com.phasearray.core.Messages.FRONTED_TOPIC, com.phasearray.core.Messages.EDITED_TOPIC, com.phasearray.core.Messages.SAVE_TOPIC, com.phasearray.core.Messages.WRITTEN_TOPIC, dev.vexelray.framework.core.Answer.TOPIC, com.phasearray.core.Messages.CLOSE_TOPIC, dev.vexelray.framework.core.CloseRequested.TOPIC, com.phasearray.core.Messages.PREVIEW_TOPIC, com.phasearray.core.Messages.SAVE_PREVIEW_TOPIC, com.phasearray.core.Messages.PREVIEW_RENDERED_TOPIC, com.phasearray.core.Messages.SOUNDED_TOPIC, com.phasearray.core.Messages.MOVE_TOPIC, com.phasearray.core.Messages.REMOVE_TOPIC, com.phasearray.core.Messages.REWIRE_TOPIC, com.phasearray.core.Messages.MAKE_TOPIC));
        sound = new com.phasearray.core.Sound(dev.vexelray.framework.shell.Inboxes.sender(shell, "com.phasearray.core.Sound", "sound", com.phasearray.core.Messages.SOUNDED_TOPIC));
        if (sound != null) {
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "com.phasearray.core.Sound", "sound", "com.phasearray.core.Sound#play", com.phasearray.core.Messages.PLAY_TOPIC, sound::play, 64);
        }
        readFile = new com.phasearray.core.ReadFile();
        if (readFile != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "com.phasearray.core.ReadFile", com.phasearray.core.Messages.READ_TOPIC, readFile::run, com.phasearray.core.Messages.FILE_READ_TOPIC);
        }
        writeFile = new com.phasearray.core.WriteFile();
        if (writeFile != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "com.phasearray.core.WriteFile", com.phasearray.core.Messages.WRITE_TOPIC, writeFile::run, com.phasearray.core.Messages.WRITTEN_TOPIC);
        }
        findPath = new com.phasearray.core.FindPath();
        if (findPath != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "com.phasearray.core.FindPath", com.phasearray.core.Messages.FIND_TOPIC, findPath::run, com.phasearray.core.Messages.FOUND_TOPIC);
        }
        createFile = new com.phasearray.core.CreateFile();
        if (createFile != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "com.phasearray.core.CreateFile", com.phasearray.core.Messages.CREATE_TOPIC, createFile::run, com.phasearray.core.Messages.CREATED_TOPIC);
        }
        readSession = new com.phasearray.core.ReadSession(shell.settings(), shell.launch());
        if (readSession != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "com.phasearray.core.ReadSession", com.phasearray.core.Messages.RECALL_TOPIC, readSession::run, com.phasearray.core.Messages.RECALLED_TOPIC);
        }
        listFolder = new com.phasearray.core.ListFolder();
        if (listFolder != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "com.phasearray.core.ListFolder", com.phasearray.core.Messages.LISTING_TOPIC, listFolder::run, com.phasearray.core.Messages.LISTED_TOPIC);
        }
        markText = new com.phasearray.core.MarkText();
        if (markText != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "com.phasearray.core.MarkText", com.phasearray.core.Messages.MARK_TOPIC, markText::run, com.phasearray.core.Messages.MARKED_TOPIC);
        }
        writeSession = new com.phasearray.core.WriteSession(shell.settings());
        if (writeSession != null) {
            dev.vexelray.framework.shell.Jobs.effect(shell, "com.phasearray.core.WriteSession", com.phasearray.core.Messages.REMEMBER_TOPIC, writeSession::run);
        }
        writePreview = new com.phasearray.core.WritePreview();
        if (writePreview != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "com.phasearray.core.WritePreview", com.phasearray.core.Messages.RENDER_PREVIEW_TOPIC, writePreview::run, com.phasearray.core.Messages.PREVIEW_RENDERED_TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), shell.titleBar());
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "View");
        }
        view = new com.phasearray.View(shell.gui(), shell.keymap(), ui, shell.senders().to(com.phasearray.core.Messages.OPEN_TOPIC), shell.senders().to(com.phasearray.core.Messages.GO_TOPIC), shell.senders().to(com.phasearray.core.Messages.FRONTED_TOPIC), shell.senders().to(com.phasearray.core.Messages.EDITED_TOPIC), shell.senders().to(com.phasearray.core.Messages.CLOSE_TOPIC), shell.senders().to(com.phasearray.core.Messages.SAVE_TOPIC), shell.senders().to(com.phasearray.core.Messages.PREVIEW_TOPIC), shell.senders().to(com.phasearray.core.Messages.SAVE_PREVIEW_TOPIC), shell.senders().to(com.phasearray.core.Messages.MOVE_TOPIC), shell.senders().to(com.phasearray.core.Messages.REMOVE_TOPIC), shell.senders().to(com.phasearray.core.Messages.REWIRE_TOPIC), shell.senders().to(com.phasearray.core.Messages.MAKE_TOPIC), shell.senders().to(com.phasearray.core.Messages.LISTING_TOPIC), shell.senders().to(com.phasearray.core.Messages.MARK_TOPIC), shell.senders().to(dev.vexelray.gui.widget.TreeView.CHILDREN), shell.senders().to(com.phasearray.Intent.INTENTS));
        if (view != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#intent", com.phasearray.Intent.INTENTS, view::intent, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#showPatch", com.phasearray.core.Messages.SHOW_PATCH_TOPIC, view::showPatch, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#showFolder", com.phasearray.core.Messages.SHOW_FOLDER_TOPIC, view::showFolder, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#addTab", com.phasearray.core.Messages.ADD_TAB_TOPIC, view::addTab, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#frontTab", com.phasearray.core.Messages.FRONT_TAB_TOPIC, view::frontTab, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#closeTabs", com.phasearray.core.Messages.CLOSE_TABS_TOPIC, view::closeTabs, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#retitle", com.phasearray.core.Messages.RETITLE_TOPIC, view::retitle, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#caption", com.phasearray.core.Messages.CAPTION_TOPIC, view::caption, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#status", com.phasearray.core.Messages.STATUS_TOPIC, view::status, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#flush", com.phasearray.core.Messages.FLUSH_TOPIC, view::flush, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#saveFailed", com.phasearray.core.Messages.SAVE_FAILED_TOPIC, view::saveFailed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#listed", com.phasearray.core.Messages.LISTED_TOPIC, view::listed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#marked", com.phasearray.core.Messages.MARKED_TOPIC, view::marked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#tabSelected", dev.vexelray.gui.widget.Tabs.SELECTED, view::tabSelected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#tabChosen", dev.vexelray.gui.widget.Tabs.CHOSEN, view::tabChosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#fieldChanged", dev.vexelray.gui.widget.TextField.CHANGED, view::fieldChanged, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#fieldCaret", dev.vexelray.gui.widget.TextField.CARET, view::fieldCaret, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#fieldSubmitted", dev.vexelray.gui.widget.TextField.SUBMITTED, view::fieldSubmitted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#buttonPressed", dev.vexelray.gui.widget.Button.PRESSED, view::buttonPressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#treeWanted", dev.vexelray.gui.widget.TreeView.CHILDREN_WANTED, view::treeWanted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#treeSelected", dev.vexelray.gui.widget.TreeView.SELECTED, view::treeSelected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#treeActivated", dev.vexelray.gui.widget.TreeView.ACTIVATED, view::treeActivated, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#treeChosen", dev.vexelray.gui.widget.TreeView.CHOSEN, view::treeChosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "com.phasearray.View#treeRevealed", dev.vexelray.gui.widget.TreeView.REVEALED, view::treeRevealed, 64);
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
