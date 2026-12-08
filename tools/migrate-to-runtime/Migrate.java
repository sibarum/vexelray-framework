import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * The import rewrite that moves an application onto vexelray-runtime (docs/plans/runtime-migration.md, D11). A single
 * file, run by the JDK alone:
 *
 * <pre>java tools/migrate-to-runtime/Migrate.java [--dry-run] [--through M4] &lt;checkout&gt;...</pre>
 *
 * <p>Every {@code .java} file under each checkout, skipping {@code target}, {@code .git} and {@code .claude}, has each
 * row's fully qualified names rewritten: in imports, in static imports and where a name is spelled out in full. It is
 * idempotent: a file it rewrote has nothing left for it to find. It prints each file it changed, and each line it found
 * and could not rewrite (a wildcard import of a package a row moves classes out of), which a person settles by hand.
 *
 * <p><b>The table is data</b>, one row per move, each saying the milestone it lands in, and a run applies the rows up to
 * {@code --through} (M2's by default). M2's rows are what moved out of the framework's {@code -core} and {@code -shell}
 * when {@code Shell} became a {@code Host}. M4's are §4's: the generic annotations to {@code dev.vexelray.runtime.api},
 * and four spellings ({@link #spellings}): {@code RunMode}'s constants, {@code @View(window = ...)},
 * {@code launch.mode() ==} and a test's {@code VexelProcessor}; and the GUI's moves, gui-core's {@code Settings} and
 * {@code AppHome} to vexelray-runtime-home (D14) and gui-automation's windowless half to vexelray-runtime-automation
 * (MQ5). M3 runs them on scratch copies of every consumer and of
 * the framework (compare.sh); M4 runs them for real.
 */
public final class Migrate {

    /** One move: every class {@code names} from the package {@code from} is the package {@code to}'s now. */
    record Row(String milestone, String from, String to, Set<String> names) {
    }

    static final List<Row> TABLE = List.of(
            new Row("M2", "dev.vexelray.framework.core", "dev.vexelray.runtime.core", Set.of(
                    "Lanes", "Watchdog", "Timer", "Disposer", "Stalled", "MainThreadBeat", "WakeSource", "Launch",
                    "Ask", "Answer")),
            new Row("M2", "dev.vexelray.framework.shell", "dev.vexelray.runtime.core", Set.of(
                    "Logic", "Crew", "Inboxes", "Jobs", "Sources", "Destinations", "Senders", "Absences", "Faults",
                    "UncleanExits", "InputRecording", "Replay", "BuildInfo")),
            new Row("M2", "dev.vexelray.framework.shell", "dev.vexelray.runtime.host", Set.of(
                    "StackCheck", "Logs", "Relaunch", "BugReport")),
            new Row("M4", "dev.vexelray.framework.api", "dev.vexelray.runtime.api", Set.of(
                    "Configuration", "Provides", "Default", "ConditionalOnType", "All", "Setting", "Withers",
                    "Stability", "Component", "Subscribe", "Hears", "Publishes", "Job", "Source", "Destination",
                    "Closer", "MainThread", "View", "OnMode")),
            // D14's other half: gui-core's copies go, the applications read vexelray-runtime-home's.
            new Row("M4", "dev.vexelray.gui.core.app", "dev.vexelray.runtime.home", Set.of("Settings", "AppHome")),
            // MQ5: the automation socket's windowless half is vexelray-runtime-automation's.
            new Row("M4", "dev.vexelray.gui.automation", "dev.vexelray.runtime.automation", Set.of(
                    "AutomationServer", "BusGraph", "Capability", "Commands", "Discovery", "Hearing", "Replays",
                    "Schema", "Sockets", "Timeline")));

    /** The milestones in order, for {@code --through}. */
    static final List<String> MILESTONES = List.of("M2", "M4");

    private static final Set<String> SKIPPED = Set.of("target", ".git", ".claude", "node_modules");

    public static void main(String[] args) throws IOException {
        boolean dryRun = false;
        String through = "M2";
        List<Path> roots = new ArrayList<>();
        for (int i = 0; i < args.length; i++) {
            String a = args[i];
            if (a.equals("--dry-run")) {
                dryRun = true;
            } else if (a.equals("--through") && i + 1 < args.length && MILESTONES.contains(args[i + 1])) {
                through = args[++i];
            } else {
                roots.add(Path.of(a));
            }
        }
        if (roots.isEmpty()) {
            System.err.println("usage: java Migrate.java [--dry-run] [--through M2|M4] <checkout>...");
            System.exit(2);
        }
        int changed = 0;
        int unsettled = 0;
        for (Path root : roots) {
            for (Path file : javaFiles(root)) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                Result r = rewrite(text, through);
                for (String line : r.unsettled()) {
                    System.out.println("UNSETTLED " + file + ": " + line.strip());
                    unsettled++;
                }
                if (!r.text().equals(text)) {
                    changed++;
                    System.out.println((dryRun ? "would rewrite " : "rewrote ") + file + " (" + r.rewrites() + ")");
                    if (!dryRun) {
                        Files.writeString(file, r.text(), StandardCharsets.UTF_8);
                    }
                }
            }
        }
        System.out.println(changed + " file(s) " + (dryRun ? "to rewrite" : "rewritten") + ", " + unsettled
                + " line(s) to settle by hand");
    }

    /** What a rewrite made of one file: its text, how many names it moved, and the lines it could not settle. */
    record Result(String text, int rewrites, List<String> unsettled) {
    }

    static Result rewrite(String text, String through) {
        List<Row> rows = TABLE.stream()
                .filter(r -> MILESTONES.indexOf(r.milestone()) <= MILESTONES.indexOf(through))
                .toList();
        int rewrites = 0;
        for (Row row : rows) {
            Pattern p = Pattern.compile("\\b" + Pattern.quote(row.from()) + "\\.(" + String.join("|", row.names())
                    + ")\\b");
            Matcher m = p.matcher(text);
            StringBuilder out = new StringBuilder();
            while (m.find()) {
                m.appendReplacement(out, Matcher.quoteReplacement(row.to() + "." + m.group(1)));
                rewrites++;
            }
            m.appendTail(out);
            text = out.toString();
        }
        List<String> unsettled = new ArrayList<>();
        if (MILESTONES.indexOf(through) >= MILESTONES.indexOf("M4")) {
            Result spelled = spellings(text);
            text = spelled.text();
            rewrites += spelled.rewrites();
            unsettled.addAll(spelled.unsettled());
        }
        for (String line : text.split("\n")) {
            for (Row row : rows) {
                if (line.matches("\\s*import\\s+(static\\s+)?" + Pattern.quote(row.from()) + "\\.\\*\\s*;\\s*")) {
                    unsettled.add(line + "   <- a wildcard: its classes " + row.names() + " are " + row.to() + "'s");
                }
            }
        }
        return new Result(text, rewrites, unsettled);
    }

    private static final String IN_WINDOW = "dev.vexelray.framework.api.InWindow";
    private static final String LAUNCH = "dev.vexelray.runtime.core.Launch";

    /**
     * M4's spellings, after its rows: {@code RunMode.WINDOWED} and {@code FRAMES} are {@code Launch.SESSION} and
     * {@code FIXED}, a {@code String} (MQ2), so {@code mode() == X} is {@code mode().equals(X)}; and
     * {@code @View(window = k)} is {@code @View @InWindow(k)} (Q3). An import is added for what a rewrite names, and a
     * {@code RunMode} import goes. What is left of {@code RunMode} or of a {@code window =} is reported to settle by hand.
     */
    static Result spellings(String text) {
        int rewrites = 0;
        List<String> unsettled = new ArrayList<>();
        boolean needsLaunch = false;
        boolean needsInWindow = false;
        String qualified = "(?:dev\\.vexelray\\.framework\\.api\\.)?RunMode\\.";
        for (String[] c : new String[][] {{"WINDOWED", "SESSION"}, {"FRAMES", "FIXED"}}) {
            Matcher m = Pattern.compile("\\b" + qualified + c[0] + "\\b").matcher(text);
            StringBuilder out = new StringBuilder();
            while (m.find()) {
                m.appendReplacement(out, "Launch." + c[1]);
                rewrites++;
                needsLaunch = true;
            }
            m.appendTail(out);
            text = out.toString();
        }
        // The mode is a String now: == compares references, so it is equals.
        Matcher eq = Pattern.compile("((?:\\b\\w+(?:\\(\\))?\\.)*mode\\(\\))\\s*(==|!=)\\s*(Launch\\.(?:SESSION|FIXED))").matcher(text);
        StringBuilder out = new StringBuilder();
        while (eq.find()) {
            String call = eq.group(1) + ".equals(" + eq.group(3) + ")";
            eq.appendReplacement(out, Matcher.quoteReplacement(eq.group(2).equals("==") ? call : "!" + call));
            rewrites++;
        }
        eq.appendTail(out);
        text = out.toString();
        Matcher view = Pattern.compile(
                "@((?:dev\\.vexelray\\.runtime\\.api\\.)?View)\\(\\s*window\\s*=\\s*([^)]+?)\\s*\\)").matcher(text);
        out = new StringBuilder();
        while (view.find()) {
            boolean full = view.group(1).contains(".");
            view.appendReplacement(out, Matcher.quoteReplacement("@" + view.group(1) + " @"
                    + (full ? IN_WINDOW : "InWindow") + "(" + view.group(2) + ")"));
            rewrites++;
            needsInWindow |= !full;
        }
        view.appendTail(out);
        text = out.toString();
        // A test that runs the processor itself runs the runtime's, which finds the GUI profile on its path.
        String oldProcessor = "dev.vexelray.framework.processor.VexelProcessor";
        if (text.contains(oldProcessor)) {
            Matcher p = Pattern.compile("\\b(?:dev\\.vexelray\\.framework\\.processor\\.)?VexelProcessor\\b")
                    .matcher(text);
            out = new StringBuilder();
            while (p.find()) {
                p.appendReplacement(out, p.group().contains(".") ? "dev.vexelray.runtime.processor.RuntimeProcessor"
                        : "RuntimeProcessor");
                rewrites++;
            }
            p.appendTail(out);
            text = out.toString();
        }
        // Its import goes once nothing names it: a javadoc link left behind is reported below, and still compiles.
        String importLine = "(?m)^import\\s+dev\\.vexelray\\.framework\\.api\\.RunMode\\s*;[ \\t]*\\R";
        if (!Pattern.compile("\\bRunMode\\b").matcher(text.replaceAll(importLine, "")).find()) {
            text = text.replaceAll(importLine, "");
        }
        if (needsLaunch) {
            text = imported(text, LAUNCH);
        }
        if (needsInWindow) {
            text = imported(text, IN_WINDOW);
        }
        for (String line : text.split("\n")) {
            if (line.matches(".*\\bRunMode\\b.*") || line.matches(".*@(\\S*\\.)?View\\(.*\\bwindow\\b.*")) {
                unsettled.add(line + "   <- RunMode is Launch's String modes, and a view's window is @InWindow");
            }
        }
        return new Result(text, rewrites, unsettled);
    }

    /** {@code text} with an import of {@code name} after its last import, unless it has one or is in its package. */
    static String imported(String text, String name) {
        String pkg = name.substring(0, name.lastIndexOf('.'));
        if (Pattern.compile("(?m)^import\\s+" + Pattern.quote(name) + "\\s*;").matcher(text).find()
                || Pattern.compile("(?m)^package\\s+" + Pattern.quote(pkg) + "\\s*;").matcher(text).find()) {
            return text;
        }
        Matcher last = Pattern.compile("(?m)^import\\s+[^;]+;[ \\t]*$").matcher(text);
        int at = -1;
        while (last.find()) {
            at = last.end();
        }
        if (at >= 0) {
            return text.substring(0, at) + "\nimport " + name + ";" + text.substring(at);
        }
        Matcher pk = Pattern.compile("(?m)^package\\s+[^;]+;[ \\t]*$").matcher(text);
        return pk.find() ? text.substring(0, pk.end()) + "\n\nimport " + name + ";" + text.substring(pk.end())
                : "import " + name + ";\n" + text;
    }

    private static List<Path> javaFiles(Path root) {
        try (Stream<Path> walk = Files.walk(root)) {
            return walk.filter(f -> f.toString().endsWith(".java"))
                    .filter(f -> {
                        Path rel = root.toAbsolutePath().normalize().relativize(f.toAbsolutePath().normalize());
                        // The framework's own M0 baseline is the record of what was generated before: never rewritten.
                        if (rel.toString().replace('\\', '/').contains("migration/baseline/")) {
                            return false;
                        }
                        for (Path part : rel) {
                            String p = part.toString();
                            // target, and target-linux beside it: what a build wrote, rewritten by the next one.
                            if (SKIPPED.contains(p) || p.startsWith("target")) {
                                return false;
                            }
                        }
                        return true;
                    })
                    .sorted()
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
