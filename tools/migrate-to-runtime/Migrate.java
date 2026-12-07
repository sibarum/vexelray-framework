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
 * <pre>java tools/migrate-to-runtime/Migrate.java [--dry-run] &lt;checkout&gt;...</pre>
 *
 * <p>Every {@code .java} file under each checkout, skipping {@code target}, {@code .git} and {@code .claude}, has each
 * row's fully qualified names rewritten: in imports, in static imports and where a name is spelled out in full. It is
 * idempotent: a file it rewrote has nothing left for it to find. It prints each file it changed, and each line it found
 * and could not rewrite (a wildcard import of a package a row moves classes out of), which a person settles by hand.
 *
 * <p><b>The table is data</b>, one row per move, each saying the milestone it lands in. M2's rows are what moved out of
 * the framework's {@code -core} and {@code -shell} when {@code Shell} became a {@code Host}; M3 adds §4's rows (the
 * generic annotations, {@code RunMode}, {@code @View(window)}) before it runs on scratch copies of every consumer.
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
                    "StackCheck", "Logs", "Relaunch", "BugReport")));

    private static final Set<String> SKIPPED = Set.of("target", ".git", ".claude", "node_modules");

    public static void main(String[] args) throws IOException {
        boolean dryRun = false;
        List<Path> roots = new ArrayList<>();
        for (String a : args) {
            if (a.equals("--dry-run")) {
                dryRun = true;
            } else {
                roots.add(Path.of(a));
            }
        }
        if (roots.isEmpty()) {
            System.err.println("usage: java Migrate.java [--dry-run] <checkout>...");
            System.exit(2);
        }
        int changed = 0;
        int unsettled = 0;
        for (Path root : roots) {
            for (Path file : javaFiles(root)) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                Result r = rewrite(text);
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

    static Result rewrite(String text) {
        int rewrites = 0;
        for (Row row : TABLE) {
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
        for (String line : text.split("\n")) {
            for (Row row : TABLE) {
                if (line.matches("\\s*import\\s+(static\\s+)?" + Pattern.quote(row.from()) + "\\.\\*\\s*;\\s*")) {
                    unsettled.add(line + "   <- a wildcard: its classes " + row.names() + " are " + row.to() + "'s");
                }
            }
        }
        return new Result(text, rewrites, unsettled);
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
