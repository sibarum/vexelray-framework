package ${packageName}.core.examples.interact;

import ${packageName}.core.examples.interact.InteractMessages.Measure;
import ${packageName}.core.examples.interact.InteractMessages.Measured;
import dev.vexelray.runtime.api.Job;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Set;

/**
 * The <i>interact</i> example's slow work: count the files under a folder and their bytes. A {@code @Job}, so it runs
 * on the offload lane and never in a frame; each row's run asks it on its own, and the rows do not wait for each other.
 * What can go wrong (a folder that is gone, or unreadable) is a field of the reply, never a throw.
 */
@Job
public final class MeasureFolder {

    /** Not counted: a build's output and a checkout's history are not what a person means by a folder's files. */
    static final Set<String> SKIPPED = Set.of(".git", "target", "target-linux", "node_modules");

    public Measured run(Measure m) {
        Count count = new Count(m.folder());
        if (!Files.isDirectory(m.folder())) {
            return new Measured(m.row(), m.folder(), 0, 0, false);
        }
        try {
            Files.walkFileTree(m.folder(), count);
        } catch (IOException | RuntimeException e) {
            return new Measured(m.row(), m.folder(), 0, 0, false);
        }
        return new Measured(m.row(), m.folder(), count.files, count.bytes, true);
    }

    /** One walk's tally. A file it cannot read is passed over, not the whole folder. */
    private static final class Count extends SimpleFileVisitor<Path> {

        private final Path root;
        int files;
        long bytes;

        Count(Path root) {
            this.root = root;
        }

        @Override
        public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
            return !dir.equals(root) && SKIPPED.contains(String.valueOf(dir.getFileName()))
                    ? FileVisitResult.SKIP_SUBTREE : FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
            if (attrs.isRegularFile()) {
                files++;
                bytes += attrs.size();
            }
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult visitFileFailed(Path file, IOException e) {
            return FileVisitResult.CONTINUE;
        }
    }
}
