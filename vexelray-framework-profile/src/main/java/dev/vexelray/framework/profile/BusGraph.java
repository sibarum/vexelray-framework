package dev.vexelray.framework.profile;

import dev.vexelray.runtime.model.Channel;
import dev.vexelray.runtime.model.Generator;
import dev.vexelray.runtime.model.Mailbox;
import dev.vexelray.runtime.model.Model;
import dev.vexelray.runtime.model.Part;
import dev.vexelray.runtime.model.Plan;
import dev.vexelray.runtime.model.Type;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * The message graph an application declares, as the Inspector's bus circuit reads it (vexelray-inspector
 * docs/bus-graph.md, version 2): the old processor's {@code Channels.text}, written from the runtime's model. A member
 * of the wiring ({@code BUS_GRAPH} and {@code busGraph()}), so a native image carries it with no resource and no
 * reflection.
 *
 * <p>Lines are sorted within each kind (parts, then hears, then sends), and each topic's kind is read from its constant
 * when the class loads, not guessed here. A payload with type arguments has no line, as before. Daemons are not in
 * version 2, and a GUI application has none.
 */
final class BusGraph {

    static final String HEADER = "# vexelray bus graph 2";
    static final String TIMER = "dev.vexelray.runtime.core.Timer";
    static final int CAPACITY = 64;

    private final Model model;
    private final Set<String> parts = new TreeSet<>();
    private final Set<String> hears = new TreeSet<>();
    private final Set<String> sends = new TreeSet<>();
    private final Map<String, Type> named = new TreeMap<>();

    private BusGraph(Model model) {
        this.model = model;
    }

    static Generator.Member member(Model model, Plan plan) {
        BusGraph g = new BusGraph(model);
        g.read(plan);
        return new Generator.Member("busGraph", g.source());
    }

    private void read(Plan plan) {
        for (Plan.Step s : plan.steps()) {
            Part p = s.part();
            switch (p) {
                case Part.Component c -> component(c, s);
                case Part.Job j -> job(j);
                default -> {
                }
            }
            String owner = p instanceof Part.Provider provider ? provider.configuration() : p.type().name();
            for (Plan.Arg a : s.args()) {
                if (a instanceof Plan.Arg.Sends sent && plain(sent.channel().payload())) {
                    if (p instanceof Part.Provider) {
                        parts.add("part sender " + owner + " lane=-");
                    }
                    sends.add("sends " + owner + " topic=" + name(sent.channel().payload()));
                }
            }
        }
    }

    private void component(Part.Component c, Plan.Step s) {
        String name = c.type().name();
        boolean timer = s.args().stream()
                .anyMatch(a -> a instanceof Plan.Arg.FromHost h && h.root().type().equals(TIMER));
        String lane = c.view() ? "gui" : c.lane().equals(Part.Component.DEFAULT_LANE) ? "logic" : c.lane();
        parts.add("part " + (c.view() ? "view " : "component ") + name + " lane=" + lane + (timer ? " timer" : ""));
        for (Mailbox m : c.mailboxes()) {
            if (plain(m.payload())) {
                hears.add("hears " + name + "#" + m.method() + " topic=" + name(m.payload()) + " by=mailbox capacity="
                        + (m.capacity() > 0 ? m.capacity() : CAPACITY)
                        + (m.keys().isEmpty() ? "" : " keys=" + String.join(",", m.keys())));
            }
        }
        for (Type heard : c.hears()) {
            if (plain(heard)) {
                hears.add("hears " + name + " topic=" + name(heard) + " by=inbox");
            }
        }
        for (Type sent : c.publishes()) {
            if (plain(sent)) {
                sends.add("sends " + name + " topic=" + name(sent));
            }
        }
    }

    private void job(Part.Job j) {
        String name = j.type().name();
        switch (j.job()) {
            case DESTINATION -> {
                parts.add("part destination " + name + " lane=own");
                if (j.request() != null && plain(j.request())) {
                    hears.add("hears " + name + " topic=" + name(j.request()) + " by=open");
                }
                if (j.connection() != null) {
                    for (Mailbox w : j.connection().writes()) {
                        if (plain(w.payload())) {
                            hears.add("hears " + name + " topic=" + name(w.payload()) + " by=write");
                        }
                    }
                }
            }
            case SOURCE -> {
                parts.add("part source " + name + " lane=own");
                if (j.request() != null && plain(j.request())) {
                    hears.add("hears " + name + " topic=" + name(j.request()) + " by=start");
                }
            }
            case JOB -> {
                parts.add("part job " + name + " lane="
                        + (j.lane().equals(Part.Job.SHARED_LANE) ? "job" : j.lane()));
                if (j.request() != null && plain(j.request())) {
                    hears.add("hears " + name + " topic=" + name(j.request()) + " by=request");
                }
            }
        }
        if (j.job() != Part.Job.Kind.JOB && j.stop() != null && plain(j.stop())) {
            hears.add("hears " + name + " topic=" + name(j.stop()) + " by=stop");
        }
        if (j.reply() != null && plain(j.reply())) {
            sends.add("sends " + name + " topic=" + name(j.reply()));
        }
    }

    private String name(Type payload) {
        named.put(payload.name(), payload);
        return payload.name();
    }

    /** A payload with no type arguments: one with them has no topic of its own to draw. */
    private static boolean plain(Type payload) {
        return payload.declared() && payload.args().isEmpty();
    }

    private String source() {
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        lines.addAll(parts);
        lines.addAll(hears);
        lines.addAll(sends);
        StringBuilder src = new StringBuilder("    /** The message graph this application declares (vexelray-inspector"
                + " docs/bus-graph.md, version 2). */\n    static final String BUS_GRAPH =");
        for (int i = 0; i < lines.size(); i++) {
            src.append(i == 0 ? "\n            " : "\n            + ").append(GuiProfile.literal(lines.get(i) + "\n"));
        }
        // A topic's kind is its constant's, read when the class loads: a channel declared in a library this
        // compilation has no source of says it all the same.
        for (Type payload : named.values()) {
            Channel channel = channelOf(payload);
            if (channel != null) {
                String c = channel.expression();
                src.append("\n            + ").append(GuiProfile.literal("topic " + payload.name() + " kind="))
                        .append(" + (").append(c).append(".kind() == sibarum.atchung.Topic.Kind.STATE ? \"state\\n\" : ")
                        .append(c).append(".keyed() ? \"edge keyed\\n\" : \"edge\\n\")");
            } else {
                src.append("\n            + ").append(GuiProfile.literal("topic " + payload.name() + " kind=?\n"));
            }
        }
        return src.append(";\n\n    @Override\n    public String busGraph() {\n        return BUS_GRAPH;\n    }\n")
                .toString();
    }

    private Channel channelOf(Type payload) {
        for (Channel c : model.channels()) {
            if (c.payload().equals(payload)) {
                return c;
            }
        }
        return null;
    }
}
