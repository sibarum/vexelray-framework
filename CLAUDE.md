# Working in this repo

`vexelray-framework` is a Spring-Boot-shaped application framework for the VexelRay stack: compile-time
DI, typed configuration, and a frame-aware lifecycle for GraalVM native-image desktop applications.
[README.md](README.md) is the tour; [docs/architecture.md](docs/architecture.md) is the deep version and
the decision record. [docs/v1.md](docs/v1.md) defines the bar for v1 (no major refactor of an application afterwards), and [docs/TODO.md](docs/TODO.md) is what is known about and not done, split by whether it blocks that bar, which is
where anything you notice and do not fix belongs.

It sits at the **top** of a stack of sibling checkouts under `C:\Users\User\Documents\GitHub\`. As in
`vexelray-gui`, most of what is confusing is not in this repo.

## The siblings

All of these are the author's own code and are **modifiable**. `sibarum.*` reads like a third-party
groupId but is theirs. A cross-repo change needs the dependency `mvn install`ed to the local `.m2`
before this repo sees it.

| Repo | What it holds |
| --- | --- |
| **vexelray-runtime** | **Underneath this framework since M4** ([runtime-migration.md](docs/plans/runtime-migration.md)): the generic vocabulary (`@Component`, `@Configuration`, `@Provides`, `@Subscribe`, `@View`, `@Setting`, … in `dev.vexelray.runtime.api`), `Host` (which `Shell` extends), lanes, jobs, sources and destinations, the watchdog, `Settings` and `AppHome` (`-home`), the automation socket's generic half (`-automation`), and the annotation processor itself. This framework is its **GUI profile**. Read its `README.md` and `docs/copied.md` |
| **vexelray-gui** | What this framework wires: `Gui`, `GuiApp` (the frame loop), `WindowMemory`, and the GUI's automation verbs. Read its `CLAUDE.md` first — its constraints are this framework's requirements |
| **vexelray** | The engine: Vulkan runtime, `Canvas`, MSDF text, windowing |
| **tactroller** | Input. **Every** device event flows through it; there is no side channel |
| **atchung** | The typed bus. Also `elektroq` — **the house precedent for this repo's mechanism**: annotate a record, a processor emits code, native-image needs no `reflect-config.json` |
| **kronometer** | Timing and animation, wrapped as `vexelray-gui-krono` |
| **mainframe** | A terminal over ConPTY. **Rebuilt from the template in October 2026**, so treat it like any other generated application; its `docs/framework-notes.md` is where a gap found while building it gets written down. Its old `mainframe-template` (the typed shell and its `new vexel-desktop` builder) is gone, archived at the tag `archive/pre-v1`: a project is generated with `vexelray-framework-template`'s `Generate` ([getting-started.md](docs/getting-started.md) §3). **Read the template's `files/EditorMessages.java` (and the other `…Messages`, one per feature), `files/Editor.java`, `files/View.java` and `files/Recipes.java`**: they are what a correct application looks like, a `-core` controller and a `-gui` view talking by messages (there is no `Wiring.java` to read: the processor writes it) |
| **calculator-vexel-demo** | **Rebuilt from the template in October 2026**: a calculator and plotter over `cott-engine`, written fresh rather than restored. Treat it like any other generated application. Its `docs/framework-notes.md` is where a gap found while building it gets written down. The old hand-wired calculator is gone, and its findings are in [architecture.md](docs/architecture.md) |
| **text-editor-vexel-demo** | **Rebuilt from the template in October 2026**: a tabbed editor with a file navigator, written fresh rather than restored (the grammars and highlighting tables came over from the old one's history). Treat it like any other generated application. Its `docs/framework-notes.md` is where a gap found while building it gets written down — FN-20 started [units.md](docs/units.md). What the *old*, hand-wired editor found is in [architecture.md](docs/architecture.md)'s *what porting the text editor found* |
| **vexelray-scheduler** | A home-visit schedule that explains itself, generated from the template in October 2026 (the app is the `vexelray-scheduler-app` module). **The precedent for motion**: it keeps its nodes and changes them, and its `docs/framework-notes.md` FN-1 to FN-7 are the motion gaps it worked around |
| **vexelray-designer** | No longer tracked. Still on disk, still a `Wiring`, and useful to read — but it is not the reference for anything and nothing here should be shaped to keep it compiling |

## Where the design comes from

Nearly every decision here is a constraint that already existed in the stack as prose. When adding a
feature, find the comment it derives from — if there isn't one, be suspicious that the feature is
invented rather than needed. The load-bearing ones:

- **`Phase`** — construction-order constraints from `mainframe-template`'s scaffold comments (theme
  before widgets, clock before widgets, handle only after the window). That template is archived at the tag
  `archive/pre-v1`; `Phase.java`'s javadoc is where the constraints are written now.
- **`MainThread`** — `vexelray-gui/CLAUDE.md`, under *constraints that are not visible in the code*:
  "Vulkan, the window and present stay on the main thread."
- **`FrameStage`** — the `pump / tick / poll` order, and the documented reason for it.
- **`DeadlineSource` / `WakeSource`** — the hand-written `pacing` expression and the two `onWork`
  calls, whose omission is a parked loop rather than an exception.
- **`CONFIG` phase** — the "two `Settings` instances would fight" comment, which appears in two repos.

## Constraints on this repo specifically

- **`-api` takes the JDK and `vexelray-runtime-api` only, and `-core` takes the JDK, `atchung-core` and
  `vexelray-runtime-core`, and logs nothing itself** (D7 in [runtime-migration.md](docs/plans/runtime-migration.md)).
  Not for portability — it is where the dependency edges fall, and it is what makes the container testable with no
  GPU. The bus is JDK-only itself, and `-core` takes it (ruled 2026-10-28) because `Timer` names a `Topic`
  and an application's own `-core` module, which cannot reach `-shell`, has to be able to take one; the runtime's
  `-api` and `-core` are JDK and atchung only, which its architecture guard enforces. A graphics import in either is
  a layering break, not a convenience. Vulkan-aware code goes in `-shell`.
- **The processor is the runtime's; what is the window's is the profile.** `vexelray-framework-processor` has no code:
  it is `vexelray-runtime-processor` plus `vexelray-framework-profile` (`GuiProfile`), under the name applications put
  on their `annotationProcessorPaths`. A rule about generic parts (lanes, colour, channels, deliveries) belongs in the
  runtime; a rule about the window, views, draws, widgets or the `Shell` belongs in the profile, which names `-shell`
  and `-api` by string so it stays off their path. Its cases are `-shell`'s tests (`GuiProfileTest`, `GuiRulesTest`).
- **Nothing reflects.** No `Class.forName`, no `MethodHandles` on the startup path, no runtime
  annotation reads. Retention is `CLASS`, deliberately, and `package-info.java` in `-api` explains why
  it is neither `RUNTIME` nor `SOURCE`.
- **No allocation in `FrameHooks.run` or `Pacing.nanosUntilNextFrame`.** These are the only framework
  code inside the frame budget. No iterators, no boxing, no lambdas created per call. **They do not log
  either**, at any level: a disabled call is still a branch on the hot path. Use `Probe` there.
- **Log through `sibarum.probe.Log`, and keep stdout for protocol.** No `System.err.println` for a
  diagnostic, and no `System.out` at all except a line another program parses (`automation: localhost:<port>`).
  `-api` and `-core` take no logger, so they do not log; it starts at `-shell`. The model, the levels, the
  mode-dependent defaults and where the file goes are in `../atchung/docs/logging.md`. The framework configures
  it for every application (`Logs.start`); an application never calls `Logging.configure` itself.
- **A compile error beats a startup error beats a runtime error**, in that order, always. The whole
  reason the mechanism is a processor is to move failures leftward.
- **Follow `vexelray-gui`'s style rules** — they apply here too. No sealed `switch`, no throwing
  `default`; invert to a method or a sink.

## Building

`-api`, `-core`, `-profile`, `-processor` and `-template` need only `vexelray-runtime` (and `atchung`) installed; a
bare `mvn test` goes on to `-shell` and stops there without the GUI's siblings:

```bash
mvn test -pl vexelray-framework-api,vexelray-framework-core,vexelray-framework-profile,vexelray-framework-processor,vexelray-framework-template
```

The siblings, in dependency order, cloned beside this repo if missing (it also builds `imagelib-wrapper`'s native
library for the host OS, which needs a Rust toolchain). After changing a sibling, `--from <repo>` reinstalls it and
everything after it:

```bash
./bootstrap.sh
```

`bootstrap.sh` is the one place the order is written. Every guide points at it; keep it that way rather than
copying the list into another document.

The acceptance loop, with the siblings installed: generate a project from the builder, build it, and drive
it through its automation socket. It opens a real window for a few seconds; the logs, the generated tree and
a screenshot land in `vexelray-framework-acceptance/target/acceptance/generated`. The same run drives the
component witness (W2) into `.../acceptance/components`; see `docs/architecture.md`, *what the component
witness found*.

```bash
mvn clean install -Pacceptance
```
