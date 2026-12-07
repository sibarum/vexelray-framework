package dev.sibarum.pix;

/**
 * What {@link PixApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class PixAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "pix", "Rasterware", 1180, 720,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private final dev.sibarum.pix.Recipes recipes = new dev.sibarum.pix.Recipes();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.framework.shell.Appearance look;
    private dev.sibarum.pix.Ui ui;
    private dev.sibarum.pix.NewSdgWindow newSdgWindow;
    private dev.sibarum.pix.SettingsWindow settingsWindow;
    private dev.sibarum.pix.SketchWindow sketchWindow;
    private dev.sibarum.pix.core.Viewer viewer;
    private dev.sibarum.pix.core.Sketcher sketcher;
    private dev.sibarum.pix.NewSdgView newSdgView;
    private dev.sibarum.pix.SettingsView settingsView;
    private dev.sibarum.pix.SketchView sketchView;
    private dev.sibarum.pix.View view;
    private dev.sibarum.pix.core.Begin begin;
    private dev.sibarum.pix.core.ListPictures listPictures;
    private dev.sibarum.pix.core.ReadPicture readPicture;
    private dev.sibarum.pix.core.ReadThumbnail readThumbnail;
    private dev.sibarum.pix.core.TracePicture tracePicture;
    private dev.sibarum.pix.core.SaveDrawing saveDrawing;
    private dev.sibarum.pix.core.ConvertPicture convertPicture;
    private dev.sibarum.pix.core.RoleDrawing roleDrawing;
    private dev.sibarum.pix.core.WriteDrawing writeDrawing;
    private dev.sibarum.pix.core.ReadBackdropPicture readBackdropPicture;
    private dev.sibarum.pix.core.ReadSettings readSettings;
    private dev.sibarum.pix.core.SaveSettings saveSettings;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    @Override
    public dev.vexelray.framework.shell.BuildInfo build() {
        return new dev.vexelray.framework.shell.BuildInfo(
                "dev.sibarum", "pix-gui", "0.2.1-SNAPSHOT",
                "340909ad239ec87b0857e4f488cfa7e8c8be2dbf",
                java.util.List.of(
                        "dev.sibarum:pix-core:0.2.1-SNAPSHOT@340909ad239ec87b0857e4f488cfa7e8c8be2dbf",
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
                "Rasterware", "<built>",
                "",
                java.util.Map.ofEntries(
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-api", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-automation", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-core", "https://github.com/sibarum/vexelray-framework/issues"),
                        java.util.Map.entry("dev.vexelray.framework:vexelray-framework-shell", "https://github.com/sibarum/vexelray-framework/issues")));
    }

    @Override
    public String appId() {
        return "dev.sibarum.pix-gui";
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part component dev.sibarum.pix.core.Sketcher lane=sketch timer\n"
            + "part component dev.sibarum.pix.core.Viewer lane=logic\n"
            + "part job dev.sibarum.pix.core.Begin lane=job\n"
            + "part job dev.sibarum.pix.core.ConvertPicture lane=job\n"
            + "part job dev.sibarum.pix.core.ListPictures lane=job\n"
            + "part job dev.sibarum.pix.core.ReadBackdropPicture lane=job\n"
            + "part job dev.sibarum.pix.core.ReadPicture lane=job\n"
            + "part job dev.sibarum.pix.core.ReadSettings lane=job\n"
            + "part job dev.sibarum.pix.core.ReadThumbnail lane=job\n"
            + "part job dev.sibarum.pix.core.RoleDrawing lane=job\n"
            + "part job dev.sibarum.pix.core.SaveDrawing lane=job\n"
            + "part job dev.sibarum.pix.core.SaveSettings lane=job\n"
            + "part job dev.sibarum.pix.core.TracePicture lane=job\n"
            + "part job dev.sibarum.pix.core.WriteDrawing lane=job\n"
            + "part view dev.sibarum.pix.NewSdgView lane=gui\n"
            + "part view dev.sibarum.pix.SettingsView lane=gui\n"
            + "part view dev.sibarum.pix.SketchView lane=gui\n"
            + "part view dev.sibarum.pix.View lane=gui timer\n"
            + "hears dev.sibarum.pix.NewSdgView#chose topic=dev.vexelray.gui.widget.Segment.Changed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.NewSdgView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.NewSdgView#typed topic=dev.vexelray.gui.widget.NumberField.Changed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.SettingsView#chose topic=dev.vexelray.gui.widget.Segment.Changed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.SettingsView#prefs topic=dev.sibarum.pix.core.Messages.Prefs by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.SettingsView#saved topic=dev.sibarum.pix.core.Messages.PrefsSaved by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.SketchView#backdrop topic=dev.sibarum.pix.core.Messages.Backdrop by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.SketchView#chose topic=dev.vexelray.gui.widget.Segment.Changed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.SketchView#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.SketchView#sketched topic=dev.sibarum.pix.core.Messages.Sketched by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.SketchView#slid topic=dev.vexelray.gui.widget.Slider.Changed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.SketchView#written topic=dev.sibarum.pix.core.Messages.SdgWritten by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#arrowKey topic=dev.sibarum.pix.Keys.ArrowKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#backgroundChosen topic=dev.vexelray.gui.widget.ColorPicker.Committed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#caption topic=dev.sibarum.pix.core.Messages.Caption by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#chose topic=dev.vexelray.gui.widget.Segment.Changed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#clear topic=dev.sibarum.pix.core.Messages.Clear by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#convertKey topic=dev.sibarum.pix.Keys.ConvertKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#convertQueue topic=dev.sibarum.pix.core.Messages.ConvertQueue by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#detailsKey topic=dev.sibarum.pix.Keys.DetailsKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#escKey topic=dev.sibarum.pix.Keys.EscKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#filmstrip topic=dev.sibarum.pix.core.Messages.Filmstrip by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#fitKey topic=dev.sibarum.pix.Keys.FitKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#frameKey topic=dev.sibarum.pix.Keys.FrameKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#fullScreen topic=dev.vexelray.framework.core.WindowFullScreen by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#hold topic=dev.sibarum.pix.core.Messages.Hold by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#holdThumb topic=dev.sibarum.pix.core.Messages.HoldThumb by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#layersKey topic=dev.sibarum.pix.Keys.LayersKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#lensKey topic=dev.sibarum.pix.Keys.LensKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#muteKey topic=dev.sibarum.pix.Keys.MuteKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#playKey topic=dev.sibarum.pix.Keys.PlayKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#playTick topic=dev.sibarum.pix.View.PlayTick by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#pressed topic=dev.vexelray.gui.widget.Button.Pressed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#release topic=dev.sibarum.pix.core.Messages.Release by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#releaseThumb topic=dev.sibarum.pix.core.Messages.ReleaseThumb by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#shifted topic=dev.vexelray.framework.core.ThemeShifted by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#show topic=dev.sibarum.pix.core.Messages.Show by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#shuffleKey topic=dev.sibarum.pix.Keys.ShuffleKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#slid topic=dev.vexelray.gui.widget.Slider.Changed by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#toggled topic=dev.vexelray.gui.widget.Button.Toggled by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#traceKey topic=dev.sibarum.pix.Keys.TraceKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#traced topic=dev.sibarum.pix.core.Messages.Traced by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#turnKey topic=dev.sibarum.pix.Keys.TurnKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#volumeKey topic=dev.sibarum.pix.Keys.VolumeKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#written topic=dev.sibarum.pix.core.Messages.Written by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.View#zoomKey topic=dev.sibarum.pix.Keys.ZoomKey by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.core.Begin topic=dev.sibarum.pix.core.Messages.Recall by=request\n"
            + "hears dev.sibarum.pix.core.ConvertPicture topic=dev.sibarum.pix.core.Messages.WriteCopy by=request\n"
            + "hears dev.sibarum.pix.core.ListPictures topic=dev.sibarum.pix.core.Messages.ListFolder by=request\n"
            + "hears dev.sibarum.pix.core.ReadBackdropPicture topic=dev.sibarum.pix.core.Messages.ReadBackdrop by=request\n"
            + "hears dev.sibarum.pix.core.ReadPicture topic=dev.sibarum.pix.core.Messages.Read by=request\n"
            + "hears dev.sibarum.pix.core.ReadSettings topic=dev.sibarum.pix.core.Messages.ReadPrefs by=request\n"
            + "hears dev.sibarum.pix.core.ReadThumbnail topic=dev.sibarum.pix.core.Messages.ReadThumb by=request\n"
            + "hears dev.sibarum.pix.core.RoleDrawing topic=dev.sibarum.pix.core.Messages.WriteRoles by=request\n"
            + "hears dev.sibarum.pix.core.SaveDrawing topic=dev.sibarum.pix.core.Messages.WriteTrace by=request\n"
            + "hears dev.sibarum.pix.core.SaveSettings topic=dev.sibarum.pix.core.Messages.SavePrefs by=request\n"
            + "hears dev.sibarum.pix.core.Sketcher#backdrop topic=dev.sibarum.pix.core.Messages.Backdrop by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.core.Sketcher#create topic=dev.sibarum.pix.core.Messages.CreateSdg by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.core.Sketcher#dab topic=dev.sibarum.pix.core.Messages.Dab by=mailbox capacity=1024\n"
            + "hears dev.sibarum.pix.core.Sketcher#lift topic=dev.sibarum.pix.core.Messages.Lift by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.core.Sketcher#pickBackdrop topic=dev.sibarum.pix.core.Messages.PickBackdrop by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.core.Sketcher#picked topic=dev.vexelray.framework.core.Picked by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.core.Sketcher#repaint topic=dev.sibarum.pix.core.Messages.Repaint by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.core.Sketcher#save topic=dev.sibarum.pix.core.Messages.SaveSdg by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.core.Sketcher#written topic=dev.sibarum.pix.core.Messages.SdgWritten by=mailbox capacity=64\n"
            + "hears dev.sibarum.pix.core.TracePicture topic=dev.sibarum.pix.core.Messages.Trace by=request\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.ChangePrefs by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Convert by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Converted by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Edge by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Go by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Listed by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Open by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Pictured by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.PrefsRead by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.PrefsSaved by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.QueueAct by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Recalled by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.SaveRoles by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.SaveTrace by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.SdgWritten by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Shuffle by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Span by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Step by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Thumbnailed by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Traced by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Tracing by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Written by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.vexelray.framework.core.Picked by=inbox\n"
            + "hears dev.sibarum.pix.core.Viewer topic=dev.vexelray.framework.core.WindowOpened by=inbox\n"
            + "hears dev.sibarum.pix.core.WriteDrawing topic=dev.sibarum.pix.core.Messages.WriteSdg by=request\n"
            + "sends dev.sibarum.pix.NewSdgView topic=dev.sibarum.pix.core.Messages.CreateSdg\n"
            + "sends dev.sibarum.pix.NewSdgView topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.sibarum.pix.SettingsView topic=dev.sibarum.pix.core.Messages.ChangePrefs\n"
            + "sends dev.sibarum.pix.SettingsView topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.sibarum.pix.SketchView topic=dev.sibarum.pix.core.Messages.Dab\n"
            + "sends dev.sibarum.pix.SketchView topic=dev.sibarum.pix.core.Messages.Lift\n"
            + "sends dev.sibarum.pix.SketchView topic=dev.sibarum.pix.core.Messages.PickBackdrop\n"
            + "sends dev.sibarum.pix.SketchView topic=dev.sibarum.pix.core.Messages.SaveSdg\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.ArrowKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.ConvertKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.DetailsKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.EscKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.FitKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.FrameKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.LayersKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.LensKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.MuteKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.PlayKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.ShuffleKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.TraceKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.TurnKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.VolumeKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.Keys.ZoomKey\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.Convert\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.Edge\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.Go\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.Open\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.QueueAct\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.SaveRoles\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.SaveTrace\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.Shuffle\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.Span\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.Step\n"
            + "sends dev.sibarum.pix.View topic=dev.sibarum.pix.core.Messages.Tracing\n"
            + "sends dev.sibarum.pix.View topic=dev.vexelray.framework.core.WindowCommand\n"
            + "sends dev.sibarum.pix.core.Begin topic=dev.sibarum.pix.core.Messages.Recalled\n"
            + "sends dev.sibarum.pix.core.ConvertPicture topic=dev.sibarum.pix.core.Messages.Converted\n"
            + "sends dev.sibarum.pix.core.ListPictures topic=dev.sibarum.pix.core.Messages.Listed\n"
            + "sends dev.sibarum.pix.core.ReadBackdropPicture topic=dev.sibarum.pix.core.Messages.Backdrop\n"
            + "sends dev.sibarum.pix.core.ReadPicture topic=dev.sibarum.pix.core.Messages.Pictured\n"
            + "sends dev.sibarum.pix.core.ReadSettings topic=dev.sibarum.pix.core.Messages.PrefsRead\n"
            + "sends dev.sibarum.pix.core.ReadThumbnail topic=dev.sibarum.pix.core.Messages.Thumbnailed\n"
            + "sends dev.sibarum.pix.core.RoleDrawing topic=dev.sibarum.pix.core.Messages.Written\n"
            + "sends dev.sibarum.pix.core.SaveDrawing topic=dev.sibarum.pix.core.Messages.Written\n"
            + "sends dev.sibarum.pix.core.SaveSettings topic=dev.sibarum.pix.core.Messages.PrefsSaved\n"
            + "sends dev.sibarum.pix.core.Sketcher topic=dev.sibarum.pix.core.Messages.ReadBackdrop\n"
            + "sends dev.sibarum.pix.core.Sketcher topic=dev.sibarum.pix.core.Messages.SdgWritten\n"
            + "sends dev.sibarum.pix.core.Sketcher topic=dev.sibarum.pix.core.Messages.Sketched\n"
            + "sends dev.sibarum.pix.core.Sketcher topic=dev.sibarum.pix.core.Messages.WriteSdg\n"
            + "sends dev.sibarum.pix.core.Sketcher topic=dev.vexelray.framework.core.PickFile\n"
            + "sends dev.sibarum.pix.core.TracePicture topic=dev.sibarum.pix.core.Messages.Traced\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Caption\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Clear\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.ConvertQueue\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Filmstrip\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Hold\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.HoldThumb\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.ListFolder\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Prefs\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Read\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.ReadPrefs\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.ReadThumb\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Recall\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Release\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.ReleaseThumb\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.SavePrefs\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Show\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.Trace\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.WriteCopy\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.WriteRoles\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.sibarum.pix.core.Messages.WriteTrace\n"
            + "sends dev.sibarum.pix.core.Viewer topic=dev.vexelray.framework.core.PickFile\n"
            + "sends dev.sibarum.pix.core.WriteDrawing topic=dev.sibarum.pix.core.Messages.SdgWritten\n"
            + "topic dev.sibarum.pix.Keys.ArrowKey kind=" + (dev.sibarum.pix.Keys.ArrowKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.ArrowKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.ConvertKey kind=" + (dev.sibarum.pix.Keys.ConvertKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.ConvertKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.DetailsKey kind=" + (dev.sibarum.pix.Keys.DetailsKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.DetailsKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.EscKey kind=" + (dev.sibarum.pix.Keys.EscKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.EscKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.FitKey kind=" + (dev.sibarum.pix.Keys.FitKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.FitKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.FrameKey kind=" + (dev.sibarum.pix.Keys.FrameKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.FrameKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.LayersKey kind=" + (dev.sibarum.pix.Keys.LayersKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.LayersKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.LensKey kind=" + (dev.sibarum.pix.Keys.LensKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.LensKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.MuteKey kind=" + (dev.sibarum.pix.Keys.MuteKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.MuteKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.PlayKey kind=" + (dev.sibarum.pix.Keys.PlayKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.PlayKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.ShuffleKey kind=" + (dev.sibarum.pix.Keys.ShuffleKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.ShuffleKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.TraceKey kind=" + (dev.sibarum.pix.Keys.TraceKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.TraceKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.TurnKey kind=" + (dev.sibarum.pix.Keys.TurnKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.TurnKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.VolumeKey kind=" + (dev.sibarum.pix.Keys.VolumeKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.VolumeKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.Keys.ZoomKey kind=" + (dev.sibarum.pix.Keys.ZoomKey.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.Keys.ZoomKey.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.View.PlayTick kind=" + (dev.sibarum.pix.View.PlayTick.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.View.PlayTick.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Backdrop kind=" + (dev.sibarum.pix.core.Messages.BACKDROP_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.BACKDROP_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Caption kind=" + (dev.sibarum.pix.core.Messages.CAPTION_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.CAPTION_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.ChangePrefs kind=" + (dev.sibarum.pix.core.Messages.CHANGE_PREFS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.CHANGE_PREFS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Clear kind=" + (dev.sibarum.pix.core.Messages.CLEAR_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.CLEAR_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Convert kind=" + (dev.sibarum.pix.core.Messages.CONVERT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.CONVERT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.ConvertQueue kind=" + (dev.sibarum.pix.core.Messages.CONVERT_QUEUE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.CONVERT_QUEUE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Converted kind=" + (dev.sibarum.pix.core.Messages.CONVERTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.CONVERTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.CreateSdg kind=" + (dev.sibarum.pix.core.Messages.CREATE_SDG_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.CREATE_SDG_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Dab kind=" + (dev.sibarum.pix.core.Messages.DAB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.DAB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Edge kind=" + (dev.sibarum.pix.core.Messages.EDGE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.EDGE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Filmstrip kind=" + (dev.sibarum.pix.core.Messages.FILMSTRIP_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.FILMSTRIP_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Go kind=" + (dev.sibarum.pix.core.Messages.GO_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.GO_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Hold kind=" + (dev.sibarum.pix.core.Messages.HOLD_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.HOLD_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.HoldThumb kind=" + (dev.sibarum.pix.core.Messages.HOLD_THUMB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.HOLD_THUMB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Lift kind=" + (dev.sibarum.pix.core.Messages.LIFT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.LIFT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.ListFolder kind=" + (dev.sibarum.pix.core.Messages.LIST_FOLDER_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.LIST_FOLDER_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Listed kind=" + (dev.sibarum.pix.core.Messages.LISTED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.LISTED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Open kind=" + (dev.sibarum.pix.core.Messages.OPEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.OPEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.PickBackdrop kind=" + (dev.sibarum.pix.core.Messages.PICK_BACKDROP_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.PICK_BACKDROP_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Pictured kind=" + (dev.sibarum.pix.core.Messages.PICTURED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.PICTURED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Prefs kind=" + (dev.sibarum.pix.core.Messages.PREFS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.PREFS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.PrefsRead kind=" + (dev.sibarum.pix.core.Messages.PREFS_READ_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.PREFS_READ_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.PrefsSaved kind=" + (dev.sibarum.pix.core.Messages.PREFS_SAVED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.PREFS_SAVED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.QueueAct kind=" + (dev.sibarum.pix.core.Messages.QUEUE_ACT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.QUEUE_ACT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Read kind=" + (dev.sibarum.pix.core.Messages.READ_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.READ_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.ReadBackdrop kind=" + (dev.sibarum.pix.core.Messages.READ_BACKDROP_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.READ_BACKDROP_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.ReadPrefs kind=" + (dev.sibarum.pix.core.Messages.READ_PREFS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.READ_PREFS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.ReadThumb kind=" + (dev.sibarum.pix.core.Messages.READ_THUMB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.READ_THUMB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Recall kind=" + (dev.sibarum.pix.core.Messages.RECALL_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.RECALL_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Recalled kind=" + (dev.sibarum.pix.core.Messages.RECALLED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.RECALLED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Release kind=" + (dev.sibarum.pix.core.Messages.RELEASE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.RELEASE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.ReleaseThumb kind=" + (dev.sibarum.pix.core.Messages.RELEASE_THUMB_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.RELEASE_THUMB_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Repaint kind=" + (dev.sibarum.pix.core.Messages.REPAINT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.REPAINT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.SavePrefs kind=" + (dev.sibarum.pix.core.Messages.SAVE_PREFS_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.SAVE_PREFS_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.SaveRoles kind=" + (dev.sibarum.pix.core.Messages.SAVE_ROLES_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.SAVE_ROLES_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.SaveSdg kind=" + (dev.sibarum.pix.core.Messages.SAVE_SDG_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.SAVE_SDG_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.SaveTrace kind=" + (dev.sibarum.pix.core.Messages.SAVE_TRACE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.SAVE_TRACE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.SdgWritten kind=" + (dev.sibarum.pix.core.Messages.SDG_WRITTEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.SDG_WRITTEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Show kind=" + (dev.sibarum.pix.core.Messages.SHOW_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.SHOW_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Shuffle kind=" + (dev.sibarum.pix.core.Messages.SHUFFLE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.SHUFFLE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Sketched kind=" + (dev.sibarum.pix.core.Messages.SKETCHED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.SKETCHED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Span kind=" + (dev.sibarum.pix.core.Messages.SPAN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.SPAN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Step kind=" + (dev.sibarum.pix.core.Messages.STEP_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.STEP_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Thumbnailed kind=" + (dev.sibarum.pix.core.Messages.THUMBNAILED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.THUMBNAILED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Trace kind=" + (dev.sibarum.pix.core.Messages.TRACE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.TRACE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Traced kind=" + (dev.sibarum.pix.core.Messages.TRACED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.TRACED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Tracing kind=" + (dev.sibarum.pix.core.Messages.TRACING_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.TRACING_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.WriteCopy kind=" + (dev.sibarum.pix.core.Messages.WRITE_COPY_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.WRITE_COPY_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.WriteRoles kind=" + (dev.sibarum.pix.core.Messages.WRITE_ROLES_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.WRITE_ROLES_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.WriteSdg kind=" + (dev.sibarum.pix.core.Messages.WRITE_SDG_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.WRITE_SDG_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.WriteTrace kind=" + (dev.sibarum.pix.core.Messages.WRITE_TRACE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.WRITE_TRACE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.sibarum.pix.core.Messages.Written kind=" + (dev.sibarum.pix.core.Messages.WRITTEN_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.sibarum.pix.core.Messages.WRITTEN_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.PickFile kind=" + (dev.vexelray.framework.core.PickFile.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.PickFile.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.Picked kind=" + (dev.vexelray.framework.core.Picked.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.Picked.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.ThemeShifted kind=" + (dev.vexelray.framework.core.ThemeShifted.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.ThemeShifted.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowCommand kind=" + (dev.vexelray.framework.core.WindowCommand.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowCommand.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowFullScreen kind=" + (dev.vexelray.framework.core.WindowFullScreen.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowFullScreen.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Pressed kind=" + (dev.vexelray.gui.widget.Button.PRESSED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.PRESSED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Button.Toggled kind=" + (dev.vexelray.gui.widget.Button.TOGGLED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Button.TOGGLED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.ColorPicker.Committed kind=" + (dev.vexelray.gui.widget.ColorPicker.COMMITTED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.ColorPicker.COMMITTED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.NumberField.Changed kind=" + (dev.vexelray.gui.widget.NumberField.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.NumberField.CHANGED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Segment.Changed kind=" + (dev.vexelray.gui.widget.Segment.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Segment.CHANGED.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.gui.widget.Slider.Changed kind=" + (dev.vexelray.gui.widget.Slider.CHANGED.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.gui.widget.Slider.CHANGED.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.sibarum.pix.Keys.ArrowKey.TOPIC,
                dev.sibarum.pix.Keys.ConvertKey.TOPIC,
                dev.sibarum.pix.Keys.DetailsKey.TOPIC,
                dev.sibarum.pix.Keys.EscKey.TOPIC,
                dev.sibarum.pix.Keys.FitKey.TOPIC,
                dev.sibarum.pix.Keys.FrameKey.TOPIC,
                dev.sibarum.pix.Keys.LayersKey.TOPIC,
                dev.sibarum.pix.Keys.LensKey.TOPIC,
                dev.sibarum.pix.Keys.MuteKey.TOPIC,
                dev.sibarum.pix.Keys.PlayKey.TOPIC,
                dev.sibarum.pix.Keys.ShuffleKey.TOPIC,
                dev.sibarum.pix.Keys.TraceKey.TOPIC,
                dev.sibarum.pix.Keys.TurnKey.TOPIC,
                dev.sibarum.pix.Keys.VolumeKey.TOPIC,
                dev.sibarum.pix.Keys.ZoomKey.TOPIC,
                dev.sibarum.pix.View.PlayTick.TOPIC,
                dev.sibarum.pix.core.Messages.BACKDROP_TOPIC,
                dev.sibarum.pix.core.Messages.CAPTION_TOPIC,
                dev.sibarum.pix.core.Messages.CHANGE_PREFS_TOPIC,
                dev.sibarum.pix.core.Messages.CLEAR_TOPIC,
                dev.sibarum.pix.core.Messages.CONVERT_TOPIC,
                dev.sibarum.pix.core.Messages.CONVERT_QUEUE_TOPIC,
                dev.sibarum.pix.core.Messages.CONVERTED_TOPIC,
                dev.sibarum.pix.core.Messages.CREATE_SDG_TOPIC,
                dev.sibarum.pix.core.Messages.DAB_TOPIC,
                dev.sibarum.pix.core.Messages.EDGE_TOPIC,
                dev.sibarum.pix.core.Messages.FILMSTRIP_TOPIC,
                dev.sibarum.pix.core.Messages.GO_TOPIC,
                dev.sibarum.pix.core.Messages.HOLD_TOPIC,
                dev.sibarum.pix.core.Messages.HOLD_THUMB_TOPIC,
                dev.sibarum.pix.core.Messages.LIFT_TOPIC,
                dev.sibarum.pix.core.Messages.LIST_FOLDER_TOPIC,
                dev.sibarum.pix.core.Messages.LISTED_TOPIC,
                dev.sibarum.pix.core.Messages.OPEN_TOPIC,
                dev.sibarum.pix.core.Messages.PICK_BACKDROP_TOPIC,
                dev.sibarum.pix.core.Messages.PICTURED_TOPIC,
                dev.sibarum.pix.core.Messages.PREFS_TOPIC,
                dev.sibarum.pix.core.Messages.PREFS_READ_TOPIC,
                dev.sibarum.pix.core.Messages.PREFS_SAVED_TOPIC,
                dev.sibarum.pix.core.Messages.QUEUE_ACT_TOPIC,
                dev.sibarum.pix.core.Messages.READ_TOPIC,
                dev.sibarum.pix.core.Messages.READ_BACKDROP_TOPIC,
                dev.sibarum.pix.core.Messages.READ_PREFS_TOPIC,
                dev.sibarum.pix.core.Messages.READ_THUMB_TOPIC,
                dev.sibarum.pix.core.Messages.RECALL_TOPIC,
                dev.sibarum.pix.core.Messages.RECALLED_TOPIC,
                dev.sibarum.pix.core.Messages.RELEASE_TOPIC,
                dev.sibarum.pix.core.Messages.RELEASE_THUMB_TOPIC,
                dev.sibarum.pix.core.Messages.REPAINT_TOPIC,
                dev.sibarum.pix.core.Messages.SAVE_PREFS_TOPIC,
                dev.sibarum.pix.core.Messages.SAVE_ROLES_TOPIC,
                dev.sibarum.pix.core.Messages.SAVE_SDG_TOPIC,
                dev.sibarum.pix.core.Messages.SAVE_TRACE_TOPIC,
                dev.sibarum.pix.core.Messages.SDG_WRITTEN_TOPIC,
                dev.sibarum.pix.core.Messages.SHOW_TOPIC,
                dev.sibarum.pix.core.Messages.SHUFFLE_TOPIC,
                dev.sibarum.pix.core.Messages.SKETCHED_TOPIC,
                dev.sibarum.pix.core.Messages.SPAN_TOPIC,
                dev.sibarum.pix.core.Messages.STEP_TOPIC,
                dev.sibarum.pix.core.Messages.THUMBNAILED_TOPIC,
                dev.sibarum.pix.core.Messages.TRACE_TOPIC,
                dev.sibarum.pix.core.Messages.TRACED_TOPIC,
                dev.sibarum.pix.core.Messages.TRACING_TOPIC,
                dev.sibarum.pix.core.Messages.WRITE_COPY_TOPIC,
                dev.sibarum.pix.core.Messages.WRITE_ROLES_TOPIC,
                dev.sibarum.pix.core.Messages.WRITE_SDG_TOPIC,
                dev.sibarum.pix.core.Messages.WRITE_TRACE_TOPIC,
                dev.sibarum.pix.core.Messages.WRITTEN_TOPIC,
                dev.vexelray.framework.core.PickFile.TOPIC,
                dev.vexelray.framework.core.Picked.TOPIC,
                dev.vexelray.framework.core.ThemeShifted.TOPIC,
                dev.vexelray.framework.core.WindowCommand.TOPIC,
                dev.vexelray.framework.core.WindowFullScreen.TOPIC,
                dev.vexelray.framework.core.WindowOpened.TOPIC,
                dev.vexelray.gui.widget.Button.PRESSED,
                dev.vexelray.gui.widget.Button.TOGGLED,
                dev.vexelray.gui.widget.ColorPicker.COMMITTED,
                dev.vexelray.gui.widget.NumberField.CHANGED,
                dev.vexelray.gui.widget.Segment.CHANGED,
                dev.vexelray.gui.widget.Slider.CHANGED);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new PixAppWiring();
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of();
    }

    @Override
    public String icon() {
        return "/pix.ico";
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
    dev.sibarum.pix.Ui ui() {
        return ui;
    }

    /** The {@code newSdgWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.NewSdgWindow newSdgWindow() {
        return newSdgWindow;
    }

    /** The {@code settingsWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.SettingsWindow settingsWindow() {
        return settingsWindow;
    }

    /** The {@code sketchWindow} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.SketchWindow sketchWindow() {
        return sketchWindow;
    }

    /** The {@code viewer} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.Viewer viewer() {
        return viewer;
    }

    /** The {@code sketcher} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.Sketcher sketcher() {
        return sketcher;
    }

    /** The {@code newSdgView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.NewSdgView newSdgView() {
        return newSdgView;
    }

    /** The {@code settingsView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.SettingsView settingsView() {
        return settingsView;
    }

    /** The {@code sketchView} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.SketchView sketchView() {
        return sketchView;
    }

    /** The {@code view} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.View view() {
        return view;
    }

    /** The {@code begin} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.Begin begin() {
        return begin;
    }

    /** The {@code listPictures} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.ListPictures listPictures() {
        return listPictures;
    }

    /** The {@code readPicture} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.ReadPicture readPicture() {
        return readPicture;
    }

    /** The {@code readThumbnail} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.ReadThumbnail readThumbnail() {
        return readThumbnail;
    }

    /** The {@code tracePicture} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.TracePicture tracePicture() {
        return tracePicture;
    }

    /** The {@code saveDrawing} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.SaveDrawing saveDrawing() {
        return saveDrawing;
    }

    /** The {@code convertPicture} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.ConvertPicture convertPicture() {
        return convertPicture;
    }

    /** The {@code roleDrawing} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.RoleDrawing roleDrawing() {
        return roleDrawing;
    }

    /** The {@code writeDrawing} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.WriteDrawing writeDrawing() {
        return writeDrawing;
    }

    /** The {@code readBackdropPicture} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.ReadBackdropPicture readBackdropPicture() {
        return readBackdropPicture;
    }

    /** The {@code readSettings} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.ReadSettings readSettings() {
        return readSettings;
    }

    /** The {@code saveSettings} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.sibarum.pix.core.SaveSettings saveSettings() {
        return saveSettings;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        look = recipes.look();
        if (look != null) {
            shell.appearance(look);
        } else {
            dev.vexelray.framework.shell.Absences.handedBack("Recipes.look", "Appearance");
        }
        viewer = new dev.sibarum.pix.core.Viewer(dev.vexelray.framework.shell.Inboxes.of(shell, "dev.sibarum.pix.core.Viewer", "<default>", dev.vexelray.framework.core.WindowOpened.TOPIC, dev.sibarum.pix.core.Messages.RECALLED_TOPIC, dev.sibarum.pix.core.Messages.LISTED_TOPIC, dev.sibarum.pix.core.Messages.STEP_TOPIC, dev.sibarum.pix.core.Messages.EDGE_TOPIC, dev.sibarum.pix.core.Messages.GO_TOPIC, dev.sibarum.pix.core.Messages.SHUFFLE_TOPIC, dev.sibarum.pix.core.Messages.SPAN_TOPIC, dev.sibarum.pix.core.Messages.OPEN_TOPIC, dev.vexelray.framework.core.Picked.TOPIC, dev.sibarum.pix.core.Messages.PICTURED_TOPIC, dev.sibarum.pix.core.Messages.THUMBNAILED_TOPIC, dev.sibarum.pix.core.Messages.TRACING_TOPIC, dev.sibarum.pix.core.Messages.TRACED_TOPIC, dev.sibarum.pix.core.Messages.SAVE_TRACE_TOPIC, dev.sibarum.pix.core.Messages.WRITTEN_TOPIC, dev.sibarum.pix.core.Messages.CONVERT_TOPIC, dev.sibarum.pix.core.Messages.CONVERTED_TOPIC, dev.sibarum.pix.core.Messages.QUEUE_ACT_TOPIC, dev.sibarum.pix.core.Messages.SAVE_ROLES_TOPIC, dev.sibarum.pix.core.Messages.SDG_WRITTEN_TOPIC, dev.sibarum.pix.core.Messages.PREFS_READ_TOPIC, dev.sibarum.pix.core.Messages.CHANGE_PREFS_TOPIC, dev.sibarum.pix.core.Messages.PREFS_SAVED_TOPIC));
        sketcher = new dev.sibarum.pix.core.Sketcher(dev.vexelray.framework.shell.Inboxes.sender(shell, "dev.sibarum.pix.core.Sketcher", "sketch", dev.sibarum.pix.core.Messages.SKETCHED_TOPIC), dev.vexelray.framework.shell.Inboxes.sender(shell, "dev.sibarum.pix.core.Sketcher", "sketch", dev.vexelray.framework.core.PickFile.TOPIC), dev.vexelray.framework.shell.Inboxes.sender(shell, "dev.sibarum.pix.core.Sketcher", "sketch", dev.sibarum.pix.core.Messages.WRITE_SDG_TOPIC), dev.vexelray.framework.shell.Inboxes.sender(shell, "dev.sibarum.pix.core.Sketcher", "sketch", dev.sibarum.pix.core.Messages.SDG_WRITTEN_TOPIC), dev.vexelray.framework.shell.Inboxes.sender(shell, "dev.sibarum.pix.core.Sketcher", "sketch", dev.sibarum.pix.core.Messages.READ_BACKDROP_TOPIC), shell.timer());
        if (sketcher != null) {
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.sibarum.pix.core.Sketcher", "sketch", "dev.sibarum.pix.core.Sketcher#create", dev.sibarum.pix.core.Messages.CREATE_SDG_TOPIC, sketcher::create, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.sibarum.pix.core.Sketcher", "sketch", "dev.sibarum.pix.core.Sketcher#dab", dev.sibarum.pix.core.Messages.DAB_TOPIC, sketcher::dab, 1024);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.sibarum.pix.core.Sketcher", "sketch", "dev.sibarum.pix.core.Sketcher#lift", dev.sibarum.pix.core.Messages.LIFT_TOPIC, sketcher::lift, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.sibarum.pix.core.Sketcher", "sketch", "dev.sibarum.pix.core.Sketcher#repaint", dev.sibarum.pix.core.Messages.REPAINT_TOPIC, sketcher::repaint, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.sibarum.pix.core.Sketcher", "sketch", "dev.sibarum.pix.core.Sketcher#save", dev.sibarum.pix.core.Messages.SAVE_SDG_TOPIC, sketcher::save, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.sibarum.pix.core.Sketcher", "sketch", "dev.sibarum.pix.core.Sketcher#pickBackdrop", dev.sibarum.pix.core.Messages.PICK_BACKDROP_TOPIC, sketcher::pickBackdrop, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.sibarum.pix.core.Sketcher", "sketch", "dev.sibarum.pix.core.Sketcher#picked", dev.vexelray.framework.core.Picked.TOPIC, sketcher::picked, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.sibarum.pix.core.Sketcher", "sketch", "dev.sibarum.pix.core.Sketcher#backdrop", dev.sibarum.pix.core.Messages.BACKDROP_TOPIC, sketcher::backdrop, 64);
            dev.vexelray.framework.shell.Inboxes.mailbox(shell, "dev.sibarum.pix.core.Sketcher", "sketch", "dev.sibarum.pix.core.Sketcher#written", dev.sibarum.pix.core.Messages.SDG_WRITTEN_TOPIC, sketcher::written, 64);
        }
        begin = new dev.sibarum.pix.core.Begin(shell.launch());
        if (begin != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.Begin", dev.sibarum.pix.core.Messages.RECALL_TOPIC, begin::run, dev.sibarum.pix.core.Messages.RECALLED_TOPIC);
        }
        listPictures = new dev.sibarum.pix.core.ListPictures();
        if (listPictures != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.ListPictures", dev.sibarum.pix.core.Messages.LIST_FOLDER_TOPIC, listPictures::run, dev.sibarum.pix.core.Messages.LISTED_TOPIC);
        }
        readThumbnail = new dev.sibarum.pix.core.ReadThumbnail();
        if (readThumbnail != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.ReadThumbnail", dev.sibarum.pix.core.Messages.READ_THUMB_TOPIC, readThumbnail::run, dev.sibarum.pix.core.Messages.THUMBNAILED_TOPIC);
        }
        tracePicture = new dev.sibarum.pix.core.TracePicture();
        if (tracePicture != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.TracePicture", dev.sibarum.pix.core.Messages.TRACE_TOPIC, tracePicture::run, dev.sibarum.pix.core.Messages.TRACED_TOPIC);
        }
        saveDrawing = new dev.sibarum.pix.core.SaveDrawing();
        if (saveDrawing != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.SaveDrawing", dev.sibarum.pix.core.Messages.WRITE_TRACE_TOPIC, saveDrawing::run, dev.sibarum.pix.core.Messages.WRITTEN_TOPIC);
        }
        convertPicture = new dev.sibarum.pix.core.ConvertPicture();
        if (convertPicture != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.ConvertPicture", dev.sibarum.pix.core.Messages.WRITE_COPY_TOPIC, convertPicture::run, dev.sibarum.pix.core.Messages.CONVERTED_TOPIC);
        }
        roleDrawing = new dev.sibarum.pix.core.RoleDrawing();
        if (roleDrawing != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.RoleDrawing", dev.sibarum.pix.core.Messages.WRITE_ROLES_TOPIC, roleDrawing::run, dev.sibarum.pix.core.Messages.WRITTEN_TOPIC);
        }
        writeDrawing = new dev.sibarum.pix.core.WriteDrawing();
        if (writeDrawing != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.WriteDrawing", dev.sibarum.pix.core.Messages.WRITE_SDG_TOPIC, writeDrawing::run, dev.sibarum.pix.core.Messages.SDG_WRITTEN_TOPIC);
        }
        readBackdropPicture = new dev.sibarum.pix.core.ReadBackdropPicture();
        if (readBackdropPicture != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.ReadBackdropPicture", dev.sibarum.pix.core.Messages.READ_BACKDROP_TOPIC, readBackdropPicture::run, dev.sibarum.pix.core.Messages.BACKDROP_TOPIC);
        }
        readSettings = new dev.sibarum.pix.core.ReadSettings(shell.settings());
        if (readSettings != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.ReadSettings", dev.sibarum.pix.core.Messages.READ_PREFS_TOPIC, readSettings::run, dev.sibarum.pix.core.Messages.PREFS_READ_TOPIC);
        }
        saveSettings = new dev.sibarum.pix.core.SaveSettings(shell.settings());
        if (saveSettings != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.SaveSettings", dev.sibarum.pix.core.Messages.SAVE_PREFS_TOPIC, saveSettings::run, dev.sibarum.pix.core.Messages.PREFS_SAVED_TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        ui = recipes.ui(shell.gui(), shell.titleBar());
        if (ui == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.ui", "Ui", "View");
        }
        newSdgWindow = recipes.newSdgWindow(shell.windows());
        if (newSdgWindow == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.newSdgWindow", "NewSdgWindow", "NewSdgView");
        }
        settingsWindow = recipes.settingsWindow(shell.windows());
        if (settingsWindow == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.settingsWindow", "SettingsWindow", "SettingsView");
        }
        sketchWindow = recipes.sketchWindow(shell.windows());
        if (sketchWindow == null) {
            dev.vexelray.framework.shell.Absences.provided("Recipes.sketchWindow", "SketchWindow", "SketchView");
        }
        newSdgView = new dev.sibarum.pix.NewSdgView(newSdgWindow, shell.keymap(), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.CREATE_SDG_TOPIC));
        if (newSdgView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.NewSdgView#pressed", dev.vexelray.gui.widget.Button.PRESSED, newSdgView::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.NewSdgView#typed", dev.vexelray.gui.widget.NumberField.CHANGED, newSdgView::typed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.NewSdgView#chose", dev.vexelray.gui.widget.Segment.CHANGED, newSdgView::chose, 64);
        }
        settingsView = new dev.sibarum.pix.SettingsView(settingsWindow, shell.keymap(), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.CHANGE_PREFS_TOPIC));
        if (settingsView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.SettingsView#prefs", dev.sibarum.pix.core.Messages.PREFS_TOPIC, settingsView::prefs, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.SettingsView#saved", dev.sibarum.pix.core.Messages.PREFS_SAVED_TOPIC, settingsView::saved, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.SettingsView#chose", dev.vexelray.gui.widget.Segment.CHANGED, settingsView::chose, 64);
        }
        sketchView = new dev.sibarum.pix.SketchView(sketchWindow, shell.senders().to(dev.sibarum.pix.core.Messages.SAVE_SDG_TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.DAB_TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.LIFT_TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.PICK_BACKDROP_TOPIC));
        if (sketchView != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.SketchView#sketched", dev.sibarum.pix.core.Messages.SKETCHED_TOPIC, sketchView::sketched, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.SketchView#backdrop", dev.sibarum.pix.core.Messages.BACKDROP_TOPIC, sketchView::backdrop, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.SketchView#written", dev.sibarum.pix.core.Messages.SDG_WRITTEN_TOPIC, sketchView::written, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.SketchView#pressed", dev.vexelray.gui.widget.Button.PRESSED, sketchView::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.SketchView#slid", dev.vexelray.gui.widget.Slider.CHANGED, sketchView::slid, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.SketchView#chose", dev.vexelray.gui.widget.Segment.CHANGED, sketchView::chose, 64);
        }
    }

    @Override
    public void window(dev.vexelray.framework.shell.Shell shell) {
        view = new dev.sibarum.pix.View(shell.gui(), shell.keymap(), ui, shell.senders().to(dev.sibarum.pix.core.Messages.STEP_TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.EDGE_TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.GO_TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.SPAN_TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.OPEN_TOPIC), shell.senders().to(dev.vexelray.framework.core.WindowCommand.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.FitKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.ZoomKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.EscKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.TraceKey.TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.TRACING_TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.SAVE_TRACE_TOPIC), shell.senders().to(dev.sibarum.pix.Keys.ConvertKey.TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.CONVERT_TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.QUEUE_ACT_TOPIC), shell.senders().to(dev.sibarum.pix.Keys.LayersKey.TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.SAVE_ROLES_TOPIC), shell.senders().to(dev.sibarum.pix.Keys.DetailsKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.PlayKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.LensKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.FrameKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.ArrowKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.VolumeKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.MuteKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.TurnKey.TOPIC), shell.senders().to(dev.sibarum.pix.Keys.ShuffleKey.TOPIC), shell.senders().to(dev.sibarum.pix.core.Messages.SHUFFLE_TOPIC), shell.timer(), shell.feeds());
        if (view != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#hold", dev.sibarum.pix.core.Messages.HOLD_TOPIC, view::hold, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#show", dev.sibarum.pix.core.Messages.SHOW_TOPIC, view::show, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#clear", dev.sibarum.pix.core.Messages.CLEAR_TOPIC, view::clear, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#release", dev.sibarum.pix.core.Messages.RELEASE_TOPIC, view::release, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#caption", dev.sibarum.pix.core.Messages.CAPTION_TOPIC, view::caption, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#filmstrip", dev.sibarum.pix.core.Messages.FILMSTRIP_TOPIC, view::filmstrip, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#holdThumb", dev.sibarum.pix.core.Messages.HOLD_THUMB_TOPIC, view::holdThumb, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#releaseThumb", dev.sibarum.pix.core.Messages.RELEASE_THUMB_TOPIC, view::releaseThumb, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#fullScreen", dev.vexelray.framework.core.WindowFullScreen.TOPIC, view::fullScreen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#escKey", dev.sibarum.pix.Keys.EscKey.TOPIC, view::escKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#fitKey", dev.sibarum.pix.Keys.FitKey.TOPIC, view::fitKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#shuffleKey", dev.sibarum.pix.Keys.ShuffleKey.TOPIC, view::shuffleKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#turnKey", dev.sibarum.pix.Keys.TurnKey.TOPIC, view::turnKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#lensKey", dev.sibarum.pix.Keys.LensKey.TOPIC, view::lensKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#zoomKey", dev.sibarum.pix.Keys.ZoomKey.TOPIC, view::zoomKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#pressed", dev.vexelray.gui.widget.Button.PRESSED, view::pressed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#traceKey", dev.sibarum.pix.Keys.TraceKey.TOPIC, view::traceKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#slid", dev.vexelray.gui.widget.Slider.CHANGED, view::slid, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#chose", dev.vexelray.gui.widget.Segment.CHANGED, view::chose, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#traced", dev.sibarum.pix.core.Messages.TRACED_TOPIC, view::traced, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#written", dev.sibarum.pix.core.Messages.WRITTEN_TOPIC, view::written, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#detailsKey", dev.sibarum.pix.Keys.DetailsKey.TOPIC, view::detailsKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#layersKey", dev.sibarum.pix.Keys.LayersKey.TOPIC, view::layersKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#shifted", dev.vexelray.framework.core.ThemeShifted.TOPIC, view::shifted, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#convertKey", dev.sibarum.pix.Keys.ConvertKey.TOPIC, view::convertKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#convertQueue", dev.sibarum.pix.core.Messages.CONVERT_QUEUE_TOPIC, view::convertQueue, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#toggled", dev.vexelray.gui.widget.Button.TOGGLED, view::toggled, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#backgroundChosen", dev.vexelray.gui.widget.ColorPicker.COMMITTED, view::backgroundChosen, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#volumeKey", dev.sibarum.pix.Keys.VolumeKey.TOPIC, view::volumeKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#muteKey", dev.sibarum.pix.Keys.MuteKey.TOPIC, view::muteKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#playTick", dev.sibarum.pix.View.PlayTick.TOPIC, view::playTick, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#playKey", dev.sibarum.pix.Keys.PlayKey.TOPIC, view::playKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#frameKey", dev.sibarum.pix.Keys.FrameKey.TOPIC, view::frameKey, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.sibarum.pix.View#arrowKey", dev.sibarum.pix.Keys.ArrowKey.TOPIC, view::arrowKey, 64);
            dev.vexelray.framework.shell.Views.draw(shell.gui(), (frame, out) -> dev.sibarum.pix.View.draw(view.state, frame, out));
        }
        readPicture = new dev.sibarum.pix.core.ReadPicture(shell.feeds());
        if (readPicture != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.sibarum.pix.core.ReadPicture", dev.sibarum.pix.core.Messages.READ_TOPIC, readPicture::run, dev.sibarum.pix.core.Messages.PICTURED_TOPIC);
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
