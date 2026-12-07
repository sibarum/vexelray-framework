package dev.vexelray.demo.editor;

/**
 * What {@link TextEditorApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class TextEditorAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "text-editor-vexel-demo", "VexelRay IDE", 1180, 720,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.vexelray.demo.editor.Recipes recipes = new dev.vexelray.demo.editor.Recipes();
    private final dev.vexelray.demo.editor.core.Core core = new dev.vexelray.demo.editor.core.Core();
    private final dev.vexelray.framework.highlight.HighlightStarter highlightStarter = new dev.vexelray.framework.highlight.HighlightStarter();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.highlight.Highlighting highlighting;
    private dev.vexelray.framework.highlight.Language pontif;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.vexelray.demo.editor.Ui ui;
    private dev.vexelray.demo.editor.Console console;
    private dev.vexelray.demo.editor.Welcome welcome;
    private dev.vexelray.demo.editor.RunDialog runDialog;
    private dev.vexelray.demo.editor.core.Scratches scratches;
    private dev.vexelray.demo.editor.core.IndexStore indexStore;
    private dev.vexelray.framework.highlight.Colours codeColours;
    private dev.vexelray.text.FontSet fonts;
    private dev.vexelray.demo.editor.core.Editor editor;
    private dev.vexelray.demo.editor.ConsoleView consoleView;
    private dev.vexelray.demo.editor.RunView runView;
    private dev.vexelray.demo.editor.View view;
    private dev.vexelray.demo.editor.WelcomeView welcomeView;
    private dev.vexelray.demo.editor.core.ReadFile readFile;
    private dev.vexelray.demo.editor.core.WriteFile writeFile;
    private dev.vexelray.demo.editor.core.FindPath findPath;
    private dev.vexelray.demo.editor.core.CreateFile createFile;
    private dev.vexelray.demo.editor.core.ReadSession readSession;
    private dev.vexelray.demo.editor.core.ListFolder listFolder;
    private dev.vexelray.demo.editor.core.MarkText markText;
    private dev.vexelray.demo.editor.core.FormatText formatText;
    private dev.vexelray.demo.editor.core.WriteSession writeSession;
    private dev.vexelray.demo.editor.core.SurveyFolder surveyFolder;
    private dev.vexelray.demo.editor.core.MakeScratch makeScratch;
    private dev.vexelray.demo.editor.core.DropScratch dropScratch;
    private dev.vexelray.demo.editor.core.FindScratches findScratches;
    private dev.vexelray.demo.editor.core.MoveScratch moveScratch;
    private dev.vexelray.demo.editor.core.MakeScratchFolder makeScratchFolder;
    private dev.vexelray.demo.editor.core.FindRuns findRuns;
    private dev.vexelray.demo.editor.core.TypeRun typeRun;
    private dev.vexelray.demo.editor.core.CheckText checkText;
    private dev.vexelray.demo.editor.core.CheckProject checkProject;
    private dev.vexelray.demo.editor.core.NavigateText navigateText;
    private dev.vexelray.demo.editor.core.BuildIndex buildIndex;
    private dev.vexelray.demo.editor.core.FindSymbols findSymbols;
    private dev.vexelray.demo.editor.core.ReadGitStatus readGitStatus;
    private dev.vexelray.demo.editor.core.FindProject findProject;
    private dev.vexelray.demo.editor.core.FindTools findTools;
    private dev.vexelray.demo.editor.core.KeepTools keepTools;
    private dev.vexelray.demo.editor.core.ScanRepos scanRepos;
    private dev.vexelray.demo.editor.core.Runner runner;
    private dev.vexelray.demo.editor.HandOff handOff;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.vexelray.demo", "text-editor-vexel-demo-gui", "0.2.1-SNAPSHOT",
                "1ab79cb3c06419ecc48fc919a8babeb080bee10b",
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
                        "dev.vexelray.demo:text-editor-vexel-demo-core:0.2.1-SNAPSHOT@1ab79cb3c06419ecc48fc919a8babeb080bee10b",
                        "dev.vexelray.framework:vexelray-framework-api:0.2.1-SNAPSHOT@5bbb48ebad1f61e3d18916e6d82a15c37a063a4a+dirty.b3d5b45d2259",
                        "dev.vexelray.framework:vexelray-framework-automation:0.2.1-SNAPSHOT@5bbb48ebad1f61e3d18916e6d82a15c37a063a4a+dirty.b3d5b45d2259",
                        "dev.vexelray.framework:vexelray-framework-core:0.2.1-SNAPSHOT@5bbb48ebad1f61e3d18916e6d82a15c37a063a4a+dirty.b3d5b45d2259",
                        "dev.vexelray.framework:vexelray-framework-highlight:0.2.1-SNAPSHOT@5bbb48ebad1f61e3d18916e6d82a15c37a063a4a+dirty.b3d5b45d2259",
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
                "VexelRay IDE", "<built>",
                "",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-highlight", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.vexelray.demo.text-editor-vexel-demo-gui";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component dev.vexelray.demo.editor.core.Editor lane=logic\n"
            + "part destination dev.vexelray.demo.editor.core.Runner lane=own\n"
            + "part job dev.vexelray.demo.editor.HandOff lane=job\n"
            + "part job dev.vexelray.demo.editor.core.BuildIndex lane=job\n"
            + "part job dev.vexelray.demo.editor.core.CheckProject lane=job\n"
            + "part job dev.vexelray.demo.editor.core.CheckText lane=job\n"
            + "part job dev.vexelray.demo.editor.core.CreateFile lane=job\n"
            + "part job dev.vexelray.demo.editor.core.DropScratch lane=job\n"
            + "part job dev.vexelray.demo.editor.core.FindPath lane=job\n"
            + "part job dev.vexelray.demo.editor.core.FindProject lane=job\n"
            + "part job dev.vexelray.demo.editor.core.FindRuns lane=job\n"
            + "part job dev.vexelray.demo.editor.core.FindScratches lane=job\n"
            + "part job dev.vexelray.demo.editor.core.FindSymbols lane=job\n"
            + "part job dev.vexelray.demo.editor.core.FindTools lane=job\n"
            + "part job dev.vexelray.demo.editor.core.FormatText lane=job\n"
            + "part job dev.vexelray.demo.editor.core.KeepTools lane=job\n"
            + "part job dev.vexelray.demo.editor.core.ListFolder lane=job\n"
            + "part job dev.vexelray.demo.editor.core.MakeScratch lane=job\n"
            + "part job dev.vexelray.demo.editor.core.MakeScratchFolder lane=job\n"
            + "part job dev.vexelray.demo.editor.core.MarkText lane=job\n"
            + "part job dev.vexelray.demo.editor.core.MoveScratch lane=job\n"
            + "part job dev.vexelray.demo.editor.core.NavigateText lane=job\n"
            + "part job dev.vexelray.demo.editor.core.ReadFile lane=job\n"
            + "part job dev.vexelray.demo.editor.core.ReadGitStatus lane=job\n"
            + "part job dev.vexelray.demo.editor.core.ReadSession lane=job\n"
            + "part job dev.vexelray.demo.editor.core.SurveyFolder lane=job\n"
            + "part job dev.vexelray.demo.editor.core.TypeRun lane=job\n"
            + "part job dev.vexelray.demo.editor.core.WriteFile lane=job\n"
            + "part job dev.vexelray.demo.editor.core.WriteSession lane=job\n"
            + "part source dev.vexelray.demo.editor.core.ScanRepos lane=own\n"
            + "part view dev.vexelray.demo.editor.ConsoleView lane=gui\n"
            + "part view dev.vexelray.demo.editor.RunView lane=gui\n"
            + "part view dev.vexelray.demo.editor.View lane=gui\n"
            + "part view dev.vexelray.demo.editor.WelcomeView lane=gui\n"
            + "hears dev.vexelray.demo.editor.ConsoleView#chosen topic=dev.vexelray.gui.widget.Tabs.Chosen by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.ConsoleView#ended topic=dev.vexelray.demo.editor.core.Messages.Ended by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.ConsoleView#fitted topic=dev.sibarum.suite.tty.TerminalScreen.Fitted by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.ConsoleView#launched topic=dev.vexelray.demo.editor.core.Messages.StartRun by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.ConsoleView#output topic=dev.vexelray.demo.editor.core.Messages.Output by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.ConsoleView#sent topic=dev.sibarum.suite.tty.TerminalScreen.Sent by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.HandOff topic=dev.vexelray.demo.editor.core.Messages.HandTo by=request\n"
            + "hears dev.vexelray.demo.editor.RunView#checked topic=dev.vexelray.demo.editor.core.Messages.RunChecked by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.RunView#folder topic=dev.vexelray.demo.editor.core.Messages.ShowFolder by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.RunView#opened topic=dev.vexelray.framework.core.WindowOpened by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.RunView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.RunView#submitted topic=dev.vexelray.gui.widget.TextField.Submitted by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#addTab topic=dev.vexelray.demo.editor.core.Messages.AddTab by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#buttonPressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#caption topic=dev.vexelray.demo.editor.core.Messages.Caption by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#checked topic=dev.vexelray.demo.editor.core.Messages.Checked by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#closeTabs topic=dev.vexelray.demo.editor.core.Messages.CloseTabs by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#crumbChosen topic=dev.vexelray.gui.widget.Breadcrumb.Chosen by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#crumbPressed topic=dev.vexelray.gui.widget.Breadcrumb.Navigated by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#fieldCaret topic=dev.vexelray.gui.widget.TextField.Caret by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#fieldChanged topic=dev.vexelray.gui.widget.TextField.Changed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#fieldSubmitted topic=dev.vexelray.gui.widget.TextField.Submitted by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#flush topic=dev.vexelray.demo.editor.core.Messages.Flush by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#formatted topic=dev.vexelray.demo.editor.core.Messages.Formatted by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#frontTab topic=dev.vexelray.demo.editor.core.Messages.FrontTab by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#gitStatusRead topic=dev.vexelray.demo.editor.core.Messages.GitStatusRead by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#handedTo topic=dev.vexelray.demo.editor.core.Messages.HandedTo by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#indexed topic=dev.vexelray.demo.editor.core.Messages.Indexed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#intent topic=dev.vexelray.demo.editor.Intent by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#listed topic=dev.vexelray.demo.editor.core.Messages.Listed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#marked topic=dev.vexelray.demo.editor.core.Messages.Marked by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#moved topic=dev.vexelray.demo.editor.core.Messages.Moved by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#navigated topic=dev.vexelray.demo.editor.core.Messages.Navigated by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#pathRefused topic=dev.vexelray.demo.editor.core.Messages.PathRefused by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#pictured topic=dev.vexelray.demo.editor.core.Messages.Pictured by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#placed topic=dev.vexelray.demo.editor.Placed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#plain topic=dev.vexelray.demo.editor.core.Messages.Plain by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#projectChecked topic=dev.vexelray.demo.editor.core.Messages.ProjectChecked by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#recent topic=dev.vexelray.demo.editor.core.Messages.Recent by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#recentPicked topic=dev.vexelray.gui.widget.Select.Committed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#recentReached topic=dev.vexelray.gui.widget.Select.Changed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#relocated topic=dev.vexelray.demo.editor.core.Messages.Relocated by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#retitle topic=dev.vexelray.demo.editor.core.Messages.Retitle by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#revealRow topic=dev.vexelray.demo.editor.core.Messages.RevealRow by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#runsOffered topic=dev.vexelray.demo.editor.core.Messages.RunsOffered by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#saveFailed topic=dev.vexelray.demo.editor.core.Messages.SaveFailed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#scratchFolderMade topic=dev.vexelray.demo.editor.core.Messages.ScratchFolderMade by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#scratchMade topic=dev.vexelray.demo.editor.core.Messages.ScratchMade by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#scratchesFound topic=dev.vexelray.demo.editor.core.Messages.ScratchesFound by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#showFolder topic=dev.vexelray.demo.editor.core.Messages.ShowFolder by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#status topic=dev.vexelray.demo.editor.core.Messages.Status by=mailbox capacity=256\n"
            + "hears dev.vexelray.demo.editor.View#symbolActivated topic=dev.vexelray.gui.widget.ListView.Activated by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#symbolClicked topic=dev.vexelray.gui.widget.ListView.Clicked by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#symbolsFound topic=dev.vexelray.demo.editor.core.Messages.SymbolsFound by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#tabChosen topic=dev.vexelray.gui.widget.Tabs.Chosen by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#tabSelected topic=dev.vexelray.gui.widget.Tabs.Selected by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#treeActivated topic=dev.vexelray.gui.widget.TreeView.Activated by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#treeChosen topic=dev.vexelray.gui.widget.TreeView.Chosen by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#treeClicked topic=dev.vexelray.gui.widget.TreeView.Clicked by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#treeHovered topic=dev.vexelray.gui.widget.TreeView.Hovered by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#treePlaced topic=dev.vexelray.gui.widget.TreeView.Placed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#treeRevealed topic=dev.vexelray.gui.widget.TreeView.Revealed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#treeSelected topic=dev.vexelray.gui.widget.TreeView.Selected by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#treeWanted topic=dev.vexelray.gui.widget.TreeView.ChildrenWanted by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.View#written topic=dev.vexelray.demo.editor.core.Messages.Written by=mailbox capacity=256\n"
            + "hears dev.vexelray.demo.editor.WelcomeView#activated topic=dev.vexelray.gui.widget.ListView.Activated by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.WelcomeView#committed topic=dev.vexelray.gui.widget.Select.Committed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.WelcomeView#kept topic=dev.vexelray.demo.editor.core.Messages.ToolsKept by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.WelcomeView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.WelcomeView#repos topic=dev.vexelray.demo.editor.core.Messages.Repos by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.WelcomeView#tools topic=dev.vexelray.demo.editor.core.Messages.ToolsFound by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.WelcomeView#welcome topic=dev.vexelray.demo.editor.core.Messages.Welcome by=mailbox capacity=64\n"
            + "hears dev.vexelray.demo.editor.core.BuildIndex topic=dev.vexelray.demo.editor.core.Messages.IndexWanted by=request\n"
            + "hears dev.vexelray.demo.editor.core.CheckProject topic=dev.vexelray.demo.editor.core.Messages.ProjectCheckWanted by=request\n"
            + "hears dev.vexelray.demo.editor.core.CheckText topic=dev.vexelray.demo.editor.core.Messages.Check by=request\n"
            + "hears dev.vexelray.demo.editor.core.CreateFile topic=dev.vexelray.demo.editor.core.Messages.Create by=request\n"
            + "hears dev.vexelray.demo.editor.core.DropScratch topic=dev.vexelray.demo.editor.core.Messages.Dropping by=request\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Add by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Close by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Created by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Edited by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.FileRead by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Found by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Fronted by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Go by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.NewFileAsked by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Open by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.OpenProject by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.ProjectFound by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Recalled by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Relocated by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.ReposFound by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.RevealAsked by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.RunThis by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Save by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Scanned by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.ScratchMade by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.WelcomeAsked by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Written by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.framework.core.Answer by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.framework.core.CloseRequested by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.framework.core.Picked by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.framework.core.WindowClosed by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.framework.core.WindowOpened by=inbox\n"
            + "hears dev.vexelray.demo.editor.core.FindPath topic=dev.vexelray.demo.editor.core.Messages.Find by=request\n"
            + "hears dev.vexelray.demo.editor.core.FindProject topic=dev.vexelray.demo.editor.core.Messages.ProjectWanted by=request\n"
            + "hears dev.vexelray.demo.editor.core.FindRuns topic=dev.vexelray.demo.editor.core.Messages.RunsWanted by=request\n"
            + "hears dev.vexelray.demo.editor.core.FindScratches topic=dev.vexelray.demo.editor.core.Messages.ScratchesWanted by=request\n"
            + "hears dev.vexelray.demo.editor.core.FindSymbols topic=dev.vexelray.demo.editor.core.Messages.SymbolsWanted by=request\n"
            + "hears dev.vexelray.demo.editor.core.FindTools topic=dev.vexelray.demo.editor.core.Messages.ToolsWanted by=request\n"
            + "hears dev.vexelray.demo.editor.core.FormatText topic=dev.vexelray.demo.editor.core.Messages.Format by=request\n"
            + "hears dev.vexelray.demo.editor.core.KeepTools topic=dev.vexelray.demo.editor.core.Messages.ToolsChosen by=request\n"
            + "hears dev.vexelray.demo.editor.core.ListFolder topic=dev.vexelray.demo.editor.core.Messages.Listing by=request\n"
            + "hears dev.vexelray.demo.editor.core.MakeScratch topic=dev.vexelray.demo.editor.core.Messages.NewScratch by=request\n"
            + "hears dev.vexelray.demo.editor.core.MakeScratchFolder topic=dev.vexelray.demo.editor.core.Messages.ScratchFolderWanted by=request\n"
            + "hears dev.vexelray.demo.editor.core.MarkText topic=dev.vexelray.demo.editor.core.Messages.Mark by=request\n"
            + "hears dev.vexelray.demo.editor.core.MoveScratch topic=dev.vexelray.demo.editor.core.Messages.Relocate by=request\n"
            + "hears dev.vexelray.demo.editor.core.NavigateText topic=dev.vexelray.demo.editor.core.Messages.Navigate by=request\n"
            + "hears dev.vexelray.demo.editor.core.ReadFile topic=dev.vexelray.demo.editor.core.Messages.Read by=request\n"
            + "hears dev.vexelray.demo.editor.core.ReadGitStatus topic=dev.vexelray.demo.editor.core.Messages.GitStatusWanted by=request\n"
            + "hears dev.vexelray.demo.editor.core.ReadSession topic=dev.vexelray.demo.editor.core.Messages.Recall by=request\n"
            + "hears dev.vexelray.demo.editor.core.Runner topic=dev.vexelray.demo.editor.core.Messages.Fitted by=write\n"
            + "hears dev.vexelray.demo.editor.core.Runner topic=dev.vexelray.demo.editor.core.Messages.StartRun by=open\n"
            + "hears dev.vexelray.demo.editor.core.Runner topic=dev.vexelray.demo.editor.core.Messages.StopRun by=stop\n"
            + "hears dev.vexelray.demo.editor.core.Runner topic=dev.vexelray.demo.editor.core.Messages.Typed by=write\n"
            + "hears dev.vexelray.demo.editor.core.ScanRepos topic=dev.vexelray.demo.editor.core.Messages.Scan by=start\n"
            + "hears dev.vexelray.demo.editor.core.ScanRepos topic=dev.vexelray.demo.editor.core.Messages.StopScan by=stop\n"
            + "hears dev.vexelray.demo.editor.core.SurveyFolder topic=dev.vexelray.demo.editor.core.Messages.Picture by=request\n"
            + "hears dev.vexelray.demo.editor.core.TypeRun topic=dev.vexelray.demo.editor.core.Messages.RunTyped by=request\n"
            + "hears dev.vexelray.demo.editor.core.WriteFile topic=dev.vexelray.demo.editor.core.Messages.Write by=request\n"
            + "hears dev.vexelray.demo.editor.core.WriteSession topic=dev.vexelray.demo.editor.core.Messages.Remember by=request\n"
            + "sends dev.vexelray.demo.editor.ConsoleView topic=dev.vexelray.demo.editor.core.Messages.Fitted\n"
            + "sends dev.vexelray.demo.editor.ConsoleView topic=dev.vexelray.demo.editor.core.Messages.RunThis\n"
            + "sends dev.vexelray.demo.editor.ConsoleView topic=dev.vexelray.demo.editor.core.Messages.StopRun\n"
            + "sends dev.vexelray.demo.editor.ConsoleView topic=dev.vexelray.demo.editor.core.Messages.Typed\n"
            + "sends dev.vexelray.demo.editor.ConsoleView topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.vexelray.demo.editor.HandOff topic=dev.vexelray.demo.editor.core.Messages.HandedTo\n"
            + "sends dev.vexelray.demo.editor.RunView topic=dev.vexelray.demo.editor.core.Messages.RunThis\n"
            + "sends dev.vexelray.demo.editor.RunView topic=dev.vexelray.demo.editor.core.Messages.RunTyped\n"
            + "sends dev.vexelray.demo.editor.RunView topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.Intent\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.Placed\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Add\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Check\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Close\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Edited\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Format\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Fronted\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.GitStatusWanted\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Go\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.HandTo\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.IndexWanted\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Listing\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Mark\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Navigate\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.NewScratch\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Open\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Picture\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.ProjectCheckWanted\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Relocate\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.RevealAsked\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.RunThis\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.RunsWanted\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.Save\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.ScratchFolderWanted\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.ScratchesWanted\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.SymbolsWanted\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.demo.editor.core.Messages.WelcomeAsked\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.gui.widget.TreeView.Children\n"
            + "sends dev.vexelray.demo.editor.View topic=dev.vexelray.gui.widget.TreeView.Inks\n"
            + "sends dev.vexelray.demo.editor.WelcomeView topic=dev.vexelray.demo.editor.core.Messages.NewFileAsked\n"
            + "sends dev.vexelray.demo.editor.WelcomeView topic=dev.vexelray.demo.editor.core.Messages.OpenProject\n"
            + "sends dev.vexelray.demo.editor.WelcomeView topic=dev.vexelray.demo.editor.core.Messages.ToolsChosen\n"
            + "sends dev.vexelray.demo.editor.WelcomeView topic=dev.vexelray.demo.editor.core.Messages.ToolsWanted\n"
            + "sends dev.vexelray.demo.editor.WelcomeView topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.vexelray.demo.editor.core.BuildIndex topic=dev.vexelray.demo.editor.core.Messages.Indexed\n"
            + "sends dev.vexelray.demo.editor.core.CheckProject topic=dev.vexelray.demo.editor.core.Messages.ProjectChecked\n"
            + "sends dev.vexelray.demo.editor.core.CheckText topic=dev.vexelray.demo.editor.core.Messages.Checked\n"
            + "sends dev.vexelray.demo.editor.core.CreateFile topic=dev.vexelray.demo.editor.core.Messages.Created\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.AddTab\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Caption\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.CloseTabs\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Create\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Dropping\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Find\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Flush\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.FrontTab\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Moved\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.NewScratch\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.PathRefused\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Plain\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.ProjectWanted\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Read\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Recall\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Recent\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Remember\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Repos\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Retitle\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.RevealRow\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.SaveFailed\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Scan\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.ShowFolder\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.StartRun\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Status\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.StopScan\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Welcome\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.demo.editor.core.Messages.Write\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.framework.core.Ask\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.framework.core.CloseAnswer\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.framework.core.PickFile\n"
            + "sends dev.vexelray.demo.editor.core.Editor topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.vexelray.demo.editor.core.FindPath topic=dev.vexelray.demo.editor.core.Messages.Found\n"
            + "sends dev.vexelray.demo.editor.core.FindProject topic=dev.vexelray.demo.editor.core.Messages.ProjectFound\n"
            + "sends dev.vexelray.demo.editor.core.FindRuns topic=dev.vexelray.demo.editor.core.Messages.RunsOffered\n"
            + "sends dev.vexelray.demo.editor.core.FindScratches topic=dev.vexelray.demo.editor.core.Messages.ScratchesFound\n"
            + "sends dev.vexelray.demo.editor.core.FindSymbols topic=dev.vexelray.demo.editor.core.Messages.SymbolsFound\n"
            + "sends dev.vexelray.demo.editor.core.FindTools topic=dev.vexelray.demo.editor.core.Messages.ToolsFound\n"
            + "sends dev.vexelray.demo.editor.core.FormatText topic=dev.vexelray.demo.editor.core.Messages.Formatted\n"
            + "sends dev.vexelray.demo.editor.core.KeepTools topic=dev.vexelray.demo.editor.core.Messages.ToolsKept\n"
            + "sends dev.vexelray.demo.editor.core.ListFolder topic=dev.vexelray.demo.editor.core.Messages.Listed\n"
            + "sends dev.vexelray.demo.editor.core.MakeScratch topic=dev.vexelray.demo.editor.core.Messages.ScratchMade\n"
            + "sends dev.vexelray.demo.editor.core.MakeScratchFolder topic=dev.vexelray.demo.editor.core.Messages.ScratchFolderMade\n"
            + "sends dev.vexelray.demo.editor.core.MarkText topic=dev.vexelray.demo.editor.core.Messages.Marked\n"
            + "sends dev.vexelray.demo.editor.core.MoveScratch topic=dev.vexelray.demo.editor.core.Messages.Relocated\n"
            + "sends dev.vexelray.demo.editor.core.NavigateText topic=dev.vexelray.demo.editor.core.Messages.Navigated\n"
            + "sends dev.vexelray.demo.editor.core.ReadFile topic=dev.vexelray.demo.editor.core.Messages.FileRead\n"
            + "sends dev.vexelray.demo.editor.core.ReadGitStatus topic=dev.vexelray.demo.editor.core.Messages.GitStatusRead\n"
            + "sends dev.vexelray.demo.editor.core.ReadSession topic=dev.vexelray.demo.editor.core.Messages.Recalled\n"
            + "sends dev.vexelray.demo.editor.core.Runner topic=dev.vexelray.demo.editor.core.Messages.Ended\n"
            + "sends dev.vexelray.demo.editor.core.Runner topic=dev.vexelray.demo.editor.core.Messages.Output\n"
            + "sends dev.vexelray.demo.editor.core.ScanRepos topic=dev.vexelray.demo.editor.core.Messages.ReposFound\n"
            + "sends dev.vexelray.demo.editor.core.ScanRepos topic=dev.vexelray.demo.editor.core.Messages.Scanned\n"
            + "sends dev.vexelray.demo.editor.core.SurveyFolder topic=dev.vexelray.demo.editor.core.Messages.Pictured\n"
            + "sends dev.vexelray.demo.editor.core.TypeRun topic=dev.vexelray.demo.editor.core.Messages.RunChecked\n"
            + "sends dev.vexelray.demo.editor.core.WriteFile topic=dev.vexelray.demo.editor.core.Messages.Written\n"
            + "topic dev.sibarum.suite.tty.TerminalScreen.Fitted kind=" + (dev.sibarum.suite.tty.TerminalScreen.FITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.suite.tty.TerminalScreen.FITTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.suite.tty.TerminalScreen.Sent kind=" + (dev.sibarum.suite.tty.TerminalScreen.SENT.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.suite.tty.TerminalScreen.SENT.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.Intent kind=" + (dev.vexelray.demo.editor.Intent.INTENTS.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.Intent.INTENTS.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.Placed kind=" + (dev.vexelray.demo.editor.Placed.PLACED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.Placed.PLACED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Add kind=" + (dev.vexelray.demo.editor.core.Messages.ADD_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.ADD_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.AddTab kind=" + (dev.vexelray.demo.editor.core.Messages.ADD_TAB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.ADD_TAB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Caption kind=" + (dev.vexelray.demo.editor.core.Messages.CAPTION_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.CAPTION_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Check kind=" + (dev.vexelray.demo.editor.core.Messages.CHECK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.CHECK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Checked kind=" + (dev.vexelray.demo.editor.core.Messages.CHECKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.CHECKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Close kind=" + (dev.vexelray.demo.editor.core.Messages.CLOSE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.CLOSE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.CloseTabs kind=" + (dev.vexelray.demo.editor.core.Messages.CLOSE_TABS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.CLOSE_TABS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Create kind=" + (dev.vexelray.demo.editor.core.Messages.CREATE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.CREATE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Created kind=" + (dev.vexelray.demo.editor.core.Messages.CREATED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.CREATED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Dropping kind=" + (dev.vexelray.demo.editor.core.Messages.DROPPING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.DROPPING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Edited kind=" + (dev.vexelray.demo.editor.core.Messages.EDITED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.EDITED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Ended kind=" + (dev.vexelray.demo.editor.core.Messages.ENDED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.ENDED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.FileRead kind=" + (dev.vexelray.demo.editor.core.Messages.FILE_READ_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.FILE_READ_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Find kind=" + (dev.vexelray.demo.editor.core.Messages.FIND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.FIND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Fitted kind=" + (dev.vexelray.demo.editor.core.Messages.FITTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.FITTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Flush kind=" + (dev.vexelray.demo.editor.core.Messages.FLUSH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.FLUSH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Format kind=" + (dev.vexelray.demo.editor.core.Messages.FORMAT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.FORMAT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Formatted kind=" + (dev.vexelray.demo.editor.core.Messages.FORMATTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.FORMATTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Found kind=" + (dev.vexelray.demo.editor.core.Messages.FOUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.FOUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.FrontTab kind=" + (dev.vexelray.demo.editor.core.Messages.FRONT_TAB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.FRONT_TAB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Fronted kind=" + (dev.vexelray.demo.editor.core.Messages.FRONTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.FRONTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.GitStatusRead kind=" + (dev.vexelray.demo.editor.core.Messages.GIT_STATUS_READ_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.GIT_STATUS_READ_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.GitStatusWanted kind=" + (dev.vexelray.demo.editor.core.Messages.GIT_STATUS_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.GIT_STATUS_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Go kind=" + (dev.vexelray.demo.editor.core.Messages.GO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.GO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.HandTo kind=" + (dev.vexelray.demo.editor.core.Messages.HAND_TO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.HAND_TO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.HandedTo kind=" + (dev.vexelray.demo.editor.core.Messages.HANDED_TO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.HANDED_TO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.IndexWanted kind=" + (dev.vexelray.demo.editor.core.Messages.INDEX_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.INDEX_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Indexed kind=" + (dev.vexelray.demo.editor.core.Messages.INDEXED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.INDEXED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Listed kind=" + (dev.vexelray.demo.editor.core.Messages.LISTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.LISTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Listing kind=" + (dev.vexelray.demo.editor.core.Messages.LISTING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.LISTING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Mark kind=" + (dev.vexelray.demo.editor.core.Messages.MARK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.MARK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Marked kind=" + (dev.vexelray.demo.editor.core.Messages.MARKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.MARKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Moved kind=" + (dev.vexelray.demo.editor.core.Messages.MOVED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.MOVED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Navigate kind=" + (dev.vexelray.demo.editor.core.Messages.NAVIGATE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.NAVIGATE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Navigated kind=" + (dev.vexelray.demo.editor.core.Messages.NAVIGATED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.NAVIGATED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.NewFileAsked kind=" + (dev.vexelray.demo.editor.core.Messages.NEW_FILE_ASKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.NEW_FILE_ASKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.NewScratch kind=" + (dev.vexelray.demo.editor.core.Messages.NEW_SCRATCH_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.NEW_SCRATCH_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Open kind=" + (dev.vexelray.demo.editor.core.Messages.OPEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.OPEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.OpenProject kind=" + (dev.vexelray.demo.editor.core.Messages.OPEN_PROJECT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.OPEN_PROJECT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Output kind=" + (dev.vexelray.demo.editor.core.Messages.OUTPUT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.OUTPUT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.PathRefused kind=" + (dev.vexelray.demo.editor.core.Messages.PATH_REFUSED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.PATH_REFUSED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Picture kind=" + (dev.vexelray.demo.editor.core.Messages.PICTURE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.PICTURE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Pictured kind=" + (dev.vexelray.demo.editor.core.Messages.PICTURED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.PICTURED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Plain kind=" + (dev.vexelray.demo.editor.core.Messages.PLAIN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.PLAIN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ProjectCheckWanted kind=" + (dev.vexelray.demo.editor.core.Messages.PROJECT_CHECK_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.PROJECT_CHECK_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ProjectChecked kind=" + (dev.vexelray.demo.editor.core.Messages.PROJECT_CHECKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.PROJECT_CHECKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ProjectFound kind=" + (dev.vexelray.demo.editor.core.Messages.PROJECT_FOUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.PROJECT_FOUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ProjectWanted kind=" + (dev.vexelray.demo.editor.core.Messages.PROJECT_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.PROJECT_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Read kind=" + (dev.vexelray.demo.editor.core.Messages.READ_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.READ_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Recall kind=" + (dev.vexelray.demo.editor.core.Messages.RECALL_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RECALL_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Recalled kind=" + (dev.vexelray.demo.editor.core.Messages.RECALLED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RECALLED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Recent kind=" + (dev.vexelray.demo.editor.core.Messages.RECENT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RECENT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Relocate kind=" + (dev.vexelray.demo.editor.core.Messages.RELOCATE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RELOCATE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Relocated kind=" + (dev.vexelray.demo.editor.core.Messages.RELOCATED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RELOCATED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Remember kind=" + (dev.vexelray.demo.editor.core.Messages.REMEMBER_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.REMEMBER_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Repos kind=" + (dev.vexelray.demo.editor.core.Messages.REPOS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.REPOS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ReposFound kind=" + (dev.vexelray.demo.editor.core.Messages.REPOS_FOUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.REPOS_FOUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Retitle kind=" + (dev.vexelray.demo.editor.core.Messages.RETITLE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RETITLE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.RevealAsked kind=" + (dev.vexelray.demo.editor.core.Messages.REVEAL_ASKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.REVEAL_ASKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.RevealRow kind=" + (dev.vexelray.demo.editor.core.Messages.REVEAL_ROW_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.REVEAL_ROW_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.RunChecked kind=" + (dev.vexelray.demo.editor.core.Messages.RUN_CHECKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RUN_CHECKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.RunThis kind=" + (dev.vexelray.demo.editor.core.Messages.RUN_THIS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RUN_THIS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.RunTyped kind=" + (dev.vexelray.demo.editor.core.Messages.RUN_TYPED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RUN_TYPED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.RunsOffered kind=" + (dev.vexelray.demo.editor.core.Messages.RUNS_OFFERED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RUNS_OFFERED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.RunsWanted kind=" + (dev.vexelray.demo.editor.core.Messages.RUNS_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.RUNS_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Save kind=" + (dev.vexelray.demo.editor.core.Messages.SAVE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SAVE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.SaveFailed kind=" + (dev.vexelray.demo.editor.core.Messages.SAVE_FAILED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SAVE_FAILED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Scan kind=" + (dev.vexelray.demo.editor.core.Messages.SCAN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SCAN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Scanned kind=" + (dev.vexelray.demo.editor.core.Messages.SCANNED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SCANNED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ScratchFolderMade kind=" + (dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_MADE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_MADE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ScratchFolderWanted kind=" + (dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ScratchMade kind=" + (dev.vexelray.demo.editor.core.Messages.SCRATCH_MADE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SCRATCH_MADE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ScratchesFound kind=" + (dev.vexelray.demo.editor.core.Messages.SCRATCHES_FOUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SCRATCHES_FOUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ScratchesWanted kind=" + (dev.vexelray.demo.editor.core.Messages.SCRATCHES_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SCRATCHES_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ShowFolder kind=" + (dev.vexelray.demo.editor.core.Messages.SHOW_FOLDER_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SHOW_FOLDER_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.StartRun kind=" + (dev.vexelray.demo.editor.core.Messages.START_RUN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.START_RUN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Status kind=" + (dev.vexelray.demo.editor.core.Messages.STATUS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.STATUS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.StopRun kind=" + (dev.vexelray.demo.editor.core.Messages.STOP_RUN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.STOP_RUN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.StopScan kind=" + (dev.vexelray.demo.editor.core.Messages.STOP_SCAN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.STOP_SCAN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.SymbolsFound kind=" + (dev.vexelray.demo.editor.core.Messages.SYMBOLS_FOUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SYMBOLS_FOUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.SymbolsWanted kind=" + (dev.vexelray.demo.editor.core.Messages.SYMBOLS_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.SYMBOLS_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ToolsChosen kind=" + (dev.vexelray.demo.editor.core.Messages.TOOLS_CHOSEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.TOOLS_CHOSEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ToolsFound kind=" + (dev.vexelray.demo.editor.core.Messages.TOOLS_FOUND_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.TOOLS_FOUND_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ToolsKept kind=" + (dev.vexelray.demo.editor.core.Messages.TOOLS_KEPT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.TOOLS_KEPT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.ToolsWanted kind=" + (dev.vexelray.demo.editor.core.Messages.TOOLS_WANTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.TOOLS_WANTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Typed kind=" + (dev.vexelray.demo.editor.core.Messages.TYPED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.TYPED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Welcome kind=" + (dev.vexelray.demo.editor.core.Messages.WELCOME_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.WELCOME_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.WelcomeAsked kind=" + (dev.vexelray.demo.editor.core.Messages.WELCOME_ASKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.WELCOME_ASKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Write kind=" + (dev.vexelray.demo.editor.core.Messages.WRITE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.WRITE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.demo.editor.core.Messages.Written kind=" + (dev.vexelray.demo.editor.core.Messages.WRITTEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.demo.editor.core.Messages.WRITTEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Answer kind=" + (dev.vexelray.framework.core.Answer.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Answer.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Ask kind=" + (dev.vexelray.framework.core.Ask.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Ask.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.CloseAnswer kind=" + (dev.vexelray.framework.core.CloseAnswer.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.CloseAnswer.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.CloseRequested kind=" + (dev.vexelray.framework.core.CloseRequested.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.CloseRequested.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.PickFile kind=" + (dev.vexelray.framework.core.PickFile.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.PickFile.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Picked kind=" + (dev.vexelray.framework.core.Picked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Picked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowClosed kind=" + (dev.vexelray.framework.core.WindowClosed.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowClosed.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowCommand kind=" + (dev.vexelray.framework.core.WindowCommand.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowCommand.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Breadcrumb.Chosen kind=" + (dev.vexelray.gui.widget.Breadcrumb.CHOSEN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Breadcrumb.CHOSEN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Breadcrumb.Navigated kind=" + (dev.vexelray.gui.widget.Breadcrumb.NAVIGATED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Breadcrumb.NAVIGATED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Activated kind=" + (dev.vexelray.gui.widget.ListView.ACTIVATED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.ACTIVATED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ListView.Clicked kind=" + (dev.vexelray.gui.widget.ListView.CLICKED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ListView.CLICKED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Select.Changed kind=" + (dev.vexelray.gui.widget.Select.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Select.CHANGED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Select.Committed kind=" + (dev.vexelray.gui.widget.Select.COMMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Select.COMMITTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Tabs.Chosen kind=" + (dev.vexelray.gui.widget.Tabs.CHOSEN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Tabs.CHOSEN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Tabs.Selected kind=" + (dev.vexelray.gui.widget.Tabs.SELECTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Tabs.SELECTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Caret kind=" + (dev.vexelray.gui.widget.TextField.CARET.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.CARET.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Changed kind=" + (dev.vexelray.gui.widget.TextField.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.CHANGED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TextField.Submitted kind=" + (dev.vexelray.gui.widget.TextField.SUBMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TextField.SUBMITTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Activated kind=" + (dev.vexelray.gui.widget.TreeView.ACTIVATED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.ACTIVATED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Children kind=" + (dev.vexelray.gui.widget.TreeView.CHILDREN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.CHILDREN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.ChildrenWanted kind=" + (dev.vexelray.gui.widget.TreeView.CHILDREN_WANTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.CHILDREN_WANTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Chosen kind=" + (dev.vexelray.gui.widget.TreeView.CHOSEN.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.CHOSEN.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Clicked kind=" + (dev.vexelray.gui.widget.TreeView.CLICKED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.CLICKED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Hovered kind=" + (dev.vexelray.gui.widget.TreeView.HOVERED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.HOVERED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Inks kind=" + (dev.vexelray.gui.widget.TreeView.INKS.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.INKS.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Placed kind=" + (dev.vexelray.gui.widget.TreeView.PLACED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.PLACED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Revealed kind=" + (dev.vexelray.gui.widget.TreeView.REVEALED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.REVEALED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.TreeView.Selected kind=" + (dev.vexelray.gui.widget.TreeView.SELECTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.TreeView.SELECTED.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.sibarum.suite.tty.TerminalScreen.FITTED,
                dev.sibarum.suite.tty.TerminalScreen.SENT,
                dev.vexelray.demo.editor.Intent.INTENTS,
                dev.vexelray.demo.editor.Placed.PLACED,
                dev.vexelray.demo.editor.core.Messages.ADD_TOPIC,
                dev.vexelray.demo.editor.core.Messages.ADD_TAB_TOPIC,
                dev.vexelray.demo.editor.core.Messages.CAPTION_TOPIC,
                dev.vexelray.demo.editor.core.Messages.CHECK_TOPIC,
                dev.vexelray.demo.editor.core.Messages.CHECKED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.CLOSE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.CLOSE_TABS_TOPIC,
                dev.vexelray.demo.editor.core.Messages.CREATE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.CREATED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.DROPPING_TOPIC,
                dev.vexelray.demo.editor.core.Messages.EDITED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.ENDED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.FILE_READ_TOPIC,
                dev.vexelray.demo.editor.core.Messages.FIND_TOPIC,
                dev.vexelray.demo.editor.core.Messages.FITTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.FLUSH_TOPIC,
                dev.vexelray.demo.editor.core.Messages.FORMAT_TOPIC,
                dev.vexelray.demo.editor.core.Messages.FORMATTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.FOUND_TOPIC,
                dev.vexelray.demo.editor.core.Messages.FRONT_TAB_TOPIC,
                dev.vexelray.demo.editor.core.Messages.FRONTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.GIT_STATUS_READ_TOPIC,
                dev.vexelray.demo.editor.core.Messages.GIT_STATUS_WANTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.GO_TOPIC,
                dev.vexelray.demo.editor.core.Messages.HAND_TO_TOPIC,
                dev.vexelray.demo.editor.core.Messages.HANDED_TO_TOPIC,
                dev.vexelray.demo.editor.core.Messages.INDEX_WANTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.INDEXED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.LISTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.LISTING_TOPIC,
                dev.vexelray.demo.editor.core.Messages.MARK_TOPIC,
                dev.vexelray.demo.editor.core.Messages.MARKED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.MOVED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.NAVIGATE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.NAVIGATED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.NEW_FILE_ASKED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.NEW_SCRATCH_TOPIC,
                dev.vexelray.demo.editor.core.Messages.OPEN_TOPIC,
                dev.vexelray.demo.editor.core.Messages.OPEN_PROJECT_TOPIC,
                dev.vexelray.demo.editor.core.Messages.OUTPUT_TOPIC,
                dev.vexelray.demo.editor.core.Messages.PATH_REFUSED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.PICTURE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.PICTURED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.PLAIN_TOPIC,
                dev.vexelray.demo.editor.core.Messages.PROJECT_CHECK_WANTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.PROJECT_CHECKED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.PROJECT_FOUND_TOPIC,
                dev.vexelray.demo.editor.core.Messages.PROJECT_WANTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.READ_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RECALL_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RECALLED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RECENT_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RELOCATE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RELOCATED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.REMEMBER_TOPIC,
                dev.vexelray.demo.editor.core.Messages.REPOS_TOPIC,
                dev.vexelray.demo.editor.core.Messages.REPOS_FOUND_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RETITLE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.REVEAL_ASKED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.REVEAL_ROW_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RUN_CHECKED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RUN_THIS_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RUN_TYPED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RUNS_OFFERED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.RUNS_WANTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SAVE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SAVE_FAILED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SCAN_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SCANNED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_MADE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_WANTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SCRATCH_MADE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SCRATCHES_FOUND_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SCRATCHES_WANTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SHOW_FOLDER_TOPIC,
                dev.vexelray.demo.editor.core.Messages.START_RUN_TOPIC,
                dev.vexelray.demo.editor.core.Messages.STATUS_TOPIC,
                dev.vexelray.demo.editor.core.Messages.STOP_RUN_TOPIC,
                dev.vexelray.demo.editor.core.Messages.STOP_SCAN_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SYMBOLS_FOUND_TOPIC,
                dev.vexelray.demo.editor.core.Messages.SYMBOLS_WANTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.TOOLS_CHOSEN_TOPIC,
                dev.vexelray.demo.editor.core.Messages.TOOLS_FOUND_TOPIC,
                dev.vexelray.demo.editor.core.Messages.TOOLS_KEPT_TOPIC,
                dev.vexelray.demo.editor.core.Messages.TOOLS_WANTED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.TYPED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.WELCOME_TOPIC,
                dev.vexelray.demo.editor.core.Messages.WELCOME_ASKED_TOPIC,
                dev.vexelray.demo.editor.core.Messages.WRITE_TOPIC,
                dev.vexelray.demo.editor.core.Messages.WRITTEN_TOPIC,
                dev.vexelray.framework.core.Answer.TOPIC,
                dev.vexelray.framework.core.Ask.TOPIC,
                dev.vexelray.framework.core.CloseAnswer.TOPIC,
                dev.vexelray.framework.core.CloseRequested.TOPIC,
                dev.vexelray.framework.core.PickFile.TOPIC,
                dev.vexelray.framework.core.Picked.TOPIC,
                dev.vexelray.framework.core.WindowClosed.TOPIC,
                dev.vexelray.framework.core.WindowCommand.TOPIC,
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.widget.Breadcrumb.CHOSEN,
                dev.vexelray.gui.widget.Breadcrumb.NAVIGATED,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.ListView.ACTIVATED,
                dev.vexelray.gui.widget.ListView.CLICKED,
                dev.vexelray.gui.widget.Select.CHANGED,
                dev.vexelray.gui.widget.Select.COMMITTED,
                dev.vexelray.gui.widget.Tabs.CHOSEN,
                dev.vexelray.gui.widget.Tabs.SELECTED,
                dev.vexelray.gui.widget.TextField.CARET,
                dev.vexelray.gui.widget.TextField.CHANGED,
                dev.vexelray.gui.widget.TextField.SUBMITTED,
                dev.vexelray.gui.widget.TreeView.ACTIVATED,
                dev.vexelray.gui.widget.TreeView.CHILDREN,
                dev.vexelray.gui.widget.TreeView.CHILDREN_WANTED,
                dev.vexelray.gui.widget.TreeView.CHOSEN,
                dev.vexelray.gui.widget.TreeView.CLICKED,
                dev.vexelray.gui.widget.TreeView.HOVERED,
                dev.vexelray.gui.widget.TreeView.INKS,
                dev.vexelray.gui.widget.TreeView.PLACED,
                dev.vexelray.gui.widget.TreeView.REVEALED,
                dev.vexelray.gui.widget.TreeView.SELECTED);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new TextEditorAppWiring();
    }

    @Override
    public java.util.List<String> closeHearers() {
        return java.util.List.of("dev.vexelray.demo.editor.core.Editor");
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of("dev.vexelray.demo.editor.core.Editor");
    }

    @Override
    public boolean startsHidden() {
        return true;
    }

    @Override
    public String icon() {
        return "/editor.ico";
    }

    /** The {@code driver} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.automation.Driver driver() {
        return driver;
    }

    /** The {@code highlighting} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.highlight.Highlighting highlighting() {
        return highlighting;
    }

    /** The {@code pontif} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.highlight.Language pontif() {
        return pontif;
    }

    /** The {@code look} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.shell.Appearance look() {
        return look;
    }

    /** The {@code ui} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.Ui ui() {
        return ui;
    }

    /** The {@code console} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.Console console() {
        return console;
    }

    /** The {@code welcome} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.Welcome welcome() {
        return welcome;
    }

    /** The {@code runDialog} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.RunDialog runDialog() {
        return runDialog;
    }

    /** The {@code scratches} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.Scratches scratches() {
        return scratches;
    }

    /** The {@code indexStore} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.IndexStore indexStore() {
        return indexStore;
    }

    /** The {@code codeColours} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.highlight.Colours codeColours() {
        return codeColours;
    }

    /** The {@code fonts} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.text.FontSet fonts() {
        return fonts;
    }

    /** The {@code editor} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.Editor editor() {
        return editor;
    }

    /** The {@code consoleView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.ConsoleView consoleView() {
        return consoleView;
    }

    /** The {@code runView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.RunView runView() {
        return runView;
    }

    /** The {@code view} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.View view() {
        return view;
    }

    /** The {@code welcomeView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.WelcomeView welcomeView() {
        return welcomeView;
    }

    /** The {@code readFile} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.ReadFile readFile() {
        return readFile;
    }

    /** The {@code writeFile} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.WriteFile writeFile() {
        return writeFile;
    }

    /** The {@code findPath} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.FindPath findPath() {
        return findPath;
    }

    /** The {@code createFile} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.CreateFile createFile() {
        return createFile;
    }

    /** The {@code readSession} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.ReadSession readSession() {
        return readSession;
    }

    /** The {@code listFolder} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.ListFolder listFolder() {
        return listFolder;
    }

    /** The {@code markText} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.MarkText markText() {
        return markText;
    }

    /** The {@code formatText} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.FormatText formatText() {
        return formatText;
    }

    /** The {@code writeSession} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.WriteSession writeSession() {
        return writeSession;
    }

    /** The {@code surveyFolder} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.SurveyFolder surveyFolder() {
        return surveyFolder;
    }

    /** The {@code makeScratch} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.MakeScratch makeScratch() {
        return makeScratch;
    }

    /** The {@code dropScratch} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.DropScratch dropScratch() {
        return dropScratch;
    }

    /** The {@code findScratches} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.FindScratches findScratches() {
        return findScratches;
    }

    /** The {@code moveScratch} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.MoveScratch moveScratch() {
        return moveScratch;
    }

    /** The {@code makeScratchFolder} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.MakeScratchFolder makeScratchFolder() {
        return makeScratchFolder;
    }

    /** The {@code findRuns} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.FindRuns findRuns() {
        return findRuns;
    }

    /** The {@code typeRun} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.TypeRun typeRun() {
        return typeRun;
    }

    /** The {@code checkText} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.CheckText checkText() {
        return checkText;
    }

    /** The {@code checkProject} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.CheckProject checkProject() {
        return checkProject;
    }

    /** The {@code navigateText} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.NavigateText navigateText() {
        return navigateText;
    }

    /** The {@code buildIndex} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.BuildIndex buildIndex() {
        return buildIndex;
    }

    /** The {@code findSymbols} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.FindSymbols findSymbols() {
        return findSymbols;
    }

    /** The {@code readGitStatus} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.ReadGitStatus readGitStatus() {
        return readGitStatus;
    }

    /** The {@code findProject} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.FindProject findProject() {
        return findProject;
    }

    /** The {@code findTools} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.FindTools findTools() {
        return findTools;
    }

    /** The {@code keepTools} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.KeepTools keepTools() {
        return keepTools;
    }

    /** The {@code scanRepos} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.ScanRepos scanRepos() {
        return scanRepos;
    }

    /** The {@code runner} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.core.Runner runner() {
        return runner;
    }

    /** The {@code handOff} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.demo.editor.HandOff handOff() {
        return handOff;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        codeColours = recipes.codeColours();
        if (codeColours == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.codeColours", "Colours", "HighlightStarter.highlighting");
        }
        pontif = core.pontif();
        if (pontif == null) {
            dev.vexelray.framework.shell.Absences.provided("Core.pontif", "Language");
        }
        highlighting = highlightStarter.highlighting(codeColours, dev.vexelray.framework.api.All.<dev.vexelray.framework.highlight.Language>of(pontif));
        if (highlighting == null) {
            dev.vexelray.framework.shell.Absences.provided("HighlightStarter.highlighting", "Highlighting", "Recipes.ui", "MarkText");
        }
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
        scratches = recipes.scratches(shell.settings());
        if (scratches == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.scratches", "Scratches", "Recipes.ui", "MakeScratch", "DropScratch", "FindScratches", "MoveScratch", "MakeScratchFolder", "NavigateText");
        }
        fonts = recipes.fonts();
        if (fonts != null) {
            shell.fonts(fonts);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.fonts", "FontSet", "Recipes.console");
        }
        indexStore = recipes.indexStore(shell.settings());
        if (indexStore == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.indexStore", "IndexStore", "BuildIndex", "FindSymbols");
        }
        editor = new dev.vexelray.demo.editor.core.Editor(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.vexelray.demo.editor.core.Editor", "<default>", dev.vexelray.framework.core.WindowOpened.TOPIC, dev.vexelray.demo.editor.core.Messages.RECALLED_TOPIC, dev.vexelray.demo.editor.core.Messages.GO_TOPIC, dev.vexelray.demo.editor.core.Messages.ADD_TOPIC, dev.vexelray.demo.editor.core.Messages.OPEN_TOPIC, dev.vexelray.demo.editor.core.Messages.FILE_READ_TOPIC, dev.vexelray.demo.editor.core.Messages.FOUND_TOPIC, dev.vexelray.demo.editor.core.Messages.CREATED_TOPIC, dev.vexelray.demo.editor.core.Messages.SCRATCH_MADE_TOPIC, dev.vexelray.demo.editor.core.Messages.RELOCATED_TOPIC, dev.vexelray.demo.editor.core.Messages.FRONTED_TOPIC, dev.vexelray.demo.editor.core.Messages.EDITED_TOPIC, dev.vexelray.demo.editor.core.Messages.SAVE_TOPIC, dev.vexelray.demo.editor.core.Messages.WRITTEN_TOPIC, dev.vexelray.framework.core.Answer.TOPIC, dev.vexelray.demo.editor.core.Messages.CLOSE_TOPIC, dev.vexelray.framework.core.CloseRequested.TOPIC, dev.vexelray.demo.editor.core.Messages.RUN_THIS_TOPIC, dev.vexelray.demo.editor.core.Messages.REVEAL_ASKED_TOPIC, dev.vexelray.demo.editor.core.Messages.PROJECT_FOUND_TOPIC, dev.vexelray.demo.editor.core.Messages.OPEN_PROJECT_TOPIC, dev.vexelray.framework.core.WindowClosed.TOPIC, dev.vexelray.demo.editor.core.Messages.REPOS_FOUND_TOPIC, dev.vexelray.demo.editor.core.Messages.SCANNED_TOPIC, dev.vexelray.demo.editor.core.Messages.WELCOME_ASKED_TOPIC, dev.vexelray.demo.editor.core.Messages.NEW_FILE_ASKED_TOPIC, dev.vexelray.framework.core.Picked.TOPIC));
        readFile = new dev.vexelray.demo.editor.core.ReadFile();
        if (readFile != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.ReadFile", dev.vexelray.demo.editor.core.Messages.READ_TOPIC, readFile::run, dev.vexelray.demo.editor.core.Messages.FILE_READ_TOPIC);
        }
        writeFile = new dev.vexelray.demo.editor.core.WriteFile();
        if (writeFile != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.WriteFile", dev.vexelray.demo.editor.core.Messages.WRITE_TOPIC, writeFile::run, dev.vexelray.demo.editor.core.Messages.WRITTEN_TOPIC);
        }
        findPath = new dev.vexelray.demo.editor.core.FindPath();
        if (findPath != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.FindPath", dev.vexelray.demo.editor.core.Messages.FIND_TOPIC, findPath::run, dev.vexelray.demo.editor.core.Messages.FOUND_TOPIC);
        }
        createFile = new dev.vexelray.demo.editor.core.CreateFile();
        if (createFile != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.CreateFile", dev.vexelray.demo.editor.core.Messages.CREATE_TOPIC, createFile::run, dev.vexelray.demo.editor.core.Messages.CREATED_TOPIC);
        }
        readSession = new dev.vexelray.demo.editor.core.ReadSession(shell.settings(), shell.launch());
        if (readSession != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.ReadSession", dev.vexelray.demo.editor.core.Messages.RECALL_TOPIC, readSession::run, dev.vexelray.demo.editor.core.Messages.RECALLED_TOPIC);
        }
        listFolder = new dev.vexelray.demo.editor.core.ListFolder();
        if (listFolder != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.ListFolder", dev.vexelray.demo.editor.core.Messages.LISTING_TOPIC, listFolder::run, dev.vexelray.demo.editor.core.Messages.LISTED_TOPIC);
        }
        markText = new dev.vexelray.demo.editor.core.MarkText(highlighting);
        if (markText != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.MarkText", dev.vexelray.demo.editor.core.Messages.MARK_TOPIC, markText::run, dev.vexelray.demo.editor.core.Messages.MARKED_TOPIC);
        }
        formatText = new dev.vexelray.demo.editor.core.FormatText();
        if (formatText != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.FormatText", dev.vexelray.demo.editor.core.Messages.FORMAT_TOPIC, formatText::run, dev.vexelray.demo.editor.core.Messages.FORMATTED_TOPIC);
        }
        writeSession = new dev.vexelray.demo.editor.core.WriteSession(shell.settings());
        if (writeSession != null) {
            dev.vexelray.framework.shell.Jobs.effect(shell, "dev.vexelray.demo.editor.core.WriteSession", dev.vexelray.demo.editor.core.Messages.REMEMBER_TOPIC, writeSession::run);
        }
        surveyFolder = new dev.vexelray.demo.editor.core.SurveyFolder();
        if (surveyFolder != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.SurveyFolder", dev.vexelray.demo.editor.core.Messages.PICTURE_TOPIC, surveyFolder::run, dev.vexelray.demo.editor.core.Messages.PICTURED_TOPIC);
        }
        makeScratch = new dev.vexelray.demo.editor.core.MakeScratch(scratches);
        if (makeScratch != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.MakeScratch", dev.vexelray.demo.editor.core.Messages.NEW_SCRATCH_TOPIC, makeScratch::run, dev.vexelray.demo.editor.core.Messages.SCRATCH_MADE_TOPIC);
        }
        dropScratch = new dev.vexelray.demo.editor.core.DropScratch(scratches);
        if (dropScratch != null) {
            dev.vexelray.framework.shell.Jobs.effect(shell, "dev.vexelray.demo.editor.core.DropScratch", dev.vexelray.demo.editor.core.Messages.DROPPING_TOPIC, dropScratch::run);
        }
        findScratches = new dev.vexelray.demo.editor.core.FindScratches(scratches);
        if (findScratches != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.FindScratches", dev.vexelray.demo.editor.core.Messages.SCRATCHES_WANTED_TOPIC, findScratches::run, dev.vexelray.demo.editor.core.Messages.SCRATCHES_FOUND_TOPIC);
        }
        moveScratch = new dev.vexelray.demo.editor.core.MoveScratch(scratches);
        if (moveScratch != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.MoveScratch", dev.vexelray.demo.editor.core.Messages.RELOCATE_TOPIC, moveScratch::run, dev.vexelray.demo.editor.core.Messages.RELOCATED_TOPIC);
        }
        makeScratchFolder = new dev.vexelray.demo.editor.core.MakeScratchFolder(scratches);
        if (makeScratchFolder != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.MakeScratchFolder", dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_WANTED_TOPIC, makeScratchFolder::run, dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_MADE_TOPIC);
        }
        findRuns = new dev.vexelray.demo.editor.core.FindRuns(shell.settings());
        if (findRuns != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.FindRuns", dev.vexelray.demo.editor.core.Messages.RUNS_WANTED_TOPIC, findRuns::run, dev.vexelray.demo.editor.core.Messages.RUNS_OFFERED_TOPIC);
        }
        typeRun = new dev.vexelray.demo.editor.core.TypeRun(shell.settings());
        if (typeRun != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.TypeRun", dev.vexelray.demo.editor.core.Messages.RUN_TYPED_TOPIC, typeRun::run, dev.vexelray.demo.editor.core.Messages.RUN_CHECKED_TOPIC);
        }
        checkText = new dev.vexelray.demo.editor.core.CheckText();
        if (checkText != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.CheckText", dev.vexelray.demo.editor.core.Messages.CHECK_TOPIC, checkText::run, dev.vexelray.demo.editor.core.Messages.CHECKED_TOPIC);
        }
        checkProject = new dev.vexelray.demo.editor.core.CheckProject();
        if (checkProject != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.CheckProject", dev.vexelray.demo.editor.core.Messages.PROJECT_CHECK_WANTED_TOPIC, checkProject::run, dev.vexelray.demo.editor.core.Messages.PROJECT_CHECKED_TOPIC);
        }
        navigateText = new dev.vexelray.demo.editor.core.NavigateText(scratches);
        if (navigateText != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.NavigateText", dev.vexelray.demo.editor.core.Messages.NAVIGATE_TOPIC, navigateText::run, dev.vexelray.demo.editor.core.Messages.NAVIGATED_TOPIC);
        }
        buildIndex = new dev.vexelray.demo.editor.core.BuildIndex(indexStore);
        if (buildIndex != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.BuildIndex", dev.vexelray.demo.editor.core.Messages.INDEX_WANTED_TOPIC, buildIndex::run, dev.vexelray.demo.editor.core.Messages.INDEXED_TOPIC);
        }
        findSymbols = new dev.vexelray.demo.editor.core.FindSymbols(indexStore);
        if (findSymbols != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.FindSymbols", dev.vexelray.demo.editor.core.Messages.SYMBOLS_WANTED_TOPIC, findSymbols::run, dev.vexelray.demo.editor.core.Messages.SYMBOLS_FOUND_TOPIC);
        }
        readGitStatus = new dev.vexelray.demo.editor.core.ReadGitStatus();
        if (readGitStatus != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.ReadGitStatus", dev.vexelray.demo.editor.core.Messages.GIT_STATUS_WANTED_TOPIC, readGitStatus::run, dev.vexelray.demo.editor.core.Messages.GIT_STATUS_READ_TOPIC);
        }
        findProject = new dev.vexelray.demo.editor.core.FindProject();
        if (findProject != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.FindProject", dev.vexelray.demo.editor.core.Messages.PROJECT_WANTED_TOPIC, findProject::run, dev.vexelray.demo.editor.core.Messages.PROJECT_FOUND_TOPIC);
        }
        findTools = new dev.vexelray.demo.editor.core.FindTools(shell.settings());
        if (findTools != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.FindTools", dev.vexelray.demo.editor.core.Messages.TOOLS_WANTED_TOPIC, findTools::run, dev.vexelray.demo.editor.core.Messages.TOOLS_FOUND_TOPIC);
        }
        keepTools = new dev.vexelray.demo.editor.core.KeepTools(shell.settings());
        if (keepTools != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.core.KeepTools", dev.vexelray.demo.editor.core.Messages.TOOLS_CHOSEN_TOPIC, keepTools::run, dev.vexelray.demo.editor.core.Messages.TOOLS_KEPT_TOPIC);
        }
        scanRepos = new dev.vexelray.demo.editor.core.ScanRepos(dev.vexelray.framework.shell.Sources.sender(shell, "dev.vexelray.demo.editor.core.ScanRepos", dev.vexelray.demo.editor.core.Messages.REPOS_FOUND_TOPIC));
        if (scanRepos != null) {
            dev.vexelray.framework.shell.Sources.run(shell, "dev.vexelray.demo.editor.core.ScanRepos", "scan-repos", dev.vexelray.demo.editor.core.Messages.SCAN_TOPIC, (request, closer) -> scanRepos.run(request), dev.vexelray.demo.editor.core.Messages.SCANNED_TOPIC, dev.vexelray.demo.editor.core.Messages.STOP_SCAN_TOPIC);
        }
        runner = new dev.vexelray.demo.editor.core.Runner(dev.vexelray.framework.shell.Sources.sender(shell, "dev.vexelray.demo.editor.core.Runner", dev.vexelray.demo.editor.core.Messages.OUTPUT_TOPIC));
        if (runner != null) {
            dev.vexelray.framework.shell.Destinations.<dev.vexelray.demo.editor.core.Messages.StartRun, dev.vexelray.demo.editor.core.Runner.Connection, dev.vexelray.demo.editor.core.Messages.Ended>keyed(shell, "dev.vexelray.demo.editor.core.Runner", "runner", dev.vexelray.demo.editor.core.Messages.START_RUN_TOPIC, q -> runner.open(q), (q, c) -> runner.run(q, c), dev.vexelray.demo.editor.core.Messages.ENDED_TOPIC, dev.vexelray.demo.editor.core.Messages.STOP_RUN_TOPIC, c -> runner.close(c), java.util.List.of(dev.vexelray.framework.shell.Destinations.<dev.vexelray.demo.editor.core.Runner.Connection, dev.vexelray.demo.editor.core.Messages.Typed>write(dev.vexelray.demo.editor.core.Messages.TYPED_TOPIC, (c, m) -> runner.write(c, m)), dev.vexelray.framework.shell.Destinations.<dev.vexelray.demo.editor.core.Runner.Connection, dev.vexelray.demo.editor.core.Messages.Fitted>write(dev.vexelray.demo.editor.core.Messages.FITTED_TOPIC, (c, m) -> runner.write(c, m))));
        }
        handOff = new dev.vexelray.demo.editor.HandOff();
        if (handOff != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.demo.editor.HandOff", dev.vexelray.demo.editor.core.Messages.HAND_TO_TOPIC, handOff::run, dev.vexelray.demo.editor.core.Messages.HANDED_TO_TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), shell.titleBar(), scratches, highlighting);
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "ConsoleView", "View");
        }
        console = recipes.console(shell.windows(), fonts);
        if (console == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.console", "Console", "ConsoleView");
        }
        welcome = recipes.welcome(shell.windows());
        if (welcome == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.welcome", "Welcome", "WelcomeView");
        }
        runDialog = recipes.runDialog(shell.windows(), shell.settings());
        if (runDialog == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.runDialog", "RunDialog", "RunView");
        }
        consoleView = new dev.vexelray.demo.editor.ConsoleView(console, ui, shell.senders().to(dev.vexelray.demo.editor.core.Messages.TYPED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.FITTED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.STOP_RUN_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.RUN_THIS_TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC));
        if (consoleView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.ConsoleView#launched", dev.vexelray.demo.editor.core.Messages.START_RUN_TOPIC, consoleView::launched, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.ConsoleView#output", dev.vexelray.demo.editor.core.Messages.OUTPUT_TOPIC, consoleView::output, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.ConsoleView#ended", dev.vexelray.demo.editor.core.Messages.ENDED_TOPIC, consoleView::ended, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.ConsoleView#sent", dev.sibarum.suite.tty.TerminalScreen.SENT, consoleView::sent, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.ConsoleView#fitted", dev.sibarum.suite.tty.TerminalScreen.FITTED, consoleView::fitted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.ConsoleView#chosen", dev.vexelray.gui.widget.Tabs.CHOSEN, consoleView::chosen, 64);
        }
        runView = new dev.vexelray.demo.editor.RunView(runDialog, shell.senders().to(dev.vexelray.demo.editor.core.Messages.RUN_TYPED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.RUN_THIS_TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC));
        if (runView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.RunView#opened", dev.vexelray.framework.core.WindowOpened.TOPIC, runView::opened, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.RunView#pressed", dev.vexelray.gui.widget.Button.PRESSED, runView::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.RunView#submitted", dev.vexelray.gui.widget.TextField.SUBMITTED, runView::submitted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.RunView#checked", dev.vexelray.demo.editor.core.Messages.RUN_CHECKED_TOPIC, runView::checked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.RunView#folder", dev.vexelray.demo.editor.core.Messages.SHOW_FOLDER_TOPIC, runView::folder, 64);
        }
        view = new dev.vexelray.demo.editor.View(shell.gui(), shell.keymap(), ui, shell.senders().to(dev.vexelray.demo.editor.core.Messages.OPEN_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.GO_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.FRONTED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.EDITED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.CLOSE_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.SAVE_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.LISTING_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.MARK_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.CHECK_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.NAVIGATE_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.FORMAT_TOPIC), shell.senders().to(dev.vexelray.gui.widget.TreeView.CHILDREN), shell.senders().to(dev.vexelray.demo.editor.Intent.INTENTS), shell.senders().to(dev.vexelray.demo.editor.core.Messages.PICTURE_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.ADD_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.NEW_SCRATCH_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.SCRATCHES_WANTED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.RELOCATE_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_WANTED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.RUNS_WANTED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.RUN_THIS_TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.INDEX_WANTED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.HAND_TO_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.GIT_STATUS_WANTED_TOPIC), shell.senders().to(dev.vexelray.gui.widget.TreeView.INKS), shell.senders().to(dev.vexelray.demo.editor.core.Messages.SYMBOLS_WANTED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.REVEAL_ASKED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.WELCOME_ASKED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.Placed.PLACED), shell.senders().to(dev.vexelray.demo.editor.core.Messages.PROJECT_CHECK_WANTED_TOPIC));
        if (view != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#intent", dev.vexelray.demo.editor.Intent.INTENTS, view::intent, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#showFolder", dev.vexelray.demo.editor.core.Messages.SHOW_FOLDER_TOPIC, view::showFolder, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#pathRefused", dev.vexelray.demo.editor.core.Messages.PATH_REFUSED_TOPIC, view::pathRefused, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#placed", dev.vexelray.demo.editor.Placed.PLACED, view::placed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#revealRow", dev.vexelray.demo.editor.core.Messages.REVEAL_ROW_TOPIC, view::revealRow, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#plain", dev.vexelray.demo.editor.core.Messages.PLAIN_TOPIC, view::plain, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#recent", dev.vexelray.demo.editor.core.Messages.RECENT_TOPIC, view::recent, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#addTab", dev.vexelray.demo.editor.core.Messages.ADD_TAB_TOPIC, view::addTab, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#frontTab", dev.vexelray.demo.editor.core.Messages.FRONT_TAB_TOPIC, view::frontTab, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#closeTabs", dev.vexelray.demo.editor.core.Messages.CLOSE_TABS_TOPIC, view::closeTabs, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#retitle", dev.vexelray.demo.editor.core.Messages.RETITLE_TOPIC, view::retitle, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#caption", dev.vexelray.demo.editor.core.Messages.CAPTION_TOPIC, view::caption, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#runsOffered", dev.vexelray.demo.editor.core.Messages.RUNS_OFFERED_TOPIC, view::runsOffered, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#status", dev.vexelray.demo.editor.core.Messages.STATUS_TOPIC, view::status, 256);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#flush", dev.vexelray.demo.editor.core.Messages.FLUSH_TOPIC, view::flush, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#saveFailed", dev.vexelray.demo.editor.core.Messages.SAVE_FAILED_TOPIC, view::saveFailed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#listed", dev.vexelray.demo.editor.core.Messages.LISTED_TOPIC, view::listed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#indexed", dev.vexelray.demo.editor.core.Messages.INDEXED_TOPIC, view::indexed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#written", dev.vexelray.demo.editor.core.Messages.WRITTEN_TOPIC, view::written, 256);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#scratchMade", dev.vexelray.demo.editor.core.Messages.SCRATCH_MADE_TOPIC, view::scratchMade, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#relocated", dev.vexelray.demo.editor.core.Messages.RELOCATED_TOPIC, view::relocated, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#scratchFolderMade", dev.vexelray.demo.editor.core.Messages.SCRATCH_FOLDER_MADE_TOPIC, view::scratchFolderMade, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#moved", dev.vexelray.demo.editor.core.Messages.MOVED_TOPIC, view::moved, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#scratchesFound", dev.vexelray.demo.editor.core.Messages.SCRATCHES_FOUND_TOPIC, view::scratchesFound, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#pictured", dev.vexelray.demo.editor.core.Messages.PICTURED_TOPIC, view::pictured, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#marked", dev.vexelray.demo.editor.core.Messages.MARKED_TOPIC, view::marked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#checked", dev.vexelray.demo.editor.core.Messages.CHECKED_TOPIC, view::checked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#navigated", dev.vexelray.demo.editor.core.Messages.NAVIGATED_TOPIC, view::navigated, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#symbolsFound", dev.vexelray.demo.editor.core.Messages.SYMBOLS_FOUND_TOPIC, view::symbolsFound, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#symbolActivated", dev.vexelray.gui.widget.ListView.ACTIVATED, view::symbolActivated, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#symbolClicked", dev.vexelray.gui.widget.ListView.CLICKED, view::symbolClicked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#formatted", dev.vexelray.demo.editor.core.Messages.FORMATTED_TOPIC, view::formatted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#tabSelected", dev.vexelray.gui.widget.Tabs.SELECTED, view::tabSelected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#tabChosen", dev.vexelray.gui.widget.Tabs.CHOSEN, view::tabChosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#fieldChanged", dev.vexelray.gui.widget.TextField.CHANGED, view::fieldChanged, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#fieldCaret", dev.vexelray.gui.widget.TextField.CARET, view::fieldCaret, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#fieldSubmitted", dev.vexelray.gui.widget.TextField.SUBMITTED, view::fieldSubmitted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#treeWanted", dev.vexelray.gui.widget.TreeView.CHILDREN_WANTED, view::treeWanted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#treeSelected", dev.vexelray.gui.widget.TreeView.SELECTED, view::treeSelected, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#treeHovered", dev.vexelray.gui.widget.TreeView.HOVERED, view::treeHovered, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#treeActivated", dev.vexelray.gui.widget.TreeView.ACTIVATED, view::treeActivated, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#treeClicked", dev.vexelray.gui.widget.TreeView.CLICKED, view::treeClicked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#buttonPressed", dev.vexelray.gui.widget.Button.PRESSED, view::buttonPressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#recentReached", dev.vexelray.gui.widget.Select.CHANGED, view::recentReached, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#recentPicked", dev.vexelray.gui.widget.Select.COMMITTED, view::recentPicked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#crumbPressed", dev.vexelray.gui.widget.Breadcrumb.NAVIGATED, view::crumbPressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#crumbChosen", dev.vexelray.gui.widget.Breadcrumb.CHOSEN, view::crumbChosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#treeChosen", dev.vexelray.gui.widget.TreeView.CHOSEN, view::treeChosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#projectChecked", dev.vexelray.demo.editor.core.Messages.PROJECT_CHECKED_TOPIC, view::projectChecked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#gitStatusRead", dev.vexelray.demo.editor.core.Messages.GIT_STATUS_READ_TOPIC, view::gitStatusRead, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#handedTo", dev.vexelray.demo.editor.core.Messages.HANDED_TO_TOPIC, view::handedTo, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#treePlaced", dev.vexelray.gui.widget.TreeView.PLACED, view::treePlaced, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.View#treeRevealed", dev.vexelray.gui.widget.TreeView.REVEALED, view::treeRevealed, 64);
        }
        welcomeView = new dev.vexelray.demo.editor.WelcomeView(welcome, shell.senders().to(dev.vexelray.demo.editor.core.Messages.OPEN_PROJECT_TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.TOOLS_WANTED_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.TOOLS_CHOSEN_TOPIC), shell.senders().to(dev.vexelray.demo.editor.core.Messages.NEW_FILE_ASKED_TOPIC));
        if (welcomeView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.WelcomeView#welcome", dev.vexelray.demo.editor.core.Messages.WELCOME_TOPIC, welcomeView::welcome, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.WelcomeView#repos", dev.vexelray.demo.editor.core.Messages.REPOS_TOPIC, welcomeView::repos, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.WelcomeView#tools", dev.vexelray.demo.editor.core.Messages.TOOLS_FOUND_TOPIC, welcomeView::tools, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.WelcomeView#committed", dev.vexelray.gui.widget.Select.COMMITTED, welcomeView::committed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.WelcomeView#kept", dev.vexelray.demo.editor.core.Messages.TOOLS_KEPT_TOPIC, welcomeView::kept, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.WelcomeView#pressed", dev.vexelray.gui.widget.Button.PRESSED, welcomeView::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.demo.editor.WelcomeView#activated", dev.vexelray.gui.widget.ListView.ACTIVATED, welcomeView::activated, 64);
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
