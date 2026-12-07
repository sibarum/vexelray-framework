# The runtime migration's baseline

What `vexelray-framework-processor` wrote for every consumer before the framework moved onto `vexelray-runtime`
([runtime-migration.md](../../docs/plans/runtime-migration.md), M0). M3 compiles the same consumers with the runtime's
processor and the GUI profile, captures them the same way, and compares: every difference is either in the plan's §4
list, a bug fixed in the runtime or the profile, or a bug fixed in the application. M6 deletes this folder; the tag
`archive/pre-runtime` keeps the processor that wrote it.

- `MANIFEST.tsv`: each consumer's commit, whether its tree was clean, the framework commit, and the file count.
- `<repo>/<module>/main/` and `.../test/`: each `*Wiring.java` (the bus graph is its `BUS_GRAPH` constant), each
  `*Withers.java`, and the `META-INF/native-image/dev.vexelray.framework.generated/` resources a wiring registers.

Written by [`tools/migrate-to-runtime/capture.sh`](../../tools/migrate-to-runtime/capture.sh); run it with `--out <dir>`
to capture somewhere else for a comparison.
