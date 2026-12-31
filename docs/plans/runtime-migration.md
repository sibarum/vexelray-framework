# Moving `vexelray-framework` onto `vexelray-runtime`

Status: **drafted 2026-12-05 and ruled: MQ1 (blocks v1), MQ2 (`session`/`fixed`) and MQ3 (the close round stays the
GUI's) the same day, MQ4 (every consumer on 0.2.x and `develop`) on 2026-12-06. M0 done 2026-12-06 (§5); M1's runtime gaps and its operational half's runtime side done the same day; MQ5's runtime side done the same day; gui-automation's rebuild on it moved to M4 on 2026-12-07, so M1 is done. M2 done the same day (§5); M3 done 2026-12-08 (§5); M4, M5 and M6 done the same day (§5), so the migration is done, with D1's stages still carried (M4 says why). D16 ruled out the same day, and gui-core's side of D14 moved to M4. §2's operational half (D12–D17) added the same day, and MQ5 (automation's generic half is the runtime's) ruled
yes.** This is the plan `vexelray-runtime`'s
[clean-slate.md](https://github.com/sibarum/vexelray-runtime/blob/develop/docs/plans/clean-slate.md) §4.2 left for later, *"once R2's API is ruled
and R4 has shown daemons work"*. Both are true now: R2 was ruled on 2026-11-28, and R0 to R5 are built. All of it is
built now (M0–M6, §5). §7 lists what the author is asked to rule, one question at a time; every other choice is made here, with its
reason, and can be argued with where the reason is weak.

**What it does.** The framework becomes the runtime's GUI profile, as clean-slate §3.2 drew it. Every generic
annotation, every type with no GUI in it and the processor's generic ~5.5k lines come from `vexelray-runtime`. What
stays here is what only a window has: `@VexelApp`, `@Draw`, the frame and its pacing, the window messages, `Shell` as
the host that gives the main thread to the window, and the GUI's own checks.

**What it does not do.** It adds no feature. No application gets a daemon, a binding or a spawn from this plan; those
were already open to a headless runtime and become open to a windowed one as a side effect. Where the runtime already
behaves differently from the framework, this plan names each difference (§4) rather than discovering it in a
consumer.

## 1. Where the two stand (2026-12-05)

| | `vexelray-framework` | `vexelray-runtime` |
|---|---|---|
| Version | `0.2.1-SNAPSHOT` | `0.1.0-SNAPSHOT` |
| Size of what moves | `-api` 25 files / 1.4k lines, `-core` 26 / 2.6k, `-shell` 58 / 11.1k, `-processor` 17 / 7.2k | R0–R5 built, R6a in progress as the knowledge engine's slice R |
| Copies | | `docs/copied.md`: `-api`, `-core` and `-shell` from `3aded73` (2026-11-17), the processor's rules from `65fb61e` (2026-11-21) |

**Drift since the copies is small.** Thirteen commits touched the four modules after `3aded73`, changing eleven files
by 172 lines:

- `Timer`: *a closed timer drops what it is asked, rather than faulting a lane still delivering* (`65fb61e`). The
  runtime's `Timer` was copied before it. Port it.
- `@VexelApp(startsHidden)`, `Window`, `VexelApplication`, `Wiring.startsHidden()`, `Declarations`, `Generator`
  (`31cb143`). GUI, so it stays; the GUI profile has to write `startsHidden()` (§3, D3).
- `ReplayTest`'s extra tick on a loaded machine (`359f95f`). The runtime's replay test has no counterpart; nothing to
  port.

M0 confirms this with the diff itself, not this list.

## 2. The target

Clean-slate §3.2's table, filled in with what reading both trees found:

| Module | After |
|---|---|
| `vexelray-framework-api` | `@VexelApp`, `@Draw`, `@BeforeFrame`, `FrameStage`, and `@InWindow` (new: Q3's ruling, `@View.window()` moved out). JDK-only, and now depends on `vexelray-runtime-api` for `@Stability` |
| `vexelray-framework-core` | `FrameHooks`, `Pacing`, `DeadlineSource`, the window and desktop messages (`WindowCommand`, `WindowOpened`, `WindowClosed`, `WindowFullScreen`, `Modifiers`, `ThemeShifted`, `PickFile`/`Picked`, `Open`/`Opened`), `CloseRequested`/`CloseAnswer` (Q5, §7), and `Phase`. Depends on `vexelray-runtime-core` |
| `vexelray-framework-shell` | `Shell extends Host`, `VexelApplication`, `Views`, the GUI's `Wiring extends dev.vexelray.runtime.core.Wiring`, `AppInfo` as the window's facts only. Everything with no GUI import is deleted in favour of the runtime's (`Logic`, `Crew`, `Inboxes`, `Jobs`, `Sources`, `Destinations`, `Senders`, `Absences`, `Faults`, `UncleanExits`, the generic halves of `Stalls` and `Closes`) |
| `vexelray-framework-profile` (new) | `GuiProfile implements Profile`: today's `Framework` table as its roots, hand-backs and refusals; `SpiBoundary`, `TechniqueCalls` and `StepCheck`'s draw and display-function rules as its `checks()`; `Channels`' widget package and close hearers as its `rules()`; `Shareable`'s GUI types as `trustedValues()`; the members only a GUI wiring has (D3). Processor path only |
| `vexelray-framework-processor` | **Kept as an artifact**, holding no code: a dependency on `vexelray-runtime-processor` and `vexelray-framework-profile`, so every application's `<annotationProcessorPaths>` is unchanged |
| `vexelray-framework-automation`, `-highlight`, `-template`, `-acceptance`, `vexelray-bom` | Unchanged in role. Their imports follow §3 |

Moving to the runtime's types: `Lanes`, `Watchdog`, `Timer`, `Disposer`, `Stalled`, `MainThreadBeat`, `WakeSource`,
`Launch`, `Ask` and `Answer` (from `-core`), and the generic annotations (from `-api`), each as the runtime's own
class, with no copy left behind here.

### Decisions this section makes

- **D1. `Shell` becomes `final class Shell extends Host`.** `Host` was written to keep `Shell`'s accessor names
  (`bus()`, `timer()`, `senders()`, `disposer()`, `setting(k, def)`, `inbox(...)`, `jobLane()`) so the runtime's
  static doors (`Inboxes`, `Jobs`, `Sources`, `Destinations`) take a `Shell` unchanged (copied.md, *Rewrites applied
  to every copy*). `Shell` keeps its GUI accessors and its `phase()`, and fires the GUI's stages through
  `Host.stages()`. **Why:** the alternative, a `Shell` that holds a `Host`, makes every door call an adapter, and
  clean-slate §2.8 rules that hosts extend `Host` so a runtime fix reaches every kind of executable.
- **D2. The GUI's `Wiring` extends the runtime's.** It inherits `info()`, `build()`, `busGraph()`, `topics()`,
  `again()`, `runtime(name)`, `settingKeys()`, which the runtime's generator already writes, and adds the six
  `Shell`-taking phase methods (`config` to `attach`). The runtime's `config(Host)` and `run(Host)` are inherited and
  never called by `Shell`. `info()` answers a `RuntimeInfo` (name, former names, setting keys); the window's facts
  (title, size, icon, starts hidden) move to `AppInfo`, which the GUI's `Wiring` answers from a generated `app()`.
  **Why:** `RuntimeInfo` is a record and can't be extended, and the window's facts are the profile's.
- **D6. `Phase` stays as an enum in `-core`**, since `Shell.phase()` answers it at run time and an application may
  ask it. `GuiProfile.phases()` is its constants' names, lower case, and the profile's table test holds the two equal.
- **D7. `-core`'s dependency rule is reworded, not broken.** `FrameHooks` names `Lanes`, which becomes the runtime's,
  so `-core` takes `vexelray-runtime-core` and with it `atchung-probe`. The rule (`CLAUDE.md`: *"-core takes nothing
  but the JDK and atchung-core"*) becomes *"-core takes the JDK, `atchung-core` and `vexelray-runtime-core`, and
  logs nothing itself"*. **Why it is safe:** the rule's reason is where the dependency edges fall and testing with no
  GPU, and both still hold; `vexelray-runtime-core` is JDK and atchung only, which its architecture guard enforces.

### The operational half (added 2026-12-06)

The table above moves the container: annotations, lanes, the bus's doors, the processor. Under it, `-shell` holds a
second layer that is just as generic, the run's own machinery: logging, the settings file, replay, liveness, restart,
the bug report. A headless runtime needs every one of these and has none of them today. Found by reading every
`-shell` class's imports and javadoc against the runtime's tree; each decision below was then checked against the
class's body for what it names of the GUI.

- **D12. `StackCheck` and `BuildInfo` are deleted here; the runtime's are used.** Both are already in the runtime:
  `StackCheck` in `-host` (7 of 265 lines differ), `BuildInfo` in `-core`, which departed on purpose
  (`frameworkIssues()` and `FRAMEWORK` became `issuesOf(part)`, and `RUNTIME` was added). §2's delete list missed
  them. `About` reads `issuesOf("vexelray-framework")` in place of `frameworkIssues()`. M2.
- **D13. The runtime's host sets up logging.** `Logs.start` (mode defaults, `--log`, where the file goes) runs for
  every windowed application, and nothing runs it for a headless one: the runtime never calls `Logging.configure`.
  So the stack's promise that every application is configured at the edge (`../atchung/docs/logging.md`) holds for
  half of it. `Logs` moves to `vexelray-runtime-host` and runs from `Host`'s start, taking `RuntimeInfo` where it took
  `AppInfo` (it reads only the name). Its folder comes from `AppHome` (D14); what it takes from `NativePlatform` is
  checked at M1, and goes to the host if it is more than the folder. M1 in the runtime, M2 here.
- **D14. The settings file and the application's folder move to the runtime, in a JDK-only artifact.** `Settings`
  and `AppHome` are in `vexelray-gui-core` and import nothing but the JDK and gui-core's `@Stability`. Two things
  follow from where they are. The runtime's `Host.stored` is a hook no host overrides, so a headless runtime has no
  settings file, though `@Setting`'s javadoc names `$HOME/.{appName}/settings.properties`. And an application's
  `-core` takes a GUI artifact to read one: `Pix`, `mainframe`, `phasearray`, the text editor, `vex-4mat`, `maistro`,
  the fluid demo and `vexplore` import them from a `-core` module (about 50 files, and the template's `files/`).
  **Where:** a new `vexelray-runtime-home`, JDK only, holding `Settings` and `AppHome` as they are. `HeadlessHost`
  overrides `stored` with it, and `vexelray-gui-core` takes it in place of its own copies (the bootstrap order already
  builds `vexelray-runtime` before `vexelray-gui`). **Why its own artifact and not `-core`:** gui-core then takes a
  JDK-only jar, not the runtime's lanes and bus, so no new edge reaches the GUI. **The cost:** a package move for
  every application that names them. The tool's table (D11) takes the row, and it is the same kind of import
  rewrite §4 already asks for. M1 in the runtime; `vexelray-gui-core` and the applications at M4, together (the author,
  2026-12-06): gui-core's copies go when the applications' imports are rewritten, so no application builds against
  two `Settings` in between.
- **D15. Replay and its recording move to the runtime.** `InputRecording` names nothing of the GUI. `Replay` builds
  the application again on a shell of its own and runs its logic tick by tick, which is `Wiring.again()` (already the
  runtime's) on a `Host`, with the runtime's lifecycle stages where it calls `Phase.CONFIG` and `Phase.MODEL`. What it
  compares is the logic's sends, which a headless runtime has the same. Its *"widget writes"* wording is the
  framework's ROADMAP's and becomes *"the same sends"*. The `replay` command stays on the GUI's automation socket
  until MQ5. M1, M2.
- **D16. `LivenessPolicy` splits along the line it already draws. Ruled out** (the author, 2026-12-06): the policy
  stays the GUI's whole, a guard of what a person sees, and a headless runtime keeps reporting a stall and running.
  What was proposed: Its own javadoc tells a lane's stall apart from
  the main thread's. The lane half (`stallThreshold`, `onStall`, `Context` with exit and restart, `exitGrace`) is the
  runtime's: a stalled daemon needs a policy as much as a stalled component. It is handed back by either profile. The
  main-thread half (`onMainThreadStall`, `MainThreadContext`, the close gate an exit goes through) stays here, as the
  GUI profile's hand-back extending the runtime's. No consumer provides a `LivenessPolicy`, so the split changes no
  application. M1, M2.
- **D17. `Relaunch` and `BugReport` move to the runtime's host; what asks for them stays.** `Relaunch` is a value
  saying how this process was started. R6a restarts a native shard, so a headless runtime needs it too. `BugReport`
  writes the zip (the system, the logs, the runs that did not close, everything scrubbed) and names nothing of the
  GUI. `Shell#restart`, `BugReportPrompt` and `About` stay here, and use them. M1, M2.

**Stays, checked:** `Heard` is `Frames`' (the headless GUI test runner), `HookFailures` reports frame hooks, and
`Apps` and `Links` are the desktop suite's (an installed application, a target handed to the desktop).

## 3. What the runtime needs first (in `vexelray-runtime`, additive)

The runtime's generator says what it leaves for the GUI profile: *"the window, the build bill, the bus graph text,
close hearers, answer hearers, the icon, views, draws"* (`Generator.java`, line 4). Some of that is written since
(build, topics, again; not the bus graph text, found at MQ5). The rest needs the SPI to give a profile a way in. Each item below is additive to
the runtime's API, lands with a test there, and is shown first with a made-up profile in `-testing`, as `Lifecycle`'s
extra stages were.

- **D3. A profile adds members to the wiring.** `Profile.members(Plan plan, Entry entry)`, default empty, returns the
  source of extra methods. The GUI's are `app()` (D2), `computeQueue()`, `closeHearers()`, `icon()` and
  `startsHidden()`. **Why a hook and not more fields on `Generator.Target`:** each is a fact about the plan that only
  the GUI has a word for, and the list grew by one (`startsHidden`, 2026-11-20) while the runtime was being written.
- **D4. The model's entry carries its annotation's other members.** Today the reader takes `name`, `formerNames`
  and `starters` from any entry. `title`, `width`, `height`, `icon` and `startsHidden` are `@VexelApp`'s, so the entry
  gets a map of member name to its value's source text, filled by the front end, read by `members` (D3). The icon's
  existence on the class path stays a javac check (`Check`), as `Declarations` does it today.
- **D5. The generator writes views.** It refuses a `@View` today because no profile drives one. It writes a view's
  construction at `ViewDriver.floorPhase()` and its mailboxes through `ViewDriver.drainer()`, as the framework's
  `Generator` writes them through `Views`. The headless profile keeps `ViewDriver.NONE`, so a `@View` there is still
  refused by name.
- **D8. Draws.** `@Draw` is the GUI profile's annotation (`Profile.annotations()`). The model has no draw, so a draw's
  registration is written by `members` (D3) from what the profile's `Check` read, and its body rules (no allocation,
  no log, no bus) are that `Check`. **Why not a model element:** a draw has no meaning outside a frame, and Pontif's
  front end would never build one.
- **D9. `BodyCheck`'s reader is opened to profile checks.** `StepCheck`'s draw and display-function rules ride on the
  same reader (`EFFECTS`, `PACKAGES`, `Body`, `effectOf`) that `BodyCheck` now holds. It becomes a public class in
  `-processor`'s exported package, so the GUI's checks reuse it rather than copy it.
- **D10. Answer hearers are generic.** `Ask` and `Answer` are the runtime's (clean-slate §1.2), so `answerHearers()`
  moves to the runtime's `Wiring` and generator. Close hearers stay the GUI's until Q5 (§7, MQ3).

## 4. What changes for an application

**Mostly imports.** clean-slate §4.2 asked for *"where R2 kept an annotation's meaning, the consumer change is an
import rewrite"*. This is the table:

| Today | After |
|---|---|
| `dev.vexelray.framework.api.{Configuration, Provides, Default, ConditionalOnType, All, Setting, Withers, Stability, Component, Subscribe, Hears, Publishes, Job, Source, Destination, Closer, MainThread, View, OnMode}` | `dev.vexelray.runtime.api.*`, same simple names |
| `dev.vexelray.framework.api.{VexelApp, Draw, BeforeFrame, FrameStage}` | unchanged |
| `dev.vexelray.framework.core.{Lanes, Timer, Watchdog, Disposer, Stalled, MainThreadBeat, WakeSource, Launch, Ask, Answer}` | `dev.vexelray.runtime.core.*` |
| `@View(window = "tools")` | `@View @InWindow("tools")` |
| `RunMode.WINDOWED`, `RunMode.FRAMES`; `@OnMode(RunMode.X)`; `launch.mode() == RunMode.X` | `Launch.SESSION`, `Launch.FIXED` (MQ2, ruled); `@OnMode(Launch.SESSION)`; `launch.mode().equals(Launch.SESSION)` |
| `dev.vexelray.gui.core.app.{Settings, AppHome}` | `dev.vexelray.runtime.home.*` (D14), from `vexelray-runtime-home` |
| `Shell` | unchanged, and now a `Host` |

**Where the meaning differs**, each a diff the golden comparison (M3) is allowed to show, or a compile error it is
expected to find. Each was a decision when the runtime made it (copied.md); here it is listed by what an application
sees:

1. **Construction order can change.** The runtime's reader takes parts and configurations in name order, where the
   framework's took javac's round order (clean-slate §4.0). A tie between two parts that take nothing from each
   other can build in another order. Under v1.md that is a breaking change (*"which phase a part is built in"*), so
   M3 lists every consumer whose order moved and checks that nothing observed it.
2. **A state written from two threads is refused when unkeyed** (R4, 2026-11-30). Two components on different lanes
   writing one unkeyed state topic compiled yesterday; it holds whichever got there last, which is a real bug. It is
   fixed in the application, not allowed.
3. **`returnsAnInterface` is gone** (the author, 2026-11-29): a `@Provides` may return a record or a concrete class.
   Only relaxes.
4. **`Launch.mode()` is a `String`**, with `--mode=<name>` reserved for a profile's other modes.
5. **The logic tick flushes bindings after each tick.** A tick with no bindings owed runs as before, and no
   application has bindings, so no difference shows; listed so M3 does not have to wonder.
6. **New capability, no obligation:** `@Daemon`, `@Started`/`@Stopping`/`@Stopped`, `@Job(lane)`, `@Spawn`, `Owned`
   and `Live`. None is used by the migration.

**D11. A tool does the rewrite, not hands.** `tools/migrate-to-runtime/Migrate.java`, a single-file Java program run
with `java Migrate.java <checkout>`: the table above as data, applied to imports, fully qualified names and the three
spellings (`RunMode`, `window =`, `launch.mode() ==`), idempotent, and printing every line it found and could not
rewrite. **Why not OpenRewrite:** it would be the stack's first build-time dependency for a one-off, and the table is
twenty rows. **Why a tool at all:** M3 runs it on copies of every consumer before any consumer changes, and the
template's `files/` go through it too.

## 5. Milestones

Each is green before the next starts, and each ends with a commit on `develop` in every repository it touched.

**M0. Baseline.** With the framework as it is today:

- Bring `pontif-framework`, `phasearray` and `vex-4mat` from 0.2.0 to 0.2.1 (MQ4), so the baseline is one framework.
- Build every consumer (§6) and copy each generated `*Wiring.java` and its bus graph into
  `vexelray-framework/migration/baseline/<repo>/<module>/`, committed, with the framework and consumer commits each
  came from. `tools/migrate-to-runtime/capture.sh` does it and is kept for M3.
- Diff each copied file forward from its copy commit (`3aded73`, `65fb61e`) and port what changed into the runtime
  (§1). `copied.md` records the new source commit.
- Tag `vexelray-framework` `archive/pre-runtime`, so the old processor can be rebuilt for comparison at any point.

**M0 done (2026-12-06).** What it found, beyond the list above:

- **The bumps.** `vex-4mat` (`172fd57`) and `phasearray` (`0a59bdc`) moved their whole stack to the BOM's versions,
  framework, GUI, engine, tactroller and codec, since 0.2.1 needs the stack it was built with; `pontif-framework`'s
  `pontif-host` (`d19ff9cc`) moved the framework and atchung. Each passes `mvn verify` on them (84, 346 and 17
  tests). `vex-4mat` has no remote either, as `phasearray` has none.
- **The baseline**: 35 files across 16 rows of `MANIFEST.tsv`, from the framework at `5bbb48e`. Two captures of the
  same commits are the same files, once each wiring's build-bill time is written `<built>` (the tool does it).
  M3 should expect each bill's module commits to differ too, since the framework's will have moved.
- **One more consumer:** `vexelray-codec/demos/video-player`, an application outside codec's reactor that §6 did
  not list; the tool captures it on its own. `vexelray-codec` itself writes no wiring (its `ImageStarter` is a
  starter), and nor does `vexelray-game-engine`, which takes `-api` only.
- **`pontif-framework` is captured as `pontif-host` alone.** Its full reactor does not compile today, for a reason of
  its own (`pontif-playground`'s `App` calls a `requiresModule` that moved into `pontif-tooling`'s `PontifProblems`).
  `pontif-host` writes nothing either: its wiring is hand-written, and its 17 tests passing are its baseline for M2.
- **Three consumers were captured with uncommitted changes.** `vexelray-scheduler` and `vexplore`: their builds
  rewrite `THIRD-PARTY-NOTICES.txt`, nothing else. `vexelray-maistro`: work in progress in its tree (four changed
  files, five new, around git tools), changing while it was captured. Its wiring was the same in both captures but
  for the tree's stamp. Recapture it once that work is committed: `capture.sh --no-install vexelray-maistro`.
- **The drift** was §1's list and one more, `918b92b`'s exemption in `Declarations`, which belongs to the
  `returnsAnInterface` rule the runtime does not have. One fix to port: `Timer`'s (runtime `24b1a81`). `copied.md`
  says what was compared and why the rest stays.

**M1. The runtime's gaps** (§3, D3–D5 and D8–D10), in `vexelray-runtime`, each with its test, and a made-up profile in
`-testing` that writes a member, drives a view and adds a body check. Then the operational half (§2, D13–D17), each
shown working on `Headless` first: the acceptance runtime logs to its file, reads a stored setting, replays a run, and
writes a bug report. Last,
automation's generic half (MQ5) moves to `vexelray-runtime-automation`, and `ottermate` drives the acceptance
runtime headless (`replay`, the log level, the bus, a clean shutdown) before `vexelray-gui-automation` is rebuilt on
it and drives a window as before.

**M1's runtime gaps done (2026-12-06)**, in `vexelray-runtime` on `develop`: D10 (9f45f38), D3–D5 (f288769), D8 and
D9 (986ed40), with `-testing`'s `KioskProfile` (a member, a view, `@Paint`) and the processor tests' `PaintingKiosk`
(its check and registration). Where it differs from §3:

- **D8**: a draw is registered by `Profile.after(plan, entry)`, statements written after a part's own construction
  with `{field}` for its field, not by `members`: a member is a method of the wiring, and cannot run once the view is
  built. A profile's `Check`s run once, over every round so far, when the profile is known (every loaded profile's
  for a library); `annotations()` met under another profile are an error at each use.
- **D9**: a check reads a body through `BodyCheck.watch(env, watcher)` with its own `Rules`, and `Frame` for a body
  run in every frame. It finds a method by name when the class is analyzed, since javac enters a round's classes
  afresh and the elements a round gave are not the ones analyzed.
- **D10**: `answerHearers()` is written only when some part hears an `Answer`; the base's empty list stands otherwise.

**M1's operational half, the runtime's side, done (2026-12-06)**, in `vexelray-runtime` on `develop`, each shown on
`Headless` and in the acceptance runtime (b84ce0e):

- **D14** (6f9a1d1): `vexelray-runtime-home`, JDK only (a guard holds it so), with `AppHome` and `Settings` as
  gui-core has them, `@Stability` dropped. `Headless` opens the settings file before the first phase, after adopting a
  former name's folder as `VexelApplication` does, and `HeadlessHost` answers `Host.stored` from it.
- **D13** (b76f695): `Logs` is `-host`'s, public. It takes a `Predicate<Path>` to redirect native standard error in
  place of `NativePlatform`, so the runtime names no OS binding; the GUI's host hands `NativePlatform`'s. The folder
  needed no change: `LogConfig` already names `AppHome`'s. `Headless` now configures logging before `StackCheck`, in
  `VexelApplication`'s order.
- **D17** (8e312b0, 7362c70): `Relaunch` and `BugReport` are `-host`'s, public. `UncleanExits` was already in
  `-core` from the skeleton, and is now public. `Headless` waits for a predecessor, keeps a marker outside an
  automation or test run, and for an earlier run that left one, with nobody to ask, writes the report beside the log
  and says where.
- **D15** (9381cc9): `InputRecording` and `Replay` are `-core`'s, beside `Host`, which already had a replay's half.
  `Host.replay()`; how a replay's parts are built is the host's to say (`replayHost`, `rebuild`), which `Shell`
  overrides with `CONFIG` and `MODEL` at M2.
- **D16, ruled out** (the author, 2026-12-06): `LivenessPolicy` stays whole in the framework, a GUI-only guard that
  mediates what a person sees. A headless runtime keeps reporting a stall and running.

`vexelray-gui-core` taking `vexelray-runtime-home` (D14's other half) moved to M4 (the author, 2026-12-06).

**MQ5, the runtime's side, done (2026-12-06)**, in `vexelray-runtime` on `develop` (c2407e3). `ottermate --launch`
drives the acceptance runtime headless: `hello`, `log`, `settle`, `hear`, `replay` (`differ=0`) and `stop`, which closes
it in order and ends the process with 0. What reading the bodies found, and where it differs from MQ5's text:

- **The line held by file, not quite by import.** The ten files import nothing of the GUI, but three reach it inside
  the package or by full name. `AutomationServer` calls vexelray-os's `BackgroundRun` (the tray's check-in, which way
  the windows face, an announcement, the idle hold) and `dev.vexelray.diag.Diagnostics`; it is handed a `Desk` now,
  which the GUI's host fills from `BackgroundRun` and a headless one leaves empty, so nobody checks in to a daemon.
  `Schema` listed every GUI verb class's `HELP`; it reads the served `Commands`' help lines now (three new defaults:
  `help`, `changes`, `fields`). `Hearing` took the GUI driver's await constant. `Discovery`, on the other side of the
  line in MQ5's list, names only gui-core's `AppHome`, and moved with `-home`'s. `Domains`, on the generic side, is the
  GUI's table of unbuilt GUI verbs, and stays.
- **The windowless verbs are new code, not moved.** In the GUI they are answered by `Windows` and `Automation`, the
  GUI's half. The runtime's are `RuntimeCommands` over a `Host`: `settle` (what the host owes), `replay`
  (`Host.replay`), `bus graph`, `hear` and the rest, `log`, `mark`, and `stop`, which has no GUI counterpart.
- **Opt-in, as the framework's starter is.** `-host` does not depend on `-automation`: a runtime names
  `RuntimeDriver::open` through `Headless.driven`, so a binary that does not ask never links a listening socket
  (`Launch.FRAMEWORK_KEYS`' reason). The launch is read as `Driver` reads it (`Requests`).
- **No bus graph yet.** §3 says the runtime's generator writes it; it writes `topics()` and not `busGraph()`. Its
  daemons have no line in the graph's version 2, so writing it is a format change for the Inspector, not a port. Until
  then `hear` names a topic by its constant, and `bus graph` says none is declared. D2 needs it by M2.

`vexelray-gui-automation` rebuilt on `vexelray-runtime-automation`, driving a window as before, moved to M4 (the
author, 2026-12-07), as gui-core's `-home` did: it is a package move for every consumer of the moved classes, the
framework's `Driver`, `vexelray-designer`, `vexelray-inspector` (`Child`, `ListRuns`), `vexelray-maistro`, and gui's
`-automation-window`, `-demo` and `-inspector-link`, which the sitting's tool run and rebuild already touch. Until
then the two copies stand side by side, and a fix to either half is made in both. **M1 is done.**

**M2. `Shell` on `Host`** (D1, D2, D7, D12, and the framework's side of D13 and D15–D17). Inside the framework only: `-shell`'s generic half is deleted, `Shell extends
Host`, `-core`'s moved types are deleted and their users import the runtime's. The old processor stays and now writes
calls to the runtime's doors. Consumers are rebuilt, not edited: a consumer that imports a moved `-core` type
(`Launch`, `Ask`, `Timer`, …) is the only kind that changes here, by the tool, and the golden diff is the doors'
package names and nothing else. `pontif-framework`'s hand-written wiring is ported by hand in the same step (§6).
**Why this before the profile:** it is the half with the most code (11.1k lines of
`-shell`) and it is checked by running applications, not by comparing source; doing it under a processor that is
known to be right keeps one variable at a time.

What M2 found, done 2026-12-07 (runtime a06c3e7):

- **The split.** `-core` lost `Lanes`, `Watchdog`, `Timer`, `Disposer`, `Stalled`, `MainThreadBeat`, `WakeSource`,
  `Launch`, `Ask` and `Answer`. `-shell` lost `Logic`, `Crew`, `Inboxes`, `Jobs`, `Sources`, `Destinations`,
  `Senders`, `Absences`, `Faults`, `UncleanExits`, `InputRecording`, `Replay` and `BuildInfo` (to
  `dev.vexelray.runtime.core`), and `StackCheck`, `Logs`, `Relaunch` and `BugReport` (to `dev.vexelray.runtime.host`).
  Their tests went with them; the runtime already held copies. `Pacing`, `DeadlineSource`, `FrameHooks`, `Phase` and
  the window messages stay, and so do `Stalls`, `Closes` and `LivenessPolicy`, whole: each is the GUI's (D16 ruled
  out). `-core` depends on `vexelray-runtime-core` (D7), `-shell` on `vexelray-runtime-host`.
- **D2 as built.** The GUI `Wiring` extends the runtime's and declares `abstract AppInfo app()`; `info()` is derived
  from it as the `RuntimeInfo` (name, former names, setting keys). `Shell.info()` is the runtime's; `Shell.appInfo()`
  answers the `AppInfo`, and the processor's table names it so. `Shell` overrides `start()` (it connects the window's
  wake to the logic lane, then the watchdog), `rebuild` (`CONFIG` then `MODEL`), `replayHost()`, and `closeBound()`
  (the larger of the liveness bound and the runtime's). The runtime needed one change for it: `Host.onLogicWake`
  keeps the wake and does not make the logic lane, so a GUI with no `@Component` on the logic lane makes none.
- **D1's stages wait for M3.** `Shell` still runs its GUI phases itself; firing them through `Host.stages()` needs a
  hook that names a GUI stage, and only the profile has one.
- **The processor** keeps `-core` on its class path with the runtime excluded: it names the runtime's classes and
  never loads them, and its tests stub the doors in `dev.vexelray.runtime.core`. A `@Source` whose `run` takes the
  framework's `Closer` is handed the runtime's through an adapter (`closer::closeOnStop`) until `-api` loses its
  generic types at M4. The stub `Sources` had taken the framework's `Closer`, so 262 tests passed and maistro did not
  compile: its two sources were the only `Closer` takers in the bar.
- **The tool.** `tools/migrate-to-runtime/Migrate.java` carries M2's rows and rewrote 31 files across the bar's
  consumers, none by hand. By hand: `pontif-host`'s `PontifWiring` (`info()` to `app()`) and MainFrame's `ViewTest`
  (`shell.info().height()` to `shell.appInfo()`). Left alone: `vexelray-codec-feeds` (a stale worktree, since removed),
  `vexelray-sim-fluid` (0.1.3, MQ4) and `vexelray-designer` (not tracked).
- **The golden diff** against M0, with the build bill masked and the moved names applied to the baseline: the
  doors' package names, `info()` to `app()`, the bus graph's lines re-sorted under the new names, and maistro's
  `Closer` adapter. Nothing else.
- **Run, not compared.** The framework's build and `-Pacceptance` pass. Every consumer in the bar builds with
  `mvn install` and its tests pass: 5,179 tests in 16 builds (`pontif-host` with the modules it needs, 2,204 of them),
  none failing.

**M3. The GUI profile, beside the old processor.** `vexelray-framework-profile` built and table-tested
(`ProfileTableTest`, replacing `FrameworkTableTest`). `VexelProcessorTest`'s GUI cases ported onto `-testing`'s
`Compilation`. Then the comparison, the plan's main safety net: the tool runs on a scratch copy of every consumer,
each is compiled with the runtime's processor and the GUI profile, and each wiring is compared with M0's baseline.
Every difference is either in §4's list, or a bug fixed in the runtime or the profile, or a bug fixed in the
application (in its own repository, under the old processor, before the switch). M3 ends when the only differences
left are named ones.

**What M3 found** (done 2026-12-08):

- **The profile.** `vexelray-framework-profile` is `GuiProfile`, a `dev.vexelray.runtime.spi.Profile`, with three
  checks of its own: `Icon` (the named icon is an `.ico` or `.png` on the class path, and its reachability metadata is
  written for native image, as the old processor wrote it), `Draws` (a `@Draw` is static on a `@View`, returns a
  `long`, takes the view's state, a `Frame` and a `Drawn`; its state is deeply immutable but for nodes and handles; its
  body is held to the frame by the runtime's `BodyCheck`, as the runtime's own `PaintingKiosk` test models) and the
  close round (every part hearing `CloseRequested`, by a mailbox or its inbox, sends `CloseAnswer`). `BusGraph` adds
  the GUI's topics. It sits on the processor path only and names `-shell` and `-api` by string, so it does not depend
  on them; its table test (`GuiProfileTableTest`, the plan's `ProfileTableTest`; `FrameworkTableTest` goes with the old processor at M4), checking that every type and annotation it names exists) and its
  cases (`GuiProfileTest`, `VexelProcessorTest`'s GUI cases on `-testing`'s `Compilation`, 15 of them, against the real
  `Shell` and widgets) live in `-shell`'s tests, which can see all three. `-api` now depends on `vexelray-runtime-api`,
  and gained `@InWindow` (Q3).
- **The runtime's SPI grew, additively.** A profile's `members` and `after` may read the model; `trustedHandles()`
  sits beside `trustedValues()` (Paint, Role, Ink are values everywhere; Feed, ImageSdg and TechniqueView are handles,
  allowed only where a crossing is checked; Node only in drawn state, the profile's own check); the environment knows
  the views' own packages and whether views drain on the main thread (a view hears its own driver's messages and takes
  what a recipe takes); `@Publishes` is read, its payloads are on the surface and must have a channel; a channel may be
  declared on the payload's enclosing type.
- **Bugs the comparison found, fixed in the runtime's generator:** a provided value's field is named for its
  provider's method before its type, and both before a configuration; a source's thread is named in kebab case; a
  source or a reading destination is handed `Sources.sender`; an absence names only the parts built with the null,
  not `@All` or optional takers; a component that is `AutoCloseable` and that nothing takes is closed by the wiring.
  None needed an application fixed. The tool gained M4's last spelling (`VexelProcessor` to `RuntimeProcessor`), for
  the codec's `ImageStarterTest`, the one consumer test that names the processor.
- **How it is compared.** `tools/migrate-to-runtime/compare.sh` copies each consumer, runs the tool, compiles it with
  the runtime's processor and the profile and captures its wirings; `golden.sh` compares them with
  `migration/baseline/`. File sets and native-image JSON are byte equal. Content is compared as a multiset of lines
  with the moved names applied (as M2's diff did) and these named text differences masked, none of which an
  application reads: indentation; the `@Surface` annotation; no `appId()`; `answerHearers()` not written when empty;
  `INFO`/`info()` as D2 built them; an absence's dependents in build order (§4.1); list items re-sorted under the new
  names; MainFrame's `shell2` field and accessor now `shell`, freed by the phase parameter's rename to `host` (no test
  calls it). Order is compared per phase.
- **§4.1's order moves:** in 11 of 16 consumers' wirings (Pix, Calculator, MainFrame, PhaseArray, TextEditor,
  4mat, Cruncher, Inspector, Maistro, Scheduler, Vexplore), always configurations or trees reordered inside one phase:
  every field is built in the same phase as before, and still after everything it takes. No consumer's test observes
  it; M4 runs them all.
- **Carried to M4: D1's stages.** No consumer names a GUI stage and the profile declares none, so firing `Shell`'s
  phases through `Host.stages()` has nothing to compare here; it moves with the switch.
- **Left for M4's hands, by the tool's report.** `import dev.vexelray.framework.api.*;` inside the Java sources that
  starter tests compile as strings (the framework's `AutomationStarterTest`, `HighlightStarterTest` and
  `ProvidedAbsenceTest`, the codec's `ImageStarterTest`): each needs `dev.vexelray.runtime.api.*` beside it. The
  framework's own `RunMode`, in `VexelApplication`, goes with `-api`'s generic types. The rest are comments (the
  inspector's `GraphView`, the tool's own source). No consumer's main code has anything to settle but that comment.
- **Run.** All 16 consumers in the bar migrate and compile under the runtime's processor and the profile; `golden.sh`
  shows no content difference and the 11 order moves above. The runtime's build
  passes (592 tests) and the framework's (675, one skipped), none failing.

**M4. The switch.** In one sitting, because the processor artifact is shared: `vexelray-framework-processor` is
emptied to its two dependencies; `-api` loses the generic annotations; the tool runs on every consumer and the
template's `files/`; `vexelray-gui-core` drops its `Settings` and `AppHome` for `vexelray-runtime-home`'s (D14); `vexelray-gui-automation` drops its generic half for
`vexelray-runtime-automation`'s, serves `RuntimeCommands` under its GUI verbs and fills a `Desk` from `BackgroundRun`
(MQ5), and its consumers import the moved classes from the runtime's package; every consumer builds and its tests pass. One commit per repository. A consumer that fails is
fixed forward the same day or the sitting is undone (each repository's commit reverted) and M3 resumes. **Why not
consumer by consumer:** two annotation vocabularies in the stack at once means two processors on one class path,
which the runtime's profile selection refuses, and keeping both alive is the legacy v1 forbids.

**What M4 did** (done 2026-12-08):

- **The processor is hollow.** `vexelray-framework-processor` has no sources; its POM depends on
  `vexelray-runtime-processor` and `vexelray-framework-profile`, so an application's `annotationProcessorPaths` entry
  is unchanged. `FrameworkTableTest` went with it; `ApiWalkTest` moved to `-shell`'s `profile` package and reads the
  profile's roots and hand-backs.
- **A gap M3 left, found here and closed before the old processor was deleted.** M3 compared the wiring of code that
  compiles, so the old processor's *refusals* of GUI code were never ported. The runtime reads only a component's
  `@Subscribe` deliveries (clean-slate §2.2 puts the GUI's rules in the profile), so the profile gained `ViewCode`:
  `@BeforeFrame` refused; a `@View` naming the widget libraries' SPI seam (FN-34); a view's `@Subscribe` held to the
  delivery rules; lambdas and method references handed to `Gui` held as deliveries, and those handed to the widget
  library or typed as a widget function held as display functions; a technique's `realize`/`record`/`close` called
  from outside a technique. `GuiRulesTest` (16 cases, ported from the old processor's tests) runs them against the
  real `Shell`, widgets and engine. The old `DrawCheckTest`'s body cases were not ported one by one: a `@Draw`'s body
  is the runtime's `BodyCheck` frame rules, which the runtime's own tests (`PaintingKiosk`) cover.
- **`-api` is the window's half only:** `VexelApp`, `Draw`, `InWindow`, `BeforeFrame`, `FrameStage`. The generic
  annotations and `RunMode` are deleted; what is left imports `dev.vexelray.runtime.api.Stability`.
- **D14: `Settings` and `AppHome` are `vexelray-runtime-home`'s.** gui-core depends on it and deleted its copies.
  `Settings` keeps the stability marks gui-core's copy had, as `dev.vexelray.runtime.api.Stability` on its members
  (the runtime's `@Stability` may now mark members too), and gui's `StabilityMarks` reader accepts either marker.
- **MQ5: gui-automation's generic half is the runtime's.** `AutomationServer`, `BusGraph`, `Capability`, `Commands`,
  `Discovery`, `Hearing`, `Replays`, `Schema`, `Sockets` and `Timeline` are deleted from gui and imported from
  `dev.vexelray.runtime.automation`. What stays is the GUI's: `Verbs` lists its verbs' help, which of them act, and their
  schema fields, which `Automation` and `Windows` answer through the runtime's `Commands`; `BackgroundDesk` is the
  `Desk` filled from `BackgroundRun`, installed when either is loaded. The runtime made `Schema` public (a host reads
  its own schema) and `BusGraph.clear()` and `Replays.clear()` public (a host's tests share one process).
  `CheckInTest` moved to the runtime with the check-in it tests; gui's tests of the moved classes were cut to their
  GUI cases.
- **The tool** (`Migrate --through M4`) gained the GUI's two moves as rows and ran on every module but `-api` and the
  processor, the template's `files/`, and every consumer. Settled by hand: the starter tests' string sources take
  `dev.vexelray.runtime.api.*` beside `framework.api.*` (framework ×3, codec ×1), `VexelApplication`'s `RunMode`
  comment, the inspector's `GraphView` comment, and Pix's `docs/settings.md`.
- **Tests that met the runtime's processor for the first time.** Wording: an absence and a refusal name a provider as
  `Recipes.backend()`, and the phase parameter is `host` (`ProvidedAbsenceTest`, `AutomationStarterTest`).
  `AutomationStarterTest`'s channel came from a bare `@Publishes` class, which names a topic only on a component's
  ledger now; the test's channel is a component's `@Subscribe` instead.
- **D1's stages, still carried.** No consumer names a GUI stage and the profile declares none, so `Shell` firing its
  phases through `Host.stages()` has nothing to do yet; it is picked up when a profile or an application declares one.
- **Run.** Each with `mvn -o clean install`, in bootstrap order: the runtime (585 tests), the GUI (2426, two skipped),
  the framework (414, one skipped: the old processor's tests went with it) and all 16 consumers in the bar (5209 between
  them; pontif as `pontif-host` and what it needs, the video player having none), none failing. Two architecture
  guards met the moves: the runtime's home-names-only-the-JDK guard now admits `Settings`'s `@Stability` marks, and
  gui's console allow-list lost `Sockets`, which went to the runtime. Then `-Pacceptance`: its four wiring checks named the phase parameter `shell`, now `host`, and with that its 10
  tests pass, the generated editor driven in a real window among them. Native builds are M5's.

**M5. Native and acceptance.** `mvn clean install -Pacceptance` drives the generated project and the component
witness as before. The acceptance application and one consumer (MainFrame) build native with no hand-written
reachability config, as clean-slate §4.2's bar asks. The template's generated project is built native once.

**What M5 found** (done 2026-12-08), with GraalVM 25.0.3 on Windows, each the debug build
(`native-build.cmd -Pnative package`, a console for the automation port line), each then run and driven:

- **`-Pacceptance`** passes, 10 tests (M4's last item: its wiring checks now name the phase parameter `host`).
- **MainFrame** builds native in 49 s, and `checks/main-path.sh` passes on the binary: a tab opened and renamed,
  Settings' text size changed, a workspace's tabs opened, a workspace made, named, undone and redone, its files on disk.
- **The template's generated project** (`vexel-acceptance`, as `-Pacceptance` generates it) builds native in 44 s and,
  driven as `GeneratedProjectTest` drives it on the JVM, opens a folder, switches files, edits one and saves it from
  its tab's menu: the `WriteFile` job's `Written` is heard, the status says so, and the file on disk has the edit.
- **The component witness** (`vexel-witness-components`, the acceptance application with components on four lanes)
  builds native in 39 s; its counter, tap, worker job and echo each answer through their lanes, wedging the isolated
  lane leaves the rest working, and under `witness.policy=exit` a wedged default lane is reported by the watchdog and
  ends the process. `BackgroundDesk` (M4) announces the run's notification-area icon from the binary.
- **No hand-written reachability config**: none of the three has `META-INF/native-image` in its sources. What they need
  comes from the libraries' jars and from the metadata the GUI profile's `Icon` check writes, as the old processor
  did. No library's metadata names a class M4 moved or deleted, and the runtime's jars need none. No run's log has a
  `Missing…RegistrationError` or any error. The release builds (`-Pnative-release`, no console) differ only in link
  options, and were not built.

**M6. Docs and the rest.** `archive/pre-runtime` stays; `migration/baseline/` and the old processor's sources are
deleted. Updated: `README.md`, `docs/architecture.md` (the runtime underneath), `docs/threading.md` (which T-rules are
now the runtime's, by number), `docs/components.md` §14 (Q1's note that its daemon framing is superseded),
`docs/getting-started.md`, `docs/repositories.md` (a template project builds against `vexelray-runtime` now),
`docs/v1.md` (MQ1), `CLAUDE.md` (D7, and the processor's place), `status.html`; the runtime's `copied.md` closed and
its clean-slate §4.2 pointed here as done.

**What M6 did** (done 2026-12-08):

- **Deleted:** `migration/baseline/`. The old processor's sources went at M4. Both are at the tag
  `archive/pre-runtime`, which stays; `capture.sh`, `compare.sh` and `golden.sh` say so in their first line, since
  they need that tag to run. `Migrate.java` stays on `develop`, for any application not yet moved.
- **Updated in this repository:** `CLAUDE.md` (a `vexelray-runtime` row in the siblings, D7's reworded dependency
  rule, the processor's place, and the build line); `README.md` (the runtime underneath, the module table with
  `-profile`); `docs/architecture.md` (*The runtime underneath*, after the thesis, and the module tree, the dependency
  rule and the hand-back table at their places); `docs/threading.md` (whose rule each T-number is, the runtime's or the
  profile's, and where the old processor's test names cited as *held by* now are); `docs/components.md` §14 (its
  framing superseded, Q1); `docs/getting-started.md` (which package an annotation comes from); `docs/repositories.md`
  (a template project builds against `vexelray-runtime`); `docs/v1.md` (the annotations and the wire protocol freeze
  the runtime's too, MQ1 and MQ5; `Settings` is runtime-home's); `docs/status.html` (a landed step for the move, and
  the two ledger rows); `docs/TODO.md` (the migration's entry deleted as done, its cost folded into the freeze pass:
  the runtime's drafts are all marked experimental); the template's `README.md` (its dependency table), which every
  generated project carries.
- **In `vexelray-runtime`:** `docs/copied.md` closed (nothing fixed at a source after its last diff-forward is
  unported: every framework commit since is the migration's, and the copied GUI files did not change before their
  deletion); clean-slate §4.2 marked done and pointed here; its `README.md` says the framework is its GUI profile.
- **Left as they are:** the old processor's test names in `docs/threading.md`, `docs/components.md` and `ROADMAP.md`,
  which are history and which threading.md now says where to find; the runtime clean-slate plan's other mentions of
  *the later migration*, which are its record.

## 6. The consumers

Every repository whose POM names a `vexelray-framework-*` artifact, from a read of every `pom.xml` and `src` under
`GitHub/` on 2026-12-05 (`target*` and `.claude/worktrees` left out). No consumer names a `dev.vexelray.runtime`
artifact yet.

| Repository | On | Framework | What it uses that this plan touches |
|---|---|---|---|
| `mainframe` | `develop` | BOM 0.2.1 | `Ask`/`Answer`, `CloseRequested`/`CloseAnswer`, `Timer` (written out in full, not imported) |
| `calculator-vexel-demo` | `develop` | BOM 0.2.1 | `CloseRequested` |
| `text-editor-vexel-demo` | `develop` | BOM 0.2.1 | `Ask`/`Answer`, `CloseRequested`/`CloseAnswer`, `Launch`, `@VexelApp(startsHidden)` |
| `vexelray-scheduler` | `develop` | BOM 0.2.1 | imports only |
| `vexplore` | `develop` | BOM 0.2.1 | `CloseRequested`, `Launch` |
| `vexelray-cruncher` | `develop` | BOM 0.2.1 | `CloseRequested`; `Heard` and `Frames` in tests |
| `vexelray-inspector` | `develop` | 0.2.1 | `@View(window =)` ×5, `@Draw`, `Timer` |
| `Pix` | `develop` | 0.2.1 | `@View(window =)`, `@Draw`, `Timer`, `Launch`, `CloseRequested` |
| `vexelray-sim-physics` | `develop` | 0.2.1 | `@Draw`, `Timer`; holds its own fluid and rigid demos |
| `vexelray-codec` | `develop` | 0.2.1 | `Timer`, `Launch`; `ImageStarterTest` runs `VexelProcessor` directly |
| `vexelray-maistro` | `develop`, 17 files uncommitted | 0.2.1 | `@Setting`, `Closer` |
| `vexelray-game-engine` | `develop` | 0.2.1 | `-api` in its POM, no import |
| `pontif-framework` | `develop` | **0.2.0** | **a hand-written `Wiring`** in `pontif-host`, with `AppInfo`, `Views`, `Inboxes`, `FrameStage`, `DeadlineSource` |
| `phasearray` | `develop`, no remote | **0.2.0** | `Ask`/`Answer`, `CloseRequested`/`CloseAnswer`, `Launch` |
| `vex-4mat` | `develop` | **0.2.0** | `Ask`/`Answer`, `CloseRequested`/`CloseAnswer`, `Launch` |
| `vexelray-mini` | `develop` | **0.1.2** | `@MainThread` |
| `vexelray-sim-fluid`, `vexelray-sim-rigid` | `develop` | **0.1.3** | `@MainThread`, `@BeforeFrame`; superseded by the copies inside `vexelray-sim-physics` |
| ~~`vexelray-codec-feeds`~~ | `textures-on-feeds` | 0.2.1 | not a repository: a worktree of `vexelray-codec`, its branch already in `develop`; removed 2026-12-07 |
| `vexelray-designer` | `develop`, 2 uncommitted | 0.2.1 | a hand-written `Wiring`, `FrameStage`, `Lanes`; not tracked (CLAUDE.md) |

What the table changes in the plan:

- **Nobody uses `@OnMode`, `RunMode`, `@Daemon`, `Phase` or `Watchdog`**, and no consumer compares `launch.mode()`.
  MQ2 changes no application's code, whichever way it goes.
- **`CloseRequested` is used by nine applications**, four of them with `Ask`/`Answer` around it. That is MQ3's
  evidence: the window's close round is heavily used and entirely the GUI's.
- **Two hand-written wirings.** `pontif-framework`'s `pontif-host` is the only live one. It changes at M2, not M4:
  `Inboxes`, `Views` and `AppInfo` move or split (D2), and `FrameStage` hooks stay. It is ported by hand at M2,
  in its own repository, and is the first proof that a hand-written wiring still works on `Shell extends Host`.
- **`vexelray-codec`'s `ImageStarterTest`** names `dev.vexelray.framework.processor.VexelProcessor`. After M4 it
  names `dev.vexelray.runtime.processor.RuntimeProcessor`; the tool's table carries that row.
- **Three applications are a minor version behind (0.2.0) and three are two behind (0.1.x).** `@MainThread` and
  `@BeforeFrame` are refused in application code under 0.2 (T7.1), so the 0.1.x three don't build against the
  framework today. Migrating them is a separate catch-up to 0.2, not part of this plan (MQ4).

## 7. For ruling

Asked one at a time, in this order, each with the recommendation and why.

- **MQ1. Does the migration block v1? Ruled yes** (the author, 2026-12-05), as recommended, for the reason below, and
  entered in [TODO.md](../TODO.md) under *Blocks v1*. The case as put: After v1 the package move is a breaking change to every
  application, and v1.md's negative condition (*"there is no such thing as legacy in v1"*) forbids the compatibility
  shim that would soften it. So it lands before v1 or never. **What it costs:** the framework's v1 then freezes
  `vexelray-runtime-api` too, so the runtime's drafts an application can name (the bindings' `Owned`, `Live`,
  `@Derive`, `@Changed`, still open on BQ8's names; `@Local`, `@Deadline`, `@IdempotencyKey`) are ruled or marked
  `@Stability` experimental before it. **Where to doubt it:** if v1 is wanted soon, the other order is v1 without the
  runtime and a v2 that moves, which is honest but makes every application refactor once more.
- **MQ2. The run modes' names. Ruled: the runtime's, `session` and `fixed`, for both profiles** (the author,
  2026-12-05), as recommended, for the reason below. `GuiProfile.modes()` is `session, fixed`, `RunMode` is deleted,
  and clean-slate §3.3's sentence is corrected in place. The case as put: clean-slate §3.3 said the GUI profile's modes are `WINDOWED, FRAMES`; the runtime's
  `Launch` already calls the same two `SESSION` and `FIXED`. Recommended: **the runtime's names for both profiles**,
  `@OnMode(Launch.SESSION)`. **Why:** Q9's shape is one `-core` compiled for a windowed and a headless runtime, and
  its `@OnMode` must mean the same thing under both; two names for one mode is the alias v1 forbids. **The cost:**
  *session* says less to a GUI author than *windowed*. It departs from a sentence in a ruled section, which is why it
  is asked rather than decided. No application uses either name today (§6), so this is about the vocabulary, not
  about migration work.
- **MQ3. Q5, the generic shutdown question. Ruled: the close round stays the GUI profile's for this migration**
  (the author, 2026-12-05), as recommended, for the reason below. `CloseRequested`, `CloseAnswer` and
  `closeHearers()` stay in `-core` and the profile; the GUI addresses close hearers through its own door in `-shell`,
  since the runtime's `Inboxes` has that addressing cut. The runtime's Q5 stays open for a later, additive answer.
  The case as put: leave `CloseRequested`/`CloseAnswer` the GUI profile's
  for this migration.** Q5's *"your parent is stopping"* half was settled with links (clean-slate §5.1), and no
  headless runtime asks to veto its own shutdown yet. Generalising later is additive (a runtime stage the GUI's close
  round fires), so nothing here closes the door.
- **MQ4. Which consumers are held to the bar. Ruled: every repository on 0.2.x and on `develop`** (the author,
  2026-12-06), as recommended, with the exclusions below. The case as put: every repository on 0.2.x and on `develop` (the first
  fifteen rows of §6, `pontif-framework`, `phasearray` and `vex-4mat` included, after a bump from 0.2.0 to 0.2.1 at
  M0). **Left out, each for its reason:**
  - `vexelray-mini`, `vexelray-sim-fluid` and `vexelray-sim-rigid`: they are on 0.1.x and refused by 0.2 already.
  - `vexelray-codec-feeds`: a clone on a feature branch, which follows `vexelray-codec` when it merges. It was a
    worktree of `vexelray-codec` whose branch had merged, and was removed 2026-12-07.
  - `vexelray-designer`: not tracked.

  **Where to doubt it:** if any of the 0.1.x three is still wanted, its catch-up to 0.2 should come before M0, so the
  baseline holds it.
- **MQ5. Does automation get a generic half? Ruled yes** (the author, 2026-12-06), as recommended, for the reason
  below. **What reading `vexelray-gui-automation` found, so M1 knows its size:** the half that names no GUI type is
  already separate by file. `AutomationServer`, `Sockets`, `Commands`, `Capability`, `Schema`, `Domains`, `Hearing`,
  `BusGraph`, `Replays` and `Timeline` (about 2.8k lines) import nothing of the GUI. `Automation` (2k lines),
  `Windows`, `Selector`, `RecorderVerbs`, `LoopVerbs`, `Look` and the rest are the GUI's. That half-and-half split is
  the target: the first set moves to a new `vexelray-runtime-automation`, served by `HeadlessHost` and by `Shell`,
  and `vexelray-gui-automation` keeps the second set as the GUI's verbs on top of it. `ottermate` drives either.
  Their bodies are read at M1 before the line is final, as D13 to D17's were. The case as put: Today the
  automation socket is the GUI's from end to end: `Driver` imports the GUI throughout, so no headless runtime can be
  driven by `ottermate`, even for what has no window in it. **Recommended:** the socket, its protocol and the
  windowless commands (`replay`, the log level, reading the bus, a clean shutdown) become the runtime's, and the GUI
  profile adds its own (keys, clicks, the tree, `shot`) as an extension of that set. **Why:** the knowledge engine's
  daemons are exactly what an agent needs to drive and read with the same tool, and `replay` (D15) is otherwise a
  runtime feature only a window can ask for. **The cost:** `ottermate`'s protocol becomes the runtime's contract, so
  v1 (MQ1) freezes it, and the socket's code sits in `vexelray-gui-automation` today, a third repository in M1.
  **Where to doubt it:** it is the one item here that is a want rather than a gap. A headless runtime has its link
  (`vexelray-runtime-link`) and its logs, and the migration can land without it. Saying no now and adding it after
  v1 is additive.
