package dev.vexelray.framework.acceptance;

import dev.vexelray.framework.acceptance.Support.Driver;
import dev.vexelray.framework.acceptance.Support.Project;
import dev.vexelray.framework.acceptance.Support.Session;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static dev.vexelray.framework.acceptance.Support.build;
import static dev.vexelray.framework.acceptance.Support.fresh;
import static dev.vexelray.framework.acceptance.Support.generate;
import static dev.vexelray.framework.acceptance.Support.launch;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The drag witness: a slider whose drag is one flow run (vexelray-framework's {@code docs/plans/flows-first.md}, P3,
 * FFQ2), each move told on a view, measured under automation.
 *
 * <p><b>Why this shape.</b> P3's done-when is two claims only a real window can test: a drag the application follows
 * is <i>one</i> run, and its moves reach the view <i>in the tick they arrive</i>, so following a drag through a flow
 * costs no frame. The witness has nothing but the slider, the flow and the view, and the driver moves the pointer one
 * frame at a time, so each move is its own pass of the loop. The probe records every row, and each pass ends with the
 * loop's {@code frame.present} or {@code frame.update} row: a told move counts as on time when it is in the pass that
 * dispatched the pointer move it came from.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class DragWitnessTest {

    private static final String ARTIFACT = "vexel-witness-drag";
    private static final List<String> OVERLAY = List.of("Landmarks", "Ui", "Shown", "Drags", "Recipes");
    private static final int MOVES = 12;

    private static Path root;
    private static Project project;
    private static Session live;

    @BeforeAll
    static void clearTheLastRun() throws IOException {
        root = fresh("drag");
    }

    @AfterAll
    static void stopTheApplication() throws IOException {
        if (live != null) {
            live.close();
        }
    }

    @Test
    @Order(1)
    void theBuilderGeneratesAProjectWhoseDragIsAFlow() throws Exception {
        project = generate(root, ARTIFACT, "/witnesses/drag", OVERLAY);
        build(project, root.resolve("build.log"));
        String generated = Files.readString(project.wiring());
        assertTrue(generated.contains(".during(sibarum.atchung.Branch.ofRun("), "no during was written\n" + generated);
    }

    @Test
    @Order(2)
    void aDragIsOneRunAndEachMoveIsToldInThePassThatDispatchedIt() throws Exception {
        assertTrue(project != null, "nothing was built");
        Path csv = root.resolve("drag.csv");
        try (Session session = live = launch(project, root, ARTIFACT, "drag", "-Dprobe=all", "-Dprobe.format=csv",
                "-Dprobe.out=" + csv)) {
            Driver d = session.driver();
            d.firstFrame("level");
            int[] at = point(d.ok("move level"));
            d.ok("settle");
            d.ok("down " + at[0] + "," + at[1]);
            d.ok("settle");
            for (int i = 1; i <= MOVES; i++) {
                d.ok("move " + (at[0] + 8 * i) + "," + at[1]);
                d.ok("settle");
            }
            d.ok("up");
            d.ok("settle");
            String dropped = d.ok("find dropped");
            assertTrue(dropped.contains("dropped "), "the drop was not told\n" + dropped);
            Files.writeString(root.resolve("readouts.txt"), d.ok("find shown") + "\n" + dropped);
        }
        live = null;

        // Each pass of the loop ends with its frame.present or frame.update row. A move is told on time when the pass
        // it is told in is the one in which the slider published it: the pass holds a publish not yet told.
        List<String> late = new ArrayList<>();
        Set<String> runs = new HashSet<>();
        int pass = 0;
        int published = 0;
        int told = 0;
        int owed = 0;   // published in this pass, not told yet
        List<String> rows = Files.readAllLines(csv);
        for (String row : rows.subList(1, rows.size())) {
            String[] c = row.split(",", 8);
            if (c.length < 8) {
                continue;
            }
            if (c[5].equals("frame.present") || c[5].equals("frame.update")) {
                pass++;
                owed = 0;
            } else if (c[5].equals("dev.vexelray.gui.widget.Slider.Changed") && c[3].equals("main")) {
                published++;
                owed++;
            } else if (c[5].equals("drag.told")) {
                told++;
                runs.add(c[6]);
                if (owed == 0) {
                    late.add("move " + told + " (" + c[7] + ") in pass " + pass);
                } else {
                    owed--;
                }
            }
        }
        assertEquals(MOVES + 1, told, "the press and each move are told");
        assertEquals(published, told, "every value the slider published is told");
        assertEquals(1, runs.size(), "a drag is one run, whose cause every told move is in: " + runs);
        assertEquals(List.of(), late, "told in a pass after the one that published it");
    }

    private static int[] point(String reply) {
        Matcher m = Pattern.compile("(-?\\d+),(-?\\d+)").matcher(reply);
        int[] at = null;
        while (m.find()) {
            at = new int[]{Integer.parseInt(m.group(1)), Integer.parseInt(m.group(2))};
        }
        assertTrue(at != null, "no point in " + reply);
        return at;
    }
}
