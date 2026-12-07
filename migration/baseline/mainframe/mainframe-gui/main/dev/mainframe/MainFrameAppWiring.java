package dev.mainframe;

/**
 * What {@link MainFrameApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class MainFrameAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "mainframe", "MainFrame", 1180, 720,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.mainframe.Recipes recipes = new dev.mainframe.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.mainframe.Ui ui;
    private dev.mainframe.SettingsPage settings;
    private dev.mainframe.OpenPage open;
    private dev.mainframe.MacroPage macro;
    private dev.mainframe.WorkspacesPage workspaces;
    private dev.mainframe.core.Frame frame;
    private dev.mainframe.core.Workspaces workspaces2;
    private dev.mainframe.MacroView macroView;
    private dev.mainframe.OpenView openView;
    private dev.mainframe.SettingsView settingsView;
    private dev.mainframe.View view;
    private dev.mainframe.WorkspacesView workspacesView;
    private dev.mainframe.core.ReadStartup readStartup;
    private dev.mainframe.core.ReadMacros readMacros;
    private dev.mainframe.core.WriteMacros writeMacros;
    private dev.mainframe.core.SaveSettings saveSettings;
    private dev.mainframe.core.PrepareShell prepareShell;
    private dev.mainframe.core.ListWorkspaces listWorkspaces;
    private dev.mainframe.core.LoadWorkspace loadWorkspace;
    private dev.mainframe.core.LaunchWindow launchWindow;
    private dev.mainframe.core.GatherWorkspaces gatherWorkspaces;
    private dev.mainframe.core.WriteWorkspace writeWorkspace;
    private dev.mainframe.core.MakeWorkspace makeWorkspace;
    private dev.mainframe.core.MoveWorkspace moveWorkspace;
    private dev.mainframe.core.StashWorkspace stashWorkspace;
    private dev.mainframe.core.RestoreWorkspace restoreWorkspace;
    private dev.mainframe.core.PruneDeleted pruneDeleted;
    private dev.mainframe.core.Shell shell2;
    private dev.mainframe.OpenMacroScript openMacroScript;
    private dev.mainframe.OpenScript openScript;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.mainframe", "mainframe-gui", "0.2.1-SNAPSHOT",
                "7968d8fe412006e9258bbce03a370c2ad2668bff",
                java.util.List.of(
                        "dev.mainframe:mainframe-core:0.2.1-SNAPSHOT@7968d8fe412006e9258bbce03a370c2ad2668bff",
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
                "MainFrame", "<built>",
                "",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.mainframe.mainframe-gui";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component dev.mainframe.core.Frame lane=logic\n"
            + "part component dev.mainframe.core.Workspaces lane=logic\n"
            + "part destination dev.mainframe.core.Shell lane=own\n"
            + "part job dev.mainframe.OpenMacroScript lane=job\n"
            + "part job dev.mainframe.OpenScript lane=job\n"
            + "part job dev.mainframe.core.GatherWorkspaces lane=job\n"
            + "part job dev.mainframe.core.LaunchWindow lane=job\n"
            + "part job dev.mainframe.core.ListWorkspaces lane=job\n"
            + "part job dev.mainframe.core.LoadWorkspace lane=job\n"
            + "part job dev.mainframe.core.MakeWorkspace lane=job\n"
            + "part job dev.mainframe.core.MoveWorkspace lane=job\n"
            + "part job dev.mainframe.core.PrepareShell lane=job\n"
            + "part job dev.mainframe.core.PruneDeleted lane=job\n"
            + "part job dev.mainframe.core.ReadMacros lane=job\n"
            + "part job dev.mainframe.core.ReadStartup lane=job\n"
            + "part job dev.mainframe.core.RestoreWorkspace lane=job\n"
            + "part job dev.mainframe.core.SaveSettings lane=job\n"
            + "part job dev.mainframe.core.StashWorkspace lane=job\n"
            + "part job dev.mainframe.core.WriteMacros lane=job\n"
            + "part job dev.mainframe.core.WriteWorkspace lane=job\n"
            + "part view dev.mainframe.MacroView lane=gui\n"
            + "part view dev.mainframe.OpenView lane=gui\n"
            + "part view dev.mainframe.SettingsView lane=gui\n"
            + "part view dev.mainframe.View lane=gui timer\n"
            + "part view dev.mainframe.WorkspacesView lane=gui\n"
            + "hears dev.mainframe.MacroView#editing topic=dev.mainframe.core.Messages.Editing by=mailbox capacity=64\n"
            + "hears dev.mainframe.MacroView#picked topic=dev.vexelray.framework.core.Picked by=mailbox capacity=64\n"
            + "hears dev.mainframe.MacroView#prefs topic=dev.mainframe.core.Messages.Prefs by=mailbox capacity=64\n"
            + "hears dev.mainframe.MacroView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.mainframe.MacroView#scriptOpened topic=dev.mainframe.core.Messages.MacroScriptOpened by=mailbox capacity=64\n"
            + "hears dev.mainframe.MacroView#segment topic=dev.vexelray.gui.widget.Segment.Changed by=mailbox capacity=64\n"
            + "hears dev.mainframe.MacroView#typed topic=dev.vexelray.gui.widget.TextField.Changed by=mailbox capacity=64\n"
            + "hears dev.mainframe.OpenMacroScript topic=dev.mainframe.core.Messages.EditMacroScript by=request\n"
            + "hears dev.mainframe.OpenScript topic=dev.mainframe.core.Messages.EditScript by=request\n"
            + "hears dev.mainframe.OpenView#activated topic=dev.vexelray.gui.widget.ListView.Activated by=mailbox capacity=64\n"
            + "hears dev.mainframe.OpenView#chosen topic=dev.vexelray.gui.widget.ListView.Chosen by=mailbox capacity=64\n"
            + "hears dev.mainframe.OpenView#key topic=dev.mainframe.OpenPage.Key by=mailbox capacity=64\n"
            + "hears dev.mainframe.OpenView#picked topic=dev.vexelray.framework.core.Picked by=mailbox capacity=64\n"
            + "hears dev.mainframe.OpenView#selected topic=dev.vexelray.gui.widget.ListView.Selected by=mailbox capacity=64\n"
            + "hears dev.mainframe.OpenView#tiles topic=dev.mainframe.core.Messages.Tiles by=mailbox capacity=64\n"
            + "hears dev.mainframe.SettingsView#chosen topic=dev.vexelray.gui.widget.Select.Committed by=mailbox capacity=64\n"
            + "hears dev.mainframe.SettingsView#picked topic=dev.vexelray.framework.core.Picked by=mailbox capacity=64\n"
            + "hears dev.mainframe.SettingsView#prefs topic=dev.mainframe.core.Messages.Prefs by=mailbox capacity=64\n"
            + "hears dev.mainframe.SettingsView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.mainframe.SettingsView#saved topic=dev.mainframe.core.Messages.PrefsSaved by=mailbox capacity=64\n"
            + "hears dev.mainframe.SettingsView#segment topic=dev.vexelray.gui.widget.Segment.Changed by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#addTab topic=dev.mainframe.core.Messages.AddTab by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#chosen topic=dev.vexelray.gui.widget.Tabs.Chosen by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#closeTab topic=dev.mainframe.core.Messages.CloseTab by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#fitted topic=dev.sibarum.suite.tty.TerminalScreen.Fitted by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#front topic=dev.mainframe.core.Messages.Front by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#header topic=dev.mainframe.core.Messages.Header by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#intent topic=dev.mainframe.Intent by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#macros topic=dev.mainframe.core.Messages.Macros by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#named topic=dev.vexelray.gui.widget.TextField.Submitted by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#notice topic=dev.mainframe.core.Messages.Notice by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#output topic=dev.mainframe.core.Messages.Output by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#play topic=dev.mainframe.core.Messages.Play by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#prefs topic=dev.mainframe.core.Messages.Prefs by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#quiet topic=dev.mainframe.View.Quiet by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#selected topic=dev.vexelray.gui.widget.Tabs.Selected by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#sent topic=dev.sibarum.suite.tty.TerminalScreen.Sent by=mailbox capacity=1024\n"
            + "hears dev.mainframe.View#titled topic=dev.sibarum.suite.tty.TerminalScreen.Titled by=mailbox capacity=64\n"
            + "hears dev.mainframe.View#typeInto topic=dev.mainframe.core.Messages.TypeInto by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#ask topic=dev.mainframe.WorkspacesPage.CardAsk by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#chosen topic=dev.vexelray.gui.widget.ListView.Chosen by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#key topic=dev.mainframe.WorkspacesPage.Key by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#nameWanted topic=dev.mainframe.core.Messages.NameWanted by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#picked topic=dev.vexelray.framework.core.Picked by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#placed topic=dev.vexelray.gui.widget.Deck.Placed by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#recorded topic=dev.mainframe.core.Messages.Recorded by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#selected topic=dev.vexelray.gui.widget.ListView.Selected by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#showing topic=dev.mainframe.core.Messages.Showing by=mailbox capacity=64\n"
            + "hears dev.mainframe.WorkspacesView#submitted topic=dev.vexelray.gui.widget.TextField.Submitted by=mailbox capacity=64\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.ChangeMacro by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.ChangePrefs by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.CloseAsked by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.DeleteMacro by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.EditEnv by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.EditMacro by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Fronted by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Launched by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Listed by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Loaded by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.MacroClicked by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.MacroScriptOpened by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.MacrosRead by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.MacrosSaved by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.MoveMacro by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.NewMacro by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.NewTab by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.OpenAsked by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.OpenFolder by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.OpenWorkspace by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.PrefsSaved by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Prepared by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Rename by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Resized by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Retitled by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.ScriptOpened by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.ShellEnded by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Startup by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Submitted by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Touched by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.WorkspaceNames by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.vexelray.framework.core.Answer by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.vexelray.framework.core.CloseRequested by=inbox\n"
            + "hears dev.mainframe.core.Frame topic=dev.vexelray.framework.core.WindowOpened by=inbox\n"
            + "hears dev.mainframe.core.GatherWorkspaces topic=dev.mainframe.core.Messages.Gather by=request\n"
            + "hears dev.mainframe.core.LaunchWindow topic=dev.mainframe.core.Messages.LaunchWorkspace by=request\n"
            + "hears dev.mainframe.core.ListWorkspaces topic=dev.mainframe.core.Messages.WorkspacesWanted by=request\n"
            + "hears dev.mainframe.core.LoadWorkspace topic=dev.mainframe.core.Messages.Load by=request\n"
            + "hears dev.mainframe.core.MakeWorkspace topic=dev.mainframe.core.Messages.Make by=request\n"
            + "hears dev.mainframe.core.MoveWorkspace topic=dev.mainframe.core.Messages.Move by=request\n"
            + "hears dev.mainframe.core.PrepareShell topic=dev.mainframe.core.Messages.Prepare by=request\n"
            + "hears dev.mainframe.core.PruneDeleted topic=dev.mainframe.core.Messages.Prune by=request\n"
            + "hears dev.mainframe.core.ReadMacros topic=dev.mainframe.core.Messages.MacrosWanted by=request\n"
            + "hears dev.mainframe.core.ReadStartup topic=dev.mainframe.core.Messages.StartupWanted by=request\n"
            + "hears dev.mainframe.core.RestoreWorkspace topic=dev.mainframe.core.Messages.Restore by=request\n"
            + "hears dev.mainframe.core.SaveSettings topic=dev.mainframe.core.Messages.SavePrefs by=request\n"
            + "hears dev.mainframe.core.Shell topic=dev.mainframe.core.Messages.CloseShell by=stop\n"
            + "hears dev.mainframe.core.Shell topic=dev.mainframe.core.Messages.OpenShell by=open\n"
            + "hears dev.mainframe.core.Shell topic=dev.mainframe.core.Messages.Resized by=write\n"
            + "hears dev.mainframe.core.Shell topic=dev.mainframe.core.Messages.Shown by=write\n"
            + "hears dev.mainframe.core.Shell topic=dev.mainframe.core.Messages.Typed by=write\n"
            + "hears dev.mainframe.core.StashWorkspace topic=dev.mainframe.core.Messages.Stash by=request\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.AddRow by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.DeleteWorkspace by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.EditWorkspaces by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Gathered by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Made by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.MoveRow by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Moved by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.NewWorkspace by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Prefs by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Redo by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.RemoveRow by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.RenameRow by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.RenameWorkspace by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.RepointRow by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Restored by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Select by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Stashed by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Undo by=inbox\n"
            + "hears dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Written by=inbox\n"
            + "hears dev.mainframe.core.WriteMacros topic=dev.mainframe.core.Messages.SaveMacros by=request\n"
            + "hears dev.mainframe.core.WriteWorkspace topic=dev.mainframe.core.Messages.Write by=request\n"
            + "sends dev.mainframe.MacroView topic=dev.mainframe.core.Messages.ChangeMacro\n"
            + "sends dev.mainframe.MacroView topic=dev.mainframe.core.Messages.DeleteMacro\n"
            + "sends dev.mainframe.MacroView topic=dev.mainframe.core.Messages.EditMacroScript\n"
            + "sends dev.mainframe.MacroView topic=dev.vexelray.framework.core.PickFile\n"
            + "sends dev.mainframe.MacroView topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.mainframe.OpenMacroScript topic=dev.mainframe.core.Messages.MacroScriptOpened\n"
            + "sends dev.mainframe.OpenScript topic=dev.mainframe.core.Messages.ScriptOpened\n"
            + "sends dev.mainframe.OpenView topic=dev.mainframe.OpenPage.Key\n"
            + "sends dev.mainframe.OpenView topic=dev.mainframe.core.Messages.EditWorkspaces\n"
            + "sends dev.mainframe.OpenView topic=dev.mainframe.core.Messages.OpenFolder\n"
            + "sends dev.mainframe.OpenView topic=dev.mainframe.core.Messages.OpenWorkspace\n"
            + "sends dev.mainframe.OpenView topic=dev.vexelray.framework.core.PickFile\n"
            + "sends dev.mainframe.OpenView topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.mainframe.SettingsView topic=dev.mainframe.core.Messages.ChangePrefs\n"
            + "sends dev.mainframe.SettingsView topic=dev.vexelray.framework.core.PickFile\n"
            + "sends dev.mainframe.View topic=dev.mainframe.Intent\n"
            + "sends dev.mainframe.View topic=dev.mainframe.OpenPage.Key\n"
            + "sends dev.mainframe.View topic=dev.mainframe.WorkspacesPage.Key\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.ChangePrefs\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.CloseAsked\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.DeleteMacro\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.EditEnv\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.EditMacro\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.EditMacroScript\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.EditWorkspaces\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.Fronted\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.MacroClicked\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.MoveMacro\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.NewMacro\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.NewTab\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.OpenAsked\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.Rename\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.Resized\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.Retitled\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.Shown\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.Submitted\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.Touched\n"
            + "sends dev.mainframe.View topic=dev.mainframe.core.Messages.Typed\n"
            + "sends dev.mainframe.View topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.WorkspacesPage.CardAsk\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.AddRow\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.DeleteWorkspace\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.EditScript\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.MoveRow\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.NewWorkspace\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.OpenWorkspace\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.Redo\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.RemoveRow\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.RenameRow\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.RenameWorkspace\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.RepointRow\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.Select\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.mainframe.core.Messages.Undo\n"
            + "sends dev.mainframe.WorkspacesView topic=dev.vexelray.framework.core.PickFile\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.AddTab\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.CloseShell\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.CloseTab\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.EditScript\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Editing\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Front\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Header\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.LaunchWorkspace\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Load\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Macros\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.MacrosWanted\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Notice\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.OpenShell\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Output\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Play\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Prefs\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Prepare\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.SaveMacros\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.SavePrefs\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.StartupWanted\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.Tiles\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.TypeInto\n"
            + "sends dev.mainframe.core.Frame topic=dev.mainframe.core.Messages.WorkspacesWanted\n"
            + "sends dev.mainframe.core.Frame topic=dev.vexelray.framework.core.Ask\n"
            + "sends dev.mainframe.core.Frame topic=dev.vexelray.framework.core.CloseAnswer\n"
            + "sends dev.mainframe.core.Frame topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.mainframe.core.GatherWorkspaces topic=dev.mainframe.core.Messages.Gathered\n"
            + "sends dev.mainframe.core.LaunchWindow topic=dev.mainframe.core.Messages.Launched\n"
            + "sends dev.mainframe.core.ListWorkspaces topic=dev.mainframe.core.Messages.Listed\n"
            + "sends dev.mainframe.core.LoadWorkspace topic=dev.mainframe.core.Messages.Loaded\n"
            + "sends dev.mainframe.core.MakeWorkspace topic=dev.mainframe.core.Messages.Made\n"
            + "sends dev.mainframe.core.MoveWorkspace topic=dev.mainframe.core.Messages.Moved\n"
            + "sends dev.mainframe.core.PrepareShell topic=dev.mainframe.core.Messages.Prepared\n"
            + "sends dev.mainframe.core.ReadMacros topic=dev.mainframe.core.Messages.MacrosRead\n"
            + "sends dev.mainframe.core.ReadStartup topic=dev.mainframe.core.Messages.Startup\n"
            + "sends dev.mainframe.core.RestoreWorkspace topic=dev.mainframe.core.Messages.Restored\n"
            + "sends dev.mainframe.core.SaveSettings topic=dev.mainframe.core.Messages.PrefsSaved\n"
            + "sends dev.mainframe.core.Shell topic=dev.mainframe.core.Messages.Output\n"
            + "sends dev.mainframe.core.Shell topic=dev.mainframe.core.Messages.ShellEnded\n"
            + "sends dev.mainframe.core.StashWorkspace topic=dev.mainframe.core.Messages.Stashed\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.ChangePrefs\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Gather\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Make\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Move\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.NameWanted\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Prune\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Recorded\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Restore\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Showing\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Stash\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.WorkspaceNames\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.mainframe.core.Messages.Write\n"
            + "sends dev.mainframe.core.Workspaces topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.mainframe.core.WriteMacros topic=dev.mainframe.core.Messages.MacrosSaved\n"
            + "sends dev.mainframe.core.WriteWorkspace topic=dev.mainframe.core.Messages.Written\n"
            + "topic dev.mainframe.Intent kind=" + (dev.mainframe.Intent.INTENTS.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.Intent.INTENTS.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.OpenPage.Key kind=" + (dev.mainframe.OpenPage.Key.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.OpenPage.Key.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.View.Quiet kind=" + (dev.mainframe.View.Quiet.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.View.Quiet.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.WorkspacesPage.CardAsk kind=" + (dev.mainframe.WorkspacesPage.CardAsk.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.WorkspacesPage.CardAsk.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.WorkspacesPage.Key kind=" + (dev.mainframe.WorkspacesPage.Key.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.WorkspacesPage.Key.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.AddRow kind=" + (dev.mainframe.core.Messages.AddRow.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.AddRow.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.AddTab kind=" + (dev.mainframe.core.Messages.AddTab.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.AddTab.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.ChangeMacro kind=" + (dev.mainframe.core.Messages.ChangeMacro.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.ChangeMacro.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.ChangePrefs kind=" + (dev.mainframe.core.Messages.ChangePrefs.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.ChangePrefs.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.CloseAsked kind=" + (dev.mainframe.core.Messages.CloseAsked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.CloseAsked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.CloseShell kind=" + (dev.mainframe.core.Messages.CloseShell.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.CloseShell.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.CloseTab kind=" + (dev.mainframe.core.Messages.CloseTab.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.CloseTab.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.DeleteMacro kind=" + (dev.mainframe.core.Messages.DeleteMacro.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.DeleteMacro.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.DeleteWorkspace kind=" + (dev.mainframe.core.Messages.DeleteWorkspace.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.DeleteWorkspace.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.EditEnv kind=" + (dev.mainframe.core.Messages.EditEnv.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.EditEnv.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.EditMacro kind=" + (dev.mainframe.core.Messages.EditMacro.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.EditMacro.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.EditMacroScript kind=" + (dev.mainframe.core.Messages.EditMacroScript.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.EditMacroScript.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.EditScript kind=" + (dev.mainframe.core.Messages.EditScript.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.EditScript.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.EditWorkspaces kind=" + (dev.mainframe.core.Messages.EditWorkspaces.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.EditWorkspaces.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Editing kind=" + (dev.mainframe.core.Messages.Editing.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Editing.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Front kind=" + (dev.mainframe.core.Messages.Front.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Front.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Fronted kind=" + (dev.mainframe.core.Messages.Fronted.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Fronted.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Gather kind=" + (dev.mainframe.core.Messages.Gather.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Gather.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Gathered kind=" + (dev.mainframe.core.Messages.Gathered.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Gathered.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Header kind=" + (dev.mainframe.core.Messages.Header.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Header.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.LaunchWorkspace kind=" + (dev.mainframe.core.Messages.LaunchWorkspace.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.LaunchWorkspace.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Launched kind=" + (dev.mainframe.core.Messages.Launched.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Launched.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Listed kind=" + (dev.mainframe.core.Messages.Listed.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Listed.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Load kind=" + (dev.mainframe.core.Messages.Load.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Load.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Loaded kind=" + (dev.mainframe.core.Messages.Loaded.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Loaded.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.MacroClicked kind=" + (dev.mainframe.core.Messages.MacroClicked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.MacroClicked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.MacroScriptOpened kind=" + (dev.mainframe.core.Messages.MacroScriptOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.MacroScriptOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Macros kind=" + (dev.mainframe.core.Messages.Macros.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Macros.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.MacrosRead kind=" + (dev.mainframe.core.Messages.MacrosRead.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.MacrosRead.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.MacrosSaved kind=" + (dev.mainframe.core.Messages.MacrosSaved.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.MacrosSaved.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.MacrosWanted kind=" + (dev.mainframe.core.Messages.MacrosWanted.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.MacrosWanted.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Made kind=" + (dev.mainframe.core.Messages.Made.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Made.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Make kind=" + (dev.mainframe.core.Messages.Make.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Make.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Move kind=" + (dev.mainframe.core.Messages.Move.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Move.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.MoveMacro kind=" + (dev.mainframe.core.Messages.MoveMacro.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.MoveMacro.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.MoveRow kind=" + (dev.mainframe.core.Messages.MoveRow.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.MoveRow.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Moved kind=" + (dev.mainframe.core.Messages.Moved.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Moved.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.NameWanted kind=" + (dev.mainframe.core.Messages.NameWanted.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.NameWanted.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.NewMacro kind=" + (dev.mainframe.core.Messages.NewMacro.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.NewMacro.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.NewTab kind=" + (dev.mainframe.core.Messages.NewTab.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.NewTab.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.NewWorkspace kind=" + (dev.mainframe.core.Messages.NewWorkspace.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.NewWorkspace.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Notice kind=" + (dev.mainframe.core.Messages.Notice.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Notice.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.OpenAsked kind=" + (dev.mainframe.core.Messages.OpenAsked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.OpenAsked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.OpenFolder kind=" + (dev.mainframe.core.Messages.OpenFolder.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.OpenFolder.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.OpenShell kind=" + (dev.mainframe.core.Messages.OpenShell.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.OpenShell.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.OpenWorkspace kind=" + (dev.mainframe.core.Messages.OpenWorkspace.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.OpenWorkspace.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Output kind=" + (dev.mainframe.core.Messages.Output.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Output.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Play kind=" + (dev.mainframe.core.Messages.Play.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Play.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Prefs kind=" + (dev.mainframe.core.Messages.Prefs.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Prefs.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.PrefsSaved kind=" + (dev.mainframe.core.Messages.PrefsSaved.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.PrefsSaved.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Prepare kind=" + (dev.mainframe.core.Messages.Prepare.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Prepare.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Prepared kind=" + (dev.mainframe.core.Messages.Prepared.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Prepared.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Prune kind=" + (dev.mainframe.core.Messages.Prune.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Prune.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Recorded kind=" + (dev.mainframe.core.Messages.Recorded.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Recorded.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Redo kind=" + (dev.mainframe.core.Messages.Redo.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Redo.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.RemoveRow kind=" + (dev.mainframe.core.Messages.RemoveRow.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.RemoveRow.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Rename kind=" + (dev.mainframe.core.Messages.Rename.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Rename.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.RenameRow kind=" + (dev.mainframe.core.Messages.RenameRow.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.RenameRow.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.RenameWorkspace kind=" + (dev.mainframe.core.Messages.RenameWorkspace.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.RenameWorkspace.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.RepointRow kind=" + (dev.mainframe.core.Messages.RepointRow.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.RepointRow.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Resized kind=" + (dev.mainframe.core.Messages.Resized.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Resized.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Restore kind=" + (dev.mainframe.core.Messages.Restore.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Restore.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Restored kind=" + (dev.mainframe.core.Messages.Restored.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Restored.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Retitled kind=" + (dev.mainframe.core.Messages.Retitled.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Retitled.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.SaveMacros kind=" + (dev.mainframe.core.Messages.SaveMacros.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.SaveMacros.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.SavePrefs kind=" + (dev.mainframe.core.Messages.SavePrefs.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.SavePrefs.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.ScriptOpened kind=" + (dev.mainframe.core.Messages.ScriptOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.ScriptOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Select kind=" + (dev.mainframe.core.Messages.Select.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Select.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.ShellEnded kind=" + (dev.mainframe.core.Messages.ShellEnded.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.ShellEnded.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Showing kind=" + (dev.mainframe.core.Messages.Showing.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Showing.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Shown kind=" + (dev.mainframe.core.Messages.Shown.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Shown.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Startup kind=" + (dev.mainframe.core.Messages.Startup.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Startup.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.StartupWanted kind=" + (dev.mainframe.core.Messages.StartupWanted.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.StartupWanted.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Stash kind=" + (dev.mainframe.core.Messages.Stash.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Stash.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Stashed kind=" + (dev.mainframe.core.Messages.Stashed.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Stashed.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Submitted kind=" + (dev.mainframe.core.Messages.Submitted.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Submitted.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Tiles kind=" + (dev.mainframe.core.Messages.Tiles.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Tiles.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Touched kind=" + (dev.mainframe.core.Messages.Touched.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Touched.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.TypeInto kind=" + (dev.mainframe.core.Messages.TypeInto.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.TypeInto.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Typed kind=" + (dev.mainframe.core.Messages.Typed.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Typed.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Undo kind=" + (dev.mainframe.core.Messages.Undo.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Undo.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.WorkspaceNames kind=" + (dev.mainframe.core.Messages.WorkspaceNames.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.WorkspaceNames.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.WorkspacesWanted kind=" + (dev.mainframe.core.Messages.WorkspacesWanted.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.WorkspacesWanted.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Write kind=" + (dev.mainframe.core.Messages.Write.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Write.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.mainframe.core.Messages.Written kind=" + (dev.mainframe.core.Messages.Written.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.mainframe.core.Messages.Written.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.suite.tty.TerminalScreen.Fitted kind=" + (dev.sibarum.suite.tty.TerminalScreen.FITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.suite.tty.TerminalScreen.FITTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.suite.tty.TerminalScreen.Sent kind=" + (dev.sibarum.suite.tty.TerminalScreen.SENT.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.suite.tty.TerminalScreen.SENT.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.suite.tty.TerminalScreen.Titled kind=" + (dev.sibarum.suite.tty.TerminalScreen.TITLED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.suite.tty.TerminalScreen.TITLED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Answer kind=" + (dev.vexelray.framework.core.Answer.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Answer.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Ask kind=" + (dev.vexelray.framework.core.Ask.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Ask.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.CloseAnswer kind=" + (dev.vexelray.framework.core.CloseAnswer.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.CloseAnswer.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.CloseRequested kind=" + (dev.vexelray.framework.core.CloseRequested.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.CloseRequested.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.PickFile kind=" + (dev.vexelray.framework.core.PickFile.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.PickFile.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Picked kind=" + (dev.vexelray.framework.core.Picked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Picked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowCommand kind=" + (dev.vexelray.framework.core.WindowCommand.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowCommand.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Deck.Placed kind=" + (dev.vexelray.gui.widget.Deck.PLACED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Deck.PLACED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Activated kind=" + (dev.vexelray.gui.widget.ListView.ACTIVATED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.ACTIVATED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Chosen kind=" + (dev.vexelray.gui.widget.ListView.CHOSEN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.CHOSEN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Selected kind=" + (dev.vexelray.gui.widget.ListView.SELECTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.SELECTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Segment.Changed kind=" + (dev.vexelray.gui.widget.Segment.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Segment.CHANGED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Select.Committed kind=" + (dev.vexelray.gui.widget.Select.COMMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Select.COMMITTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Tabs.Chosen kind=" + (dev.vexelray.gui.widget.Tabs.CHOSEN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Tabs.CHOSEN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Tabs.Selected kind=" + (dev.vexelray.gui.widget.Tabs.SELECTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Tabs.SELECTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Changed kind=" + (dev.vexelray.gui.widget.TextField.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.CHANGED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Submitted kind=" + (dev.vexelray.gui.widget.TextField.SUBMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.SUBMITTED.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.mainframe.Intent.INTENTS,
                dev.mainframe.OpenPage.Key.TOPIC,
                dev.mainframe.View.Quiet.TOPIC,
                dev.mainframe.WorkspacesPage.CardAsk.TOPIC,
                dev.mainframe.WorkspacesPage.Key.TOPIC,
                dev.mainframe.core.Messages.AddRow.TOPIC,
                dev.mainframe.core.Messages.AddTab.TOPIC,
                dev.mainframe.core.Messages.ChangeMacro.TOPIC,
                dev.mainframe.core.Messages.ChangePrefs.TOPIC,
                dev.mainframe.core.Messages.CloseAsked.TOPIC,
                dev.mainframe.core.Messages.CloseShell.TOPIC,
                dev.mainframe.core.Messages.CloseTab.TOPIC,
                dev.mainframe.core.Messages.DeleteMacro.TOPIC,
                dev.mainframe.core.Messages.DeleteWorkspace.TOPIC,
                dev.mainframe.core.Messages.EditEnv.TOPIC,
                dev.mainframe.core.Messages.EditMacro.TOPIC,
                dev.mainframe.core.Messages.EditMacroScript.TOPIC,
                dev.mainframe.core.Messages.EditScript.TOPIC,
                dev.mainframe.core.Messages.EditWorkspaces.TOPIC,
                dev.mainframe.core.Messages.Editing.TOPIC,
                dev.mainframe.core.Messages.Front.TOPIC,
                dev.mainframe.core.Messages.Fronted.TOPIC,
                dev.mainframe.core.Messages.Gather.TOPIC,
                dev.mainframe.core.Messages.Gathered.TOPIC,
                dev.mainframe.core.Messages.Header.TOPIC,
                dev.mainframe.core.Messages.LaunchWorkspace.TOPIC,
                dev.mainframe.core.Messages.Launched.TOPIC,
                dev.mainframe.core.Messages.Listed.TOPIC,
                dev.mainframe.core.Messages.Load.TOPIC,
                dev.mainframe.core.Messages.Loaded.TOPIC,
                dev.mainframe.core.Messages.MacroClicked.TOPIC,
                dev.mainframe.core.Messages.MacroScriptOpened.TOPIC,
                dev.mainframe.core.Messages.Macros.TOPIC,
                dev.mainframe.core.Messages.MacrosRead.TOPIC,
                dev.mainframe.core.Messages.MacrosSaved.TOPIC,
                dev.mainframe.core.Messages.MacrosWanted.TOPIC,
                dev.mainframe.core.Messages.Made.TOPIC,
                dev.mainframe.core.Messages.Make.TOPIC,
                dev.mainframe.core.Messages.Move.TOPIC,
                dev.mainframe.core.Messages.MoveMacro.TOPIC,
                dev.mainframe.core.Messages.MoveRow.TOPIC,
                dev.mainframe.core.Messages.Moved.TOPIC,
                dev.mainframe.core.Messages.NameWanted.TOPIC,
                dev.mainframe.core.Messages.NewMacro.TOPIC,
                dev.mainframe.core.Messages.NewTab.TOPIC,
                dev.mainframe.core.Messages.NewWorkspace.TOPIC,
                dev.mainframe.core.Messages.Notice.TOPIC,
                dev.mainframe.core.Messages.OpenAsked.TOPIC,
                dev.mainframe.core.Messages.OpenFolder.TOPIC,
                dev.mainframe.core.Messages.OpenShell.TOPIC,
                dev.mainframe.core.Messages.OpenWorkspace.TOPIC,
                dev.mainframe.core.Messages.Output.TOPIC,
                dev.mainframe.core.Messages.Play.TOPIC,
                dev.mainframe.core.Messages.Prefs.TOPIC,
                dev.mainframe.core.Messages.PrefsSaved.TOPIC,
                dev.mainframe.core.Messages.Prepare.TOPIC,
                dev.mainframe.core.Messages.Prepared.TOPIC,
                dev.mainframe.core.Messages.Prune.TOPIC,
                dev.mainframe.core.Messages.Recorded.TOPIC,
                dev.mainframe.core.Messages.Redo.TOPIC,
                dev.mainframe.core.Messages.RemoveRow.TOPIC,
                dev.mainframe.core.Messages.Rename.TOPIC,
                dev.mainframe.core.Messages.RenameRow.TOPIC,
                dev.mainframe.core.Messages.RenameWorkspace.TOPIC,
                dev.mainframe.core.Messages.RepointRow.TOPIC,
                dev.mainframe.core.Messages.Resized.TOPIC,
                dev.mainframe.core.Messages.Restore.TOPIC,
                dev.mainframe.core.Messages.Restored.TOPIC,
                dev.mainframe.core.Messages.Retitled.TOPIC,
                dev.mainframe.core.Messages.SaveMacros.TOPIC,
                dev.mainframe.core.Messages.SavePrefs.TOPIC,
                dev.mainframe.core.Messages.ScriptOpened.TOPIC,
                dev.mainframe.core.Messages.Select.TOPIC,
                dev.mainframe.core.Messages.ShellEnded.TOPIC,
                dev.mainframe.core.Messages.Showing.TOPIC,
                dev.mainframe.core.Messages.Shown.TOPIC,
                dev.mainframe.core.Messages.Startup.TOPIC,
                dev.mainframe.core.Messages.StartupWanted.TOPIC,
                dev.mainframe.core.Messages.Stash.TOPIC,
                dev.mainframe.core.Messages.Stashed.TOPIC,
                dev.mainframe.core.Messages.Submitted.TOPIC,
                dev.mainframe.core.Messages.Tiles.TOPIC,
                dev.mainframe.core.Messages.Touched.TOPIC,
                dev.mainframe.core.Messages.TypeInto.TOPIC,
                dev.mainframe.core.Messages.Typed.TOPIC,
                dev.mainframe.core.Messages.Undo.TOPIC,
                dev.mainframe.core.Messages.WorkspaceNames.TOPIC,
                dev.mainframe.core.Messages.WorkspacesWanted.TOPIC,
                dev.mainframe.core.Messages.Write.TOPIC,
                dev.mainframe.core.Messages.Written.TOPIC,
                dev.sibarum.suite.tty.TerminalScreen.FITTED,
                dev.sibarum.suite.tty.TerminalScreen.SENT,
                dev.sibarum.suite.tty.TerminalScreen.TITLED,
                dev.vexelray.framework.core.Answer.TOPIC,
                dev.vexelray.framework.core.Ask.TOPIC,
                dev.vexelray.framework.core.CloseAnswer.TOPIC,
                dev.vexelray.framework.core.CloseRequested.TOPIC,
                dev.vexelray.framework.core.PickFile.TOPIC,
                dev.vexelray.framework.core.Picked.TOPIC,
                dev.vexelray.framework.core.WindowCommand.TOPIC,
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.Deck.PLACED,
                dev.vexelray.gui.widget.ListView.ACTIVATED,
                dev.vexelray.gui.widget.ListView.CHOSEN,
                dev.vexelray.gui.widget.ListView.SELECTED,
                dev.vexelray.gui.widget.Segment.CHANGED,
                dev.vexelray.gui.widget.Select.COMMITTED,
                dev.vexelray.gui.widget.Tabs.CHOSEN,
                dev.vexelray.gui.widget.Tabs.SELECTED,
                dev.vexelray.gui.widget.TextField.CHANGED,
                dev.vexelray.gui.widget.TextField.SUBMITTED);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new MainFrameAppWiring();
    }

    @Override
    public java.util.List<String> closeHearers() {
        return java.util.List.of("dev.mainframe.core.Frame");
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of("dev.mainframe.core.Frame");
    }

    @Override
    public String icon() {
        return "/mainframe.ico";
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
    dev.mainframe.Ui ui() {
        return ui;
    }

    /** The {@code settings} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.SettingsPage settings() {
        return settings;
    }

    /** The {@code open} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.OpenPage open() {
        return open;
    }

    /** The {@code macro} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.MacroPage macro() {
        return macro;
    }

    /** The {@code workspaces} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.WorkspacesPage workspaces() {
        return workspaces;
    }

    /** The {@code frame} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.Frame frame() {
        return frame;
    }

    /** The {@code workspaces2} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.Workspaces workspaces2() {
        return workspaces2;
    }

    /** The {@code macroView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.MacroView macroView() {
        return macroView;
    }

    /** The {@code openView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.OpenView openView() {
        return openView;
    }

    /** The {@code settingsView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.SettingsView settingsView() {
        return settingsView;
    }

    /** The {@code view} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.View view() {
        return view;
    }

    /** The {@code workspacesView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.WorkspacesView workspacesView() {
        return workspacesView;
    }

    /** The {@code readStartup} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.ReadStartup readStartup() {
        return readStartup;
    }

    /** The {@code readMacros} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.ReadMacros readMacros() {
        return readMacros;
    }

    /** The {@code writeMacros} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.WriteMacros writeMacros() {
        return writeMacros;
    }

    /** The {@code saveSettings} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.SaveSettings saveSettings() {
        return saveSettings;
    }

    /** The {@code prepareShell} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.PrepareShell prepareShell() {
        return prepareShell;
    }

    /** The {@code listWorkspaces} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.ListWorkspaces listWorkspaces() {
        return listWorkspaces;
    }

    /** The {@code loadWorkspace} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.LoadWorkspace loadWorkspace() {
        return loadWorkspace;
    }

    /** The {@code launchWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.LaunchWindow launchWindow() {
        return launchWindow;
    }

    /** The {@code gatherWorkspaces} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.GatherWorkspaces gatherWorkspaces() {
        return gatherWorkspaces;
    }

    /** The {@code writeWorkspace} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.WriteWorkspace writeWorkspace() {
        return writeWorkspace;
    }

    /** The {@code makeWorkspace} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.MakeWorkspace makeWorkspace() {
        return makeWorkspace;
    }

    /** The {@code moveWorkspace} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.MoveWorkspace moveWorkspace() {
        return moveWorkspace;
    }

    /** The {@code stashWorkspace} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.StashWorkspace stashWorkspace() {
        return stashWorkspace;
    }

    /** The {@code restoreWorkspace} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.RestoreWorkspace restoreWorkspace() {
        return restoreWorkspace;
    }

    /** The {@code pruneDeleted} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.PruneDeleted pruneDeleted() {
        return pruneDeleted;
    }

    /** The {@code shell2} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.core.Shell shell2() {
        return shell2;
    }

    /** The {@code openMacroScript} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.OpenMacroScript openMacroScript() {
        return openMacroScript;
    }

    /** The {@code openScript} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.mainframe.OpenScript openScript() {
        return openScript;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
        frame = new dev.mainframe.core.Frame(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.mainframe.core.Frame", "<default>", dev.vexelray.framework.core.WindowOpened.TOPIC, dev.mainframe.core.Messages.Startup.TOPIC, dev.mainframe.core.Messages.Resized.TOPIC, dev.mainframe.core.Messages.Retitled.TOPIC, dev.mainframe.core.Messages.ShellEnded.TOPIC, dev.mainframe.core.Messages.Fronted.TOPIC, dev.mainframe.core.Messages.Submitted.TOPIC, dev.mainframe.core.Messages.NewTab.TOPIC, dev.mainframe.core.Messages.Rename.TOPIC, dev.mainframe.core.Messages.CloseAsked.TOPIC, dev.vexelray.framework.core.CloseRequested.TOPIC, dev.vexelray.framework.core.Answer.TOPIC, dev.mainframe.core.Messages.ChangePrefs.TOPIC, dev.mainframe.core.Messages.PrefsSaved.TOPIC, dev.mainframe.core.Messages.Prepared.TOPIC, dev.mainframe.core.Messages.OpenAsked.TOPIC, dev.mainframe.core.Messages.Listed.TOPIC, dev.mainframe.core.Messages.OpenWorkspace.TOPIC, dev.mainframe.core.Messages.Loaded.TOPIC, dev.mainframe.core.Messages.Launched.TOPIC, dev.mainframe.core.Messages.OpenFolder.TOPIC, dev.mainframe.core.Messages.Touched.TOPIC, dev.mainframe.core.Messages.WorkspaceNames.TOPIC, dev.mainframe.core.Messages.EditEnv.TOPIC, dev.mainframe.core.Messages.ScriptOpened.TOPIC, dev.mainframe.core.Messages.MacrosRead.TOPIC, dev.mainframe.core.Messages.MacroClicked.TOPIC, dev.mainframe.core.Messages.NewMacro.TOPIC, dev.mainframe.core.Messages.EditMacro.TOPIC, dev.mainframe.core.Messages.ChangeMacro.TOPIC, dev.mainframe.core.Messages.MoveMacro.TOPIC, dev.mainframe.core.Messages.DeleteMacro.TOPIC, dev.mainframe.core.Messages.MacrosSaved.TOPIC, dev.mainframe.core.Messages.MacroScriptOpened.TOPIC));
        workspaces2 = new dev.mainframe.core.Workspaces(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.mainframe.core.Workspaces", "<default>", dev.mainframe.core.Messages.EditWorkspaces.TOPIC, dev.mainframe.core.Messages.Gathered.TOPIC, dev.mainframe.core.Messages.Prefs.TOPIC, dev.mainframe.core.Messages.Select.TOPIC, dev.mainframe.core.Messages.NewWorkspace.TOPIC, dev.mainframe.core.Messages.RenameWorkspace.TOPIC, dev.mainframe.core.Messages.DeleteWorkspace.TOPIC, dev.mainframe.core.Messages.AddRow.TOPIC, dev.mainframe.core.Messages.RemoveRow.TOPIC, dev.mainframe.core.Messages.MoveRow.TOPIC, dev.mainframe.core.Messages.RenameRow.TOPIC, dev.mainframe.core.Messages.RepointRow.TOPIC, dev.mainframe.core.Messages.Undo.TOPIC, dev.mainframe.core.Messages.Redo.TOPIC, dev.mainframe.core.Messages.Written.TOPIC, dev.mainframe.core.Messages.Made.TOPIC, dev.mainframe.core.Messages.Moved.TOPIC, dev.mainframe.core.Messages.Stashed.TOPIC, dev.mainframe.core.Messages.Restored.TOPIC));
        readStartup = new dev.mainframe.core.ReadStartup(shell.settings());
        if (readStartup != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.ReadStartup", dev.mainframe.core.Messages.StartupWanted.TOPIC, readStartup::run, dev.mainframe.core.Messages.Startup.TOPIC);
        }
        readMacros = new dev.mainframe.core.ReadMacros(shell.settings());
        if (readMacros != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.ReadMacros", dev.mainframe.core.Messages.MacrosWanted.TOPIC, readMacros::run, dev.mainframe.core.Messages.MacrosRead.TOPIC);
        }
        writeMacros = new dev.mainframe.core.WriteMacros(shell.settings());
        if (writeMacros != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.WriteMacros", dev.mainframe.core.Messages.SaveMacros.TOPIC, writeMacros::run, dev.mainframe.core.Messages.MacrosSaved.TOPIC);
        }
        saveSettings = new dev.mainframe.core.SaveSettings(shell.settings());
        if (saveSettings != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.SaveSettings", dev.mainframe.core.Messages.SavePrefs.TOPIC, saveSettings::run, dev.mainframe.core.Messages.PrefsSaved.TOPIC);
        }
        prepareShell = new dev.mainframe.core.PrepareShell(shell.settings());
        if (prepareShell != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.PrepareShell", dev.mainframe.core.Messages.Prepare.TOPIC, prepareShell::run, dev.mainframe.core.Messages.Prepared.TOPIC);
        }
        listWorkspaces = new dev.mainframe.core.ListWorkspaces(shell.settings());
        if (listWorkspaces != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.ListWorkspaces", dev.mainframe.core.Messages.WorkspacesWanted.TOPIC, listWorkspaces::run, dev.mainframe.core.Messages.Listed.TOPIC);
        }
        loadWorkspace = new dev.mainframe.core.LoadWorkspace(shell.settings());
        if (loadWorkspace != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.LoadWorkspace", dev.mainframe.core.Messages.Load.TOPIC, loadWorkspace::run, dev.mainframe.core.Messages.Loaded.TOPIC);
        }
        launchWindow = new dev.mainframe.core.LaunchWindow();
        if (launchWindow != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.LaunchWindow", dev.mainframe.core.Messages.LaunchWorkspace.TOPIC, launchWindow::run, dev.mainframe.core.Messages.Launched.TOPIC);
        }
        gatherWorkspaces = new dev.mainframe.core.GatherWorkspaces(shell.settings());
        if (gatherWorkspaces != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.GatherWorkspaces", dev.mainframe.core.Messages.Gather.TOPIC, gatherWorkspaces::run, dev.mainframe.core.Messages.Gathered.TOPIC);
        }
        writeWorkspace = new dev.mainframe.core.WriteWorkspace(shell.settings());
        if (writeWorkspace != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.WriteWorkspace", dev.mainframe.core.Messages.Write.TOPIC, writeWorkspace::run, dev.mainframe.core.Messages.Written.TOPIC);
        }
        makeWorkspace = new dev.mainframe.core.MakeWorkspace(shell.settings());
        if (makeWorkspace != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.MakeWorkspace", dev.mainframe.core.Messages.Make.TOPIC, makeWorkspace::run, dev.mainframe.core.Messages.Made.TOPIC);
        }
        moveWorkspace = new dev.mainframe.core.MoveWorkspace(shell.settings());
        if (moveWorkspace != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.MoveWorkspace", dev.mainframe.core.Messages.Move.TOPIC, moveWorkspace::run, dev.mainframe.core.Messages.Moved.TOPIC);
        }
        stashWorkspace = new dev.mainframe.core.StashWorkspace(shell.settings());
        if (stashWorkspace != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.StashWorkspace", dev.mainframe.core.Messages.Stash.TOPIC, stashWorkspace::run, dev.mainframe.core.Messages.Stashed.TOPIC);
        }
        restoreWorkspace = new dev.mainframe.core.RestoreWorkspace(shell.settings());
        if (restoreWorkspace != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.core.RestoreWorkspace", dev.mainframe.core.Messages.Restore.TOPIC, restoreWorkspace::run, dev.mainframe.core.Messages.Restored.TOPIC);
        }
        pruneDeleted = new dev.mainframe.core.PruneDeleted(shell.settings());
        if (pruneDeleted != null) {
            dev.vexelray.framework.shell.Jobs.effect(shell, "dev.mainframe.core.PruneDeleted", dev.mainframe.core.Messages.Prune.TOPIC, pruneDeleted::run);
        }
        shell2 = new dev.mainframe.core.Shell(dev.vexelray.framework.shell.Sources.sender(shell, "dev.mainframe.core.Shell", dev.mainframe.core.Messages.Output.TOPIC));
        if (shell2 != null) {
            dev.vexelray.framework.shell.Destinations.<dev.mainframe.core.Messages.OpenShell, dev.mainframe.core.Shell.Session, dev.mainframe.core.Messages.ShellEnded>keyed(shell, "dev.mainframe.core.Shell", "shell", dev.mainframe.core.Messages.OpenShell.TOPIC, q -> shell2.open(q), (q, c) -> shell2.run(q, c), dev.mainframe.core.Messages.ShellEnded.TOPIC, dev.mainframe.core.Messages.CloseShell.TOPIC, c -> shell2.close(c), java.util.List.of(dev.vexelray.framework.shell.Destinations.<dev.mainframe.core.Shell.Session, dev.mainframe.core.Messages.Typed>write(dev.mainframe.core.Messages.Typed.TOPIC, (c, m) -> shell2.write(c, m)), dev.vexelray.framework.shell.Destinations.<dev.mainframe.core.Shell.Session, dev.mainframe.core.Messages.Resized>write(dev.mainframe.core.Messages.Resized.TOPIC, (c, m) -> shell2.write(c, m)), dev.vexelray.framework.shell.Destinations.<dev.mainframe.core.Shell.Session, dev.mainframe.core.Messages.Shown>write(dev.mainframe.core.Messages.Shown.TOPIC, (c, m) -> shell2.write(c, m))));
        }
        openMacroScript = new dev.mainframe.OpenMacroScript(shell.settings());
        if (openMacroScript != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.OpenMacroScript", dev.mainframe.core.Messages.EditMacroScript.TOPIC, openMacroScript::run, dev.mainframe.core.Messages.MacroScriptOpened.TOPIC);
        }
        openScript = new dev.mainframe.OpenScript(shell.settings());
        if (openScript != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.mainframe.OpenScript", dev.mainframe.core.Messages.EditScript.TOPIC, openScript::run, dev.mainframe.core.Messages.ScriptOpened.TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), shell.titleBar());
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "View");
        }
        settings = recipes.settings(shell.windows());
        if (settings == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.settings", "SettingsPage", "SettingsView");
        }
        open = recipes.open(shell.windows());
        if (open == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.open", "OpenPage", "OpenView", "View");
        }
        macro = recipes.macro(shell.windows());
        if (macro == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.macro", "MacroPage", "MacroView");
        }
        workspaces = recipes.workspaces(shell.windows());
        if (workspaces == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.workspaces", "WorkspacesPage", "View", "WorkspacesView");
        }
        macroView = new dev.mainframe.MacroView(macro, shell.senders().to(dev.mainframe.core.Messages.ChangeMacro.TOPIC), shell.senders().to(dev.mainframe.core.Messages.DeleteMacro.TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC), shell.senders().to(dev.vexelray.framework.core.PickFile.TOPIC), shell.senders().to(dev.mainframe.core.Messages.EditMacroScript.TOPIC));
        if (macroView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.MacroView#prefs", dev.mainframe.core.Messages.Prefs.TOPIC, macroView::prefs, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.MacroView#picked", dev.vexelray.framework.core.Picked.TOPIC, macroView::picked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.MacroView#scriptOpened", dev.mainframe.core.Messages.MacroScriptOpened.TOPIC, macroView::scriptOpened, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.MacroView#editing", dev.mainframe.core.Messages.Editing.TOPIC, macroView::editing, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.MacroView#typed", dev.vexelray.gui.widget.TextField.CHANGED, macroView::typed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.MacroView#segment", dev.vexelray.gui.widget.Segment.CHANGED, macroView::segment, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.MacroView#pressed", dev.vexelray.gui.widget.Button.PRESSED, macroView::pressed, 64);
        }
        openView = new dev.mainframe.OpenView(open, shell.keymap(), shell.senders().to(dev.mainframe.core.Messages.OpenWorkspace.TOPIC), shell.senders().to(dev.mainframe.core.Messages.OpenFolder.TOPIC), shell.senders().to(dev.vexelray.framework.core.PickFile.TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC), shell.senders().to(dev.mainframe.OpenPage.Key.TOPIC), shell.senders().to(dev.mainframe.core.Messages.EditWorkspaces.TOPIC));
        if (openView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.OpenView#tiles", dev.mainframe.core.Messages.Tiles.TOPIC, openView::tiles, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.OpenView#selected", dev.vexelray.gui.widget.ListView.SELECTED, openView::selected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.OpenView#activated", dev.vexelray.gui.widget.ListView.ACTIVATED, openView::activated, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.OpenView#chosen", dev.vexelray.gui.widget.ListView.CHOSEN, openView::chosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.OpenView#key", dev.mainframe.OpenPage.Key.TOPIC, openView::key, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.OpenView#picked", dev.vexelray.framework.core.Picked.TOPIC, openView::picked, 64);
        }
        settingsView = new dev.mainframe.SettingsView(settings, shell.senders().to(dev.mainframe.core.Messages.ChangePrefs.TOPIC), shell.senders().to(dev.vexelray.framework.core.PickFile.TOPIC));
        if (settingsView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.SettingsView#prefs", dev.mainframe.core.Messages.Prefs.TOPIC, settingsView::prefs, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.SettingsView#saved", dev.mainframe.core.Messages.PrefsSaved.TOPIC, settingsView::saved, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.SettingsView#segment", dev.vexelray.gui.widget.Segment.CHANGED, settingsView::segment, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.SettingsView#chosen", dev.vexelray.gui.widget.Select.COMMITTED, settingsView::chosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.SettingsView#pressed", dev.vexelray.gui.widget.Button.PRESSED, settingsView::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.SettingsView#picked", dev.vexelray.framework.core.Picked.TOPIC, settingsView::picked, 64);
        }
        view = new dev.mainframe.View(shell.gui(), shell.keymap(), ui, shell.senders().to(dev.mainframe.core.Messages.Resized.TOPIC), shell.senders().to(dev.mainframe.core.Messages.Typed.TOPIC), shell.senders().to(dev.mainframe.core.Messages.Retitled.TOPIC), shell.senders().to(dev.mainframe.core.Messages.Shown.TOPIC), shell.senders().to(dev.mainframe.core.Messages.Submitted.TOPIC), shell.senders().to(dev.mainframe.core.Messages.Fronted.TOPIC), shell.senders().to(dev.mainframe.core.Messages.NewTab.TOPIC), shell.senders().to(dev.mainframe.core.Messages.CloseAsked.TOPIC), shell.senders().to(dev.mainframe.core.Messages.Rename.TOPIC), shell.senders().to(dev.mainframe.core.Messages.ChangePrefs.TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC), shell.senders().to(dev.mainframe.core.Messages.OpenAsked.TOPIC), shell.senders().to(dev.mainframe.core.Messages.Touched.TOPIC), open, shell.senders().to(dev.mainframe.OpenPage.Key.TOPIC), workspaces, shell.senders().to(dev.mainframe.WorkspacesPage.Key.TOPIC), shell.senders().to(dev.mainframe.core.Messages.EditWorkspaces.TOPIC), shell.senders().to(dev.mainframe.core.Messages.EditEnv.TOPIC), shell.timer(), shell.senders().to(dev.mainframe.Intent.INTENTS), shell.senders().to(dev.mainframe.core.Messages.MacroClicked.TOPIC), shell.senders().to(dev.mainframe.core.Messages.NewMacro.TOPIC), shell.senders().to(dev.mainframe.core.Messages.EditMacro.TOPIC), shell.senders().to(dev.mainframe.core.Messages.MoveMacro.TOPIC), shell.senders().to(dev.mainframe.core.Messages.DeleteMacro.TOPIC), shell.senders().to(dev.mainframe.core.Messages.EditMacroScript.TOPIC));
        if (view != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#intent", dev.mainframe.Intent.INTENTS, view::intent, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#addTab", dev.mainframe.core.Messages.AddTab.TOPIC, view::addTab, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#front", dev.mainframe.core.Messages.Front.TOPIC, view::front, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#closeTab", dev.mainframe.core.Messages.CloseTab.TOPIC, view::closeTab, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#prefs", dev.mainframe.core.Messages.Prefs.TOPIC, view::prefs, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#macros", dev.mainframe.core.Messages.Macros.TOPIC, view::macros, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#play", dev.mainframe.core.Messages.Play.TOPIC, view::play, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#notice", dev.mainframe.core.Messages.Notice.TOPIC, view::notice, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#header", dev.mainframe.core.Messages.Header.TOPIC, view::header, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#output", dev.mainframe.core.Messages.Output.TOPIC, view::output, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#sent", dev.sibarum.suite.tty.TerminalScreen.SENT, view::sent, 1024);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#fitted", dev.sibarum.suite.tty.TerminalScreen.FITTED, view::fitted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#titled", dev.sibarum.suite.tty.TerminalScreen.TITLED, view::titled, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#typeInto", dev.mainframe.core.Messages.TypeInto.TOPIC, view::typeInto, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#quiet", dev.mainframe.View.Quiet.TOPIC, view::quiet, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#selected", dev.vexelray.gui.widget.Tabs.SELECTED, view::selected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#chosen", dev.vexelray.gui.widget.Tabs.CHOSEN, view::chosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#pressed", dev.vexelray.gui.widget.Button.PRESSED, view::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.View#named", dev.vexelray.gui.widget.TextField.SUBMITTED, view::named, 64);
        }
        workspacesView = new dev.mainframe.WorkspacesView(workspaces, shell.keymap(), shell.senders().to(dev.mainframe.core.Messages.Select.TOPIC), shell.senders().to(dev.mainframe.core.Messages.NewWorkspace.TOPIC), shell.senders().to(dev.mainframe.core.Messages.RenameWorkspace.TOPIC), shell.senders().to(dev.mainframe.core.Messages.DeleteWorkspace.TOPIC), shell.senders().to(dev.mainframe.core.Messages.AddRow.TOPIC), shell.senders().to(dev.mainframe.core.Messages.RemoveRow.TOPIC), shell.senders().to(dev.mainframe.core.Messages.MoveRow.TOPIC), shell.senders().to(dev.mainframe.core.Messages.RenameRow.TOPIC), shell.senders().to(dev.mainframe.core.Messages.RepointRow.TOPIC), shell.senders().to(dev.mainframe.core.Messages.Undo.TOPIC), shell.senders().to(dev.mainframe.core.Messages.Redo.TOPIC), shell.senders().to(dev.mainframe.core.Messages.OpenWorkspace.TOPIC), shell.senders().to(dev.vexelray.framework.core.PickFile.TOPIC), shell.senders().to(dev.mainframe.WorkspacesPage.CardAsk.TOPIC), shell.senders().to(dev.mainframe.core.Messages.EditScript.TOPIC));
        if (workspacesView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#showing", dev.mainframe.core.Messages.Showing.TOPIC, workspacesView::showing, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#nameWanted", dev.mainframe.core.Messages.NameWanted.TOPIC, workspacesView::nameWanted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#recorded", dev.mainframe.core.Messages.Recorded.TOPIC, workspacesView::recorded, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#selected", dev.vexelray.gui.widget.ListView.SELECTED, workspacesView::selected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#chosen", dev.vexelray.gui.widget.ListView.CHOSEN, workspacesView::chosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#pressed", dev.vexelray.gui.widget.Button.PRESSED, workspacesView::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#submitted", dev.vexelray.gui.widget.TextField.SUBMITTED, workspacesView::submitted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#placed", dev.vexelray.gui.widget.Deck.PLACED, workspacesView::placed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#ask", dev.mainframe.WorkspacesPage.CardAsk.TOPIC, workspacesView::ask, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#key", dev.mainframe.WorkspacesPage.Key.TOPIC, workspacesView::key, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.mainframe.WorkspacesView#picked", dev.vexelray.framework.core.Picked.TOPIC, workspacesView::picked, 64);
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
