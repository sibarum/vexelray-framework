package dev.vexelray.codec.demo.video;

/**
 * What {@link PlayerApp} builds, and in which phase — generated from its annotations by
 * {@code vexelray-framework-processor}. Not to be edited: change the {@code @Provides} methods and components
 * it was generated from, and it follows.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
final class PlayerAppWiring extends dev.vexelray.framework.shell.Wiring {

    private static final dev.vexelray.framework.shell.AppInfo INFO = new dev.vexelray.framework.shell.AppInfo(
            "video-player-demo", "Video", 1280, 760,
            java.util.Set.of());

    private final dev.vexelray.framework.automation.AutomationStarter automationStarter = new dev.vexelray.framework.automation.AutomationStarter();
    private dev.vexelray.framework.automation.Driver driver;
    private dev.vexelray.codec.demo.video.Screen screen;
    private dev.vexelray.codec.demo.video.Probe probe;

    @Override
    public dev.vexelray.framework.shell.AppInfo info() {
        return INFO;
    }

    /** The message graph this application declares (vexelray-inspector docs/bus-graph.md, version 2). */
    static final String BUS_GRAPH =
            "# vexelray bus graph 2\n"
            + "part job dev.vexelray.codec.demo.video.Probe lane=job\n"
            + "part view dev.vexelray.codec.demo.video.Screen lane=gui timer\n"
            + "hears dev.vexelray.codec.demo.video.Probe topic=dev.vexelray.codec.demo.video.Messages.Look by=request\n"
            + "hears dev.vexelray.codec.demo.video.Screen#beat topic=dev.vexelray.codec.demo.video.Messages.Beat by=mailbox capacity=64\n"
            + "hears dev.vexelray.codec.demo.video.Screen#opened topic=dev.vexelray.framework.core.WindowOpened by=mailbox capacity=64\n"
            + "hears dev.vexelray.codec.demo.video.Screen#probed topic=dev.vexelray.codec.demo.video.Messages.Looked by=mailbox capacity=64\n"
            + "hears dev.vexelray.codec.demo.video.Screen#seek topic=dev.vexelray.codec.demo.video.Messages.Seek by=mailbox capacity=64\n"
            + "hears dev.vexelray.codec.demo.video.Screen#toggle topic=dev.vexelray.codec.demo.video.Messages.Toggle by=mailbox capacity=64\n"
            + "sends dev.vexelray.codec.demo.video.Probe topic=dev.vexelray.codec.demo.video.Messages.Looked\n"
            + "sends dev.vexelray.codec.demo.video.Screen topic=dev.vexelray.codec.demo.video.Messages.Beat\n"
            + "sends dev.vexelray.codec.demo.video.Screen topic=dev.vexelray.codec.demo.video.Messages.Look\n"
            + "sends dev.vexelray.codec.demo.video.Screen topic=dev.vexelray.codec.demo.video.Messages.Seek\n"
            + "sends dev.vexelray.codec.demo.video.Screen topic=dev.vexelray.codec.demo.video.Messages.Toggle\n"
            + "topic dev.vexelray.codec.demo.video.Messages.Beat kind=" + (dev.vexelray.codec.demo.video.Messages.BEAT_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.codec.demo.video.Messages.BEAT_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.codec.demo.video.Messages.Look kind=" + (dev.vexelray.codec.demo.video.Messages.LOOK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.codec.demo.video.Messages.LOOK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.codec.demo.video.Messages.Looked kind=" + (dev.vexelray.codec.demo.video.Messages.LOOKED_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.codec.demo.video.Messages.LOOKED_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.codec.demo.video.Messages.Seek kind=" + (dev.vexelray.codec.demo.video.Messages.SEEK_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.codec.demo.video.Messages.SEEK_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.codec.demo.video.Messages.Toggle kind=" + (dev.vexelray.codec.demo.video.Messages.TOGGLE_TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.codec.demo.video.Messages.TOGGLE_TOPIC.keyed() ? "edge keyed\n" : "edge\n")
            + "topic dev.vexelray.framework.core.WindowOpened kind=" + (dev.vexelray.framework.core.WindowOpened.TOPIC.kind() == sibarum.atchung.Topic.Kind.STATE ? "state\n" : dev.vexelray.framework.core.WindowOpened.TOPIC.keyed() ? "edge keyed\n" : "edge\n");

    @Override
    public String busGraph() {
        return BUS_GRAPH;
    }

    @Override
    public java.util.List<sibarum.atchung.Topic<?>> topics() {
        return java.util.List.of(
                dev.vexelray.codec.demo.video.Messages.BEAT_TOPIC,
                dev.vexelray.codec.demo.video.Messages.LOOK_TOPIC,
                dev.vexelray.codec.demo.video.Messages.LOOKED_TOPIC,
                dev.vexelray.codec.demo.video.Messages.SEEK_TOPIC,
                dev.vexelray.codec.demo.video.Messages.TOGGLE_TOPIC,
                dev.vexelray.framework.core.WindowOpened.TOPIC);
    }

    @Override
    public dev.vexelray.framework.shell.Wiring again() {
        return new PlayerAppWiring();
    }

    @Override
    public java.util.List<String> answerHearers() {
        return java.util.List.of();
    }

    /** The {@code driver} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.framework.automation.Driver driver() {
        return driver;
    }

    /** The {@code screen} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.codec.demo.video.Screen screen() {
        return screen;
    }

    /** The {@code probe} this wiring built; null before its phase, or in a mode that does not build it. */
    dev.vexelray.codec.demo.video.Probe probe() {
        return probe;
    }

    @Override
    public void config(dev.vexelray.framework.shell.Shell shell) {
        probe = new dev.vexelray.codec.demo.video.Probe(shell.launch());
        if (probe != null) {
            dev.vexelray.framework.shell.Jobs.reply(shell, "dev.vexelray.codec.demo.video.Probe", dev.vexelray.codec.demo.video.Messages.LOOK_TOPIC, probe::run, dev.vexelray.codec.demo.video.Messages.LOOKED_TOPIC);
        }
    }

    @Override
    public void tree(dev.vexelray.framework.shell.Shell shell) {
        screen = new dev.vexelray.codec.demo.video.Screen(shell.gui(), shell.keymap(), shell.titleBar(), shell.timer(), shell.senders().to(dev.vexelray.codec.demo.video.Messages.LOOK_TOPIC), shell.senders().to(dev.vexelray.codec.demo.video.Messages.TOGGLE_TOPIC), shell.senders().to(dev.vexelray.codec.demo.video.Messages.SEEK_TOPIC), shell.senders().to(dev.vexelray.codec.demo.video.Messages.BEAT_TOPIC));
        if (screen != null) {
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.codec.demo.video.Screen#opened", dev.vexelray.framework.core.WindowOpened.TOPIC, screen::opened, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.codec.demo.video.Screen#probed", dev.vexelray.codec.demo.video.Messages.LOOKED_TOPIC, screen::probed, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.codec.demo.video.Screen#toggle", dev.vexelray.codec.demo.video.Messages.TOGGLE_TOPIC, screen::toggle, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.codec.demo.video.Screen#seek", dev.vexelray.codec.demo.video.Messages.SEEK_TOPIC, screen::seek, 64);
            dev.vexelray.framework.shell.Views.mailbox(shell.gui(), "dev.vexelray.codec.demo.video.Screen#beat", dev.vexelray.codec.demo.video.Messages.BEAT_TOPIC, screen::beat, 64);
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
