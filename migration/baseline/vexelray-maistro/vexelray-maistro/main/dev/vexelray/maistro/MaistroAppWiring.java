package dev.vexelray.maistro;

/**
 * What {@link MaistroApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class MaistroAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "maistro", "Maistro", 1440, 900,
            java.util.Set.of("host", "claude", "model", "permissionMode", "cwd", "open", "openOnAsk"));

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.vexelray.maistro.Recipes recipes = new dev.vexelray.maistro.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.vexelray.maistro.Model model;
    private dev.vexelray.maistro.Session session;
    private dev.vexelray.maistro.Ui ui;
    private dev.vexelray.maistro.HostOpener hosts;
    private dev.vexelray.maistro.Client client;
    private dev.vexelray.maistro.Archive archive;
    private dev.vexelray.maistro.Actions actions;
    private dev.vexelray.maistro.Screen screen;
    private dev.vexelray.maistro.CheckAccount checkAccount;
    private dev.vexelray.maistro.ListConversations listConversations;
    private dev.vexelray.maistro.OpenSessionHost openSessionHost;
    private dev.vexelray.maistro.SaveSettings saveSettings;
    private dev.vexelray.maistro.ListenForHosts listenForHosts;
    private dev.vexelray.maistro.SignInWithBrowser signInWithBrowser;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.vexelray", "vexelray-maistro", "0.1.4-SNAPSHOT",
                "9fcb9f1263acaf5f0c138978faecbe87e2d26fb0+dirty.e11cce44b3c2",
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
                        "dev.vexelray.gui:vexelray-gui-automation-cli:0.2.1-SNAPSHOT@53eb43b9674c1a8fcfb5a61293009e67a965c479",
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
                "Maistro", "<built>",
                "https://github.com/sibarum/vexelray-dist/releases/download/maistro-v0.1.4-SNAPSHOT/THIRD-PARTY-NOTICES.txt",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.vexelray.vexelray-maistro";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part job dev.vexelray.maistro.CheckAccount lane=job\n"
            + "part job dev.vexelray.maistro.ListConversations lane=job\n"
            + "part job dev.vexelray.maistro.OpenSessionHost lane=job\n"
            + "part job dev.vexelray.maistro.SaveSettings lane=job\n"
            + "part sender dev.vexelray.maistro.Recipes lane=-\n"
            + "part source dev.vexelray.maistro.ListenForHosts lane=own\n"
            + "part source dev.vexelray.maistro.SignInWithBrowser lane=own\n"
            + "part view dev.vexelray.maistro.Screen lane=gui\n"
            + "hears dev.vexelray.maistro.CheckAccount topic=dev.vexelray.maistro.Work.AccountCheck by=request\n"
            + "hears dev.vexelray.maistro.ListConversations topic=dev.vexelray.maistro.Work.ListAll by=request\n"
            + "hears dev.vexelray.maistro.ListenForHosts topic=dev.vexelray.maistro.Work.CloseInbox by=stop\n"
            + "hears dev.vexelray.maistro.ListenForHosts topic=dev.vexelray.maistro.Work.OpenInbox by=start\n"
            + "hears dev.vexelray.maistro.OpenSessionHost topic=dev.vexelray.maistro.Work.OpenHost by=request\n"
            + "hears dev.vexelray.maistro.SaveSettings topic=dev.vexelray.maistro.Work.SaveSettings by=request\n"
            + "hears dev.vexelray.maistro.Screen#accountChecked topic=dev.vexelray.maistro.Work.AccountChecked by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#changed topic=dev.vexelray.maistro.Changed by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#hostOpened topic=dev.vexelray.maistro.Work.HostOpened by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#inboxClosed topic=dev.vexelray.maistro.Work.InboxClosed by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#intent topic=dev.vexelray.maistro.Intent by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#listAction topic=dev.vexelray.maistro.ListAction by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#listed topic=dev.vexelray.maistro.Work.Listed by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#opened topic=dev.vexelray.framework.core.WindowOpened by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#showAsked topic=dev.vexelray.maistro.Work.ShowAsked by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#signInEnded topic=dev.vexelray.maistro.Work.SignInEnded by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.Screen#signInLink topic=dev.vexelray.maistro.Work.SignInLink by=mailbox capacity=64\n"
            + "hears dev.vexelray.maistro.SignInWithBrowser topic=dev.vexelray.maistro.Work.SignIn by=start\n"
            + "hears dev.vexelray.maistro.SignInWithBrowser topic=dev.vexelray.maistro.Work.StopSignIn by=stop\n"
            + "sends dev.vexelray.maistro.CheckAccount topic=dev.vexelray.maistro.Work.AccountChecked\n"
            + "sends dev.vexelray.maistro.ListConversations topic=dev.vexelray.maistro.Work.Listed\n"
            + "sends dev.vexelray.maistro.ListenForHosts topic=dev.vexelray.maistro.Work.InboxClosed\n"
            + "sends dev.vexelray.maistro.ListenForHosts topic=dev.vexelray.maistro.Work.ShowAsked\n"
            + "sends dev.vexelray.maistro.OpenSessionHost topic=dev.vexelray.maistro.Work.HostOpened\n"
            + "sends dev.vexelray.maistro.Recipes topic=dev.vexelray.maistro.Changed\n"
            + "sends dev.vexelray.maistro.Recipes topic=dev.vexelray.maistro.ListAction\n"
            + "sends dev.vexelray.maistro.Recipes topic=dev.vexelray.maistro.Work.AccountCheck\n"
            + "sends dev.vexelray.maistro.Recipes topic=dev.vexelray.maistro.Work.ListAll\n"
            + "sends dev.vexelray.maistro.Recipes topic=dev.vexelray.maistro.Work.OpenHost\n"
            + "sends dev.vexelray.maistro.Recipes topic=dev.vexelray.maistro.Work.SaveSettings\n"
            + "sends dev.vexelray.maistro.Recipes topic=dev.vexelray.maistro.Work.SignIn\n"
            + "sends dev.vexelray.maistro.Recipes topic=dev.vexelray.maistro.Work.StopSignIn\n"
            + "sends dev.vexelray.maistro.Screen topic=dev.vexelray.maistro.Intent\n"
            + "sends dev.vexelray.maistro.Screen topic=dev.vexelray.maistro.Work.OpenInbox\n"
            + "sends dev.vexelray.maistro.SignInWithBrowser topic=dev.vexelray.maistro.Work.SignInEnded\n"
            + "sends dev.vexelray.maistro.SignInWithBrowser topic=dev.vexelray.maistro.Work.SignInLink\n"
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Changed kind=" + (dev.vexelray.maistro.Changed.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Changed.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Intent kind=" + (dev.vexelray.maistro.Intent.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Intent.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.ListAction kind=" + (dev.vexelray.maistro.ListAction.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.ListAction.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.AccountCheck kind=" + (dev.vexelray.maistro.Work.AccountCheck.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.AccountCheck.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.AccountChecked kind=" + (dev.vexelray.maistro.Work.AccountChecked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.AccountChecked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.CloseInbox kind=" + (dev.vexelray.maistro.Work.CloseInbox.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.CloseInbox.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.HostOpened kind=" + (dev.vexelray.maistro.Work.HostOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.HostOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.InboxClosed kind=" + (dev.vexelray.maistro.Work.InboxClosed.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.InboxClosed.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.ListAll kind=" + (dev.vexelray.maistro.Work.ListAll.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.ListAll.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.Listed kind=" + (dev.vexelray.maistro.Work.Listed.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.Listed.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.OpenHost kind=" + (dev.vexelray.maistro.Work.OpenHost.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.OpenHost.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.OpenInbox kind=" + (dev.vexelray.maistro.Work.OpenInbox.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.OpenInbox.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.SaveSettings kind=" + (dev.vexelray.maistro.Work.SaveSettings.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.SaveSettings.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.ShowAsked kind=" + (dev.vexelray.maistro.Work.ShowAsked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.ShowAsked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.SignIn kind=" + (dev.vexelray.maistro.Work.SignIn.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.SignIn.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.SignInEnded kind=" + (dev.vexelray.maistro.Work.SignInEnded.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.SignInEnded.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.SignInLink kind=" + (dev.vexelray.maistro.Work.SignInLink.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.SignInLink.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.maistro.Work.StopSignIn kind=" + (dev.vexelray.maistro.Work.StopSignIn.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.maistro.Work.StopSignIn.TOPIC.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.maistro.Changed.TOPIC,
                dev.vexelray.maistro.Intent.TOPIC,
                dev.vexelray.maistro.ListAction.TOPIC,
                dev.vexelray.maistro.Work.AccountCheck.TOPIC,
                dev.vexelray.maistro.Work.AccountChecked.TOPIC,
                dev.vexelray.maistro.Work.CloseInbox.TOPIC,
                dev.vexelray.maistro.Work.HostOpened.TOPIC,
                dev.vexelray.maistro.Work.InboxClosed.TOPIC,
                dev.vexelray.maistro.Work.ListAll.TOPIC,
                dev.vexelray.maistro.Work.Listed.TOPIC,
                dev.vexelray.maistro.Work.OpenHost.TOPIC,
                dev.vexelray.maistro.Work.OpenInbox.TOPIC,
                dev.vexelray.maistro.Work.SaveSettings.TOPIC,
                dev.vexelray.maistro.Work.ShowAsked.TOPIC,
                dev.vexelray.maistro.Work.SignIn.TOPIC,
                dev.vexelray.maistro.Work.SignInEnded.TOPIC,
                dev.vexelray.maistro.Work.SignInLink.TOPIC,
                dev.vexelray.maistro.Work.StopSignIn.TOPIC);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new MaistroAppWiring();
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of();
    }

    @Override
    public java.util.List<String> formerNames() {
        return java.util.List.of("vexelray-maistro");
    }

    @Override
    public String icon() {
        return "/vexelray-maistro.ico";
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
    dev.vexelray.maistro.Model model() {
        return model;
    }

    /** The {@code session} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.Session session() {
        return session;
    }

    /** The {@code ui} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.Ui ui() {
        return ui;
    }

    /** The {@code hosts} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.HostOpener hosts() {
        return hosts;
    }

    /** The {@code client} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.Client client() {
        return client;
    }

    /** The {@code archive} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.Archive archive() {
        return archive;
    }

    /** The {@code actions} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.Actions actions() {
        return actions;
    }

    /** The {@code screen} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.Screen screen() {
        return screen;
    }

    /** The {@code checkAccount} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.CheckAccount checkAccount() {
        return checkAccount;
    }

    /** The {@code listConversations} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.ListConversations listConversations() {
        return listConversations;
    }

    /** The {@code openSessionHost} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.OpenSessionHost openSessionHost() {
        return openSessionHost;
    }

    /** The {@code saveSettings} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.SaveSettings saveSettings() {
        return saveSettings;
    }

    /** The {@code listenForHosts} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.ListenForHosts listenForHosts() {
        return listenForHosts;
    }

    /** The {@code signInWithBrowser} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.maistro.SignInWithBrowser signInWithBrowser() {
        return signInWithBrowser;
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
            dev.vexelray.framework.shell.Absences.provided("Recipes.model", "Model", "Recipes.session", "Recipes.ui", "Recipes.client", "Recipes.actions", "Screen");
        }
        session = recipes.session(shell.settings(), model, shell.senders().to(dev.vexelray.maistro.Work.SaveSettings.TOPIC));
        if (session == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.session", "Session", "Recipes.ui", "Screen");
        }
        hosts = recipes.hosts(shell.setting("host", "process"), shell.setting("claude", ""), shell.setting("model", ""), shell.setting("permissionMode", "default"), shell.setting("cwd", ""), shell.senders().to(dev.vexelray.maistro.Work.OpenHost.TOPIC));
        if (hosts != null) {
            shell.disposer().register(hosts);
        } else {
            dev.vexelray.framework.shell.Absences.provided("Recipes.hosts", "HostOpener", "Recipes.client", "Screen");
        }
        client = recipes.client(model, hosts, shell.setting("claude", ""), shell.setting("open", ""), shell.setting("openOnAsk", false));
        if (client != null) {
            shell.disposer().register(client);
        } else {
            dev.vexelray.framework.shell.Absences.provided("Recipes.client", "Client", "Recipes.actions", "Screen");
        }
        archive = recipes.archive(shell.senders().to(dev.vexelray.maistro.Work.ListAll.TOPIC));
        if (archive == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.archive", "Archive", "Recipes.actions");
        }
        checkAccount = new dev.vexelray.maistro.CheckAccount();
        if (checkAccount != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.maistro.CheckAccount", dev.vexelray.maistro.Work.AccountCheck.TOPIC, checkAccount::run, dev.vexelray.maistro.Work.AccountChecked.TOPIC);
        }
        listConversations = new dev.vexelray.maistro.ListConversations();
        if (listConversations != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.maistro.ListConversations", dev.vexelray.maistro.Work.ListAll.TOPIC, listConversations::run, dev.vexelray.maistro.Work.Listed.TOPIC);
        }
        openSessionHost = new dev.vexelray.maistro.OpenSessionHost();
        if (openSessionHost != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.maistro.OpenSessionHost", dev.vexelray.maistro.Work.OpenHost.TOPIC, openSessionHost::run, dev.vexelray.maistro.Work.HostOpened.TOPIC);
        }
        saveSettings = new dev.vexelray.maistro.SaveSettings(shell.settings());
        if (saveSettings != null) {
            dev.vexelray.framework.shell.Jobs.effect(shell, "dev.vexelray.maistro.SaveSettings", dev.vexelray.maistro.Work.SaveSettings.TOPIC, saveSettings::run);
        }
        listenForHosts = new dev.vexelray.maistro.ListenForHosts(dev.vexelray.framework.shell.Sources.sender(shell, "dev.vexelray.maistro.ListenForHosts", dev.vexelray.maistro.Work.ShowAsked.TOPIC));
        if (listenForHosts != null) {
            dev.vexelray.framework.shell.Sources.run(shell, "dev.vexelray.maistro.ListenForHosts", "listen-for-hosts", dev.vexelray.maistro.Work.OpenInbox.TOPIC, listenForHosts::run, dev.vexelray.maistro.Work.InboxClosed.TOPIC, dev.vexelray.maistro.Work.CloseInbox.TOPIC);
        }
        signInWithBrowser = new dev.vexelray.maistro.SignInWithBrowser(dev.vexelray.framework.shell.Sources.sender(shell, "dev.vexelray.maistro.SignInWithBrowser", dev.vexelray.maistro.Work.SignInLink.TOPIC));
        if (signInWithBrowser != null) {
            dev.vexelray.framework.shell.Sources.run(shell, "dev.vexelray.maistro.SignInWithBrowser", "sign-in-with-browser", dev.vexelray.maistro.Work.SignIn.TOPIC, signInWithBrowser::run, dev.vexelray.maistro.Work.SignInEnded.TOPIC, dev.vexelray.maistro.Work.StopSignIn.TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), model, shell.titleBar(), session, shell.senders().to(dev.vexelray.maistro.Changed.TOPIC), shell.senders().to(dev.vexelray.maistro.ListAction.TOPIC));
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "Recipes.actions", "Screen");
        }
        actions = recipes.actions(model, ui, client, archive, shell.senders().to(dev.vexelray.maistro.Work.AccountCheck.TOPIC), shell.senders().to(dev.vexelray.maistro.Work.SignIn.TOPIC), shell.senders().to(dev.vexelray.maistro.Work.StopSignIn.TOPIC));
        if (actions == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.actions", "Actions", "Screen");
        }
        screen = new dev.vexelray.maistro.Screen(shell.gui(), shell.keymap(), model, ui, actions, session, client, hosts, shell.senders().to(dev.vexelray.maistro.Intent.TOPIC), shell.senders().to(dev.vexelray.maistro.Work.OpenInbox.TOPIC));
        if (screen != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#changed", dev.vexelray.maistro.Changed.TOPIC, screen::changed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#intent", dev.vexelray.maistro.Intent.TOPIC, screen::intent, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#listAction", dev.vexelray.maistro.ListAction.TOPIC, screen::listAction, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#listed", dev.vexelray.maistro.Work.Listed.TOPIC, screen::listed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#accountChecked", dev.vexelray.maistro.Work.AccountChecked.TOPIC, screen::accountChecked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#signInLink", dev.vexelray.maistro.Work.SignInLink.TOPIC, screen::signInLink, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#signInEnded", dev.vexelray.maistro.Work.SignInEnded.TOPIC, screen::signInEnded, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#hostOpened", dev.vexelray.maistro.Work.HostOpened.TOPIC, screen::hostOpened, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#showAsked", dev.vexelray.maistro.Work.ShowAsked.TOPIC, screen::showAsked, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#inboxClosed", dev.vexelray.maistro.Work.InboxClosed.TOPIC, screen::inboxClosed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.maistro.Screen#opened", dev.vexelray.framework.core.WindowOpened.TOPIC, screen::opened, 64);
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
