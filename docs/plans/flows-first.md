# Flows first: an application is its parts and its flows

*The design record. FFQ1–FFQ5 are ruled (§6); all of it, P0 to P6, is done (§5.1–§5.8).*

Status: **Proposed 2026-12-20. FFQ1–FFQ4 ruled the same day (§6), and FFQ5 the same day during P5. P0 to P3 done the same day (§5.1–§5.3), and P5 (§5.4). P4 done 2026-12-22 (§5.6), and P6 the same day (§5.7, §5.8).**

**The ask** (the author, 2026-12-20): use the runtime's flow library as the primary interactivity primitive. *"You
define your components, then define their flows, and everything else is generated automatically."* It will also make
the Inspector flow-aware, answering the author's "too much useless detail": combine the messages, events and updates
that belong to one run of a flow into one **interaction**, and show only interactions.

**The short answer.** The engine is mostly there, and so is most of what the Inspector needs. The runtime's flows plan
(`../vexelray-runtime/docs/plans/flows.md`) has F0–F2 built and F3 under way; a flow's run is an atchung chain run
whose id is already on its rows. What this plan adds is the claim that flows are *the* way an application does
interaction, which turns three things from nice-to-have into required: flows must cover every interaction an
application has (§2), everything a step causes must carry its run (§3), and the template must teach flows and nothing
else for interaction (§4).

---

## 1. What exists, 2026-12-20

| What | Where | State |
|---|---|---|
| The coordinator: a run as two chains on a ledger, retrigger policies, whole-run bound, `onCancel` | runtime `-flow` | F0, built |
| Flow nodes and their checks on the wiring model | runtime `-model` | F1, built |
| `@Flows` read by the processor, topics, mailboxes and coordinator generated | runtime `-processor` | F2, built |
| Address triggers (`Flow.on(Button.Pressed.class, "explorer.zoomIn")`), `tell` on a view | runtime, framework `GuiProfile`, calculator `ExplorerTools` | F3, **uncommitted in the runtime and the calculator** |
| `play`, `Motion`, the timeline place | — | F4, needs bindings B3 |
| Waits in the builder (`any`, `all`, `none`); `MANY` keyed by trigger | — | left by F0 |
| A run's id on its rows | atchung `Chain.java:158, 180, 332`: every chain step's mark carries `run.id()` | built |
| A cause on every row, carried through each delivery | atchung `sibarum.probe.Cause`, Inspector design §6 | built |

The calculator's explorer is the first application flow: four buttons, each a one-step flow that tells the view, with
no routing by address and no sender. It is the shape this plan generalises.

## 2. Can every interaction be a flow?

"Primary" means the template writes interaction as flows and nothing else, and the Inspector shows flows and little
else. Both fail quietly if a common interaction cannot be written as one: it is written as `@Subscribe` and a `Sender`
again, and its rows are the noise the Inspector set out to hide. Today a flow is a **pipeline**: a trigger, then steps
that each answer once. That covers press, submit, save, open, any request and reply. It does not cover:

| Interaction | Why a pipeline does not hold it | What it would take |
|---|---|---|
| A drag that the application follows (moving a node, resizing a split) | One run hears many moves, then a drop | A run that hears a stream until an end: `.during(Moved.class, step).until(Dropped.class)` |
| Typing into a search with a debounce | One run per key under `RESTART` works today, but each key is its own interaction | Covered by `RESTART`; the Inspector folds a restarted run into the one that replaced it |
| Waiting for one of two things (confirm or cancel a dialog) | The builder has no `any` | F0's left-over: expose the chain's waits |
| One run per row of a list, independently | `MANY` is not keyed | F0's left-over: key runs by the trigger's key |

What is **not** an interaction, and stays out of flows by design (flows plan §9): state reaching its readers
(bindings: `Live`, `@Derive`, `@Changed`), a source's own traffic (a file watcher, a socket), timers that are not a
step of a run, and a daemon's work. These have causes too, and the Inspector shows them by cause, not as interactions
(§3).

FFQ2 ruled the first row: a run hears a stream until an end (§6).

## 3. The Inspector: one interaction per run

An interaction is one run of one flow: its trigger, each step with its place and its time, how it ended, and everything
each step caused. Its row in the Inspector reads in the author's words, because a flow's topics are named after the
flow and the step:

> **Saving.save #12** · Pressed(save) → validate (Doc, 0.2 ms) → write (job, 34 ms) → markSaved (Doc) → toast · ended
> `Written` · 41 ms · drawn in pass #1882

Opening it shows its steps; opening a step shows its rows. The rows panel, the bus graph and the threads stay, one
level down.

**What is missing for it.** A run's own marks carry its id, but what a step *does* carries only the cause of the
delivery it ran in: the widget changes a `tell` makes, a job's rows, the deliveries a mutation's bindings make. Those
are exactly the rows that are noise today. So:

1. **A run is a cause.** Each run gets a `Cause` of its own kind, and the coordinator's sends for a step carry it, so
   the step's delivery is entered under it and everything the step does inherits it, the way a click's cause reaches
   the widget write today. Nothing new on a row: one number, as now.
2. **The cause through bindings.** A mutation's derived deliveries must carry the mutation's cause. *To verify*: the
   Inspector's design §6 shows input → tick → write carried, but not through a `@Derive`.
3. **The draw.** A draw already lists the causes it drew (capped at 16), so "drawn in pass #1882" is a reading.
4. **What is outside every run** is grouped by its cause's source (an input with no flow, a timer, a source, the
   frame loop) and collapsed into one line per source. Its size is a measure of how much of an application is not
   flows yet, and it should shrink to the frame loop's own work.

**A name to settle.** The Inspector already has a *Flows* panel, which means the topics between two parts. It needs
another name (*Topics*, or *Traffic*) before *flow* means a run.

## 4. What an application author writes

Today, the template's editor feature is `Editor` (the `-core` controller), `View` (ten `Sender`s and a dozen
`@Subscribe` methods) and `EditorMessages` (14 topics). Flows first, it would be:

- **Parts**: each state's owner (`Owned<S>`), each view with its display functions, each `@Job`. Unchanged.
- **Records**: the states, and the outcomes a step can give (`Valid | Invalid`, `Written | WriteFailed`). The request
  and reply records that exist only to carry a call between two parts go: a step's input is the previous step's
  output.
- **Flows**: one `@Flows` class per feature, beside its parts, as `…Messages` is now (flow maps are tooling, so there
  is no central file of flows).
- **Generated**: every topic, sender, mailbox and the routing by address. A view hears nothing it did not display.

`…Messages` shrinks to the outcome records, or goes. The template's `Recipes` gains a recipe per row of §2's table.

## 5. Milestones

| | What | Needs | Done when |
|---|---|---|---|
| **P0** | Runtime F3 committed: address triggers, `tell` | — | **Done 2026-12-20** (runtime `672e769`): the calculator's explorer routes nothing by address |
| **P1** | The builder's waits (`any`, `all`, `none`) and runs keyed by their trigger's address | P0 | **Done 2026-12-20** (runtime flows plan §7.6): a dialog's confirm-or-cancel and a per-row action are flows, headless tests on `HandClock` |
| **P2** | A run is a cause; the cause through bindings | P0 | **Done 2026-12-20** (runtime flows plan §7.7): every row a step causes carries its run, asserted on a recorded run of the greeter |
| **P3** | Continuous interactions: `during`/`until`, a run hearing a stream until an end (FFQ2) | P1 | **Done 2026-12-20** (runtime flows plan §7.9): a drag the application follows is one run, and its moves reach the view in the tick they arrive, measured under automation (`DragWitnessTest`) |
| **P4** | The Inspector's interactions: the list, a run's steps, a step's rows, the rest collapsed by source | P2 | The calculator under automation shows its presses as interactions and nothing else expanded |
| **P5** | The template rebuilt flows first; the recipes | P1, P3 | **Done 2026-12-20** (§5.4): no view in a generated project hears a widget, and the one `Sender` left is the keymap's, a chord's declaration |
| **P6** | The witnesses ported: calculator (done, §5.7), then the text editor (done, §5.8; runtime F5) | P5 | Senders, mailboxes and records counted before and after; the Inspector's collapsed line counted too |

**v1.** P5 changes how every application is written, so by [v1.md](../v1.md)'s bar it is on the v1 side (FFQ4, ruled): an
application written to today's template would be refactored by it.

### 5.1 What P1 found (2026-12-20)

The record is the runtime's flows plan, §7.6. What it means for an application written flows first:

- **A dialog is a wait.** `.any(Flow.heard(Button.Pressed.class, "dialog.ok", Confirmed::new), Flow.heard(...,
  "dialog.cancel", Declined::new))`, then `.then(Confirmed.class, ...)` and `.or(Declined.class, ...)`. Both are
  presses, so each arrives as a record the application names: a chain picks its next step by type, and without that
  the flow would route by address in a step. P5's recipes need one for this.
- **Rows are a family of addresses.** A flow starts on `"<tree>.<stem>.*"`, and `.keyedByAddress()` applies its
  retrigger policy per address. It holds only if the view names each row's widget under one stem
  (`"explore." + index`): a widget left with its default name, `button-<node id>`, belongs to no family. The template's
  views must name the widgets of a list that way (P5), and the calculator's explore buttons are not ported yet.
- **The key is the address, never a field the application adds** (chains ruling 9), and **`MANY` is not keyed**:
  keying only matters to a policy that compares runs. The plan's §4 table in the runtime read otherwise; it was
  corrected there.
- **A wait with no bound of its own is held to the run's.** So a flow with `runWithin` need not bound each wait.

### 5.2 What P2 found (2026-12-20)

The record is the runtime's flows plan, §7.7. What it means for the Inspector (P4) and for an application:

- **A run's rows are those of one cause, of kind `r`**, one source per flow (`chain <flow>`). So P4's interaction
  is a filter on the cause column, and its list is grouped by source. The click that started a run is the cause of
  its `begins` row. Each outside message a wait took is the cause of a `heard` row. So the interaction's header
  (*Pressed(save) → …*) is read from rows, not guessed.
- **Nothing an application writes changes.** The run's cause is entered by the ledger. Bindings, daemons and played
  motions carry it on.
- **§3's "to verify" was a real gap.** A binding published in the flush's cause, usually none, and a daemon began
  a new cause for every send. Both are fixed, so a derived value reaches its readers under the run that changed it.
- **The greeter's recorded run shows the rest of §3's step 4.** Outside the two runs, its rows were:
  - the listener's lines, each the trigger of a run;
  - the printer's own start;
  - the daemons' drains and the logic lane's ticks, which carry no cause because they are the loops themselves;
  - one value derived at start, published in no cause because nothing begins a cause for the runtime's boot.
  
  P4's "collapsed by source" needs a source for that last one; it is in the runtime's flows plan as not done.
- **Not checked on the GUI.** The window's path (a `tell` to a view, a widget write, a draw listing its causes) is
  carried by the same mailboxes, but no recorded GUI run checks it yet. P4 begins with one.

### 5.3 What P3 found (2026-12-20)

The record is the runtime's flows plan, §7.9. What it means for an application written flows first:

- **A drag is `during`/`until`.** `Flow.on(Slider.Changed.class, "main.level").during(Flow.heardAtTrigger(
  Slider.Changed.class), Flow.tell(...)).until(Flow.heardAtTrigger(Slider.Committed.class))`. The flow starts on the
  first change and follows that widget to its commit. `heardAtTrigger` is the run's own widget, so P5's recipe for a
  slider, a split or a colour picker needs no address written twice and no record of its own. FFQ2's sketch named
  `Dragged.Moved` and `Dropped`, which the GUI does not have. The GUI's continuous values are states
  (`Changed`, `Resized`), and a flow may now start on one, but only to follow it as a stream.
- **A flow of views is coordinated on the view.** Measured on a real window, a coordinator on the logic lane told
  every move a frame late. A flow whose every place is a view now runs on the GUI's own queue, and every move is told
  in the frame that dispatched it. So the cost of writing an interaction as a flow rather than a `@Subscribe` is no
  frame, which is what P5 needs before it moves the template's interactions onto flows. A flow with any decision,
  check, mutation or work stays on the lane (T7.2), and its view steps are a frame behind as before. P5's recipes
  should keep a view's interaction to view steps where a frame matters.
- **The Inspector's "n moves folded" (P4) has what it needs.** Each told move is a row in the run's cause, so P4
  can fold them as the run's items.
- **The witness is `DragWitnessTest`**, in this repo's acceptance suite. It drags a slider one frame per move, reads
  the probe's CSV, and asserts that the drag is one run and that no move is told a pass late.

### 5.4 What P5 found (2026-12-20)

P5 started with the parts that do not wait on the runtime's F6 (a ledger's step in a flow): the recipes and FFQ1's
note. F6 landed the same day, so the template's editor is next. Each finding below is a technical question settled
here, with its reason.

- **The runtime read every widget state as an edge.** It reads a topic's kind from its initializer, and a topic
  compiled in another module reaches it as a class file with none, so `TextField.Changed`, `Tabs.Selected` and
  `Slider.Changed` all read as edges. P3's check, *a flow starts on a state only to follow it*, never fired for a
  widget. Fixed where the topics are: vexelray-gui marks its 28 keyed state topics `@TopicKind(KEYED_STATE)`, which is
  what the annotation is for, and gui-core takes `vexelray-runtime-api` for it. *Why that edge is acceptable:* the
  artifact is annotations with no dependencies, so no lane or bus reaches the GUI through it, which is D14's concern in
  [runtime-migration.md](runtime-migration.md). The bootstrap order already builds the runtime first.
- **A flow may start on a state under `RESTART`.** With states read as states, search as you type
  (`Flow.on(TextField.Changed.class, …)`, which `Retrigger.RESTART`'s javadoc names as its use) was refused. *Why it is
  allowed:* a state means its latest value, and `RESTART` gives the latest change the run and cuts the one before.
  `IGNORE` would drop the latest. `QUEUE` and `MANY` would treat folded values as events, each promised a run that some
  never get. So a state trigger is allowed under `RESTART`, or when the flow follows the state as a stream (P3).
- **A told link of its own passes on what it took.** "A told step ends its run" (runtime flows plan §7.4) made *show
  that it is working, then work* unwritable, and that is every save and every request. Now a `tell` that is its link's
  only step lets the run go on with what came before, unchanged, as a `play` does. It still waits for nothing, which
  was the reason for the old rule. A told alternative, such as `.or(Invalid.class, tell(…))`, is a branch that reports
  and ends its run, as before. The runtime's own save-flow test found that distinction: passing `Invalid` on would
  have carried a failure into the next link.
- **FFQ1's "warning" is a note.** The runtime's processor reports anything short of an error as a note, so the GUI
  profile's `widgetEdgesAreFlows` is a note on a view's `@Subscribe` to any of vexelray-gui's own messages. It names the
  flow to write, with `RESTART` for a state. It is a note rather than an error because it is safe code. A component's
  mailbox is not noted, since it hears across a lane, not by routing on the GUI thread.
- **The recipes are the template's `interact` example** (`-gui` `examples/interact/Interactions.java`), one flow per
  row of §2: a drag (`during`/`until`), search as you type (`RESTART` with a `none` quiet wait), confirm or cancel
  (`any` over two addresses), and one run per row (`keyedByAddress`, a decision and a job). Its view has no
  `@Subscribe` and no `Sender`. Every module set of the template builds with its own tests (`ModuleMatrixTest`), and
  `checks/interact.txt` drove all four in a real window: "dropped at 0.90 after 8 moves, in one run", one search after
  the typing stopped, "Kept", and the second row measured while the first stayed untouched.
- **A `@Flows` class outside the wiring's package needs public steps**, and today only javac says so, in the
  generated file. Written down in [TODO.md](../TODO.md) for the processor to refuse it at the step.
- **A gap the recipes found: a step after a wait cannot name its run's trigger.** A row's "done" after a quiet wait
  gets a `Quiet`, not the row. The per-row recipe avoids it, because its job's reply names the row, so this is not
  blocking. It is written down for when a recipe needs it.

The template's editor and the `later` example were then rewritten flows first (`-gui`'s `EditorFlows`,
`NavigatorFlows`, `ExamplesFlows` and `examples/later/LaterFlows`). No view in a generated project hears a widget, and
FFQ1's note fires nowhere. What that found:

- **Most of a view's handlers needed something only the view knows** (which buffer a tab index is, the text to save,
  whether a tab is dirty), so a flow could not reach them with `tell`, which answers nothing. That is FFQ5, ruled the
  same day: a view step answers, `Flow.read(View.class, X::m)`. It runs in the view's frame like a tell, and what it
  returns is the run's next input; null ends the run quietly (`Stopped`), which is what a read of a tab that is gone
  wants. A read may keep the view's own books (taking the text to save marks the history saved) but shows nothing:
  showing is a tell.
- **A widget is fed by a told step that calls it, not by a message.** The tree asks for a level (`ChildrenWanted`),
  the `listing` flow has the view say what to list, `ListFolder` lists it, and a tell hands the tree its rows
  (`TreeView.children`). For a flow to start on the tree's question by address, `ChildrenWanted` is now `Addressed`
  (vexelray-gui), and the tree drops a level meant for another tree rather than taking it.
- **The editor learns of an edit a round trip later than it did.** The old view sent `Edited` in the same handler as
  the change, so a later quit always reached the editor after it. Now `editing` reads the view and then steps the
  editor, and runs of different flows keep no order between them. So whatever must be exact at the moment it is asked
  reads the view (Save takes the text from the view as it asks), and the editor's save marks the tab clean itself,
  with a failed write marking it dirty again. This said Close was exact too, and it was not: Close took its tabs from
  the view but asked the editor which were unsaved, so Ctrl+W right after a keystroke closed the tab with the
  keystroke in it. The quit had the same gap and could not be closed then, because the framework asked only the parts
  that hear `CloseRequested`. Both are fixed in §5.5.
- **A keyed flow's mailboxes are as deep as its keys.** Typing into a hundred documents in one frame
  (`ViewTest`'s close-all test) moves a hundred runs of `caretMoving` in one round, and the coordinator's 64 faulted.
  *Why a larger bound and not a fold:* the coordinator queues one step for each run that moves, and a keyed flow has
  a run per key, so its honest depth is how many keys the application has live, which no flow knows. A mailbox's
  capacity is a count and not storage, so 4096 costs nothing until it is used, and it still faults a runaway. The
  runtime's coordinator and the generated mailboxes of a keyed flow's steps both take it (`KEYED_CAPACITY`), and
  `FlowTest.aHundredKeysMovingInOneRoundAreNoOverflow` fails without it.
- **Under `RESTART`, "already asked" is not "done".** `Buffer` skipped a colouring when the text had been asked for
  already. A second `Changed` with the same text cut the run that asked, dropping its answer, and then found nothing
  to ask, so a Markdown file opened uncoloured, now and then. It now counts a text as coloured when the answer is
  applied. The same trap is in any dedupe a cut run can strand, and the `colouring` flow's javadoc says so.
- **A step's name is its method's name, and that collided six times.** An adapter named like the editor's step it
  feeds (`fronted` before `Editor::fronted`), or one tell used twice in a flow (`reminders` as a reminder starts and
  ends), is refused as two steps with one name. The fix each time was a rename, which the error names, so nothing is
  wrong, only noisy. Written down in TODO.md: naming a repeat by its position would remove it.
- **The keymap is the one `Sender` left.** A chord is declared with the message it sends (`Sender<Intent>`,
  `Sender<WindowCommand>`), which is a gesture's declaration rather than code that runs at it, so it stays. Every
  `Intent` starts two flows: `commands`, whose read ends quietly for the commands the view does alone, and
  `viewCommands`, which tells the view. And the tail that closes tabs (ask if unsaved, save or discard, close) is
  written twice, in `tabMenu` and `commands` (three times since §5.5, with `quitting`). Both are in TODO.md: the
  keymap could take a topic, and a flow could have two ways in.
  *Since built (2026-12-21):* the runtime names a repeated step `ask#2`, and a flow may name several triggers
  (`orOn`, runtime flows plan §7.11). `tabMenu`, `commands` and `quitting` are one flow, `EditorFlows.closing`, whose
  steps say what they give (`@Gives`). The close gate asks a flow that starts on `CloseRequested` among other things.
- **`-core`'s tests run the flows as chains.** `EditorTest` and `LaterTest` cannot see `-gui`'s flows, which name
  widgets, so each declares the flows' steps on the builder as the wiring does and links them as atchung chains, link
  for link. A change to a flow is made there too, which each test's javadoc says. A run that ends on a tell ends
  `Stopped`, so a window test reads what the view showed (`LaterPanel.said`, after `InteractNodes`) rather than the
  run's end. The runtime gained `Flow.ended(String)` beside `answered`, for a test that wants the end anyway.

### 5.5 The quit is a flow (2026-12-20)

What decides whether a close needs a question is now the view's, read as the person asks: `Close` carries the tabs
the view holds unsaved work in, beside the tabs, and the quit is a flow, `EditorFlows.quitting`, that starts on
`CloseRequested`, reads the view's unsaved tabs (`Quit`), and then runs the same close tail as `tabMenu` and
`commands`, answering the gate where they close tabs. `Editor` hears `CloseRequested` no more, and its quit chain is
gone. `ViewTest`'s quit tests quit in the same frame as the keystroke, with no wait for the editor, and fail if the
view's answer is emptied; `EditorTest` has a close and a quit that the editor has not heard an edit before.

- **A flow is asked a window's close as a part is, by the address it starts on.** `CloseRequested` names who is
  asked (`to`), so the GUI profile lists it among the address-carrying messages (`Profile.addressed`, the mechanism a
  widget's address already uses), and `Flow.on(CloseRequested.class, "editor.quit")` starts a run only on the gate's
  question to `"editor.quit"`. The profile adds each such flow's address to `closeHearers()`, sorted with the parts'
  qualified names, so the gate asks it in turn like any part. *Why an address and not a new kind of hearer:* the gate
  already asks each hearer by name and waits for its answer, one at a time; an address is exactly a name a flow
  answers to, so the gate, `Closes`, and `CloseRequested` are unchanged, and nothing new is learned by an application
  beyond writing a flow. *Cost:* the address is a string the author picks, so two flows could pick one; that is
  refused (below), since both would answer one question.
- **The profile refuses a quit flow that cannot answer, or that shares its address.** A flow on `CloseRequested`
  with no address of its own (none, keyed, or a family) is a compile error, because the gate could not ask it by
  name. So is one none of whose steps is a ledger step of a component that sends `CloseAnswer`, for the reason the
  part check exists: every window's close waits for the answer. So are two at one address, whose two answers to one
  ticket the gate would take as the next hearer's (`GuiProfileTest.aFlowIsAskedAWindowsCloseByItsAddressAndMust…`).
  The answer check is coarse, a component that can answer and not a step that does, which is what the part check asks
  too; it never refuses a flow that answers.
- *Why the view decides and not the editor:* the view is where a keystroke lands, in the frame it lands; the editor
  hears of it a read and a step later, and runs of different flows keep no order between them (§5.4). Any decision
  that must be exact at the moment the person asks is made from what the view says then. The editor still keeps its
  own marks for the tab titles and the caption, where a frame's lag is not a loss.

### 5.6 P4, done: what it found (2026-12-22)

P4 began with a recorded GUI run, as §5.2 asked: the calculator's explorer buttons, pressed under automation.

- **The run's cause reaches the draw.** A press of Zoom in is one cause from its `begins` row through the tell, the
  view's five changes and the `draw.ran` row that showed them. Reset, a played step, keeps its run across the
  timeline's threads: 13 draws name it. So §5.2's *not checked on the GUI* is checked, and nothing had to change.
- **The fold is built**, vexelray-inspector's `Interactions` (`-core`), tested on excerpts of real recordings (the
  calculator, `DragWitnessTest`, the text editor, a restarted flow of the runtime's). It is a field of the
  bench's model, so it rewinds with the cursor, and the Interactions card shows it. A text editor recording of 72,190 rows folds to 13 interactions, in 44 ms.
- **Two things no row said** are said now, by the runtime: a decision's method (`decide#1.ask`; it sends nothing, so no
  send names it), and what a run ended with (`flow <flow>`, `ended <type> <id>`). A run whose last step gives nothing
  ends `Stopped`, and one whose last step is played ends with the value it was given, a `Button.Pressed` say.
- **Its done-when is met**, on a recording of the calculator under automation: its four presses are four interactions,
  nothing is expanded, and the rest is a line a source. The recording was played back, not attached to live.
- **An open run's steps have places of their own** under the list, not lines inside it: nothing in the list moves when
  one opens. A step's rows are the Events card's, around the cursor the click put on it.
- **A tell is heard after its run ends.** The run's own time is not when the person saw it; the draw that names the
  run is.
- **Most rows outside every run are in no cause at all**, not in a timer's or an input's: 56,347 of that recording's
  are the main thread's. The collapsed lines must name threads as well as sources, or the largest share goes unsaid.

### 5.7 P6, the calculator: what it found (2026-12-22)

One script (enter two lines, recall, zoom, change a setting, pop a
plot out, use its controls) was recorded before and after.

| | Before | After |
|---|---|---|
| Views' subscriptions | 10 | 1 |
| Kinds of `Sender` the view is handed | 4 (`Enter`, `SetMode`, `Act`, `WindowCommand`) | 2 (`Act`, `WindowCommand`) |
| Message records of the application's own | 5 | 5 |
| Flows | 5 | 15 |
| The Inspector's interactions, one script | 2 | 15 |
| Automation commands outside every flow | 48 of 50 | 35 of 50 |
| Lines of `src/main` | 4,215 | 4,293 |

- **It is not shorter.** The routing by address is gone (three lookups by address and their maps), and a flow is five
  lines where a `@Subscribe` was one. What it buys is that each interaction is named, ordered and shown.
- **No record went.** `Enter`, `Entered`, `SetMode` and `ModeSet` are what the jobs are asked and answer, so they are
  the flow's inputs and outputs now instead of the view's mail.
- **The order was never kept, and the policy made that visible.** Each line and each setting was sent to the job lane
  as it came, and that lane keeps no order, so a line could be evaluated before the one defining what it uses. A flow
  has to say what a second trigger does, and the answer is one queue across both triggers. `FlowsTest` sends 80 lines
  at once; with `MANY` in place of the queue it fails. *For whoever ports next:* `MANY` in front of a job that changes
  shared state is that bug.
- **What stays a `@Subscribe`:** `Modifiers`, a state the view shows rather than an interaction (§2).
- **What still sends:** chords, claims and menu items, all of them `Act`, and the view's own `WindowCommand`.
- **A node's own event can't start a flow** (the calculator's FN-11). A double-click on a plot, and the explorer's keys,
  drags and wheel, are heard on a node and publish nothing, so they are not interactions to the Inspector.

### 5.8 P6, the text editor: what it found (2026-12-22)

The runtime's F5 and F6 had ported the editor's jobs and its decisions. What was left was what the person does: 26
handlers in four views heard a widget's own message, and most began by asking which widget it was. They are flows now,
in six classes, one an area. Two scripts were run on both versions; the trees they read agree. The
main script's 76 does not count its quit, which that recording was cut off before; quitting was checked by itself.

| | Before | After |
|---|---|---|
| Views' subscriptions | 54 | 24 |
| Handlers the processor notes (FFQ1) | 26 | 0 |
| `Sender`s the four views are handed | 44 | 40 |
| Message records in `Messages` | 96 | 96 |
| Flows | 25 | 62 |
| The Inspector's interactions, main script / second script | 36 / 30 | 76 / 56 |
| Automation commands outside every flow, of 59 | 48 / 52 | 37 / 46 |
| Lines of `src/main` | 14,796 | 15,350 |

- **The senders left are the finding.** Four went: the requests that only one widget made (a listing, Run…'s check,
  Welcome's two), folded into that widget's flow with `read`. The other 40 are requests several places make, chords,
  and what the view tells the editor. The template goes further and ends in the editor's own step
  (`Flow.step(State.class, Editor::open)`); here `Editor`'s 24 single reactions stay ledger steps, as F6 ruled.
- **It grew by 554 lines.** A flow, its adapter and its view method take more room than one handler that asked
  which widget. The adapter is F5's candidate again: `View::fileSelected` taken as a step would remove most of them.
- **A flow repeats for each tree.** Three trees list folders, so listing is three flows of the same links. Splitting by
  widget is what took the routing out, and the repeat is its price.
- **An address was a string nothing checked** (the editor's FN-21, and the calculator's `answersTo`): the one place the
  port made a failure quieter than it was, since a renamed widget used to keep working. Closed the same day. The
  generated wiring lists the addresses flows listen on (`Wiring.flowAddresses`), a tree knows the names it has given
  (`Seams.named`), and startup compares them: no such window is a warning, because every window is declared by then, and
  no such widget is one `INFO` line, because it may still be made. The editor's Open is, so a warning there would be
  wrong in every run. `Frames.unanswered()` is the same question in a test, one line in the template's `ViewTest`, and
  replaced both applications' own checks.
- **What stays a `@Subscribe`:** what the editor and the framework say to a view, 24 of them. None is an interaction.
- **A test that only said a thing was typed** failed about one run in four, before the port too: a new index asked
  again for the field's real text, which was empty. It types now.

## 6. Questions, ruled

- **FFQ1: Replace or layer. Closed (the author, 2026-12-20): flows replace `@Subscribe` and `Sender` for
  interaction; both stay for the rest.** The template and the recipes teach only flows for interaction, and a
  `@Subscribe` in a view on a widget's own message is a warning naming the flow to write. Sources, daemons and timers
  that are not steps still hear and send by topic. *Why:* a view hearing a widget's own message is the routing by
  address this plan exists to remove, and every interaction left outside a flow is rows the Inspector cannot fold
  into an interaction; but sources, daemons and timers are not interactions (§2), and a check that refused them would
  refuse safe code. *Consequence:* every common interaction must be writable as a flow before P5, so P1 and P3 are on
  P5's path, and the warning lands with P5, not before. The question was: replace, or layer flows over the old way as
  equals.
- **FFQ2: Continuous interactions. Closed (the author, 2026-12-20): a run hears a stream until an end.** The
  question was: that (`during`/`until`), or the widget owns the gesture and a flow starts at its one semantic end
  (`Dropped`). *Why, and what it costs:* FFQ1 makes it close to forced: under the widget-owned answer, the
  per-move logic of a drag the application follows (moving a node, resizing a split, scrubbing a timeline) has no
  flow to live in, so it is a `@Subscribe` in a view, which FFQ1 warns on, and its moves are the noise the Inspector
  would hide. It is also the general form: a press is a stream that ends at once. Sketch: `.during(Dragged.Moved.class,
  step).until(Dragged.Dropped.class)`, a `during` step is told (it answers nothing, so a move never waits on a
  round trip, and the GUI still never waits on a flow), and the run goes on with the `until` message. The Inspector
  shows one interaction with *n moves* folded. Cost: a new link kind in atchung's chain (a wait that delivers to a
  step on every arrival until its end, bounded as every wait is), its model checks, and the reader; F0's waits (P1)
  are its base. Where to doubt it: a move must still reach its view in the same widget tick to keep a drag from
  lagging a frame, and that has to be measured, not assumed: P3's done-when gains *a drag's moves reach the view in
  the tick they arrive, measured under automation*.
- **FFQ3: What the Inspector hides. Closed (the author, 2026-12-20): the rest is collapsed by source, one line
  each, never hidden.** The question was: that (§3.4), or the rest hidden entirely until asked for. *Why:* a line per source
  (*input outside any flow: 12*, *timer: 3*, *frame loop*) costs a handful of rows and keeps two things visible that
  hiding would lose: work that belongs to no interaction but still costs a frame (the place a stall is found), and
  the count of what is not flows yet, which is how P6 measures a port. Hidden, a slow timer or an unported handler
  looks like an idle application. Where to doubt it: if the frame loop's own line is always the largest and never
  read, it can be hidden by default alone, as a later setting rather than a rule.
- **FFQ4: Before v1? Closed (the author, 2026-12-20): on the bar. P0, P1, P2, P3 and P5 block v1; P4 and P6 do
  not.** The question was: that, or v1 ships today's template with flows offered beside it. Recorded in
  [TODO.md](../TODO.md)'s *Blocks v1*. *Why:* [v1.md](../v1.md) all but decides it. FFQ1's warning is a new diagnostic on code that compiled, which after v1 may
  only land if it rejects a bug, and a view hearing a widget's message is not a bug. "The generated project is
  application code", so a template that writes views with `Sender`s at v1 and flows at v1.1 is the refactor v1
  promises away. And "no legacy" means a v1 that offers both ways keeps the old one forever. Of the milestones, P0–P3
  move the annotations' semantics (`@Flows`, the builder, the generated names) and P2 the run's cause, which a
  generated wiring writes; P5 is the template itself. P4 is the Inspector, which is not a contract surface, and P6 is
  the proof, which runs alongside. Cost: v1 waits on flows reaching continuous interactions, including F4's timeline
  through bindings B3 if a recipe needs `play`. B3 does not block: a v1 whose flows have no `play` is still additive
  later (a new step kind is a new method), so `play` is cut from P5's recipes rather than holding v1 for it.
- **FFQ5: How a flow gets what only the view knows. Closed (the author, 2026-12-20): a view step answers,
  `Flow.read(View.class, X::m)`.** Found rewriting the template's `View` (P5): most of its widget handlers decide from
  the view's own widgets, such as a buffer's text for Save, which tab sits at an index, or whether a tree row is a
  folder, and a flow could only *tell* a view. The question was: a view step that reads and answers; the editor's
  state holding a copy of all of it; or keeping `Sender`s for those. *Why:* a read runs in the view's tick and answers
  at once, so the GUI still never waits on a flow (the runtime flows plan §3, chains rule 2); what changes is that a
  run may wait one drain for the view, which a `Sender` round trip already did. The copy would move the widgets' state
  into `Editor.State` on every keystroke and let the two disagree for a frame. Keeping the senders fails P5's
  done-when and leaves FFQ1's note firing on the template. *Cost:* a new step kind in the runtime (`READ`, a place
  the profile contributes when it drives views, asked through `-flow`'s existing `ask` and answered with
  `Flow.answerOrStop`, where a `null` ends the run), and "a view is only told" becomes "a view is told or read, never
  waited on". A read only reads: what the view shows still changes by a told step.
