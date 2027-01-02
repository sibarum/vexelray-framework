# TODO

Work on this framework that is known about and not done, organised by [what v1 means](v1.md): **an
application built on v1 does not need a major refactor, and later releases add to the abstractions v1
already has.** So the first question about an entry is not how big it is but whether landing it *after* v1
would break an application that compiled before. Most of it is what the ports turned up — what
[the text editor found](architecture.md#what-porting-the-text-editor-found), and what
[the designer found](architecture.md#what-porting-the-designer-found) — where the gaps each port
closed, and the reasoning behind each, are recorded — and, since October, what the applications generated from the
template wrote in their own `docs/framework-notes.md`. Since 2026-10-22 each milestone of an application ends in a
[retrospective](developers/retrospective.md) in its `docs/retrospective.md`, and its numbered proposals come here,
under *Found by \<application\>*, each linking back to the section it came from.

Keep an entry short enough that it does not need editing, and delete it when it is done rather than
ticking it. An entry whose fix belongs in a sibling repo says which one; the ones under **Upstream**
cannot be fixed from here at all. An entry moves between sections when the answer to *would landing it
later break an app?* changes, and says why.

**A ruling carries its reason.** Anything recorded as ruled here, in [components.md](components.md), in
[threading.md](threading.md) or in [v1.md](v1.md) says *why* in the same place: the constraint it comes from, the
evidence that decided it, or the cost it knowingly accepted. A ruling with no stated reason is an idea that sounded
good at the time, and a later reader cannot tell the two apart, so it has not been ruled yet. When the reason stops
being true the ruling is re-argued, not kept for being old. A ruling that turns out to have been wrong is corrected
in place and says what corrected it, as the capture rule's entry does for components.md.

Two labels keep the difference visible. **Ruled** means the user weighed it and gave, or accepted, a reason.
**Accepted as recommended** means a recommendation was adopted without discussion: it is sound as far as its stated
reason goes, and has not been examined beyond that. Neither is permanent, and the second is the one to re-check
first when something depends on it.

## Blocks v1

Landing any of these after v1 would break an application that compiled before, or change what an
application already depends on. Ordered as [v1.md](v1.md#how-to-get-there) orders the work.

- [ ] **Geometry is written in `Length` and read back in four kinds of px** (mostly upstream, `vexelray-gui`).
      Audited in [units.md](units.md) (2026-10-05), from the text editor's FN-20. There is no public em basis,
      so eleven sites convert by hand and three of them are wrong (`SplitPane.size`, `SplitPane`'s drag
      limits, `Tooltip`'s gap). Every one is hidden while `dpi` is pinned to 1, and surfaces when E4 lands.
      **Why this blocks v1:** `SplitPane.sizeDp`, `SplitPane.Resized`'s `float dp`, `Table.columnWidth` and the
      `NodeLayout` record's components are public (U2 and U4 change them). **All nine are ruled** (U6 on 2026-10-15,
      the rest on 2026-11-29, each with its reason in units.md); **only U6 is built.** Left: build U1 first, since
      everything else uses it, then the rest in units.md's order, nearly all in `vexelray-gui`, U8's arithmetic in
      `vexelray-os-windows`. **U8 was brought forward from E4:** generated executables have declared `PerMonitorV2`
      awareness since 2026-10-14 (`c2b39b5`) and nothing in `vexelray` reads a monitor's scale, so, as read from the
      source and **not yet seen in a running app**, `WindowMemory` saves physical px today and the UI draws at 100%
      on a scaled display.

- [ ] **The container gives a component a thread and a mailbox, and the colour rule is held; what is left is
      supervision's.**
      `Shell.lanes()` owns the application's threads and the generated wiring puts each `@Component` on one of
      them with its mailboxes, its wake and its drain-then-stop — `Lanes` in `-core` (pure JDK, so the
      container stays testable with no GPU) and `Placement` in `-shell` (a mailbox is atchung's, and that
      edge already falls there). The upstream half landed with it: `Gui` takes both lanes rather than
      building a `newCachedThreadPool` whatever it is handed, and closes only the lanes it built itself.

      **Why this blocks v1:** a rule that rejects code v1 accepted is a breaking change, so the copier and capture halves, the message-graph checks and supervision land before v1 or behind an opt-in. They also decide what a component owes the rest of the application, which is how every component is written.

      **Nineteen of [threading.md](threading.md)'s rules are now held.**  Eight came from these two objects, and
      none of those promotions needed the processor — they needed something to *be* the rule; four remain the
      processor's (2026-10-02). The `upstream` column is
      down to one entry, because T1.2 and T1.5 turned out to be the same change.

      **What is actually left** (reconciled 2026-11-16 with [threading.md](threading.md)'s matrix, rechecked
      2026-11-15). The colour rule is held whole: T2.4 for every payload, with ruling 6's collections and no copier,
      which is not needed; T2.5 by construction, since slow work is a `@Job` and nothing an application part is handed
      takes a function. The message-graph checks are held (T4.1, T4.3, T4.5) or withdrawn (T4.4). The handler lane is
      gone with 0.1, and its bound with it. Two things remain. A lane that has stopped draining is noticed and named
      (`Watchdog` and `Lanes.busy`, see *Build the liveness guarantee*), but on a timeout only: `Overrun` surfaced per
      lane is still the better signal ([components.md](components.md), section 6, *a build item*). And depth-first
      shutdown, T6.3, is open with T3.4: the tree's first reason, supervision, was answered per lane instead, so both
      are owed a re-argument and expected to move after v1 (and the tree spiked at zero changed signatures, *Spike the
      extension test* below).

      **Ruled 2026-09-28: the component model — multithreaded by default — is a design seam frozen at v1.** Groups, lanes, channels, loss
      classes and supervision are not deferred behind the version number: v1 ships them declared, checked and
      frozen, or it does not ship. That makes the declaration side a v1 build item and not a later feature, and
      it makes the eight decisions in the threading audit (the imperative path, public `Shell.place`, `lane`,
      group = lane, the `@Subscribe` defaults, supervision, the landing rule for checks, the tree) rulings owed
      before the seam is built. There is no single document for it yet; see the overview entry below.

      **Ruled: there is a default component lane, and it is not the GUI main thread.** A component that
      declares no `lane` runs on it, so all such components share one thread by default; `lane` is an optional
      override, and two components naming the same lane share that one instead. The main thread stays a
      separate colour (`@MainThread`, never a lane), and the default lane is a lane of its own beside the
      handler and offload lanes in `Lanes`. The default is the contract, because moving it later changes timing
      and blocking behaviour without a compile error. This is what makes *multithreaded by default* cheap: the
      thread count does not grow with the component count, and a plain service costs nothing to make a
      component. **What it costs:** one slow component holds up every other on the
      default lane, so isolating one is `lane = "..."`, and supervision has to name a *lane* that has stopped
      draining, not only a component.

      **Built:** `@Component`'s `lane` is optional and defaults to `Component.DEFAULT_LANE` (`"<default>"`),
      which is one shared placement, so one thread. It is reserved by construction: the processor requires an
      explicit lane to be a name (`[A-Za-z][A-Za-z0-9._-]*`), which the default is not. Nothing to bound: the
      lane is one thread and each mailbox already has a capacity. Default-lane components may hold each other
      and not a named-lane one (T2.3).

      **Ruled: the default lane is under supervision.** The framework watches it always on, as `Stalls` does
      the main thread, and a lane that has stopped draining is reported by name. That puts the per-lane
      liveness signal in `Lanes` and `Placement` on the v1 build list, at least for the default lane, and it
      is the case that made the observer more than optional: one slow component holds up every other on it.
      **What supervision does is still only report**, and that is frozen: a component's failure never stops
      the others, a stalled lane is named and not killed by the framework on its own, and richer policies are
      additive (superseded below: the default action is now not contractual). **Corrected 2026-10-01:**
      *a component's failure never stops the others* is true of a failure and false of falling behind, because a
      full FAIL mailbox halts the process on purpose ([components.md](components.md), ruling 5). **Corrected again
      2026-10-18, and now false of a failure too:** ruled that every failure is either declared and handled or ends
      the application, so a handler that throws halts through the fault policy rather than being logged and drained
      past (components.md, section 10). What stays true is that a *stall* is named and not killed. **Answered, accepted
      as recommended 2026-10-01** (components.md, section 6): the threshold is `LivenessPolicy`'s, every lane is
      supervised the same way because the mechanism is per lane, and a report is a `Stalled` on the bus and the
      `Context` the policy is handed, never an enum return.

      **Ruled: the liveness guarantee** ([v1.md](v1.md#the-liveness-guarantee)). A wedged component never
      stops the window responding, the user always being able to close, or the application ending itself. That
      turns three things into v1 items: main-thread code may not send on a blocking channel (a processor check,
      and `Backpressure.BLOCK` from the main thread is the freeze the upstream-topics entry already found),
      close has a total bound after which the process halts, and the watchdog is a thread on no lane with an
      explicit `halt`. **To confirm:** the bound (a number and where it is set), and whether a user's close
      halting the process after it is a default action. It is user-directed rather than autonomous, so
      recommended yes. **Test it in W2:** a *wedge* button, then assert the window still repaints and takes
      input, and that close exits within the bound.

      **Ruled: what a wedge does is a policy the application can override, and the default is not part of the
      contract.** The frozen parts are the liveness guarantee and the seam that takes the policy, a provider
      handed back like the look and the input backend, told what happened and acting through a context object
      (`exit` now, `restart` later), never returning an enum. The default today is report and then exit,
      matching the bus-fault precedent. The target is a main-thread fallback offering the user a restart.
      **Realism, unverified:** a fallback on the main thread works for a wedged *lane*, because the default
      lane is not the main thread, and cannot work for a wedged main thread, where the way out is halt.
      *Restart* comes in two sizes. Relaunching the process (start a new one from the same command, then halt)
      is small and needs only what the app already persists. Restarting components in place is not: Java
      cannot stop a wedged thread, so the old one would be abandoned and could wake later on stale state, and
      the container builds each part once, so it would need a rebuildable subtree and the tree's depth-first
      teardown (T6.3), which is unbuilt. Do the first as the target and leave the second to an opt-in policy.
      A default of *exit* on a stall also throws away unsaved work, so the threshold has to be long and the
      policy needs a bounded chance to save first.

- [ ] **One seam carries three of the four differentiators, and it is the one not built.** A
      `@Subscribe` that generates its `Pump` registration in `ATTACH` and its teardown in the
      `Disposer` is at once the actor model's substrate (above), the extension and macro API, and the
      reactive half of automation. That third one is easy to miss: `Automation` is command-in,
      response-out — `click`, `type`, `shot`, `await` — so a user-authored macro can *drive* the
      application but cannot *react* to it, and an extension that wants to run when something happens
      has nowhere to attach. All three want the same thing, which is why it is worth building once
      rather than three times.

      **Why this blocks v1:** the [extension test](v1.md#the-extension-test) fails on it twice: elektro-Q and reactive automation have nowhere to attach without it. It is also where a component declares its channels, so it reshapes component code written before it exists.

      **First slice built (component mailboxes).** `@Subscribe(topic, overflow = FAIL, capacity = 64)` on a
      `@Component` method registers a mailbox on the component's lane where the wiring constructs it, with the
      payload type taken from the method's one parameter; the placement's close is the teardown, so there is
      nothing to generate for it. `@Publishes` declares what a type or method sends on. Held by them: T4.1 (an
      edge and a sample on one topic, or one topic name with two payload types), T4.3 (a mailbox per method),
      and T4.7 (main-thread code declaring a send on a `BLOCK` topic). **Not built:** the rest of the seam. A
      `@Subscribe` that is not on a component (an extension or a macro, which is the whole point of the entry),
      registration in `ATTACH` and teardown through the `Disposer` for something that is not a placement, and `Fold`
      (the blocking-cycle check, T4.4, is built, and the graph is exposed as generated data, T4.5, 2026-10-19: the
      wiring's `BUS_GRAPH`, for the Inspector's bus circuit). The three
      `@Subscribe` defaults (FAIL, 64, registered at construction and started with the lane) were
      accepted as recommended on 2026-10-01 and are frozen, capacity included ([components.md](components.md),
      ruling 5), because changing 64 later changes whether an application dies under a burst.

      **Ruled 2026-11-16: an extension is a component in a starter, and `@Subscribe` stays on components and
      views.** A starter's `@Configuration(components = ...)` already brings `@Component` classes compiled in
      another jar, with their mailboxes, lanes and checks, so elektro-Q or any other extension needs no new seam.
      Reason: every threading rule (lanes, ownership, T4.4, T4.5's graph, the step and delivery body checks) already
      holds for a component; a free `@Subscribe` would need each re-derived for something with no owner and no
      lane, and its cost (one lane and one mailbox, shared by default) is what makes it checkable. **The reactive
      half of automation is the socket's, not a subscription in the application:** `hear <Payload> [key]` records
      that topic's messages into a bounded recorder, and `await heard <Payload> [text]` waits for one. **Built
      2026-11-16** (`vexelray-gui-automation`'s `Hearing`, `Wiring.topics()`, the Driver; witnessed in
      `GeneratedProjectTest`), with `heard` to read and `unhear` to stop. The recorder is an inline subscription
      that does on the sender's thread only what a mailbox enqueue does (a lock, a store into a preallocated ring of
      256, a counter), not a pumped mailbox, because the reply must say how many were dropped and atchung's lossy
      policy cannot count them, while `FAIL` would end the application and `BLOCK` would make it wait on an agent; topic names come from `BUS_GRAPH`, so only a channel that exists can be named, and a message
      is written with its record's `toString`, so nothing reflects. **Not covered, deliberately:** macros as code
      loaded at run time. That is a plugin loader, a separate question native-image makes hard, and no witness asks
      for it.

- [ ] **Nothing in the model covers work that outlasts a frame, and the stack already named the
      answer.** `kronometer/docs/architecture.md` §10 specifies it: *"`offload(work)` remains available
      for work that is genuinely unbounded — file I/O, network, image decode — moving it to an ordinary
      executor (**its own**, never the kernel's single carrier) and delivering completion as a timeline
      event."* Specified and unbuilt — `offload` appears in no Java source in that repo. The framework
      wants the same lane, and naming it here is what stops the component model being read as the answer
      to a question it does not answer.

      **Why this blocks v1:** the completion path is what application code will call to get a result back onto the frame loop. The pool is the easy half; the way back through the timeline is the API.

      **A pool does not contradict static placement.** A component is placed statically because it is
      stateful and ordered; an offloaded task is stateless and unordered, so there is nothing to confine
      and no sequence to keep. The edge is policed by [the crossing
      rule](architecture.md#what-may-cross-a-lane-and-what-crossing-does-to-it) — a value crossing a lane
      arrives as if it had crossed a wire — which makes an offloaded lambda that captures a component's
      state a compile error rather than a race. Capture is the one case the rule refuses rather than
      copies, because a lambda closes over a reference and no copier can be slipped in behind it.

      **Platform threads, and the reason is not the component one.** Blocking I/O is the textbook
      virtual-thread case, but §3.1 records that `jdk.virtualThreadScheduler.parallelism` is a global JVM
      property with *"no public per-thread scheduler"* in JDK 25 — so an application that takes
      Kronometer's 3× baton flag has no second carrier to give this pool, and the obvious choice is the
      documented deadlock again. That flag is the application's and correctness never depends on it, so
      the framework's default has to be the one that is right when it *is* set.

      **The completion path is the content; the pool is the boring half.** A result is published on a
      `Topic` and folded into a `Cell` by `KronBridge`, or dropped on a queue drained in
      `FrameStage.APP` — the two doors that already exist, and `APP`'s own list is *"a history to
      restore, a file to open, a preview to render."* What an offload thread must never do is touch the
      tree or the timeline in place.

      **The lane now exists.** `Lanes.offload()` is bounded, platform, and separate from the handler lane;
      `Gui.offload()` is the same lane reached from a widget. Two lanes rather than one, mirroring the split
      Kronometer already makes between the precompute pool and `offload`.

      **What this entry got wrong is worth keeping.** It said `FileActions` called `Files.write` and a
      blocking `FileDialog.save` *"inline on a handler thread"*, sharing an unbounded lane with click
      dispatch. It did not: every command there goes through `GuiApp.post`, so the I/O was on the **GUI
      thread** — which is the right place for the dialog, whose contract requires it, and a worse place for
      the blocking call than the handler lane would have been. A read from a mount that had gone away held
      the frame loop rather than one document. Both are now on the offload lane and land back through
      `app.post`; the dialogs stay where they were. **The lesson is about the inventory, not the editor:** a
      claim about which thread something runs on was written once, was true once, and was not re-checked
      when `app.post` moved it.

      **Still to do**: `kronometer`'s own `offload` remains specified and unbuilt, and the framework does not
      yet route completions into the timeline — the second door (a `Topic` folded into a `Cell` by
      `KronBridge`) is unused, and everything that lands today takes the first one.

      **Found 2026-10-02, reading what `work` may do** (the callback that runs on the offload lane in
      `GuiApp.offload(work, landed, failed)`). Gaps in what is checked (an `Error` from `work` used to reach neither callback; since 2026-10-18 it
      reaches `failed`, wrapped in an `ExecutionException`, and a `VirtualMachineError` is rethrown after):
      - **A send from `work` is invisible to T4.4.** `@Publishes` goes on a type or a method and a lambda has no
        declaration, so the cycle check cannot see that `work` blocks sending to a mailbox whose owner is waiting on
        this very job. A blocking cycle through an offloaded task is a deadlock nothing reports.
      - **The result `T` crosses a lane and is not run through T2.4**, and `landed` and `failed` always return to
        the main thread rather than to the caller's own lane, so a callback written on the handler lane that
        captures handler state races. Delivering completion to the owner's lane, or as a message to a component's
        own `@Subscribe`, would remove the capture question for those two. Only `work` would be left with it.
      - **Cancellation and interrupt do not reach it** (already listed under *Build the liveness guarantee*): the
        offload pool is not in a `ThreadGroup`.
      - **Unverified:** whether `work` mutating a `Node` directly is legal. `Gui.async`'s Javadoc says a result
        can come back "through a node mutation"; this entry says `work` must never touch the tree in place.

- [ ] **The wiring is generated; what it does not do yet.** The processor writes `<App>Wiring` from
      `@VexelApp`, `@Provides`, `@Component`, `@Setting`, `@BeforeFrame`, `@OnMode` and `@ConditionalOnType`,
      the `vexel-desktop` template ships a `Recipes` configuration instead of a hand-written wiring, and
      `-Pacceptance` builds and drives the result. The **resolution rules are the contract** — an application depends on which provider satisfies a parameter without ever writing it — so the decisions below are v1 items and the additions are not. Each bullet says which:
      - **Additive, once the rule is written.** **Most of the framework's defaults still cannot be replaced.** The look, the input backend and the
        clipboard can — a `@Provides` returning one is handed back to `Shell` (see architecture.md, *the
        framework's own defaults are handed back*). So can the icon, which is named rather than provided:
        `@VexelApp(icon)`, falling back to the framework's mark (architecture.md, *the application's mark*).
        Window memory, the dialogs and pacing cannot, and the README lists them among the defaults. Each wants a
        reason to be replaced before it gets a setter; none has one on the stack yet.
      - **Ruled and built 2026-10-18: a provider returning `null` is passed on and reported once.** The generated
        wiring calls `Absences` (`-shell`), one WARN on `framework.wiring` naming the provider and each part built
        with the null (named in atchung's logging.md). **Why:** `@Provides` already promised it, an application returning null on purpose keeps
        working, and a startup error would have needed an "optional" annotation to say which nulls are meant.
      - **Ruled 2026-10-18: types match exactly.** A parameter asking for an interface is resolved only by a provider
        returning that interface, never by one returning a subtype. **Why:** the two directions are not symmetric.
        Allowing a subtype later, and only where there is no exact match, turns errors into successes and changes
        nothing that compiled; allowing it now means an application that adds a second subtype of something a
        parameter asks for stops compiling on an ambiguity it never wrote. Exact is the one that keeps the door
        open.
      - **Additive.** **One round.** The graph is taken in the round the `@VexelApp` is seen, which is every source of a
        clean build; anything another processor generates in a later round is not in it.
      - **Decide now.** **Two promises need a method body.** A `@Provides` calling another directly, and T2.5's capture
        rule, are both about what code *does* rather than what it declares. The Trees API can read them;
        doing so is a decision, since *the processor reads declarations* is load-bearing in
        architecture.md's argument about placement.
        **Found 2026-10-02 while scoping T2.5, and it corrects components.md:** capture cannot be made impossible by
        construction. Offload is an `Executor` (`Lanes.offload()`, `Gui.offload()`) and `GuiApp.offload(Callable, Consumer,
        Consumer)`, and Java has no type that refuses a lambda that closes over something. So the choices are a check
        that reads the lambda through the Trees API with attribution, from a javac task listener (accurate: it resolves
        each name to a local, a field or `this`, and runs `Shareable` on what it finds; and the heaviest piece in the
        processor, which has never run outside the annotation rounds), or leaving T2.5 as a rule the reader keeps. A
        syntactic check without attribution is not an option: it cannot tell a captured local from a class name.
        **Ruled and built 2026-10-26: the third option** ([components.md](components.md), section 10): slow work as a
        declared `@Job` whose result is published on a reply topic, so there is no lambda to capture with and the
        check reads declarations only. The template's disk work is four jobs. **Withdrawn since, checked 2026-11-15:**
        an application part may not take `Lanes` (the processor's `Framework.REFUSED`, naming `@Job` as the fix), nor
        the `Shell`; `vexelray-gui` has no public `offload` or `async` left; and the template's Markdown spans are a job
        (`MarkText`), since a `List<Span>` crosses in a payload (ROADMAP fork 6).
      - **Before v1, with the component model.** **Done 2026-10-02:** the copier's check half (a `@Subscribe` payload must be deeply immutable) and the blocking-cycle
        check (T4.4). **Additive, not built:** the generated copier. **Done 2026-10-19:** the graph exposed as data (the wiring's
        `BUS_GRAPH`, vexelray-inspector `docs/bus-circuit.md`).

- [ ] **`vexelray-engine` is a second composition root, and `GuiApp` is the first.** The new module (in
      `../vexelray`) exists because *"six demos each carry a copy of eighty lines of
      instance/device/swapchain/presenter wiring"* — and `GuiApp` is a seventh, doing `new
      VulkanInstance`, `selectGraphicsPresentDevice`, `new VulkanDevice` and driving `WindowedPresenter`
      itself. Nothing is broken by that refactor: it kept every prior constructor and `Config` form
      deliberately, so the stack still compiles and this repo's tests pass against it. But
      `VexelEngine.create` resolves an `EngineProvider` through `ServiceLoader`, so if `GuiApp` is ever
      rebuilt on it the stack acquires reachability metadata an application inherits and this framework
      does not yet aggregate — the open question architecture.md already calls *"probably the
      highest-leverage feature not yet listed."* Nothing to do here until that seam moves; recorded so
      it is not a surprise when it does.

      **Why this blocks v1:** which root owns device creation decides what reachability metadata an application inherits, and so the build shape. Nothing to write until that seam moves, but the decision precedes the BOM.

- [ ] **What `Shell` hands over is the seventh surface, and it bounds the other six.** `Shell` returns
      `Gui`, `GuiApp`, `KronoGui`, `TitleBar`, `Settings` and `Atchung`, and since October `ComputeQueue`
      (`Shell.computeQueue`) and `dev.vexelray.os.Icon` (`Shell.windowMark`); `Windows`, `Window` and `Dialogs`
      are the framework's own and hand over `Gui`, `TitleBar` and `Modal` in turn (`WindowMemory` and
      `CloseRequest` are no longer handed over at all, since 2026-10-11). So an application holds
      `vexelray-gui`'s and `atchung`'s types directly and v1 is only as
      stable as they are. Either those repos freeze what is exposed, or `Shell` stops exposing it — a
      wrapper per type, or fewer accessors. A decision rather than a task, and it wants making per
      accessor rather than once. Every side of the edge is the author's own, which makes freezing cheap
      and makes not deciding the only expensive choice.

      **Ruled 2026-09-28: `Gui` is frozen** — the subset applications use, with the remainder marked
      experimental. `vexelray-gui/docs/plans/gui-decomposition.md` reports all seven decomposition steps done, and
      the last app-facing removal from `Gui` was `onCaretHit`/`onCaretDrag` on 2026-08-14; nothing local calls
      them. Still to do: classify the ~100 methods, and give `vexelray-gui` a marker of its own, since the
      framework's `@Stability` sits above it in the dependency order.

      **Ruled 2026-09-28: hide or delete what nothing needs; delete is preferred.** The `Shell.dialogs()` of the
      time was deleted: no caller, and it was not an injectable root anyone had a use for (the name came back on
      2026-10-11 for something else, the `Dialogs` root). Open then: `memory()` was an injectable root in the
      processor's table, and the text editor port had needed `WindowMemory` injected (architecture.md, *what
      porting the text editor found*), so *no caller* was partly the deleted witness. `app()` could not simply go:
      `Driver`, in a separate module, reached the window's `WindowControls` through it, so the choice was a
      narrower accessor for exactly that, or an explicit host seam.

      **Done 2026-10-11, on that ruling.** `memory()` is deleted, accessor and root: the windows that used it (the
      calculator's settings, W2's tool window) are remembered through `Windows` now, and a census of every
      application on the stack found no other caller. `Driver` reaches the windows through `Windows.views()`, the
      narrower accessor, and not the `GuiApp`.

      **Ruled 2026-10-11: `app()` stays, as the device and not the windows.** Reason: the same census found every
      remaining use of `GuiApp` is the device or a dialog — Rasterware's and Vexplore's textures, the fluid and rigid
      simulators' viewports and compute, and the dialogs of the text editor, Vexplore and Rasterware — and none is window
      management, which is all `Windows` now covers. The device is the main thread's by rule, so a recipe taking it
      is `@MainThread` correctly, and a narrower type for it would be the same boundary under another name. The
      dialogs are the `Window` seam entry's own bullet and move off it there. They have (`Dialogs`, the same day),
      and so has the one window-management use the census missed (Rasterware's viewer closing the main window, now
      `windows.main().close()`), so what is left behind the `GuiApp` is the device and nothing else: textures,
      viewports and compute.

      **Ruled 2026-11-16: `GuiApp` leaves the roots once each device use has a narrow root of its own; until then
      it stays.** Reason: it still offers `post(Runnable)`, the door T7.1 closes, so every part that takes it holds
      more than the device. The 2026-10-11 reason (a narrower type is the same boundary under another name) stopped
      holding when `Feeds`, `ComputeQueue` and `@Draw` became the narrower types for viewports and compute. A census
      the same day found the remaining takers: `vexelray-codec`'s `Textures` (`picture`, `stream`, `release`, through
      `ImageStarter`), and the rigid and fluid demos' `Session` (viewports and compute, which port onto the narrow
      types, step 5 of `vexelray-gui`'s sim plan). No new root is needed for pictures: `Feeds` (a root already) and
      `Feed.still` make a device picture from any thread, with the GPU-made mip chain `GuiApp.picture` gives, and a
      tree that names a feed lands and releases it itself (`DeviceImages`), so `Textures` ports onto them and loses
      its hops through `post` as well. `GuiApp` goes when the last taker has moved. **Codec moved 2026-11-16**
      (`vexelray-codec` `ccb0b7c`, with `Node.image(Feed, ImageRegion)` in gui-core): `ImageStarter` is a `@Provides
      Textures(Gui)` with no binding, and a view holds what its node shows through a `Plate`. **Its cost:** a
      one-slot device feed keeps its staging mapped for life, so a 1024 px still weighs about 9.3 MB where
      `GuiApp.picture` left 5.3 MB, and the same budget holds about 57% as many pictures. The fix is a write-once
      feed that frees its staging once landed (`vexelray`'s `FeedSlots`, gui-core's `Feed`), additive, filed in the
      codec's TODO. Left behind the `GuiApp`: the sim demos only. **The rest is
      frozen by marking:** `vexelray-gui` gets a stability marker of its own, every public method of `Gui`,
      `TitleBar`, `Keymap` and `Settings` a view can reach carries it, and a test fails on one that does not.
      **Built 2026-11-16** (`vexelray-gui` `ec6e05c5`, `87102b0c`, `docs/reference/stability.md`): `dev.vexelray.gui.core.
      Stability`, `FROZEN` or `EXPERIMENTAL`, CLASS retention, read by nothing at run time. A census of every
      application on disk and the template's `files/` set the marks: `FROZEN` is earned by use, or by being the
      plain other half of a used member, said in a comment; framework-only use freezes nothing, since the framework
      moves with that repo. `Gui` 44 frozen, 45 experimental; `TitleBar` 9 and 11; `Keymap` 6 and 17; `Settings` 17
      and 1. Twenty-one members only the host and widgets called (draw-needed and owed-frame bookkeeping, the
      animation clock, the drawn theme, focus state, drag sessions and the like) moved from `Gui` to `Seams`, and
      `releaseClaim(Node, Shortcut)`, kept only so old bytecode linked, is deleted. `StabilityMarksTest` in each
      owning module fails on an unmarked public member and on a census table that disagrees with the marks.
      **Left:** nested public types (`TitleBar.Wordmark`, `Keymap.Bound`) and the other types an application reaches
      (`Node`, `Theme`) are not marked; and vex-suite-common and the physics demos still call members that left `Gui` earlier, so they build only
      against an older `vexelray-gui` (Vexplore and the scheduler build and pass against it, checked 2026-11-21).

- [ ] **Witnesses: the abstractions have been drawn from one application shape.** The three ported
      applications were deleted on purpose, which was right, and for a while left one generated counter-style
      application validating everything. (Since then the template writes a text editor, and VexelRay IDE, the calculator,
      Vexplore, Rasterware and the simulation demos are generated from it; their findings are below. Most are
      one-window-plus-dialogs desktop applications; the calculator's settings and Vexplore's viewer are each one
      second window, and W1 is the one with several.) *One component is not a census* applies to the framework itself.
      Wants two or three generated applications that differ where it matters — several windows on one
      device, component-heavy with real placement, long-running with nothing to settle — each expected to
      find something, and each finding written up in architecture.md as the ports were. After the
      component model, since that is what they most need to exercise.

      **W2 (component-heavy) and W3 (long-running) are built** and pass: [what W2
      found](architecture.md#what-the-component-witness-found) is mostly confirmation plus two observations, and
      [what W3 found](architecture.md#what-the-long-running-witness-found) is two real findings, both filed below.
      **W1 (several windows on one device) is built, 2026-10-11, and passes**: [what W1
      found](architecture.md#what-the-two-window-witness-found) is what shaped the `Window` seam — named windows,
      the main window, the dialogs and the close gates — and found an upstream hang that is now fixed (the lost wake
      under *Upstream*). So all three are built; what is left is depth, not breadth: W2 lacks a wedge that ignores
      interrupts, which is what would make the halt backstop fire, and W3 is twenty seconds long, which rules out
      growth per tick and nothing slower.

- [ ] **Starters, a BOM, and the stack's reachability metadata.** The build shape is a contract: an
      application's dependency block and its `@VexelApp` are the first things it writes. One starter
      exists (`AutomationStarter`), so the abstraction is drawn from a single instance; a second starter
      is the test of it. The BOM and the aggregated native-image metadata are what make one dependency
      enough, and the metadata is what architecture.md calls *"probably the highest-leverage feature not
      yet listed."* After the component model, because what an application inherits depends on what the
      stack turns out to reach.

      **Ruled 2026-09-28: v1 may ship native on Windows only, provided adding another OS later needs no
      change to an existing application.** That makes where the metadata lives a v1 decision. It must be
      carried by each backend's jar (GraalVM merges `META-INF/native-image` from every jar on the classpath)
      or by a starter, never by a file in the application, or every new OS is an edit to every app. The
      per-OS backend selection in a starter has to meet the same test. **Corrected 2026-10-05:** this said no
      generated application had ever been built as a native image. The text editor, vexplore and mainframe now
      all are (Windows, GraalVM 25, `-Pnative` in each app), which is exactly the case the rule above warns
      about: each carries its own metadata and flags, see the next entry. `-acceptance` itself still stops at a
      JVM build.
      **Refined 2026-09-29: Windows is the v1 requirement; macOS is wanted but not required; Linux is in scope
      and will become load-bearing, but is not a priority until a distro is chosen and gives it a real build target.** The additivity test above applies to all of them, so what
      v1 must get right is where the metadata lives and how a backend is selected, not the number of backends.

      **Ruled: every native extension is cross-platform in theory, or wrapped in a facade for the future.**
      Platform-specific code never appears in a public signature or in an application's build. The stack already
      has the shape (`NativePlatform` behind a `ServiceLoader`, `InputBackend`, `ClipboardBackend`), so the rule
      is that a new native piece follows it and that an existing one which does not is a v1 fix. **To audit,
      unverified:** which native pieces have no facade today. The reachability report names FFM bindings in
      `vexelray-os-windows`, `tactroller-clipboard` and `tactroller-linux`, a native-file-dialog loader that
      extracts a library from a jar, and bundled `natives/` for image decoding.

- [ ] **Three applications carry their own native-image metadata and flags; it belongs upstream.** Found
      2026-10-05, building `text-editor-vexel-demo`, `vexplore` and `mainframe` as native executables (about
      30 to 40 s each, one 27 to 43 MB `.exe`, and each ran). Every one needed the same things written into
      the *application*: a `reachability-metadata.json` recorded by running the app on a JVM under the tracing
      agent, `-H:+ForeignAPISupport`, `--enable-native-access=ALL-UNNAMED`, and (mainframe, for
      `Arena.ofShared`) `-H:+SharedArenaSupport`. The first build of two of them failed at runtime, not at
      build time, on a missing FFM descriptor (`MissingForeignRegistrationError` in `User32.<clinit>`) or on
      `Arena.ofShared`, so what is missing shows only when the path runs. What the agents say belongs where:
      - **`vexelray-os-windows`:** the `Win32Window.wndProc` and `WindowsPlatform` reflection, the FFM downcall
        and upcall descriptors it binds, and the `NativePlatform` `META-INF/services` entry.
      - **`tactroller-windows`:** `WindowsInputBackend` and `WindowsRawInputHub` reflection, the `InputBackend`
        service entry, their descriptors. **`tactroller-clipboard`:** its descriptors.
      - **`vexelray-gui-nfd`:** the `natives/windows-x64/nfd.dll` resource and its downcalls. Whether its
        loader, which extracts a library from a jar, works in a native image is **not known**: the dialogs were
        never opened (`ottermate` cannot click a native dialog).
      - **The jars that own them:** the shader `.spv` and text-atlas resources (`vexelray-gui-draw`,
        `vexelray-text`, `supirvast`), and the joni `tables/*.bin`, TM4E reflection and signed-jar workaround
        (a text-highlighting module or the editor's own starter, not each app).
      - **A starter or the BOM:** the `-H` flags and `--enable-native-access`, the `native` profile itself, and
        the generic `java.awt`, `java2d`, ImageIO, `sun.security.provider.*` and `awt_en` entries.
      - **Already duplicated:** `vexelray-gui-demo` carries nearly identical metadata. Consolidate it into
        the same place rather than a fourth copy.
      **Why this blocks v1:** it is the ruling in the entry above, now with evidence: the metadata is carried by
      each backend's jar or a starter, never a file in the application, or every new OS or backend is an edit to
      every app. Today it is the other way round. **Unverified, for whoever moves it:** the metadata was
      traced from limited runs, so a path nobody exercised (the dialogs, the clipboard, mainframe's other
      shells) may still fail at runtime, and tracing is per application, so upstream metadata wants a trace of
      each backend's own test or demo rather than of an app.
      **Since 2026-10-09 the template writes the native build too** (`-Pnative`, `-Pnative-release`, the two
      editions, the icon, and a `reachability-metadata.json` holding only the entry point and the JDK entries the
      calculator's trace saw). That is the arrangement this entry says is wrong, now copied into every new
      project. It is the honest default until the profiles and flags have an upstream home, and it is small,
      because the libraries already carry their own metadata. When they move, the template's pom is the place
      to delete them from, with the five applications.

      **Ruled 2026-11-16: each jar carries its own metadata and its own flags; versions come from a BOM; the
      second starter is text highlighting.** Each library ships
      `META-INF/native-image/<groupId>/<artifactId>/reachability-metadata.json`, traced from its own tests or demo,
      and a `native-image.properties` whose `Args` are the flags that library needs (`-H:+ForeignAPISupport`,
      `--enable-native-access=ALL-UNNAMED`, `-H:+SharedArenaSupport` where an arena is shared). Reason: GraalVM
      merges both from every jar on the class path, so an application that depends on a backend inherits exactly
      what that backend needs and nothing is copied into the application, which is the additivity rule above
      with no starter in the way. A `vexelray-bom` (versions only, no parent, since an application keeps its own)
      lives in this repo. The second starter is text highlighting (joni, TM4E and their metadata), because the
      text editor and the IDE both need it, so the starter shape is tested by a real need rather than an invented
      one. The template's copied metadata and flags are deleted once the libraries carry theirs. **Where to doubt
      it:** a path nobody runs (NFD extracting its library) can still fail at run time; tracing each backend's own
      tests narrows that and does not close it.

      **Built 2026-11-16.** Every jar that binds FFM carries `native-image.properties` with the flags its own code
      needs (vexelray's os, vulkan, present-dxgi and engine-embedded modules; tactroller's clipboard, Linux and
      macOS backends; vex-suite-common's two pty modules; dxgi-bridge; supirvast's vastir-vulkan and vastir-tools;
      gui-core for its shared arena), where before most inherited them by another jar being on the class path.
      Each FFM library's `FunctionDescriptor`s were checked against its own metadata, which found 21 missing
      downcalls (vexelray-vulkan 8, engine-embedded 4 and it had none, dxgi-bridge 3, present-dxgi 1, tactroller-macos
      5 and it had none), and `-Pnative-trace` profiles traced the library tests of tactroller-windows, os-windows,
      pty-windows and nfd, which found nothing main code reaches missing. `vexelray-bom` (123 artifacts, one version
      property per repo) is a module here, and the template imports it and writes no metadata and no flags. Its
      witness: a generated project built native with nothing of its own, then saved, pasted through the Win32
      clipboard, and opened its windows under ottermate, with no registration errors. The apps' copies were the
      `java` launcher's JNI calls and the JDK's locale data, which a JVM trace records and a native image does not
      need, so they belonged nowhere.

      **Left:**
      - ~~The five applications and `vexelray-gui-demo` still carry those copies and pin their own versions.~~
        **Done 2026-11-21:** the calculator (`d154021`), the text editor (`e577dc7`), Vexplore (`a68d0e2`), MainFrame
        (`38190f2`) and the scheduler (`30290b4`) import the BOM and name no stack version; their metadata files are
        gone, the launcher's `main` entry included (no native run needed it), except the editor's fonts, wordmark and
        highlighting entries, which move with the highlighting starter. `mvn dependency:list` resolves identically
        before and after in every module, and the test counts are unchanged. The calculator, the editor and MainFrame
        were built native and driven under ottermate (a sum, an edit saved with highlighting drawn, a PowerShell tab
        running a command) with no registration error. `vexelray-gui-demo` (`871aa4b6`) lost its stale AWT, ImageIO
        and launcher entries but does **not** import the BOM, because the BOM is built after `vexelray-gui` and that
        would be the repo's first edge upward, breaking a fresh `bootstrap.sh`; its three last pins are managed in
        `vexelray-gui`'s root pom instead. MainFrame's FN-22 is resolved upstream. Not native-built: Vexplore, the
        scheduler and the demo. The text editor and MainFrame keep a `vexelray.version` property for the msdf
        plugin, which a BOM cannot manage.
      - ~~The text-highlighting starter.~~ **Built 2026-11-21** (`8656398`, `vexelray-framework-highlight`): the
        stack's second starter, and the first whose checks run where it is compiled (the processor is on its own
        `annotationProcessorPaths`). `HighlightStarter` provides `Colours` (a standard role-based table, every rule
        held at 4.5:1 on the page in both themes) and `Highlighting` from those colours and `All<Language>`, each a
        `@Default`, so an application overrides only what it needs. A `Language` is one shape for a bundled grammar,
        an application's own grammar and a language with its own `Lexer`, so the 16 bundled grammars are not a
        special case and nor is Pontif, which is now the editor's `Language.lexed` (`text-editor-vexel-demo`
        `5b3f8ac`). It depends on `-api` and gui-core and not `-shell`, so an application's `-core` takes it; a
        `@Component` taking `Highlighting` is refused (T2.6: a service with a lock), a job and a view may. It carries
        its own native metadata (the grammars, `tables/*.bin`, `ArrayList.clone` and `HashMap.clone`, never TM4E's
        `Raw*`), and the editor built native from it coloured Java, Markdown and Pontif under ottermate with no
        registration error. Two behaviour changes, both deliberate: a rule matches at a dot boundary, as TextMate's
        do (`keyword` colours `keyword.control`, not `keywords`); and a grammar that fails to compile is skipped and
        logged, where the editor's could throw `TMException` past its catch. **Unverified:** an application's own
        TextMate grammar in a native image (JVM tests only), and the release build.
      - `imagelib-wrapper-windows` registers no DLL resource. Vexplore links imagelib statically to keep 4 MB out
        of the image, so whether the jar registers it is a choice, not a gap.
      - `vexelray-audio-api` shares an arena and carries no flags.
      - Unverified: the Linux and macOS files on their own OS (macOS is written from source only), and NFD's dialogs
        in a native image. The BOM's sibling versions other than its own, tactroller's and the build plugins' are
        kept by hand.

- [ ] **The `Window` seam: built, and one choice left.** `memory()`, `app()` and one-off dialogs were each a singleton
      accessor in a world where a window is not, and every one of them had to say *which window*; adding that later
      would have changed the signatures applications call. Built 2026-10-11 and shaped by W1 ([what W1
      found](architecture.md#what-the-two-window-witness-found)), all of it not main-thread and safe from any thread:
      - **`Windows`**, a root from `GUI`. `windows.named(NamedWindow...)` declares a second window: the framework
        builds its tree at once (a `Gui` on a bus of its own and the application's lanes, the look, a title bar)
        and claims it at `ATTACH` (placement and zoom remembered under its name, the window mark, the bar's
        controls and instruments, the clipboard). `windows.main()` is the main window, whose `close` is quitting.
        `windows.views()` is what `Driver` reads. The calculator's settings window, Vexplore's viewer and W2's
        tool window each lost a `@MainThread` recipe (calculator FN-1, FN-2).
      - **`Dialogs`**, a root from `CONFIG`: a `Modal`, and NFD's open, folder and save pickers, parented to the
        main window and answered on the handler lane. A question asked before there is a window is held and asked
        once there is; a `@Provides Dialogs` (or `shell.dialogs(...)` by `WINDOW`) replaces the framework's, which
        is how a test answers. The text editor's `NativeDialogs`, Vexplore's `Chooser` and Rasterware's `Opener` were
        three copies of one class, each taking the `GuiApp`, and are gone (Vex FN-6's dialog half, FN-7).
        `Modals` stays a static, for MainFrame, which is hand-wired.
      - **`Window.onClose(CloseGate)`**, a close gate on any window, the main one included: two callbacks rather
        than gui-core's `CloseRequest`, which a test could not construct, so the gate a test calls is the gate the
        window calls (Vex FN-6's other half). Once per window, read when the close arrives. `Shell.onClose` is
        deleted; the template and the text editor arm `windows.main().onClose(actions::guardClose)`, and W1's
        palette asks before it closes.
      - **`memory()` is deleted**, accessor and root; **`app()` stays**, as the device (the ruling under *what
        `Shell` hands over* above).

      **Left: reopening what was open.** `WindowMemory` records whether a window was open (`wasOpen`), and nothing
      uses it, so a window open at quit is closed at the next launch. A choice to make deliberately, per window
      (`NamedWindow` is where it would be said), rather than a default to inherit. Additive, so not v1-blocking on
      its own; it stays here because it is the seam's.

- [ ] **Spike the extension test.** [v1.md](v1.md#how-future-proofness-is-measured): for each row of the
      extension table, a throwaway prototype against the API as it stands, and the number of existing
      signatures it forces to change recorded here. Candidates: the second window, a Linux backend,
      `@Subscribe`, supervision, a second starter. Zero is the target; anything else is fixed before the
      freeze. Do it with the witnesses, since both need the same applications.

      **Done 2026-10-02: the tree, 0.** A throwaway `@Component(parent = ...)` (an attribute defaulting to none; a child
      shares its parent's lane unless it names one; the parent is built first; a non-component parent or a parent
      cycle is an error) changed no existing signature and none of the 67 existing processor tests; `Shell`,
      `Placements`, `Lanes` and the runtime were not touched, since a lane is a string. Not spiked: child-before-
      parent shutdown, which falls out of reverse construction order but was not run, and supervision naming a
      subtree. The other rows follow.

      **The second window, 2026-10-11: built rather than spiked, 2.** `Windows` landed for real (W1), so the count is
      of the actual change: two existing signatures went, `Shell.memory()` and `Shell.onClose(Consumer<CloseRequest>)`,
      both deliberately and before the freeze, each replaced by a per-window form (`Windows`, `Window.onClose`).
      Everything else was additive: a new root, new types, no recipe signature forced to change.

      **Supervision, 2026-11-15: built rather than spiked, 0.** `e16ca6b` added the row's own example, `restart`, and
      the main thread's stall: `Context.restart()` and `LivenessPolicy.onMainThreadStall`, `mainThreadStallThreshold`
      and the `LOGIC_LANE` and `JOB_LANE` constants are default methods and constants, and `MainThreadContext` is a new
      type, so a policy written before compiles unchanged (counted from that commit's diff of `LivenessPolicy`, 2026-11-16).
      What it does not test is a richer action than `restart`; the seam taking one is the same context object. Left:
      the Linux backend and the second starter.

- [ ] **Build the liveness guarantee.** Designed in
      [architecture.md](architecture.md#a-wedged-component-cannot-freeze-the-window), contract in
      [v1.md](v1.md#the-liveness-guarantee). **Landed, all tested with no GPU:** each component thread in its
      own `ThreadGroup` with `Lanes.interruptLane`; a per-lane busy gauge (`Lanes.busy`, set around every
      `Placement` delivery, so parked is idle and *inside one delivery too long* is a stall); `Watchdog` in
      `-core`, a thread on no lane that reports each stalled delivery once and ends the process with
      `Runtime.halt` (status 1) when a deadline passes; `Disposer.beforeClose`, which arms a total bound on
      shutdown; and `LivenessPolicy`, handed back with `shell.liveness(...)` or a `@Provides` returning it, with
      a default for every part. **Defaults, not contract:** stall threshold 10 s, shutdown bound 10 s, exit grace
      30 s (the time a close gate's save prompt has before the process is ended anyway), and on a stall report
      then exit. All three durations are the policy's to override.

      **Built 2026-11-15:** the main thread is watched through `MainThreadBeat` (`-core`), written per frame and per
      park from the frame loop with volatile stores only. A main thread with no frame and no loop iteration for
      `mainThreadStallThreshold`, not parked and not in a native dialog the framework opened, has its stack read so the
      operating system's own modal loops inside the pump (a drag, the system menu, drag and drop) are left alone; it is
      published as `Stalled.MAIN` and goes to `onMainThreadStall(Stall, MainThreadContext)`, whose default is report
      then halt, and whose context offers only `halt` and `restart`, because a close gate would run on the stuck thread.
      `Context.restart()` relaunches the same command through `Shell.relaunch`'s mechanism after the close gate's grace,
      when the window closes or on the watchdog's way out (`Watchdog.beforeHalt`), and exits instead when the command is
      unknown or the run is driven by automation, whose harness would not know the new process. The job lane's workers
      are a group of their own (`"job"`), where before a submission from the logic lane put its worker in the logic
      lane's sweep; `interrupt` takes `Component.DEFAULT_LANE` for the logic lane; the processor refuses the
      framework's own lane names. 0.1's handler and offload pools are gone, so their cancellation item is closed.

      **Still to do:**
      - Verify under native-image: the group sweep, and that the main thread's stack keeps method names (an empty
        stack counts as serving the operating system, so the risk is a missed wedge, never a false halt).
      - Upstream, `vexelray-gui`: a *pumping* flag in `LoopCounters`, written where `GuiWindow.frame` calls
        `pumpEvents`, would replace the stack read with an exact signal and catch a wedge inside a pump callback.
      - W2 gets the *wedge* button and the assertions that the window keeps painting and close exits within the
        bound, plus a stuck main thread ending within the threshold and a drag held past it ending nothing.

- [ ] **A look is colour; shape, density and type are each widget's** (upstream, `vexelray-gui` and
      `vexelray-text`). Found by VexelRay IDE's retheme to a design mockup (FN-14 to FN-17): every colour landed through the
      palette, and nothing else did. Corner radii, border widths, padding, row heights and text sizes are literals in
      each widget, some repainted on every state change so they cannot be restyled after construction, and a role
      override is global (a quiet `LINE` for the cards quietens the dialogs too). The atlas is baked from two
      Noto faces, with no third face, weight, slant or tracking, and it lacks glyphs applications need (the
      calculator spells `≤` as `<=`, FN-3). `Span` carries a colour and no style. Vexplore's FN-6 is the same
      finding from the palette side. **Why this blocks v1:** how an application declares its fonts is build shape,
      which v1 freezes; `Node.font(int)` is the one text-styling call; `Span` is a record, so adding a style
      component later breaks its constructor and every deconstruction pattern; and turning widget literals into
      token reads moves every application's pixels. Shape and density tokens on `Theme` are additive (an interface
      with defaults); the fonts and `Span` are not.

      **Corrected 2026-11-16: the fonts half is largely built.** Families are baked at build time by the msdf
      plugin, `FontSet` matches faces CSS-style with per-glyph fallback, `@Provides FontSet` replaces the set, and
      `Span` carries `weight` and `slope`. **Ruled the same day: shape, density and type are `Theme` tokens whose
      defaults are today's literals.** `Theme` gains `shape()` (corner radii and border width), `density()`
      (padding and row-height steps) and `type()` (a size scale), each a default method returning a record; every
      widget literal becomes a token read, including what is repainted on a state change; a theme can be scoped to
      a subtree; and the standard set gains the math and arrow ranges. Reason: the defaults equal the literals, so
      no application's pixels move (the gate is pixel identity before and after), and the token records' fields
      come from FN-14 to FN-17 rather than a design-system wish list, because once named they are frozen.

      **Built 2026-11-16** (`vexelray-gui` `50d0ab5c` to `58f646bb`, `docs/reference/theming.md`). About 90 sites in 22
      widgets and the keymap editor read `Shape` (three corners, a `hairline` that stays 1 dp, a `stroke` that grows
      with text), `Density` (three paddings, a fixed `inset`, `rowInset`, `row`, `control`) and `Type` (`small`,
      `body`; every other size is `Type.BODY.times(k)`). A token is a `Length` resolved where the node is laid out,
      so what a widget repaints on a state change follows a swap too. `Node.theme(UnaryOperator<Theme>)` scopes a
      subtree, derived from the theme around it so a root swap still reaches it; one map lookup per node when no
      scope is set, nothing allocated on a repeated ask. The gate, `LookGateTest`, is 32 headless captures and every
      node's laid-out numbers, recorded before the change and identical after at tolerance zero; all 19 demo chapters
      also captured identical. `Type` has no heading or display step, because no widget sets one and so there was
      no literal to reproduce. The standard set already draws `≤ ≥ ≠ ∞ → ← ⇒` through the mono face's fallback
      (`MathGlyphsDrawTest`), so the calculator's FN-3 spelling is no longer needed; the rest of the arrows, `⌫` and
      the check mark need a third face (Noto Sans Math or Symbols 2), not yet added.

      **Since `d670aa52`** `Shape`, `Density` and `Type` are final classes with a private constructor, `STANDARD` and
      a wither per field, not records, so a field added after v1 (a heading size) is additive: the `Span` lesson.
      **Ruled the same day: a concentric inner corner is derived** (`Length.less`: the outer corner minus the inset
      between them, floored at zero), because it is a relation rather than a value, so a square theme squares it too.
      Only the find bar inside a text field is truly concentric, and it now derives its corner, bit-exact. The
      segment cells, property swatch strips and tree check boxes are not concentric today (deriving them would draw
      2.8 px, 0.6 px and nothing where 3.2 px is drawn), so they stay named constants until someone decides they
      should be, which moves pixels; so does the 0.35 rem tile corner. **Left:** values built from `gui.theme()` at construction
      (Relief rungs, ColorPicker chrome) follow the root theme, not a scope; and the third font face.

- [ ] **A legacy sweep: v1 keeps nothing for backwards compatibility.** The second v1 condition, in
      [v1.md](v1.md#what-must-not-remain). **Swept 2026-11-15, here and in the siblings:**
      - **This repo:** `--profile` is no longer a framework key (nothing honoured it; diagnostics' switch will be a
        namespaced key, v1.md's extension table says why); `VexelApplication` no longer wires the main tree's wake,
        which `GuiApp` does for every tree it presents; the `run` overload taking a window factory is package-private,
        for `WakeSeamsTest` alone; `AppInfo` carries no icon, since every application names its mark with
        `@VexelApp(icon)`. The imperative path went earlier (2026-10-01), and 0.1's handler lane with phase 5.
      - **vexelray-gui** (`a07a5913`): `Gui.hasPendingWork` and `Gui.keyRoutes` are gone, with the `KeyRouted`
        topic and the `Conduit`/`Provenance` stamping only it read; `Modals.install` is one form, taking the bus, a
        tree name and a look that may not be null (null used to mean the library's dark default, which a forgotten
        argument looked exactly like); `architecture.md` no longer calls `Length` or `Mutation` sealed.
      - **vexelray** (`7be0d6b`): `WindowConfig`'s 7-, 8-, 10- and 11-argument constructors and
        `SdfComposer.cameraBytes` are gone; so is the frames-in-flight knob (`EngineConfig.framesInFlight`,
        `MAX_FRAMES_IN_FLIGHT`), whose only legal value was 1, now `WindowedPresenter.FRAMES_IN_FLIGHT`. The
        colour-only constructors and `GraphicsPipeline.Config`'s short forms stay: colour-only rendering is a
        permanent case (every GUI window), so their javadoc now says what each is for rather than whom it was kept for.
      - **tactroller** (`273d115`): `InputFrame`'s five backward-compatible constructors are gone.

      **Left:** what `Shell` exposes of the siblings is reach rather than legacy, and is the *seventh surface* entry
      above. Run v1.md's word list (`for now`, `until`, `deliberately not`, `reserved`) again at the freeze pass.

- [ ] **The public surface has not had a freeze pass.** When the rest of this section is done: read every
      public type, `vexelray-runtime-api`'s and the runtime processor's semantics included (the framework is its GUI
      profile since the migration, and MQ1 ruled that v1 freezes them too; their drafts are marked experimental), and ask whether anything would be renamed or restructured today, fix it, then mark what
      is frozen. This is the step that turns *nothing known is wrong* into 1.0. It cannot start early,
      because it is meaningless while something above is open.

## Can land after v1

Additive: a constructor parameter with a default, a test, a deletion that changes no behaviour, a new
module behind a seam that already exists. Worth doing, and none of it waits for the freeze.

- [ ] **What writing the template's editor as flows left rough** (flows-first §5.4, 2026-12-20). Each is additive:
      - *The keymap is the last `Sender`*: a chord is declared with `keys.action(...).sends(sender, message)`. A
        `sends(topic, message)` would leave an application holding no sender at all.
      - *Every `Intent` starts two flows*, and one of them ends quietly: `closing`, which has ledger steps, and
        `viewCommands`, which must run on the view's own queue to act in the frame of the key.
      - *`-core`'s tests run the flows as chains, by hand.* `EditorTest` and `LaterTest` cannot see the flows, which
        name widgets in `-gui`, so each repeats the flows' links. A change to a flow made in one and not the other
        would pass both. The processor could write, beside the wiring, each flow's links over `-core`'s steps for a
        test to build, or the flows could be split at the widget.
      - *A node's own event can't start a flow* (flows-first §5.7, the calculator's FN-11). A double-click, a drag or a
        wheel heard with `gui.hear(node, NodeEvent...)` runs code and publishes nothing, so the interaction is a callback
        and the Inspector does not show it. A named node could publish its events with its address, as a widget does.
      - *A flow's address is checked by name, not by kind* (`FlowAddress`, 2026-12-22): one that starts on
        `Button.Pressed` at a text field's name passes, and still hears nothing. A widget could say its kind with its
        name. Nor is a message from a widget outside vexelray-gui checked (the terminal's), or a family's stem.
      - *A told step needs an adapter* (`static void x(View v, M m)`), one a flow, in every application: a reference to
        the view's own method would remove most of them.
      - *A public step in a `@Flows` class is part of the application's API by accident.* The wiring calls it from the
        top package. Generating the wiring's calls into the flows' own package would let them be package-private.

- [ ] **`WakeSeamsTest` still misses `ATTACH` under a full build's load** (`-shell`, found 2026-11-21). A cold Vulkan
      device takes 4 to 6 s on the development machine, so the wait for `ATTACH` was given its own bound
      (`Frames.BOUND`, 10 s, `1c23b17`) and passed 6 runs of 6 alone. During the highlight starter's first
      acceptance run both windowed cases missed it again, and passed alone and on a full rerun. Either a window
      start under load really exceeds 10 s, or something other than the device delays `ATTACH`; the run's log
      would say which, and neither is known. Not a v1 change: a test's bound and, if it is the second, a finding.

- [ ] **The template's `ViewTest.closingMoreUnsavedTabsThanAMailboxHoldsSavesAndClosesThemAll` failed once under a full
      build's load** (found 2026-11-23, during the first `-Pacceptance` run after `Routes` began refusing unscoped topics).
      Its discontinuity check saw the title and status change `f75.txt` → `f76.txt` in one frame, and a leading mark drop
      from `f99.txt`. It passed 5 of 5 alone and on a clean acceptance rerun. Either closing 100 tabs outruns a frame
      under load and the view writes two states into one, which would be a real cut, or the check samples frames
      unevenly. Not known which. Not a v1 change unless it is the first.

- [ ] **The processor can throw `NullPointerException` in `Topics.collect`** (`Topics.java:81`, where
      `Mirrors.element(...)` returns null). Found 2026-11-16 while censusing the stack for the T5.8 delivery check:
      compiling a generated project's `-gui` with plain `javac` and the processor, with no widget type named in the
      sources, gave spurious T2.4 *"Paint is not a type that can be checked"* errors and then the NPE; `mvn compile`
      of the same project is clean. Probably completion order: a type the processor asks for is not yet resolvable in
      that javac invocation. **Unverified** beyond that one run. A crash in the processor is the worst diagnostic it
      can give, so the fix is either to resolve the type robustly or to say which type could not be found and why.

- [ ] **`Relaunch` has only been seen under the JVM** (`-shell`, 2026-10-19). In a native image it restarts the image
      with its arguments and never calls `ManagementFactory`, but the call is still reachable, so build a native
      release and restart it in debug mode once. The JVM path rebuilds the launcher from the input arguments, the
      class path and `sun.java.command`, because `ProcessHandle.Info.arguments()` is empty on Windows; the process's
      own `GetCommandLineW` (vexelray-os already reads it, in `CommandLine`) would be exact on both, behind a
      `NativePlatform.commandLine()`.

- [x] **A light/dark switch, for an application that declares both looks** (`-shell`'s `Appearance` and
      `ThemeChoice`, `-core`'s `ThemeShifted`, `-template`; vexelray-gui throughout). Asked for 2026-10-21, after the
      scheduler retrospective. Done 2026-11-12.
      - **Ruled 2026-10-21: the application authors both themes, and the framework derives neither.** Reason:
        writing a design system takes under five minutes, and the two hand-tuned pairs on the stack
        (`Palette.DARK`/`LIGHT`, VexelRay IDE's `Look`) show that a light theme is not a reflection of a dark one. The
        light page sits at L 0.975, where a mirror gives 0.809. The accent goes from 0.6925 to 0.56, where a
        mirror gives 0.31. Shadow alpha goes from 0.55 to 0.18. A derived theme would be a guess that somebody
        then tunes by hand. So the choice appears only when `Appearance` carries a second theme.
      - **Ruled 2026-11-12: in the shared app menu, as a radio pair like the other settings in menus.** Reason, the
        author's: that is where it was asked for. And a look is a setting about the application, as its key bindings
        are, while a button at the bar's right is for a state a person has to see without asking.
      - **Ruled 2026-11-12: every API that takes a colour takes a name too, the colour forms stay, and the application
        is told when the look shifts.** Reason, the author's: themes are then easy to support from the first day, with
        no code, and the developer still has a control over how a shift happens when they need one. So a span, a
        picture's marks (`Ink`, with `Paint` an `Ink`), a cue, a drop indicator, an icon's tint, the modal dim and an
        instrument's mark and lamps take a `Role` beside a `Color`. A name no node's channel holds is resolved by the
        renderer each frame, and fades on one tree-wide amount (`PaintMotion.Channel.THEME`), so it changes with the
        nodes around it, not in one frame (checked: a code-block highlight was caught part-way in the same frame as the
        editor and title bar). The control is two-level: `Seams.onTheme` for a widget that worked something out from
        the theme (IconView's layered variant and outline), and `ThemeShifted`, a state message, for an application.
        Colours a widget's subject *is* (a colour picker's value, Oklab conversions, the paint motion's own plumbing)
        take colours only, since they are data, not styling.
      - **Done:** `Appearance.themes(light, dark)`; the *Theme* section of every bar's app menu; the choice saved as
        `theme=light|dark` and read in `GUI` before the first tree is themed; every tree that took the application's
        look follows a choice, and dialogs and later windows open in it. The template ships `Look.DARK` and
        `Look.LIGHT`, writes roles everywhere (Markdown included), and `LookTest` holds both looks to WCAG contrast.
        vexelray-gui's own early-resolved colours went to roles: the title bar's glyphs, the scrollbar, the drop
        indicators, the find highlight, the slider ticks, the tab indicator, the board's lift, a button's ripple.
      - **The processor accepts `Paint`, `Role` and `Ink` in a payload** (`Shareable.PAINTS`), beside `Feed` and
        `ImageSdg`: the template's Markdown job answers with spans in roles, and an open interface was refused as
        "unknown". A paint is a value by its type's contract (the reconciler skips a write equal to the last), so
        refusing it refused safe code.
      - **Done 2026-11-13: the key-bindings window is the framework's own** (`-shell`'s `KeyBindings`). It was
        vexelray-gui's `KeymapWindow`, whose tree and bar the framework did not hold: no mark and so no app menu, and a
        theme copied once at opening. Now it is declared through `Windows` as a satellite, as About is, so it wears
        the mark and the same app menu (Theme included), follows every choice, and opens by `show("keymap")` (FN-13
        below). The editor's Cancel is heard as `Button.PRESSED` at `KeymapEditor.cancelAddress()`, a message, where
        it was a package-private callback. `KeymapWindow` stays for an application without the framework, and now
        follows its opener's theme (`Seams.onTheme`). **One difference:** it took the opener's zoom at each opening
        and bound the zoom chords; as a framework satellite it has its own remembered zoom and no chords, as About
        does. Whether satellites should follow the main window's zoom is a question for all of them, not this one.
      - **Done 2026-11-13: a popped-out pane** (`Popout`, vexelray-gui) follows its host's theme (`Seams.onTheme`)
        where it copied it at the first pop, and its bar wears the host window's bar (`TitleBar.wear`): the mark,
        built again in the pane's tree, the About line and the same app menu, kept in step as they change, and no
        wordmark, as a satellite. A tree's bar is found by `TitleBar.of(gui)`, the first bar built in it. A mark an
        application built as a node (`TitleBar.icon(Node)`) is not copied, since a node belongs to one tree; such a
        pane shows no mark and so no app menu. No application on the stack uses `Popout` yet, so this is proved by
        `PopoutTest` and not yet in a running window.
      - **Not done: the applications' own colours.** The text editor, the IDE's scope colours and others still resolve
        `gui.theme().color(...)` early in places, and keep the look they started in until they adopt roles. The
        IDE's theme menu can now be the framework's.

- [ ] **A generated project names a build plugin that is not there** (`-template`'s `template.manifest`, found
      2026-11-12). `buildVersion` is filled from `vexelrayVersion`, `0.2.0-SNAPSHOT`, but `vexelray-build` is still
      `0.1.3-SNAPSHOT` on `develop` and nothing installs a `0.2.0-SNAPSHOT` of it. So `mvn compile` on a fresh project
      fails to resolve `vexelray-build-maven-plugin`. Either move `vexelray-build` to 0.2 with the engine, or give
      `buildVersion` a version of its own.

- [ ] **The camera records as well as photographs, for a person and for ottermate** (`vexelray-gui-core`'s
      `WindowInstrument` and `WindowControls`, `vexelray-gui-nfd`'s `SaveScreenshot`, `vexelray`'s presenter,
      `ffmpeg-wrapper`, ottermate). Asked for 2026-10-21, after the scheduler retrospective, which had to build a
      slow-motion switch, burst screenshots and a frame-step script to check that nothing changes in one frame.
      - **What the user sees:** the camera opens a menu (`WindowInstrument.menu`, the seam the automation plug
        already uses): *Take screenshot*, and *Record video to file…*. While recording, the mark and the tooltip say
        so (`Live`) and a click stops it. Later, *Take stills of contentful redraws*.
      - **Recommended, not ruled: one frame tap, three sinks.** A tap hands every frame the window *presents*, with
        its present time, to a sink. The sinks are a video file, a still per redraw, and ottermate's `film`
        (largest step between frames, the retrospective's spike detector). `capture` cannot be the tap: it forces
        a render and reads it back synchronously. A recorder must not cause frames, and must not stall the loop.
        So the readback copies into a ring of staging buffers and is mapped a frame or more later, on a worker.
        That is a presenter feature in `vexelray`, inside the frame budget.
      - **Decided 2026-10-21: AV1, in Matroska/WebM.** Why it fits (the recommendation's reasons, not yet weighed):
        it is royalty-free, with BSD-licensed encoders, where x264 is GPL. It has coding tools made for screen
        content, palette mode and intra block copy, which are what flat UI and text need. And Matroska stamps every
        frame with its own time, so a loop that presents nothing while idle is recorded as it happened, with no
        repeated frames. The pinned build already held the encoders and the Matroska muxer, so no library was
        added.
      - **Built 2026-10-21: the encoder, SVT-AV1 in real-time mode, with the GPU's as an option.**
        `ffmpeg-wrapper`'s `Ffmpeg.record` (a `Recording`: RGBA8 frames with their times in, AV1 in `.mkv` or
        `.webm` out) and `vexelray-codec-video`'s `Recorder` (offered frames from any thread, never waits, encodes
        on its own thread, drops and counts what it cannot queue). At 1080p it takes about 7 ms a frame in software
        and 4 ms with NVENC, on the Core Ultra 7 255HX laptop. `Encoder.HARDWARE` tries NVENC, then Quick Sync, then
        AMF, and falls back to SVT-AV1. libaom was ruled out as too slow. rav1e was not measured. Windows is built
        and tested. The Linux build script compiles the encoder in too, but has not been run on Linux yet, and
        VAAPI is not wired, so Intel and AMD GPUs on Linux record in software. Whether SVT-AV1's screen-content
        detection engages on a real window is not measured.
      - **Decided 2026-10-21: a window resized while recording stays on one canvas.** The recording is opened at
        the screen's size, and each frame goes at its top left, unscaled, on black. A larger frame is cut to fit.
        AV1 can change size from frame to frame, but Matroska's track header holds one size and players differ on
        which they believe. The canvas plays everywhere. Its black added 4% to the file, but the encoder works on
        the whole canvas, so CPU follows the screen's size, not the window's: about three times as much for a
        quarter-screen window. The tap
        hands over each frame at the window's size and the screen's size at the start, and the recorder handles
        the rest.
      - **Built 2026-10-21: the frame tap, the camera's menu, the save dialog and a `record` verb.** A person can
        start and stop a recording, and so can a script. What is where:
        - `vexelray`: `WindowPresenter.tap(FrameTap)`, and `FrameTapRing`, shared by `DxgiPresenter` and
          `WindowedPresenter`. Each presented frame is copied, in its own command buffer, into one of three mapped
          host-cached buffers, and handed over in order once its fence has signalled (`vkGetFenceStatus`, which
          never blocks). A frame that finds every buffer held is skipped, not waited for. The swapchain now asks for
          `TRANSFER_SRC`. `PresenterTapTest` covers the swapchain path on a real window.
        - `vexelray-gui-core`: `WindowControls.tap` and `workArea`. `WindowRecorder` is the seam a codec module
          fills through `ServiceLoader`, so the GUI links no encoder. `WindowRecording` holds the process's one
          recording: start, stop, the camera's `LIVE`, a file finished when its window closes, and a shutdown hook.
          `WindowInstrument.camera` and its filled-lens mark. An instrument's `menu` is now told its window.
        - `vexelray-gui-nfd`: `SaveRecording`, the menu (*Take screenshot…*, *Record video to file…* or
          *Stop recording*) and the save dialog. `SaveScreenshot.instrument()` returns it when a recorder is on
          the class path.
        - `vexelray-gui-automation`: `record <path>`, `record stop` and `record`. There is no ottermate `film`
          sink yet.
        - `vexelray-codec-record` (moved out of `vexelray-codec-video` on 2026-10-24): `WindowVideoRecorder`, encoding
          BGRA straight from the mapped buffer, with the last frame held until the stop (`Recording.repeat`).
        - `ffmpeg-wrapper`: a cluster closes every second and every packet is flushed, so a killed process leaves a
          file that plays.

        Checked on the video player under ottermate on Windows (DXGI): 1080p video in a 1280x760 window, 182
        frames in 7.3 s, none dropped. The frame recorded at the moment of a `shot` matched the screenshot at 38 dB.
        Stopping from the menu, closing the window and killing the process each leave a file that plays. **Not
        run on Linux.** The native save dialog was not driven, because a background run must not raise one at the
        person, so *Record video to file…* has been clicked by no one yet. `-Dvexelray.vulkan.validation` was
        not available, so the copies have not been checked by the validation layer.
      - **Built 2026-10-24: the encoder apart from the decoders, and in every application.** The user asked that
        recording add only the AV1 encoder. `ffmpeg-wrapper-record` (and `-record-windows`, `-record-linux`) is the
        recording half of ffmpeg-wrapper over an FFmpeg built from source with `--disable-everything` plus the four
        AV1 encoders, the Matroska and WebM muxers and the file protocol (14 MB of DLLs on Windows, against the
        decoding build's 125), its libraries suffixed `-rec` so both builds load in one process. `vexelray-codec-record`
        holds `Recorder` and `WindowVideoRecorder`. The template and every generated application depend on it, so
        every camera records. `bootstrap.sh` now installs ffmpeg-wrapper (building the encoder, which on Windows needs
        MSYS2) and vexelray-codec. A native image finds the encoder only in an `ffmpeg-record` folder beside its
        executable, so every native build (the template's too) stages one there as Rasterware stages `ffmpeg`
        (`ffmpeg-record-beside`, `ffmpeg-record-zip`, and `ffmpeg-record-tar` in `native-linux`), every
        `installer.json` installs it as `<id>-ffmpeg-record`, and `vexelray-dist/notices/notices.py` points every
        app's notices at FFmpeg's and SVT-AV1's licences and patent licence in that folder. Checked on the
        calculator's native debug build under ottermate (`record`, `record stop`: AV1 through SVT-AV1, no frame
        dropped). The Linux encoder build, and so the Linux staging, is written and not run.
      - **Built 2026-12-29: no FFmpeg in recording.** The user asked for it out: every application carried it only to
        record its window, and the LGPL's terms are why it had to sit in a folder of its own beside every executable.
        `vexelray-codec-record` now has the encoders in one library: the GPU's AV1 encoder through Vulkan Video, and
        SVT-AV1 (BSD), which records where no GPU can, and writes Matroska itself, in Java. **Ruled by the user: SVT-AV1
        behind Vulkan, not Vulkan alone,** because many machines have no Vulkan encoder (Intel's Windows driver has
        none). The library is a resource of the image, as imagelib's is on Linux, so the `ffmpeg-record` folder, its three
        build steps and its installer entry are gone from the template and every application. What the entries above say
        of `ffmpeg-wrapper-record` is history, and its modules are deleted. Tested on Windows with an NVIDIA
        GPU. **Not run:** Linux, an AMD GPU, and Vulkan's validation layer, which this machine does not have.
      - **Asked 2026-10-21: a stepped recording.** Kronometer drives the clock while recording, and each
        presented frame advances logical time by exactly one video frame, however long it took to draw, read back
        and encode. The window may stutter for the person watching it, but the file plays perfectly smoothly.
        `KronoGui.tick(Dur)`, "for a scripted or headless run", is the seam, and a stepped frame can afford a
        synchronous readback because the frame budget no longer applies.
        - **Prerequisite: one clock for everything that moves.** `InputDispatcher` steps the wheel glide and the
          focus ring's fade from `System.nanoTime()`, not from the kernel, so a stepped recording would play them
          at the wrong speed. The scheduler hit the same thing in slow motion (its FN-7, and the retrospective's
          global time scale). What is drawn reads the frame's time. Key repeat and double-click stay on the wall,
          because they measure a hand.
        - **The catch is input.** Logical time drifts from the wall, so a person's own timing is warped: a pause in
          which twenty slow frames were drawn plays back as a third of a second. A script driving in logical time
          (ottermate) does not have this problem.
        - **Recommended, not ruled: idle runs on the wall, motion runs on the step.** While nothing is animating,
          logical time follows the wall, and Matroska's per-frame times keep the pause as long as it was. While
          something is animating, time advances one step per frame. A person's pauses survive, every animation is
          smooth, and the only cost is that input arriving mid-animation waits for the next stepped frame.
      - **Open: when the stills mode takes a still.** A *contentful* redraw is a presented frame whose pixels
        differ from the last one. Many animation frames will qualify, so it wants a cap or a minimum step.

- [ ] **The template's navigator marks its row actions with text glyphs** (`Navigator.java`: `"›"` for Open,
      `"»"` for Show this folder). Since 2026-10-20 an icon the suite's set lacks is an application's own baked
      set (`src/main/icons`, the pom's `app-icons` profile, `vexelray-gui-icons/README.md`), and VexelRay IDE's navigator
      already moved: `Icon.CHEVRON_RIGHT` and its own `TextEditorIcon.MAKE_ROOT`. The template should follow, which
      means either shipping art in every new project or a `make-root`-like icon joining the suite's set; which one
      is the question. The rest of the stack's glyph-icons are listed by app: the inspector's fan (a drawing in three
      metals, animated, so not a one-colour field), VexelRay IDE's and the template's unsaved dot, and PictureViewer's Loop,
      which borrows `REFRESH`.

- [ ] **The template's `.gitignore` is five lines** (`-template`, `vexel-desktop/files/gitignore`): `target/`,
      `capture*.png` and three IDEs. It misses `.claude/`, which every sibling repo ignores by hand, along with the
      JVM's crash and profiling dumps, the native build's leftovers beside `target/`, and OS files. Found
      2026-10-20 in `vexelray-scheduler`, whose root `.gitignore` (`49a16b5`) is the one to copy: sections per
      source, `!**/src/**/target/` as `vexelray-gui` has it, and captures by name rather than a blanket `*.png`.
      Its Lean section is that repo's own and can stay there. The applications already generated (mainframe, VexelRay IDE,
      the calculator, Vexplore, the inspector) keep their copies until someone updates each by hand.

- [ ] **`VEXELRAY_AUTOMATION` opens the socket but does not set the log mode** (atchung `LogConfig`, or
      `-shell`'s `Logs.start`). `Driver` reads the variable since 2026-10-18; `LogConfig.systemSetting` maps the
      `automation` key to an environment variable named `AUTOMATION`, so a run asked for only through the
      environment logs in DEV mode rather than AUTOMATION. Decide whether the variable should also make a release
      binary, which has no socket, log as loudly.

- [ ] **Settings and the session are one file per application, written whole, and nothing stops two processes
      overwriting each other** (`vexelray-gui-core`: `Settings`, `AppHome`, `WindowMemory`). Found 2026-10-05
      planning the vexelray suite (the editor, vexplore and mainframe in one install, each spawning the
      others, one new window per spawn). `Settings.save()` writes every key it holds, from memory, to
      `~/.{app}/settings.properties`: atomic and thread-safe, but only within one process. `WindowMemory`
      keeps window placement and zoom in that same store, and an application keeps its open files there too.
      So two windows of one app each save their own stale view of every key and the last to close wins, and
      both write the same fixed `settings.properties.tmp`, so concurrent saves can clobber each other's temp
      file as well.
      - **Ruled 2026-10-05:** only an instance launched without arguments reads or writes the session
        (window, folder, open files). One started with paths, as a spawn from another app is, starts clean
        and saves nothing, or two windows overwrite each other and a one-file window drags the last project's
        tabs in. Wants an *ephemeral* switch (a `Shell` option, defaulting to today's behaviour) that
        `WindowMemory` and the session keys honour. The editor's side is in its own `docs/TODO.md`.
      - **Not ruled, recommended:** split general settings (theme, font, keybindings: shared by every window,
        wanted by every app) from the session (per instance). Save the settings by taking an OS lock
        (`FileChannel.tryLock` on a sidecar `.lock`: a created-if-absent lockfile goes stale when a JVM dies,
        and locking the file itself blocks the rename on Windows), re-reading, applying only the keys this
        process changed, writing a uniquely named temp file and moving it into place. The lock is short and
        never held across a dialog. Other windows may pick a change up from a `WatchService` or on focus;
        optional. Shared settings want a home shared across applications, where `AppHome` today is per
        application (`~/.{name}`), e.g. `~/.vexelray/`.
      - **Since 2026-11-01** keybindings are already split out: the framework's keymap keeps them in
        `keys.properties` beside the settings, written on each rebind. Two instances still each write their own
        whole map, so the last rebind wins; the lock-and-merge above would cover it with the rest.

      **Why after v1:** `Settings`' accessors and `save()` keep their signatures, the lock and merge are inside
      them, and the ephemeral switch is a new option with a default. The *`Window` seam* did not move it:
      `shell.memory()` is deleted and placement is per window inside the framework (`Windows`), so no application
      holds the store's session. **It moves to Blocks v1** if a shared home changes `AppHome.of`'s contract.

- [ ] **A shipped application and a drivable one are two builds, and each app now copies the arrangement.** Found
      2026-10-05, removing the console window from the native executables. The automation facility (`ottermate`)
      announces its port on stdout, so the first native builds were console-subsystem programs and a desktop
      shortcut flashed a console window; it also meant a shipped binary could open a driving socket. All three
      apps (text editor, vexplore, mainframe) now build two editions, each with the same shape:
      - **`-Pnative-release`:** `target/<name>.exe`, linked `/SUBSYSTEM:WINDOWS` with `/ENTRY:mainCRTStartup`
        (the image's entry is the C `main`, not `WinMain`; the PE header reads Subsystem 2), and the automation
        dependencies set to `test` scope through an `automation.scope` property, so the generated wiring does
        not contain them. Checked: with `--automation=0` there is no listening socket for the process, and the
        strings `AutomationServer` and `AutomationStarter` are in none of the release exes and in each debug one.
      - **`-Pnative`:** `target/<name>-debug.exe`, console subsystem, automation present, driven with `ottermate`
        and a screenshot taken for each app (the replies and byte counts were checked, not the pictures).
      - **What it cost each app:** a second source root per edition (`src/edition-debug`, `src/edition-release`)
        added by a build-helper property. Because the framework names starters in the `@VexelApp` annotation on
        the main class, vexplore and the editor each moved that annotation into a small class
        (`VexploreApp`, `TextEditorApp`) of which each edition has its own copy, differing only in `starters`;
        mainframe moved its socket code into a package-private `Driving` class that is empty in the release
        edition. The generated wiring was renamed with it.
      - **Not ruled, recommended upstream:** a parent-pom or BOM profile pair carrying the linker flags and the
        scope switch (the flags are now written three times); reachability metadata in the backend jars (see the
        *native-image metadata* entry, which also removes the trap vexplore fell into, a missing
        `-H:+SharedArenaSupport`); and a way to name a starter that depends on the build, so an application
        does not need two copies of its `@VexelApp` class. Substituting a source root from Maven is the
        awkward part of today's arrangement.
      - **Unverified:** that no console window appears for an instant. Only child `conhost` processes were
        looked for, not the window list. And `exec:exec` was not run after the change; `mvn test` passes.
      **Why after v1:** the profiles are build files, not an API. **It moves to Blocks v1** if the answer to
      *a starter that depends on the build* changes `@VexelApp`'s contract (a conditional `starters`), since that
      annotation is the first thing every application writes.

- [ ] **The full mailbox dump on a FAIL overflow, beyond the report that now exists.** A full FAIL mailbox halts
      the process on purpose ([components.md](components.md), ruling 5). **Done 2026-10-01, in atchung:**
      `MailboxOverflow`'s message now says who published the event that did not fit (thread name and the
      calling frame), when, and when the consumer last took a batch (or that it never has, and for how long since
      it subscribed), with no payload; `Faults` already writes that message to the log file and flushes before
      halting, so a framework change was not needed. The two readings it separates: drained a moment ago means the
      mailbox is too small, not drained for seconds or ever means the consumer is stuck. **Not done, and parked
      deliberately:** a separate file with every other mailbox's depth, each lane's busy state and every thread's
      stack grouped by lane (the consumer's stack is the "why"). If it is built: the overflow is detected on the
      publisher's thread holding the mailbox lock, so the writer has a deadline (about 2 s) and the process halts
      regardless, other mailboxes are read with a try-lock, and the file is forced to disk first. The watchdog's
      and the shutdown bound's halts leave no record either and could share it. A per-mailbox overflow handler
      was designed and dropped; see ruling 5. **A generated project needs the new atchung installed to see it.**

- [ ] **`-diagnostics`, and move `FpsProbe` into it.** It is `text-editor-vexel-demo`'s, about 250
      lines, and generic apart from the one thing that makes it worth having: it deliberately pokes
      each wake path — a timeline post, a node mutated off the frame thread, a handler that changes
      nothing — to prove each still produces a frame. That is what `--profile` should turn on, and it
      is the module the architecture doc already lists as the Actuator analogue. Until it exists,
      `profile` is a name `Launch` reserves and nothing in the framework honours — documented on
      `FRAMEWORK_KEYS` and in
      [architecture.md](architecture.md#the-two-reserved-keys), along with why the real fix is
      `@ConditionalOnType` and not a runtime check.

      **The module can land after v1; its name cannot wait.** A module name is Maven coordinates an application writes into its build, so it is chosen before the freeze even if the module is not. **The name is now taken upstream.** `../vexelray` ships a `vexelray-diagnostics` for a different
      thing — the channel a seam uses to say it silently dropped a capability (see **Next**). Two
      concepts, one name, one stack; this module wants a name of its own before it is written.

      **And most of it may already exist.** `atchung-probe` is described as *"the stack-wide profiling
      seam: off unless asked, free when off, and dependency-free so any layer can take it without
      taking the bus"*, with spans, counters, a resource ledger, a CSV correlation mode and a
      `CsvView` that hunts a run for stalls. `Pump` instruments itself with it and `Automation`
      already imports `Probe` and `Lane`. So `--profile` may be a few lines turning `Probe` on rather
      than a 250-line port, keeping from `FpsProbe` only the part that is genuinely its own — that it
      deliberately pokes each wake path to prove each still produces a frame. Worth checking before
      porting anything, and more so under the concurrency model, where *"why did we miss a frame"*
      becomes *"which component's mailbox"* and a probe already threaded through the bus is what
      answers it.

- [ ] **A second automation socket, if a second application ever wants one.** `Driver` binds one, for
      the `Gui` the framework built. `vexelray-designer` needs two — `tree` on the first does not list
      the viewport and `shot` on it photographs the wrong window — and places the second itself at
      `Driver.port() + 1`, so it never parses the flag but cannot ask the framework for the socket.
      The shape would be a `Driver.open(shell, gui, controls, offset)`. **Not yet**: one application
      is not a census, and the two things that make the designer's second driver awkward (a named
      window's controls arrive after the driver starts, and are replaced when it reopens) are facts
      about that window rather than about starting an application. Recorded so the second witness is
      recognised as one.

- [ ] **An application that configures a non-default zoom range will disagree with the text editor's
      other two windows.** `FolderWindow` and `EditorWindow` apply `Appearance.ZoomRange.DEFAULT`
      rather than the running application's, because both also run under MainFrame where there is no
      `Shell` to ask. Correct today, since nothing configures a range; wrong the moment something
      does. The fix is a constructor parameter defaulting to `DEFAULT`, and it is not worth the churn
      on two library classes until a host wants one.

- [ ] **`shell.wake(gui::onWork)` is redundant, and the framework should probably stop making the call.**
      `GuiApp.wireAllWakes` already does `Seams.of(gui).onWork(this::postWake)` for **every** tree it presents,
      re-checked each iteration, and says why: *"an application has more trees than it has main
      windows"*, so left to the application it is *"a line to repeat per window, correct on the window
      under test and missing on the one being used."* The framework's single call is the weaker version
      of the same thing — one tree, once — and deleting it changes nothing, which `WakeSeamsTest`'s
      falsification table records. Not obviously a deletion: the line documents that the framework
      knows the wake is owed. But it should say that rather than duplicate it, or a reader takes it for
      the thing that makes the wake happen.

- [ ] **`shell.deadline(() -> krono.kron().sleepTimeout().nanos())` is not covered by anything, and the
      reason is interesting enough to keep.** Deleting it fails no test: the clock's *wake* already
      brings the loop back whenever the timeline has work, so liveness survives without it and what the
      deadline buys is parking **until** the next moment rather than being nudged to it. That is a
      latency and power property, which is exactly the class `GuiApp.idleRefresh` calls *"bounded,
      uniform, and survivable"* — real, and invisible to an assertion about whether a frame arrived. It
      wants a timing assertion (a cue at a known moment fires within a few ms of it, and the loop woke
      once rather than a hundred times) or `atchung-probe`'s FRAME lane, which already instruments the
      wake/budget/frame chain. Parked until `--profile` is a real thing, since that is the same
      machinery.

- [ ] **Three of the six dropped-capability reports are routed and not asserted.** `InputBackend.open`,
      `InputBackend.perWindow` and `Driver.open` are covered — the first two by
      `DroppedCapabilitiesTest`, which gets its absence free because no tactroller platform module is on
      `-shell`'s test classpath, and the third by `DriverTest`'s malformed port, which is the one way a
      socket fails to bind before `shell.app()` is reached. The other three need a fault that cannot be
      arranged from a test: `InputBackend.attach` wants a backend that opens and will not bind,
      `ClipboardBackend.open` wants a machine with no clipboard, and `installMark` wants
      `setApplicationIcon` to throw. Each would need a seam taking the backend rather than opening it,
      which is more API than the assertion is worth today — recorded so the gap is a decision.

- [ ] **`PointerLock`'s state machine is asserted; the line that installs it is not.**
      `PointerLockTest` drives the threshold, the focus rule, the modes and the teardown against
      `PointerLock.Device`, which is the seam the previous entry turns down in general and which was
      worth it here because the thing behind it is a state machine rather than a one-line report. What
      is still taken on faith is `Seams.of(gui).onPointerLock(this::want)` — that the framework subscribes at
      all. Asserting it needs the dispatcher to fire the sink, which needs a press hit-tested against a
      laid-out tree, which is `vexelray-gui-harness` rather than a unit test. `WakeSeamsTest` already
      runs a real `GuiApp`, so the pattern exists; the missing part is a node that declares
      `dragLocksPointer` and a synthesised press over it.

- [ ] **Every animation starts with one or two frames 20 to 30 ms late.** Found by the pacing measurements
      ([what they found](architecture.md#what-the-pacing-measurements-found)): on a loop whose frame gap is a
      steady 6.94 ms, the first ~60 ms of a 600 ms pulse contains one gap of 20 to 30 ms at about 30 ms in and
      often a second at about 60 ms, three or four frames dropped each, every time, the third pulse included, so
      it is not first-run warm-up. It is the one place the measurements show the loop failing the goal that
      nothing ever hiccups. **Two stalls; one is explained.** **A (~29 ms at the click)** is the 60 Hz
      ceiling parking the loop for 16.6 ms just as a `krono.ramp` waits for its first tick, plus **Windows 11
      throttling the timer** for a window that is not in front, which stretches 16 ms to 28. The second half
      is confirmed and **fixed**: `vexelray-os-windows`'s `TimerResolution` makes both calls,
      `SetProcessInformation(ProcessPowerThrottling, IGNORE_TIMER_RESOLUTION)` and `timeBeginPeriod(1)`, while any
      window exists (reference-counted per window), which took A from ~29 ms to ~18 ms. `PacingMeasurementTest`
      now asserts it: no frame gap over 26 ms in the first 100 ms of a pulse. (`timeBeginPeriod(1)` alone does
      nothing, which is why it first looked ruled out.) A refusal by Windows is kept in
      `TimerResolution.problem()` and reported nowhere yet, because the os module has no `Diagnostics` to say it
      with; the shell could ask. The rest of A is the ceiling, so it goes with the `maxFrameRate` decision. **B (~21 ms at 27 to 60 ms in) is explained, and it is not the GPU**
      ([what the stall probes found](architecture.md#what-the-stall-probes-found)): the loop runs flat out for a
      few frames after a park, because every clock tick's wake ends the ceiling's park, and the compositor's
      present queue only pushes back once it is 3 to 5 frames deep. The wait is that queue draining. The fix that
      works, and needs no platform feature, is a ceiling that holds: re-park with a timed sleep (not
      `waitEvents`, which returns at once on an unread wake message), anchored at the frame start, set to the
      display's refresh interval. Measured with 6.944 ms, every pulse after the first runs 5.4 to 8.5 ms a frame
      from the first frame. The interval now comes from the window (`maxFrameRateToDisplay`);
      what remains is a per-monitor read, and the Linux and macOS sources. (`DwmFlush` also worked and is a flag, off:
      `-Dvexelray.present.flush=true`.) **A0, new:** in the *first* pulse only, the first tick takes
      4 to 6 ms to reach the animation (`kron.ramp`'s first spork), which is most likely cold code and is not a thread-hop cost
      (each baton pass is 50 to 100 us). Ruled out for both: a JVM pause, the uncommitted `GuiApp` draft, the wake path. A per-frame
      assertion belongs in `vexelray-gui-harness` once it is understood, since a frame-gap ceiling is the
      regression test for smoothness. **Not measured, and needs engine work:** input to glass. The engine
      enables only `VK_KHR_swapchain`, so `VK_KHR_present_wait` or `VK_GOOGLE_display_timing` means enabling the
      extension and its feature chain in `VulkanDevice` and adding the wait to `WindowedPresenter`, on a driver
      that may not offer either.

- [x] **A test for the second close gate.** Done 2026-10-11, without a `GuiApp`: the gate is `Window.onClose` now,
      which refuses a second on the same window whatever the phase, and `WindowsTest` covers it headless
      (`eachWindowHasAGateOfItsOwnAndOnlyOne`); W1 drives a gate on a real window.

- [ ] **The designer's comment describes the mode the framework does not use** (fix belongs in
      `vexelray-designer`). `Viewport.java` says *"turning is a displacement, so the pointer is held for
      the gesture and warped back each frame"* — warping is `PointerLockMode.RECENTER`, and
      `PointerLock` defaults to `RAW` precisely so that nothing warps and the cursor reappears where it
      vanished. The line was written when nothing carried the intent out at all, so it described an
      intention rather than an observation. Now that it does, the comment is the only place on the
      stack that still says the cursor moves.

- [ ] **A technique view is drawn again when nothing it shows changed** (fix belongs in `vexelray-gui-core`,
      `DeviceImages.takeLandings`; found 2026-11-15 reading it for the 3D viewport). Every frame that draws a node
      showing a `TechniqueView` records its techniques again, into the next of its three targets, so a cursor blinking
      or a tooltip fading elsewhere in the window re-renders the whole scene for every frame of that animation: for a
      fullscreen march or a heavy mesh scene, real GPU work for an identical picture. The window is retained and drawn
      on demand; the view is not. Everything its picture depends on is already known to the host: its params (`param`
      returns whether it changed), the slot each binding shows that frame, its size and its clear colour. When none
      changed, sample the target last drawn instead of recording. This leans on the view's existing contract that *a
      technique holds no clock and hears no message* (`TechniqueView`'s javadoc), so a technique that animates by itself
      was never legal; it is after v1 because skipping a draw breaks no application that keeps that contract. Its test:
      a view beside an animating node is recorded once, then again on a param change, a new slot and a resize.

### Found by Vexplore

The first application built on the generated template by someone other than its authors: a file explorer
(`../vexplore`, with [its own notes](https://github.com/sibarum/vexplore/blob/develop/docs/framework-notes.md)). Generating it, building it,
reaching a screenshot and driving it with `ottermate` all worked, and the layout came out close to the design on
the first build — so what follows is friction, not failure. Ordered by how early a newcomer meets it. None
of it would break an application compiled before it lands, which is why it is here and not above; **the first
two are the ones a new project meets before it has written a line**, and would be the first things to do if
onboarding is the goal.

- [x] **There is no route from the README to a project.** The README says what a project looks like and never how
      to get one. `new vexel-desktop` is in `mainframe`, whose `mainframe-dist` jar on disk fails with
      `NoClassDefFoundError: dev/mainframe/gui/desktop/Desktop$Apps`. What worked was a short Java program
      against `-template`'s `Catalogue.bundled()`, `Answers`, `Scaffold.of` and `Blueprint.Writing` — what
      `-acceptance`'s `Support.generate` already does. Fix: a `main` in `-template` (or a script beside it) taking
      `--in`, `--name`, `--group`, and a paragraph in the README. The `mainframe` route then becomes a second
      way to run the same thing rather than the only documented one.
      **Done:** `Generate` in `-template` (`GenerateTest`), and *Starting a project* in the README.

- [x] **The template's `Model` hands every application a race.** `Model.onChange` is `state.onCommit(...)`, which
      delivers on the committing thread *after* the compare-and-set, and the template says every handler commits from
      a worker pool. Two handlers finishing together deliver as version 6 then 5, or concurrently, so a `Ui.show(Doc)`
      written exactly as the template says can finish on a stale document, or run twice at once. Vexplore hit it as a
      rail with the wrong contents and rebuilt panels that lost their landmarks. Its `Model.onChange` now takes a
      lock and drops any document older than the last it delivered (tested with eight threads). Fix in the
      template's `Model` at least; better an ordered variant on atchung's `State` (`onCommitLatest`), since the
      shape is not specific to this framework. **Also in atchung:** `State.commit` counts a function that returned
      the same value as a new version, so re-announcing an unchanged selection wakes every listener; a
      `commitIfChanged` would remove a check every caller writes.
      **Done:** atchung's `State` gained `onCommitLatest` and `commitIfChanged` (tested there), and the template's
      `Model.onChange` is one line over `onCommitLatest`, with an eight-thread test in the generated `ModelTest`.
      A generated project now needs an atchung installed with those two methods.

- [x] **A `Wiring` keeps its parts private, so a capture or a test cannot reach the model.** `<App>Wiring` holds
      each part in a private field with no accessor. To put Vexplore in a known state for a screenshot it reads
      four system properties in `Startup`, applied after the first listing. A generated, test-visible
      `parts()` (or `Wiring.get(Class)`), returning what the `Recipes` built, would let `Capture` and a unit test
      drive the same objects a user does. Additive.
      **Done:** the generated wiring has a package-private accessor per part, named for its field (`wiring.model()`, `wiring.ui()`), typed and null before its phase; `VexelApplication.tree(new XWiring(), args)` leaves the caller holding the wiring. Not `parts()` or `get(Class)`: a lookup by class would be the reflection-shaped route this repo avoids.

- [ ] **`Recipes` can only say "after" by taking a parameter it does not use.** `Ui` needs the `Previewer`'s
      listener registered before it seeds the model, and the only way to say so is `ui(..., Previewer previewer, ...)`
      with the parameter unread. It works, and it is the right instinct that order comes from dependency — but a
      part that must come after another for *timing* and not for *data* has no name for that. `@Provides(after = ...)`
      would say it in the place a reader looks. Additive.

- [x] **The template ships `Capture.java` and the docs retire it.** `vexelray-gui/docs/reference/automation-cli.md`
      §2 and §7 call per-application `--capture` "correct about the chrome and silently wrong about the content"
      and list `mainframe-template`'s copy for removal; `-template`'s `files/Capture.java` is still generated and
      the README teaches `--capture out.png`. Vexplore has no viewport so it was right, and it was the fastest way
      to see a layout, but `ottermate`'s `shot` (the replacement) worked immediately once used. Decide: delete
      `Capture.java` and `--capture` from the template and teach `ottermate --launch ... shot`, or keep it and say
      when it lies. A POSIX-style path (`/c/Users/...`, from Git Bash) passed to `--capture` also ends in
      Maven's bare `Exit value: 1` with no message from the application.
      **Done, 2026-09-30: deleted.** Screenshots are `ottermate`'s only, now that it can set what a picture is of
      (`--zoom`, `--dpi`, `--size` in px or em, `--window`, and `windows` / `window` for several windows). The
      template's README has a *Taking a screenshot* section; `GeneratedProjectTest` drives the new verbs against
      a real window and checks the PNG is the size asked for.

- [x] **The generated `.gitignore` ignores every PNG.** `*.png` is meant for captures and also hides a project's
      `docs/` screenshots — silently, and this project began *from* a folder of them. Ignore `capture*.png` and
      `target/` instead, or add `!docs/**/*.png`.
      **Done:** the template ignores `capture*.png` and `target/`.

- [x] **Everything the template writes is one package of package-private classes.** Right for a counter and wrong
      for anything with a file system layer, so Vexplore's `files/` and `suggest/` are sub-packages with public
      types, testable with no window. Worth a paragraph in the README, *How it is put together*, on where a real
      application's non-GUI code goes and that it should be testable without a `Gui`; and possibly a second
      template that starts there.
      **Done (the paragraph):** in the README's *Starting a project*. **Done (the template):** `vexel-desktop` now
      writes a text editor, whose `TextFile` and `Markdown` are public classes in a `text` sub-package, tested
      without a `Gui`.

- [x] **Widgets that a second application wrote in an afternoon.** `Button` (with a toggle form), `Breadcrumb`,
      `StatusBar` and `SplitPane` were added to `vexelray-gui-widget` while building Vexplore, with tests, and
      `ListView.marked/looks`, `Table.headers` and `Table.onSort` extended existing ones; `Ui.button` and
      `docs/framework-notes.md` FN-0 in the template describe the world before them. **Do:** delete FN-0 from the
      template's `framework-notes.md` and replace the template's hand-rolled `Ui.button` with `Button`, so a new
      project starts on the component. The `-template` acceptance run will show whether the template still builds.
      **Done:** `Ui` uses `Button`; FN-0 is gone. The acceptance run builds and drives it.

**Second round (actions and modifier keys)** — [FN-12 to FN-15](https://github.com/sibarum/vexplore/blob/develop/docs/framework-notes.md). Nothing here
blocks v1, and one thing worked better than expected: the processor's compile errors (a record behind `@Provides`;
`GuiApp` injected into something that is not `@MainThread`) were each right and each named the fix.

- [ ] **A part that needs the device later has no direct way to say so.** Textures need the device, which exists
      only from `WINDOW`, and a part taking `GuiApp` is itself `@MainThread` and pulls everything that takes it into
      the window's phase, so a headless capture can no longer build the tree. The way through is the README's
      clipboard shape: a tree-phase object, plus a `@MainThread @Provides AutoCloseable` that binds it to the device
      and un-binds on close (Vexplore's and Rasterware's `windowBinding`). It is right and roundabout; a provider that runs
      *when the window exists* and returns nothing the container needs to hold would say it in one line. Narrower
      than it was: the folder dialog it was found with (Vexplore's `Chooser`) is the framework's `Dialogs` since
      2026-10-11, which hold a question until there is a window, so only the device is left late-bound.
      **Narrower again, 2026-10-24:** a `@Provides` may return `void` now, so a `@MainThread` recipe that binds a
      tree-phase part to the device is one method with no marker. What is left is an effect that has to be undone at
      close: it still returns an `AutoCloseable`, and two of those are two providers of one type, which Rasterware had to merge
      into one.

- [ ] **`settle` does not wait for the handler and offload lanes.** The rest of this entry landed in
      `vexelray-gui-automation`: chords in `key` (2026-10-12), and `await <landmark>` with no text, `keydown` and
      `keyup` (2026-10-18, protocol 1.2; held keys are released at `quit`). What is left is `settle` also waiting for
      the lanes to drain (see the `settle` entry under **Upstream**), so a click-settle-shot scene photographs the
      answer rather than the state before it. `Support.Driver.firstFrame` still polls `find`, and could use the
      no-text `await` once the witnesses run against an install that has it.

### Found by the rebuilt editor and calculator

VexelRay IDE (the text editor, [its notes](https://github.com/sibarum/text-editor-vexel-demo/blob/develop/docs/framework-notes.md)) and the calculator
([its notes](https://github.com/sibarum/calculator-vexel-demo/blob/develop/docs/framework-notes.md)) were generated from the template in October 2026
and rebuilt fresh. What took their requirements unmodified is the larger half (the generator, phase inference, one
`Settings`, window memory, the title bar, the close gate's place, `Launch.rest()`, the dialogs, the logging), and an
editor with tabs, a navigator, a close gate and a remembered session has no line of application edge. What they
found that touches a frozen surface is filed above: the `Window` seam's three witnesses, `TREE`, the look, chords in
`key`, and a third trip over one bus per `Gui`. Already closed: the editor's icon (FN-2, now `@VexelApp(icon)`), the
calculator's crash on closing a second window (FN-4, see architecture.md, *the frame loop is the lifecycle*),
`Popout`'s shared bus (calculator FN-2), the stall behind a file dialog on Windows (Vex FN-7's update), and a
generated project with no motion (FN-12: the template builds `Motion`). The rest:

- [ ] **`onCommitLatest` makes a committer wait on another thread's listener** (atchung, Vex FN-4). Commit while
      holding a lock the listener takes and it deadlocks, with nothing thrown; and the order it keeps is among its own
      deliveries only, so a direct call racing a delivery lost VexelRay IDE's last opened file from the saved session. The
      template's `Model` now warns about the lock. Delivering through a serial executor with the same version drop
      would mean a committer never waits.

- [ ] **A change made off the frame thread is sometimes not drawn until something else draws** (`vexelray-gui-core`,
      Vex FN-5 and FN-13). Syntax colours set from a worker appear on the next caret blink, and a tab change once
      stayed undrawn until the pointer moved; `requestFrame()` after `setSpans` did not help. Suspected: vexelray-gui
      `8a74b41` (*a frame is drawn when something changed*), not bisected. Not a framework surface, but `Shell` hands
      out `Gui`, so its draw-on-change contract bounds v1. **Read 2026-10-18, and no lost draw found:** publish, wake,
      the draw flag and the park were each traced, and `DrawOnChangeTest` (vexelray-gui `4774e69`) drives 500 bursts
      of worker-published spans through a parked loop, and fails if the wake is cleared late. The likelier cause is
      `settle` returning before the highlighter's `gui.async` has published: async work is not counted in `Owed`, and
      `shot` always draws fresh, so an uncoloured shot means unpublished spans. That makes it the `settle` entry
      below, not a draw defect. **Not checked:** the editor itself by eye (a caret blink seen by a person is not a shot).

- [ ] **Widget gaps, each found once** (`vexelray-gui-widget`, Vex FN-8, 9, 11, 13, 17 to 20). `TextField.onChange` is
      one slot and fires on span-only changes; `Tabs`' own Close cannot be stopped for unsaved work (the bar now scrolls
      when the tabs do not fit); `History.mark()` marks now, not a version; `SplitPane` cannot collapse a pane;
      the dialogs' title bar offers minimise and maximise; a late publication into a closed `Gui` throws;
      a node does not clip its own glyphs, and there is no ellipsis (`wordWrap(false)` on a label now holds); no
      current-line or active-gutter role; `TreeView` has one item per row; a sliding tab indicator is sixty lines
      every application with tabs writes. Additive; the units half of FN-20 is [units.md](units.md).

### Found by reading the applications back together (2026-10-24)

A pass over the framework notes of the Scheduler, Maistro, the Inspector, the calculator and MainFrame, looking for the
traps a fresh context falls into *again*, and for the API that would make the right path the easy one rather than a
rule to remember. Four shapes: motion was opt-in, so new applications shipped with none; names and defaults gave a
plausible wrong picture with no error; values and threads the wiring could not reach drove applications outside the
model; and windows and automation were only partly modelled. What landed is in architecture.md, *what reading the
applications back together found*. What is left, by shape:

- [ ] **Motion: what the window still does not move by itself** (upstream, `vexelray-gui`). A widget's own motion is
      still opt-in: `Tabs.slide`, `TreeView.motion` and `Cues` cut unless handed a `Ramp`, and the template's
      `Motion.java` exists to hand them one. A default ramp on the `Gui` that a widget takes when it is handed none
      would close it, and would need a core type for the ramp, since `Ramp` is the widget module's. Also open:
      `scrollIntoView` and navigation reveal at once (Scheduler FN-4; gliding them means navigation and undo, which
      read where things are the next frame, have to read where the glide is heading); words change in one frame
      (FN-2, a crossfade only the renderer can do, and `TitleBar.title` is out of an application's reach); and the
      zoom glide steps on `System.nanoTime()` as the wheel does, so it joins *one clock for everything that moves*
      under the camera entry. **And a node moved to another parent is hidden by its new parent's clip while it
      travels** (the Scheduler's bar given to another clinician is invisible for most of its slide, since each lane
      clips). The node is drawn inside its new parent, whose clip does not reach where it is coming from; drawn in
      flight, it wants the clip of the nearest ancestor that holds both ends. `Clip` (hit-testing) could say it in a
      walk, but the visible clip is `TreeRenderer`'s, which would have to draw such a node outside its parent's clip:
      a renderer change, and the riskier half.
- [ ] **On a locked Windows session, a component's wakes do not reach the frame loop** (vexelray-os or vexelray-gui's
      `GuiApp`; found 2026-10-24 by the long-running witness). With the workstation locked, the metronome posted 600
      wakes ("nudging the OS message queue") in five seconds and the loop drew 116 frames, each after parking the
      whole 200 ms idle timeout: the posts are not waking `wait for events`. The same jars, unlocked, ran 600 frames.
      Whether it is the locked session or the display being off is not separated. It matters for any application
      left running while its owner is away (a monitor, a long job's progress), and for any witness run that way:
      `LongRunWitnessTest` fails on a locked session for this reason, not for anything in the change under test.
- [ ] **A value the wiring cannot reach** (`-processor`, `-shell`). A setting that takes the rest of the command line
      (`@Setting(rest = true)`, Inspector FN-3, folded by the shell's own parser so the misspelt-flag check sees it);
      a value parsed before `run` handed to the wiring (`VexelApplication.run(wiring, args, extras)`, MainFrame FN-1,
      which passes its grammar through a static today, and whose usage line lists only the framework's keys); and a
      producer that only emits, on a thread of its own that the wiring names, starts after its consumers and stops
      before them (Inspector FN-1, three hand-made threads). Each removes a way out of the model, which is why they
      are this shape: an application that leaves the model to get a value in is one the checks no longer see.
- [ ] **A named window is half a window** (`-shell`, `vexelray-gui`'s `Modals` and `GuiApp`). A question asked from
      it opens over the main window, and so do the file pickers (MainFrame FN-3: wants `Window.dialogs()`, which needs
      `Modals` to place a modal over a given window and `FileDialog` to take that window's handle); it cannot be made
      modal (FN-4, `NamedWindow.modal()`); windows cannot be made after `TREE` (calculator FN-7); and choosing one item
      from a list is sixty lines every application writes (Maistro FN-8, a `QuickPick<T>`).
- [ ] **Automation cannot reach everything a person can** (`vexelray-gui-automation`, ottermate, `vexelray-gui`'s
      `Sketch` and `Segment`). A drawn mark has no region or landmark (Maistro FN-1); `await` cannot wait longer than
      30 s or for something to go (FN-3); a script cannot close the application, so no shutdown is checked end to end
      (FN-7, wants the window controls in the tree or a `close` verb that reports the exit code); a `Segment` option
      cannot be named (Inspector FN-13); and the socket answers before the main window is listed (MainFrame FN-2).
      The rule they share: anything a person can click is reachable by name when it is built, not by a workaround in
      the script.

### Found by splitting the template into -core and -gui (2026-10-26)

The template became a parent with a `-core` controller (an `Editor` component and four disk jobs) and a `-gui` view (a
`View` component and the window), talking by messages and nothing else, at the user's direction: message passing is the
primary protocol between an application's parts, and friction with it is to be raised rather than worked around. What
it took is in components.md section 10 (`@Job`, and a configuration listing its module's components and jobs). What
it found and left:

- [x] **Applications commit their icons.** Done 2026-12-29: the icon plugin's `marks` goal finds every drawing in
      `src/main/rc` by name and makes its `.ico`, and `check-exe` fails a native build whose executable has another
      (architecture.md, *the application's mark*). The template and ten applications use both; Rasterware and the physics
      demo use `check-exe`, and still list their marks for the `pair` goal.
- [ ] **Icons still made by hand** (`vexelray-sim-physics`'s fluid and rigid demos, `vexelray-gui-demo`,
      `vexelray-mini`, on 0.1.2, and algCAD). The framework's own `new-app.ico` and `new-app-background.ico` in `-shell`
      are too. Move each onto `marks`. Additive.
- [ ] **VexelRay IDE's background icon is of its old mark** (`text-editor-vexel-demo`). `editor-background*.svg` draws the
      former "VI"; `editor.svg` is the blackletter V. It needs drawing.
- [ ] **An SDG drawing crosses on trust** (`-processor`, `Shareable.SDG`, T2.4; Rasterware FN-21). `ImageSdg` holds
      arrays (page sizes, a look's values, the pages' `Pixels`), so it was refused as a job's reply; ruled 2026-11-08
      to cross as a handle beside `Feed`, trusted to be built once and never changed. The copier, or pages that are
      feeds, would take the trust away. Additive.
- [x] **The close gate is a callback** (`-shell`, `Window.onClose`). Done 2026-10-29 (ROADMAP phase 5): the
      framework keeps `proceed` and `cancel` under a ticket on the main thread, publishes `CloseRequested(window,
      ticket)` and hears `CloseAnswer(ticket, proceed)`, and asks only when a part hears the question. `CloseGate`,
      `Window.onClose` and the template's `QuitGate` are gone. A `Modal`'s buttons are still the view's to turn into
      an `Answer`: that is phase 5's dialogs.
- [ ] **The tree's data source reads the disk on the view's side** (`vexelray-gui`, `TreeView.Source`). `FolderSource`
      lists a folder when the tree asks, synchronously, on the tree's worker; it cannot be a job, because the source is
      pulled rather than answered. An asynchronous source (ask for children, be handed them later) would let it be.
- [ ] **The editor writes the session to `Settings` on its own lane.** A small file, and so far harmless, but it is disk
      work on a component lane, which is what jobs are for; a job cannot take it while the session is a list of files.
- [x] **A job's request topic is not in the bus graph.** Done 2026-11-02: version 2 of the text (vexelray-inspector
      `docs/bus-graph.md`) has a `hears ... by=request` line for it, and lines for an inbox's `@Hears`, a source's start
      and stop, a destination's, each part's real lane, and each topic's kind.

### Found by putting the keymap in the framework (2026-11-01)

- [x] **The key button was on the main window's bar only.** Done 2026-11-01: every framework bar carries it now.
      What kept it off About's was not the button. `settle` straight after About opened raced the window's
      2.8-second intro against the loop's 2-second bound. Each step of the intro's tween owes the next frame, so the
      loop is owed for as long as the motion runs, and `settle` refused before it reached the timeline's wait, which
      is the one meant for motion. It passed only when the `settle` before it, on the main window, happened to sit
      through most of the intro. That `settle` waited about 2.3 s in some runs and about 0.2 s in others, with or
      without the button. Without the button it still failed 4 runs in 5 once measured, so the two passes that
      seemed to clear it were luck. Fixed in vexelray-gui's `Automation.settle`: a loop still owed while the
      timeline is busy goes on to wait for the timeline (`settleWaitsOutMotionThatKeepsTheLoopOwedPastItsBound`).

### Found by building replay (2026-11-02)

ROADMAP *Done means* 5 is built for the Inspector's R6 (`8145095`): a run launched `--replayable` keeps what its logic
tick takes in, and `replay` on the automation socket runs it again on a fresh set of the components and lists the
sends that differ (`Replay`, `InputRecording`, held by `ReplayTest` in both modes). What it does not do yet:

- [x] **The fingerprint is paid on the tick.** Done 2026-11-03 (`d4b910b`): the tick keeps the send and a thread of the
      recording's own fingerprints it behind the tick; the same Inspector ticked p50 0.48 to 0.63 ms, p95 1.4 to
      2.0 ms, heap 167 MB, against 0.46 to 0.52, 1.3 to 1.6 and 160 MB not recording. Before: each send's `hashCode`
      was taken as it was sent, and a deep record walked whole: an Inspector replaying a 13.7 s recording ticked at p50 0.7 to 1.2 ms and p95 2.3 to 5.2 ms
      recording, against 0.40 to 0.45 ms and 1.1 to 1.4 ms without, growing as its state grew. Messages are
      immutable, so the hash can be taken later: keep the reference on the tick and fingerprint it off the tick (or
      at the replay), which costs the references' memory until then.
- [ ] **Only CONFIG and MODEL are replayed.** A component built in TREE, because it takes the GUI, is not built again,
      and a replay whose inboxes differ from the run's refuses. Decide whether such a component is replayable at all,
      or whether the processor should say which components a replay leaves out.
- [ ] **A message whose type has no equality of its own** (an array, a class without `equals`) fingerprints by
      identity, so it shows as different every time. The processor already sees every payload type (fork 5); it could
      refuse or warn on one that a replay cannot compare. Proposed as R8's third slice and deferred (2026-11-03) while
      another session had the processor open: a warning, not an error, so no application breaks.
- [ ] **From launch only, in this process, while it holds everything.** At `InputRecording.LIMIT` messages either way
      the recording stops at its last whole tick and the replay says `full`. A recording on disk needs an encoding per
      message type, which is the processor's to generate if it is ever wanted.
- [x] **What a recorded send said is not kept.** Done 2026-11-03 (`d4b910b`): `--replayable=values` keeps the sends,
      and a difference says what the run sent (`  was ...`) beside what the replay did (`  now ...`); about 40 MB more
      on 13.7 s of a heavy run. A replay also runs on a thread of its own now (`c305588`), so the rows its components
      write are told from the run's.
- [ ] **What reaches a source or a destination writes no row** (Inspector FN-15, `-shell`): `Jobs` writes a `receive` row
      as a request reaches a job (R7), and `Sources` and `Destinations` do not, so a source's start and stop and a
      destination's open and write have no count in the flows panel and are not on a cause's path. The same row, naming
      the part, from both.

### Found by restyling VexelRay IDE and bringing back its Run menu (2026-11-03)

VexelRay IDE on v0.2 took back the October design (its `Look`, two cards on the page) and 0.1's Run menu, as the
first application menu in a title bar (vexelray-gui `1930149`, `TitleBar.menu`) with a console of pseudo-terminal runs
behind it, the first application `@Source @Destination` (`Runner`). The numbers are the IDE's v0.2 notes
(`docs/framework-notes.md` in Spike/text-editor-vexel-demo), which started again at FN-1; "Vex FN-n" above is 0.1's.

- [x] **A theme cannot map a role without forwarding every decision** (IDE 0.2 FN-3). Done 2026-11-05 (vexelray-gui):
      `Theme.map(Role, Role)` and `Theme.map(UnaryOperator<Role>)` keep every other decision, at rest and in every
      pointer state. `focusRing(...)`, `icons(...)` and `map(...)` are now one package-private `DerivedTheme`, so a
      decision added to `Theme` is forwarded in one place. The IDE's thirteen-method `Look.theme` is four `map`s
      (`ThemeMapTest`).
- [x] **A fill fading to `Role.NONE` fades through black** (FN-4). Done 2026-11-05 (vexelray-gui), and it was not a
      fade through black: `Fades` already took a clear end in the other end's colour. A fill born clear, given a
      colour and cleared again before the clock moved was told to fade from that colour at no alpha to transparent
      black, two nothings, and `Cuts` compared them exactly and called the step a cut. `PaintMotion.same`: two
      colours at no alpha look the same, to `Fades`, `Cuts` and the reconciler's report. The IDE's `TAB_REST` is
      `Role.NONE` again (`CutsTest.clearedBeforeItCameUpIsNoCut`).
- [x] **`TextField` and `TreeView` always bring their own well** (FN-5). Done 2026-11-07 (vexelray-gui): `Framing.WELL`,
      the default, or `FLUSH`, which paints neither the fill nor the hairline and keeps their room, so switching moves
      nothing (`FramingTest`). The IDE's navigator trees and document field use it.
- [x] **A menu line has no shortcut column** (FN-6). Done 2026-11-07 (vexelray-gui): `MenuItem.shortcut`,
      `MenuAction.shortcut` and `Menu.Builder.shortcut` say a chord at the line's right, dim, in `Shortcut.text`'s
      spelling, and bind nothing (`MenuShortcutTest`). A line can name a keymap command instead (`command(id)`), and says its chord as it
      is when the menu opens, through `Seams.commands`, which `Keymap` fills on every window it is attached to: a
      rebind is what the menu says (`KeymapTest`). The IDE and Vexplore moved onto the keymap 2026-11-07.
- [x] **An application that binds with `gui.shortcut` offers no key bindings, and nothing says so** (found moving the
      IDE and Vexplore, 2026-11-07). Done the same day, by the author's ruling, with no note: `Gui.shortcut` is gone, so
      a window-wide chord is a keymap action or does not compile. `gui.claim` on a node stays, for a chord that means
      something only there (Esc in a dialog, `VISIBLE`). On the keymap: MainFrame, VexelRay IDE, Vexplore, Rasterware,
      Phasearray (`40667f0`) and vexelray-inspector (`d43b7c4`). **Still broken, and for more than the keymap:**
      vex-4mat (pre-v0.2: its `Editor` holds the close question with `out.hold()`, which atchung's 5 s bound now
      fails, and its `Recipes` takes the `Shell`; the IDE's `3aeb9e3` and its v0.2 regeneration are the port) and
      vexelray-codec's video-player demo (its library `VideoView` takes a `KronoGui`, which `bf4b02f` took from
      applications, so the widget needs a timeline it may have; a keymap `PlayerView` is drafted).
- [x] **A menu cannot be walked from the keyboard** (FN-8). Done 2026-11-04 (vexelray-gui `afd2dbb`): an open menu
      takes Up, Down, Home, End, Enter, Right and Left beside Escape, and a menu dropped by a key (`TitleBar.open`)
      starts on its first line (`ContextMenu.markFirst`). Held by `ContextMenuKeysTest`.
- [x] **A record state grows a field in every constructor call** (FN-10). Done 2026-11-04: `@Withers` on a record
      (`-api`), and the processor writes `<Enclosing><Record>Withers` beside it, one default `with<Component>` per
      component through the canonical constructor; the record implements it (`WithersTest`). **Ruled** by the author
      2026-11-04, a mixin interface over a static helper class, because call sites stay `state.withDoc(d)` and the
      hand-written withers of the same name simply go. The IDE's and the template's `Editor.State` use it. Not done:
      the IDE's run chain still borrows `Closing`, which can now be its own component; MainFrame's and Phasearray's
      states are still hand-written (Vexplore's `Explorer.State` moved 2026-11-05, and 16 constructor calls went); and
      generic records are refused rather than handled. Found moving Vexplore's: a hand-written wither whose parameter
      erases as a generated one does (`withTo(Optional<Path>)` beside the component `Optional<Pane> to`) is javac's
      name clash in the record, not the processor's; it could be refused with the fix said (rename it).
- [ ] **A driven run writes the person's settings** (FN-11, an idea): a launch under `--automation` could default the
      application's home to a scratch one, as a test's is.
- [ ] **A job's requests cannot coalesce** (FN-12). Checking Pontif as it is typed is a whole compile an edit, and
      every request to a `@Job` runs, stale or not; the IDE's `Buffer` keeps one check in flight per document by hand.
      A job whose request coalesces per key (latest wins, at most one running), `@Job(coalesce = ...)` or a request
      type that says so, is what every compile-, lint- or index-as-you-type feature needs.
- [ ] **An underline is drawn in the text's colour** (FN-13, vexelray-gui). `Span.underline` takes the span's `fg`,
      so a red problem line recolours the token; the IDE marks a problem with an ink underline on a faint `DANGER`
      ground instead. An underline colour on `Span`, and a wavy style.
- [ ] **A menu cannot be opened at the caret from a key** (FN-14, vexelray-gui). `ContextMenu.present` needs a
      `ClickEvent`, and `TextField` does not say where its caret is on screen, so Ctrl+Enter on a name two modules
      export names them on the status line instead of offering a choice. A menu anchored at a node and an offset,
      opened by a chord: completion, quick fixes and choosers all need it.
- [ ] **A field's change version counts caret moves** (FN-15, an idea, vexelray-gui). `TextField.Changed`'s version
      moves on every commit, so it cannot name the text a job's answer is about; the IDE matched by it and dropped
      answers whenever the caret moved. A text version beside the document's would be the thing to key on.
- [ ] **In vex-suite-common, not here** (FN-7, FN-9): `TerminalScreen.pseudoconsole()` needs the application to know
      its platform, which the build's isolation check forbids, so `PtyPlatform` should answer it; and the terminal
      draws a gap at every change of colour (`[ INFO ]` for Maven's `[INFO]`).

### Found by rebuilding Vexplore on v0.2 (2026-10-30 to 2026-11-04)

Vexplore rebuilt from the template on v0.2, milestone by milestone (its `docs/rebuild.md`, in Spike/vexplore on
`v0.2`), through M6's Two Folders and M8's Orbit redesign. The numbers are its v0.2 notes (`docs/framework-notes.md`
there), which started again at FN-1; "Found by Vexplore" above is 0.1's. Most are `vexelray-gui`'s.

- [ ] **An application cannot bring its own faces into the text atlas** (FN-1): a pom setting the atlas build
      reads, as the icon bake reads `src/main/icons`, with the charset beside it.
- [ ] **A split's minimum holds against a drag, not against the window** (FN-2, vexelray-gui): the free pane's
      minimum held at layout, the sized pane giving way down to its own.
- [x] **A hidden node keeps the keyboard** (FN-3, vexelray-gui). Done 2026-11-04: a node hidden while it has the
      keyboard hands it to the next focusable in Tab order before the next frame's keys, and `Gui.blur()` exists
      (`FocusHandOnTest`). A *disabled* focused node still gives the keyboard to nothing (`dropDisabledFocus`), so the
      two rules differ; worth making them one.
- [x] **Opening a file with the desktop is private to the shell** (FN-4). Done 2026-11-05: `Open(target)` →
      `Opened(target, problem)` in `-core`, beside `PickFile`; the shell answers it on the job lane before the
      application's wiring (`Links.serve`), so no application lists it, and the About window's links send it too.
      Vexplore's `OpenFile` is gone (`LinksTest`).
- [x] **Keys typed straight after a focus-moving chord land where the keyboard was** (FN-5). Done 2026-11-04 with
      no declaration: a chord that sends a message holds the rest of the frame's input for the next frame
      (`InputDispatcher.holdRest`), by when a GUI-thread view has moved the keyboard. Not covered: a chord whose
      hearer is on the logic lane and moves the keyboard only once an answer comes back, which can take longer.
- [ ] **A status bar's slots overrun each other** (FN-6, vexelray-gui): the right side gets what the left leaves,
      clipped.
- [ ] **A chip flips itself before the model answers** (FN-7, vexelray-gui): a press published with the chip left as
      it is, or a one-of-N chip group that lays out in lines.
- [ ] **A table's growing column has no minimum** (FN-8, vexelray-gui): `Column.min(Length)`, the fixed columns
      giving way past it. Two Folders cuts every name to four letters at 1440 px.
- [x] **Held Shift and Control have no topic** (FN-9). Done 2026-11-05: `Modifiers(window, shift, control, alt, meta)`
      in `-core`, a state topic keyed by window, published by the shell's `Window` whenever the dispatcher's held set
      changes, and released when the window loses focus (`ModifiersTest`). Booleans, not tactroller's `Modifier`, so an
      application's `-core` can hear it. Vexplore's rail proposes ranges and rules from it again. A drop copying or
      moving by the key held is the gesture's, not the topic's: done 2026-11-07, `DropEffect.byKeys` (Control copies,
      Shift moves), which `ListView.droppable` follows live, and `Landed.effect` says what the drop became.
- [x] **A table's sort is the widget's alone** (FN-17). No gap, 2026-11-07: `Table.SORTED` already says it; Vexplore's
      view did not pass it on, and now does (`Ordered`).
- [ ] **A field cannot be filled once and then left to the person** (FN-10, vexelray-gui): `TextField.initial`.
- [ ] **A list's row menu cannot grey or hide an action, as a tree's can** (FN-11, vexelray-gui).
- [ ] **A list row has one mark** (FN-12, vexelray-gui): Vexplore keeps two more sets beside `marks` (the *new* tag,
      and the comparison's six marks a row) in its own `Tags<K>`. Named sets, each with its look, told whole; and an
      icon in a cell with a name a script can read, which today is borrowed from `role`.
- [ ] **No gallery** (FN-13, to be written when M8's slice 6 meets it): a virtualised wrapping grid of cards, in
      sections, with the list's selection, keyboard, menu, marks and drag.
- [x] **A button is one label, with nothing beside it** (FN-14, vexelray-gui). Done 2026-11-07 (vexelray-gui `48403054`): a `Button` is a row
      holding its words and `badge(String)`, both its own, so nothing outside styles a button's text
      (`ButtonBadgeTest`). Vexplore's rail pills carry their counts in it.
- [x] **A button cannot open a menu** (FN-15, vexelray-gui). Done 2026-11-07 (vexelray-gui `e93bd84d`):
      `Button.menu(Menu)` and `IconButton.menu(Menu)` drop a declared menu from the button on a left click, Enter or
      Space, as the title bar's menus do (`ContextMenu.drop`, shared). Vexplore's Open with uses it (`MenuButtonTest`).
- [x] **ottermate's one-step `drag` commits nothing** (M6 slice 2, vexelray-gui). Done 2026-11-04 (vexelray-gui
      `5be706c`): `drag` settles after the release and clicks a latched carry down where it let go, moves carry real
      time stamps, and a press waiting out its hold owes the loop frames (`DragHoldTest`).
- [x] **A source's sender cannot be a lambda in a test** (FN-16, atchung). Done 2026-11-07: `Sender.collecting(topic,
      list)` keeps each send in the list at once, with no bus (`CollectingSenderTest`). A list, not a `Consumer`: a
      sender made from a function would be a callback, which T7.2 keeps out of what a part is handed.

### Found by rebuilding MainFrame on v0.2 (2026-11-05)

MainFrame rebuilt from the template on v0.2 (its `docs/rebuild.md` and `docs/shape.md`, in Spike/mainframe on
`v0.2`); M0 put a live shell in a tab through a `@Source @Destination`, the first application to use one. The numbers
are its v0.2 notes (`docs/framework-notes.md` there).

- [ ] **An application's own command-line grammar has nowhere to go** (FN-1; 0.1's FN-1 again): a value handed to
      `VexelApplication.run` that the wiring provides, or `@VexelApp(arguments = ...)`, and its options in the usage.
- [ ] **A widget's messages are keyed by its window, not by the widget** (FN-2, vexelray-gui): a part keyed per
      widget (a destination per tab) cannot hear `TerminalScreen.SENT`/`FITTED`; the view forwards each with the tab's
      id.
- [ ] **A source's `open` has no door for a failure it expects** (FN-3): an `open` that may refuse with a reason,
      which becomes the run's reply, so a mistyped program is not a connection that holds nothing.
- [ ] **A terminal's text cannot be awaited by a script** (FN-5, vex-suite-common): the screen's visible text as a
      readout `ottermate await` can read.
- [ ] **The lockup names the `-gui` module, not the application** (FN-6, template): "mainframe-gui" under
      `exec:exec`, from `About.name` preferring the build's name.
- [ ] **MainFrame's view still raises its `sent` mailbox to 1024** (FN-8's leftover, MainFrame). Since 2026-11-15 a frame
      delivers at most 32 key presses and typed characters ([components.md](components.md) section 15, question 2;
      vexelray-gui's `InputDispatcher.KEYS_PER_FRAME`), so the default 64 holds any burst; the raise can go, once checked
      live with `ottermate type` of a long line.
- [ ] **A fast source's messages are not merged** (FN-9's other half, vexelray-gui and vex-suite-common). The halt is
      gone (2026-11-15, [components.md](components.md) section 15: a `@Source`'s send waits for room), but a source that
      reads in small pieces (ConPTY: a line per read) still sends one message per read, and `TerminalScreen.feed`
      redraws on each, so MainFrame keeps its `Shown` protocol to merge what arrives while the view draws. It goes
      when a widget can draw once per frame after its mailboxes drain, the seam vex-suite-common's TODO names.
- [ ] **`Tabs` has no place for an application's own nodes** (FN-10, vexelray-gui): no trailing slot after the
      headers (a +, a status pill) and no in-place header edit; MainFrame floats them at the strip's right end.
- [ ] **A header's double-click is not a declarable message** (FN-11, vexelray-gui): `Tabs.ACTIVATED`, as a list's
      row has; MainFrame reads `gui.clicks()` through a hand-opened mailbox the processor cannot see.
- [x] **The framework's key-bindings window cannot be opened by a `WindowCommand`** (FN-13): `KeymapWindow` registered
      through `GuiApp.window`, not `Windows`, so `show("keymap")` from a menu or chord was ignored. Done 2026-11-13: the
      framework declares it through `Windows` (`KeyBindings`), so `WindowCommand.show("keymap")` opens it.
- [ ] **A key-map action can only be declared application-wide, then moved** (FN-14, vexelray-gui): two views that
      each scope their own Esc depend on the order they are built in; declare an action straight into its place.
- [ ] **A headless tree runs the real jobs against the real home** (FN-15): MainFrame's `ViewTest` wrote the real
      settings file and started a real MainFrame; a test tree on a home of its own, and a way to stand a job in.
- [ ] **A `Board` card has no place for a field and no key of its own** (FN-16, vexelray-gui): renaming a card in
      place, and Delete on the focused card, cannot be declared; MainFrame's Workspaces window renames under the
      cards and removes from the card's menu only. A face with an editing state, and a deck action that reaches the
      focused card's item as `ListView.action` does a row's.
- [ ] **A list says back a selection made in code as the person's** (FN-17, vexelray-gui): `selection().at(row)`
      publishes `SELECTED` a frame later, like a click; MainFrame's view keeps the echoes it caused and drops them.
      Say who selected, or publish nothing for code, as `TextField.text` records no undo.
- [ ] **A field put away blocks the window's undo** (FN-18, vexelray-gui): its typing is in the window's history,
      and `Gui.undo` refuses an entry whose target has left the tree, so every step behind it is out of reach.
      Step past an entry whose target is gone, or say in `TextField`'s javadoc that a passing field wants its own.
- [ ] **ottermate cannot answer a `PickFile`** (FN-19, vexelray-gui automation): every *Choose…*/*Add folder…* is
      checked only in a view test; `ottermate pick <path>`, answering the next picker of the run.
- [ ] **A text field's larger text loses its descenders** (FN-20, vexelray-gui): `textSize(1.5rem)` cut "y" and
      "g" at the baseline whatever the field's height; 1.25rem is whole.
- [ ] **In vex-suite-common: a terminal cannot say its program is waiting for input** (FN-21): `--insert-path`
      guesses "prompt drawn" as 300 ms quiet after output, kept with `Timer` in the view. Shell integration's OSC 133
      marks, parsed by `Terminal` and said as `TerminalScreen.PROMPTED`, would make it a fact.
- [ ] **In vex-suite-common: the Windows pseudoconsole carries no native-image metadata** (FN-22): a native MainFrame
      stopped on its first tab (`MissingForeignRegistrationError`, `CreatePipe`). `-pty-linux` ships its downcalls;
      `-pty-windows` should ship ConPty's too, with a native-image test that opens one. MainFrame registers them meanwhile.
- [ ] **A script cannot wait for a tab, or find one** (FN-23, automation and vexelray-gui): the tab bar's name is blank,
      `find` missed a header `tree` showed, and answers `ok` when nothing matches. Name the bar by its headers, and let
      `find` (or an `expect`) fail on no match.
- [ ] **A script cannot wait for a window to open** (FN-24, automation): `window open` right after Ctrl+O fails while a
      job lists the workspaces, and the guide's cross-window `await open/open.list` was refused by the running server.
      `await window <name>`, and the cross-window target as the guide describes it.
- [ ] **Nothing says how to try an app's installer locally** (FN-25, installer): the CLI that reads `installer.json`,
      the local `--base-url` / `releases/<tag>/` / `serve.ps1` steps and `-Force` for a same-version snapshot are spread
      over three repositories, and a `"comment"` key in the config fails generation. Accept a comment; have the template
      write `installer.json`; or one `--local` command that generates, stages and serves it.
- [ ] **The build bill never finds an app's own `installer.json`** (FN-26, build): `identify` looks beside the gui
      module's pom, a generated app keeps it at the root, so the bar says the module's name (`mainframe-gui`,
      `vexplore-gui`) and the app id never meets the installer's Linux `appId`. Look up to the root, or have the template
      set `vexelray.installer.config`.
- [ ] **A bar's title looks like one more menu** (FN-27, widgets): drawn in `Role.DIM` at the menus' size right
      after them, so a person clicks it; the title node is private, so an app cannot restyle it. Set it apart by default
      (a fainter role, a divider), or let an app style it.
- [x] **A wordmark never hears that the app menu is open** (MainFrame FN-28, widgets): `TitleBar.Wordmark.ink` gets
      `INK` at rest and the accent while hovered or pressed, and nothing when the lockup's menu opens; the lockup drops
      back to rest as the pointer moves into the menu. Keep the lockup lit while its menu is open and tell the
      wordmark (an open state or a call beside `ink`), so a logo can look one way on hover and another when open.
      **Done 2026-11-07** (vexelray-gui): `ContextMenu` tells its opener when it closes; the lockup and the bar's menus
      stay lit while theirs is open; `Wordmark.state(pointer, open)`, whose default inks the accent while open.

### Found by bringing PhaseArray onto v0.2 (2026-11-06)

PhaseArray (Spike/phasearray on `v0.2`), generated from the template and turned into a sound design tool. Its
tests broke when it moved onto the current stack; the numbers are its `docs/framework-notes.md`.

- [ ] **The atlas has no `∿` and no `⋯`** (FN-4, `vexelray-text`): each shows as an empty box, so the design's sine and
      elision are drawn as `∼` and `…`. More evidence for *a look is colour* under **Blocks v1** (the atlas's faces and
      charset are the application's to choose).
- [ ] **A picture's text cannot be measured, aligned or given a face** (FN-5, `vexelray-gui-draw`): `Picture.Text` is a
      run from its left end, so `PatchBay` guesses 0.6 em a character to centre or right-align one. An anchor on the
      text mark (start, middle, end), resolved where the glyphs are laid out, keeps a picture a value; a face on the mark
      beside it.
- [ ] **A tick with no alarm is refused only when a timed bound is first armed** (FN-6, atchung): `bus.tick(null)`
      compiles and builds, and `Waits.arm` throws at the first message to an inbox with a time bound. Refuse the
      bound when the inbox is made, or make the alarm an argument of `bus.tick`.
- [x] **`CloseRequested`'s two-argument form can be published, and fails as a bare NPE** (FN-7). Done 2026-11-10: the
      topic's key refuses a request with no `to` as it is published, naming the field and the three-argument form
      (`CloseRequestedTest`). The two-argument form stays, for a test handing a request straight to an inbox, which
      reads no key.

### Found by Rasterware's Trace, Convert and Layers panels (2026-11-08)

Rasterware (Spike/Pix on `v0.2`) traces a picture into an SDG drawing beside it and compares the two across a line
(its `docs/trace.md`), writes it in another format (`docs/convert.md`) and peels a drawing's layers
(`docs/layers.md`). The numbers are its `docs/framework-notes.md`.

- [ ] **The tracer has no corner fitting** (FN-22, `vexelray-fields-sdg` `Trace`): the Trace board's Corners control
      cannot be offered. A corner fit as a `Trace.Options` field, with its bench case.
- [ ] **A node's reported box includes its drawn offset, and an overflowing child is not centred** (FN-23,
      `vexelray-gui-core`): a view that measures a node it moves chases itself every frame. Report the layout box apart
      from the drawn one; centre an overflowing child as CSS does.
- [ ] **A stretched `Segment` packs its options at its start** (FN-24, `vexelray-gui-widget`): the rest of its width is
      a dead track. Share a given width among the options, or keep its own width.
- [ ] **No way to draw one node with another's transform** (FN-25, `vexelray-gui-core` `Drawn`): a compare repeats the
      picture's scale and offset by hand. A `Drawn.follow(node, leader)`.
- [ ] **No image encoder in the stack** (FN-26, imagelib, `vexelray-fields-convert`): Convert can write PNG and SDG and
      not JPEG, WebP, GIF or SVG. An `encode` beside imagelib's `decode`; an SDG → SVG conversion.
- [ ] **Hiding a focused button moves the focus ring to the first control** (FN-27, `vexelray-gui-core`): the ring
      shows on a control nobody touched. Focus from a hidden node goes to its opener or nowhere; the ring follows keys.
- [ ] **No turn and no perspective in `Drawn`** (FN-28, `vexelray-gui-core`, canvas): the Layers board's 3D peel is
      drawn flat. `Drawn.turn`, then a perspective transform drawn as a quad.
- [ ] **No look that draws an SDG layer's distance** (FN-29, `vexelray-canvas` looks): the board's *Show distance
      fields* is left out. A `Look` that paints distance as bands.
- [x] **The processor crashes on a stale sibling module** (FN-30, `-processor`). Done 2026-11-10: before anything is
      read, each signature the wiring reads that names a type that does not resolve is said once, with "build that
      module first", and nothing else is checked or written (`Unresolved`). It was two NPEs (a view's `@Subscribe`, any
      `Sender<Missing>`) and three wrong messages (a `@Provides` taking it was called a cycle).

### Found by Rasterware's pictures that play (2026-11-10)

Rasterware plays animations and videos again, which finished vexelray-gui's frame contract (step 5) in the stack. Its
`docs/retrospective.md`, *Pictures that play*, has the shapes; the numbers are its `docs/framework-notes.md`.

- [x] **The processor refuses a `@View` that imports `dev.vexelray.gui.core.spi`** (proposal 1, FN-34, `-processor`).
      Done 2026-11-10: `SpiBoundary` refuses a view naming the package, imported or spelt out; vexelray-gui's
      `SeamsMapTest` holds `seams.md`'s table to every public method of `Seams`, and found `resizing` missing.
- [x] **A stale module of the application's own stops the start, and says which** (proposal 2, FN-31, `-shell`). Done
      2026-11-10: a mismatch the application itself was built against from its own commit is an error that names the
      module and says to run with `compile`, and the process exits 3 (`StackCheck.own`). A library of the same group
      from another repository has another commit, and stays a warning. **And the silence, found the same day** by
      running today's `pix-gui` against `df22435`'s `pix-core` under `ottermate --launch`: the `NoSuchMethodError`
      (`Caption.title()`, in `View.caption` on the first frame) reached the uncaught handler only after the
      try-with-resources had closed the automation socket, and ottermate, seeing the connection drop, stopped the
      process before a word was written. `VexelApplication.run` now logs what stops it, and flushes, before anything is
      closed, and the handler skips it on the way out, so it is said once either way.
- [ ] **A feed is shown as a texture is** (proposal 3, FN-32 and FN-33, `vexelray-gui-core`): `Node.image(Feed)`
      registers the feed's wake when it names it, not when the feed is first drawn, so a node drawn at nothing still
      hears its first frame (the codec's widgets look again every 16 ms instead); and `Node.image(Feed, ImageRegion)`,
      so a picture that plays can be mirrored.

### Found by building the bug report (2026-11-10)

A run that does not close leaves a marker beside its log (`UncleanExits`), and the next start offers to save a bug
report for it (`BugReportPrompt`, `BugReport`): one zip of the logs, About's *Copy info* and the machine, scrubbed of the
home folder, user name and computer name, saved where the person picks and sent nowhere. **At the next start, not at the
crash**, because nothing in a dying process can draw: a native fault takes every thread, the watchdog does not watch the
main thread, and the window and present live there. Asked only when somebody is there to answer; a driven run writes no
marker, since its driver kills it at the end. Held by `UncleanExitsTest`, `BugReportTest` and `BugReportPromptTest`, and
driven in the rebuilt editor with a planted marker under `-Dvexelray.bugReport=ask`.

- [x] **Not a bug: a dialog closed by *Not now* or Escape does close on its own.** It looked as if it stayed up until
      a pointer move woke the loop, because `windows` was asked a few milliseconds after the click, before the frame
      that tears the window down. `ottermate --launch` reads a piped script only once the application is up, so a
      `sleep` placed in the pipe before that is spent on startup and waits for nothing. With the pause after the
      application was up, both ways out left one window, with no input after them (2026-11-10).
- [ ] **The save itself has not been driven live.** The press reaches the picker request, and the zip is written and
      read back in `BugReportTest`, but the Windows save dialog is the OS's and ottermate cannot answer it. A
      `Dialogs` that answers pickers in an automation run would close that gap, for every picker.
- [ ] **A stall the policy ended is not offered.** `LivenessPolicy`'s default exit goes through the window's close, so
      the run closes and takes its marker away. If a stall should be offered as a bug, the policy says so through its
      context (`Context.report()`, say), additively.
- [ ] **The logs can name what the application worked on.** The scrub takes out what names the person, not the
      file names an application logs; the README says so. A logging convention for paths outside home (`Log` taking
      a path as a path) would let the report shorten them too.
- [ ] **Someone who never starts the application again is never asked.** The cost of the next-start design. If it
      proves too high: a native message box from the dying process for the deaths that leave it time (an exception out
      of the frame loop, the watchdog's halt), which needs a downcall `vexelray-os` does not have yet. Native faults
      would still be the next start's.

### Found by designing vexelray-gui's `Progress` widget (2026-11-12)

Nothing in the framework runs a long computation that reports as it goes. Additive, so after v1, but the template's
A6 example waits on it.

- [ ] **Daemons: a component off the tick, an ongoing two-way channel with the application** (`-api`, `-shell`,
      `-processor`, atchung). Direction ruled 2026-11-12, for
      the reason recorded in [components.md](components.md) section 14, which has the sketch. The mid-run check is
      ruled (a delivery is superseded by a newer state value for its key or its declared stop, asked through atchung's
      `Pump`), and so is the mailbox (an ordered `Pump` that stamps each message on arrival and delivers in stamp
      order; edge capacity 64, with an overflow that names the fix), and so are its threads (one per daemon, fixed at
      compile time, parked when idle, never shared), the name, `@Daemon`, and its relation to sources (a source and a
      destination are optimised cases of a daemon, and stay; one class is one kind). Every question is ruled; what is
      left is building it, with A6 as its example.
- [ ] **Named job lanes, `@Job(lane = "render")`** (`-api`, `-core` `Lanes`, `-processor`). What a daemon sends work to
      when it wants every core ([components.md](components.md) section 14, question 2): a bounded pool of its own,
      sized to the cores by default, so a render's tiles do not make a file open wait on the shared job lane. Additive.
      Open: whether its threads are kept alive as a daemon's are, or made on demand and let go after idling as the
      shared lane's are.

### Found by asking how a custom component hears focus (2026-11-25)

- [x] **A component heard its focus by filtering the window's whole focus topic for its own id** (vexelray-gui).
      Done 2026-11-25: `NodeEvent.FOCUS` and `NodeEvent.FOCUS_WITHIN` for a view, `Seams.onFocus` and `onFocusWithin`
      for a widget. Both are state, both accumulate, and both are released with the node. A region hears focus come
      in and go out, and nothing for moves inside it (`FocusWatchTest`). All nine filters moved: `TextField`,
      `Field`, `RadioGroup`, `FindBar`, `KeymapEditor`, `CommandPalette`; MainFrame's `View`, the calculator's
      `Reuse` and the editor's `FormattedView`, which no longer restyles twice moving between its own blocks.
      Additive; `gui.focusEvents()` stays for what follows the keyboard everywhere.

### Found by Distinction Graphs, in the order to do them (2026-12-23)

What Distinction Graphs worked around, for whichever repository it belongs to: each entry says which. The numbers in
brackets are its `docs/framework-notes.md`; when one lands, its workaround there comes out. Two are done and not listed:
a headless frame ticks the clock (FN-2, and Cruncher's FN-12), and the template writes the licences and names the
application by its title (FN-7).

**First: every application meets these, and gets them wrong quietly**

- [ ] **A freshly generated project fails one of its own tests** (template, or `Tabs` in `vexelray-gui-widget`; found
      while checking the two above). `ViewTest.closingMoreUnsavedTabsThanAMailboxHoldsSavesAndClosesThemAll` failed 3
      runs in 3, with the clock ticking and without, and so does vex-4mat's copy: `tabs: gone in one frame: it was
      reshaped in the edit that hid or removed it`. `Workspace.close` removes the last tab and hides the bar in one
      edit, and the reconciler sends a node reshaped as it leaves at once. The text editor's suite passes. Not looked
      at in a real window: closing the last tab there should show whether the bar blinks out. Fix the edit, not `Cuts`.
- [ ] **A run cut by `RESTART` leaves its motion playing** (FN-1, `vexelray-runtime`: `Flow`, `-kron`'s `Plays`). The old
      motion goes on moving what the new one moves. The application numbers its motions and ignores all but the newest
      (`Canvas.newest`). Read in the source, not seen. Cancelling the shred is not enough, because:
      - *The run that asked is not the run that is cut.* `Asked.run` is the inner run's number, and `Flow.finish` knows
        the outer's. `out.root()` in `asker` joins them, so the coordinator can keep the root beside each held run.
      - *A cancelled motion never answers, and only an answer releases the held run* (`Book.release`), so the entry
        would stay in the book for good. `finish` has to release what its run still holds.
      - So: `finish` releases them and sends, for each, a message naming the asked run. `Plays` keeps each run's shred,
        cancels it on that message, and forgets it when it settles. It must hear the asks before the cuts in one drain,
        or an ask cut before it was heard plays with nothing left to stop it. A step whose own `within` ran out leaves
        its motion playing too, and wants the same.
      - Until then `Flow.play`'s javadoc should say a cut run's motion plays to its end.
- [ ] **Undo of what a component holds** (FN-8, `vexelray-runtime`'s ledger and `vexelray-gui`'s `History`). The state and
      its past are the component's; Ctrl+Z is the window's, and a focused field claims it first. `View.remember` puts a
      stand-in in the window's history for each change and counts changes to keep the two in step: some 40 lines, and one
      entry too many is an undo that does nothing. A ledger that keeps its past (`b.undoable(step)`), announced to the
      window's history by the framework, would serve every application with a document. QBites is the third to copy it.
      **Designed, not built:** [component-undo.md](plans/component-undo.md), with five questions to rule. atchung's ledger
      can undo already, and nothing offers it to an application.
- [ ] **A test, or an agent's run, uses the person's own home** (FN-3, `-shell`, the template, `vexelray-runtime-home`).
      A tree built by `VexelApplication.tree` reads and writes the real settings, and a zoom or size set by `ottermate`
      is what the person's next launch opens with. `-D<name>.home` moves it, and nothing says to. Give a headless tree a
      home of its own unless told otherwise, have the template's `ViewTest` and check scripts name one, and settle
      whether a background run writes settings at all.

**Next: each saves every application a page of code**

- [ ] **A drag that is followed and then kept is two flows** (FN-4, `vexelray-runtime`). One `step` in a flow puts all of
      it on the logic lane, so each move would arrive a frame late. Coordinate each link where its step runs, or keep a
      `during` of `tell`s on the view whatever follows it.
- [ ] **Jobs that must be in order** (FN-11, `vexelray-runtime`). Jobs run in no order, so two saves of one file can land
      the wrong way round. The explorer lets one write out at a time and queues the newest behind it (`Keeping`). A job
      declared in order for each key of its request would replace that.
- [ ] **Writing a file whole** (FN-12, `vexelray-runtime-home`, beside `Settings`, which does it already). Write beside,
      then swap: the template's `TextFile`, this application's `WriteGraphs`, and at least eight sibling repositories have
      a copy. One helper, and the template uses it.
- [ ] **An automation error names a window `window` will not take** (FN-9). `answer that first (window Remove this
      graph?)`, but the name is `Remove-this-graph?`. Say it as the command takes it. Small.

**Later: larger, or only an idea**

- [ ] **Tap, drag and drop on a node** (FN-5, `vexelray-gui-widget`): a `Draggable` that publishes `Tapped`, `Moved` and
      `Dropped` with the node's address. See also *A node's own event can't start a flow*, above.
- [ ] **A graph pane** (FN-6, `vexelray-gui-widget`) that owns nodes, ports and wires and moves them together. Cruncher,
      the Inspector and this each wrote one. The largest entry here; after `Draggable`, which it would use. Placing a
      new node clear of the wires (`Spots`) could go with it.
- [ ] **A project with no editor in it** (FN-7, template): 34 files to delete before starting. An empty window with one
      component, one flow and one test, chosen by a flag. [template-modules.md](plans/template-modules.md) has the way.
- [ ] **Two small wordings.** `KronoGui.tick(Dur elapsed)` takes the moment to go to, not a step: call it `moment` (FN-2).
      The refusal of a second address on a trigger could offer a family, `main.history.*` (FN-10).

### Found by QBites (2027-01-02)

The numbers in brackets are its `docs/framework-notes.md`. Fixed the same day and not listed: the frame's rules read
every method of a `@Draw`'s name (FN-1), lines without their caps (FN-2), words centred in a picture (FN-4), a flow on a
message its widget never sends (FN-5), a field that empties at Enter (FN-6), words centred in a wide button (FN-7), a
parent pom called what the project is (FN-9), and the warning about a cut run five seconds later (Distinction Graphs' FN-18).

- [ ] **A row that wraps** (FN-8, `vexelray-gui-core`'s layout). Chips and palettes whose number the person decides have
      no row that goes on to the next line, so the application works out places and floats them, and a list under `Keyed`
      cannot be split over rows by hand. `wrap(true)` on a row, with its height from its lines.
- [ ] **How many px a rem is, and a length in px** (FN-3, vexelray-gui). The same gap as *Geometry is written in `Length`*
      under **Blocks v1**, met from a picture: what is drawn has to grow with the zoom, and a node over a picture has to be
      placed by percentages of it. QBites measures a hidden box ten rem wide. U1 in [units.md](units.md) answers the first;
      the second wants a `Length` in px.
- [ ] **A button whose face is a picture** (Distinction Graphs' FN-28, `vexelray-gui-widget`). Two applications have now
      made one by hand from a click, Enter, Space, focus, cursor and colours, which `Button`'s javadoc says everyone gets
      wrong. `Button.content(Node)`, with the words kept as its name.
- [ ] **Light that adds** (FN-10, only an idea). `qbites-light` draws strokes that add where they cross, with no joints,
      and depends on `vexelray-gui-core` alone. Worth having upstream if a second application wants it.

### Found by drawing the resize controls (2026-12-23)

- [ ] **`Appearance.snaps(false)` has not met a real drag** (vexelray, Windows): the window gives up `WS_MAXIMIZEBOX`,
      which Windows snaps by, and maximize and the double-clicked title bar are tested. That dropping it at a screen edge,
      and Win+arrow, no longer tile it needs a person's mouse and keys. The maximized size was tested on one monitor.
- [ ] **A popped-out panel and a dialog still snap** in an application that says `snaps(false)` (vexelray-gui): `Popout`
      and `Modals` make their own `WindowConfig`. `Popout` copies its host's grips and could copy this the same way.
- [ ] **Windows still runs the drag itself.** The move and size loop is the platform's, so frames during it are pulled
      from inside Windows' message loop. Owning it means owning the monitor and density changes, the size floor, and
      dragging a maximized window back to its size. Only worth it if that loop is shown to be the problem: it does not by
      itself make a resize smoother, since the swapchain is resized either way.
- [ ] **Grips on Linux** (window-grips.md §3.3, §3.4): a press on one also reaches the GUI, and nothing says when a
      resize ends, so a grip is lit by the pointer only.

## Upstream

Cannot be fixed from this repo. The one that blocks v1 is under **Blocks v1**; these do not.

- [ ] **ottermate cannot close a window, so a quit cannot be driven** (`vexelray-gui-automation`; found by
      flows-first §5.5, 2026-12-20). The title bar's close button is the OS's, which a background run cannot
      press, and no verb asks a window to close the way the button does (`Window.close`, through the close gate). So
      the editor's quit was checked headless (`ViewTest`, the real window tree) and its Ctrl+W twin under ottermate,
      but never a live quit. A `close [window]` verb that goes through the gate, as the button does, would cover it.

- [ ] **Vulkan is not isolated the way an OS is: it should live only in `-vulkan` modules** (`vexelray`,
      `vexelray-gui`; one file here). Found 2026-10-24 from `vexelray-mini`'s `gl-spike-windows`, which draws a
      real canvas batch on OpenGL 3.3 core with nothing but `vexelray-canvas`, `-text`, `-os-api` and `-os-windows`.
      So the seam is already under `Canvas`: what a backend does is upload a texture per face, the tables and the
      vertex array, and draw each run with its face bound (`GlSpike.draw`). Where Vulkan leaks past it:
      - **`vexelray-gui-core`** depends on `vexelray-vulkan` and `vexelray-present-dxgi` directly, not through
        `vexelray-engine-api`: `GuiApp`, `GuiWindow`, `DeviceImages`, `FontAtlases`, `ShadeletTables`,
        `WindowRecorder`, and `Node.image`/`Node.field`, which take a `SampledImage` in the public API. Here,
        `-shell`'s `AboutIntro` holds `SampledImage`s; and `text-editor-vexel-demo`'s `BlockView` holds a
        `SampledColorTarget`, so applications already want a render-to-texture target only Vulkan offers.
      - **`vexelray-os-api`** names Vulkan: `NativeWindow.createVulkanSurface` and `NativePlatform`'s required
        instance extensions. Each OS module creates its surface (`vkCreateWin32SurfaceKHR`, `...XlibSurfaceKHR`,
        `VK_EXT_metal_surface`).
      - Vulkan-only under names that do not say so: `vexelray-engine` (`engine.vulkan.runtime.VulkanEngine`), every
        `vexelray-technique-*` (`VulkanTechniqueContext`), `vexelray-present-dxgi`.
      - **Ruled 2026-10-24: not v1-blocking.** Reason: the application-facing part is a widening, not a change. Give
        textures a neutral type that `SampledImage` implements and `Node.image` takes; every call that passes a
        `SampledImage` still compiles. An application holding a Vulkan type directly (`BlockView`) keeps working on
        the Vulkan backend and is simply not portable until it moves.
      - **The backend axis crosses the OS axis; it does not sit beside it.** A surface or context is backend × OS:
        Vulkan's three surface calls, WGL, GLX/EGL, the DXGI presenter. The spike already put it right
        (`Gl.on(window.osHandle())`, in a `-windows` module), so `os-api` hands out handles only, and surfaces
        move to `vexelray-vulkan-windows`/`-linux`/`-macos`, with `present-dxgi` becoming the first's presenter.
      - **To decide:** whether a backend is chosen by build profile as an OS is, or at startup behind a
        `ServiceLoader` (GL when no Vulkan driver is present, say); and what a GL backend does about *Windows
        requires DXGI*, a ruling made for Vulkan's swapchain.
      - **Shaders become per-backend build output.** The spike's GLSL is SPIR-V through spirv-cross and `Gl330`
        (storage buffer to buffer texture, samplers named by set, y flipped), run by hand from `make-glsl.sh`;
        that belongs in the build plugin beside SupirVast.
      - **Enforce it by dependency, not by marks.** `IsolateMojo` is the precedent, but the precise rule is an
        edge: nothing outside a `*-vulkan*` module depends on `vexelray-vulkan`. That fails the build naming the
        module, where a text mark would miss a type reached through a neutral-looking import.

- [ ] **On a machine whose only Vulkan is dzn (Vulkan over D3D12), the window hangs open and the first frame
      fails** (`vexelray-present-dxgi` and `dxgi-bridge` for the frame; `vexelray-gui-core` `GuiApp` and
      `vexelray-os-windows` `Win32Window` for the hang). Found 2026-10-16 from a report on an older computer:
      dark window, **Not Responding**. Reproduced here with Microsoft's Compatibility Pack, dzn forced onto WARP and
      the process CPU-capped; the steps, scripts and transcripts are `vexelray-gui/docs/guides/no-native-vulkan.md`.
      Two separate faults. **The frame:** dzn makes the image the presenter shares with DXGI a simultaneous-access
      texture, then emits render-target (or, in `GENERAL`, direct-queue-common) barrier layouts on it, which D3D12
      refuses (debug layer error #1334), so `vkEndCommandBuffer` returns -1 at `DxgiPresenter.java:307`. The same
      happens on dzn over a real GPU, and dzn draws offscreen correctly (`EffectsRenderTest` passes on it), so only the
      shared image is the problem. **The hang:** the main window is shown when it is made, and nothing pumps its
      messages again until `RUN`; device selection, the device, DXGI, the atlases and `ATTACH` all run in between,
      which is about a second here and more than 5 on a slow enough machine. `Win32Window`'s comment at the
      `createWindowExW` call still says the window is created hidden until the first frame, which the code below it
      no longer does. Not a v1 blocker: no application code changes for either. **Ask:** a shared resource dzn
      cannot mistranslate (a buffer has no layouts: draw into a private image, copy it to an exported buffer, and
      have D3D12 copy that to the back buffer), at least when the driver is dzn; and pump the main window between
      the bring-up stages, or keep it hidden until the first frame, which needs deciding against *no visual
      discontinuity*. Report the barrier bug to Mesa as well, since machines will carry whatever dzn they have.

- [x] **DXGI is the default presenter on Windows, and `dxgi-bridge` had no native-image metadata** — **fixed
      upstream.** VexelRay on Windows presents through DXGI and only DXGI: `vexelray-gui-core`'s Windows profile
      carries `vexelray-present-dxgi`, and `GuiApp` will not start there without it (the swapchain is too fragile
      to fall back to). In a native image every D3D12/DXGI downcall and COM vtable call has to be registered under
      `"foreign"` (`vexelray/docs/native-bindings.md` §6), and neither `dxgi-bridge` nor `vexelray-present-dxgi`
      registered any. Without them the calculator's native binary died at startup with
      `MissingForeignRegistrationError`. Both now ship `reachability-metadata.json`. They are written from every
      `FunctionDescriptor` in the source, not only from a trace, because COM methods bind lazily and
      `DxgiSmokeTest` reaches only some of them; the trace was used as a cross-check.

- [x] **With two windows and none focused, the loop can park for good with a wake outstanding**
      (`vexelray-gui-core` `GuiApp`'s loop) — **fixed upstream** (`vexelray-gui` `809c584`, with
      `TwoWindowsWakeTest`). Found by W1; the trace and the reading are in [what W1
      found](architecture.md#what-the-two-window-witness-found). A wake that lands during a frame sets the tree's
      *frame owed* flag and posts a message. When more than one window pumps the thread's queue in that iteration,
      the message can be consumed before the park, and the loop then parks `forever` because nothing is focused,
      while every later wake is suppressed because the flag is still set. A component's result arriving into an
      unfocused multi-window application is never drawn. **Ask:** do not park while `wakePosted` is set (it is
      already recorded, and read only for the frame ceiling), beside the existing refusal to park on a queued task.
      That is what landed.

- [ ] **On macOS, a modal dialog on the GUI thread is reported as a stall** (`vexelray-gui-core`
      `GuiApp.reportStall`). The screenshot button opens a native save dialog (`vexelray-gui-nfd`'s
      `SaveScreenshot`, through `FileDialog.saveAsync`). On Windows that runs on the module's own dialog thread
      and the window keeps drawing, so nothing is reported. On macOS AppKit requires the window's thread, the
      dialog blocks it, and the first one in a process takes more than 250 ms. So `GuiApp` warns once that a task
      stalled the window, and advises the offload lane, where the dialog cannot run. **Ask:** a way to post work
      that is modal by design (`GuiApp.postModal`, say), which the stall check leaves alone, so the warning stays
      reliable for work that should not block.

- [ ] **The layout has no wrapping row, and the palette has one accent** (`vexelray-gui-core`). Found by
      Vexplore ([FN-5, FN-6](https://github.com/sibarum/vexplore/blob/develop/docs/framework-notes.md)). Chips that flow onto the next line are
      counted two to a row by hand, which is right at one zoom and wrong at another; the design wants teal for
      *selected* and amber for *the application is speaking*, and gets the second by borrowing `Palette.action`,
      whose documented meaning is the fill of a filled control. `Role` being an open functional interface made the
      application-level wash colours easy; a documented pattern or a third anchor would make it a decision.
      Also, the resize cursor (`vexelray-gui/docs/plans/todo.md` §4.2) now has two consumers, `Table`'s grip
      and `SplitPane`'s divider, and neither can say what it is.

- [x] **A texture can be made and not safely let go** (`vexelray-gui-core` `GuiApp`) — **fixed upstream.**
      Found planning Vexplore's image preview, which is `Imagelib.decode` → `GuiApp.texture` → `Node.image`, a new texture per selection.
      `texture`'s Javadoc says content that changes *"closes the old one after a frame that no longer names it"*,
      and that puts the duty on the one party that cannot see it: the device and the present fences are private on
      purpose, so an application can only guess when no frame in flight still samples a texture. Too early is a
      use-after-free on the GPU; never is a leak until exit, which is all *"closed with the application"* offers.
      Right for icons loaded at startup, wrong for anything that browses. **Ask:** `GuiApp.release(texture)`, which
      queues the texture and closes it once a presented frame no longer draws it (or a retire queue keyed on the
      frame counter, which comes to the same thing). It is the invariant an application cannot be trusted to
      re-derive, so it is the framework's.

      `GuiApp.release(texture)` is what it got, and the split it draws is the one the ask implies: the tree is
      the application's half (release after the last node showing it has another image), the GPU is the
      framework's. A released texture is held one whole loop iteration, so an edit posted just before the call has
      been drained by every window, then closed after one `waitIdle` at the top of the next — which, with one
      frame in flight, is what the next frame's fence wait would have cost. A frame counter alone would not have
      done: windows draw only on change, so an idle window's last submit is never fenced by a later one. A texture
      some window's tree still names is not closed but kept and warned about once, since a dangling descriptor is
      worse than a leak; one the application did not make is refused at the call. `TextureReleaseTest` in
      `vexelray-gui-harness` drives both orders on a real device. `viewport`'s replaced targets have the same
      shape and were left alone, having no consumer that browses.

      **The cache on top stays in the application for now.** The policy is LRU (a browser goes back to what it saw
      recently), bounded by bytes, keyed by what the application knows (Vexplore: path, size, mtime, and the box
      for an SVG), with eviction calling `release`. Decoded `Frames` and GPU textures want different budgets, which
      is one more reason not to fold them into one framework buffer. If a second consumer appears (Vexplore's row
      thumbnails count only as a second use, not a second application), an LRU texture cache over `release` is the
      candidate to extract.

- [x] **`Modals` never receives the application's theme** (`vexelray-gui-widget`) — **fixed upstream and
      taken here.** It built its own `new Gui()`, which defaults to `Theme.DARK`, so every dialog the
      framework installed drew dark whatever `Appearance.theme()` said — against a class whose own Javadoc
      promises a dialog *"drawn with the same chrome as the rest of the application"*. Invisible in
      `text-editor-vexel-demo`, whose theme *is* `Theme.DARK`; visible in `calculator-vexel-demo`.

      The signature this note predicted is the signature it got: `Modals.install(app, Consumer<Gui>)`,
      applied to the dialogs' tree *before* it is built, because a role resolves at the moment a widget
      writes a colour. `VexelApplication` now calls it with `appearance::applyTo` — the same seam the
      designer's viewport window and the editor's other two use, and the case `Appearance.applyTo`'s own
      Javadoc was written about.

      Two things worth knowing, both decided upstream. The one-argument `install` stayed, documented as the
      library default look for an application with no decision to pass on, so the wrong call is now a choice
      rather than an accident. And the dialogs re-derive their page and message colour per dialog, so an
      application that changes its look at runtime gets a correct *next* dialog — the buttons were already
      being rebuilt, and those two were the only parts that would have stayed stale.

      Guarded by `DialogsWearTheApplicationsLookTest` in `vexelray-gui-harness`, which asserts the seam was
      handed the tree the dialogs are actually built on rather than merely a `Gui`. Writing it needed a fix
      of its own (`vexelray-gui` §6.11): the harness made its first window on the calling thread and the
      rest on the loop thread, and a dialog is modal, which was enough to leave no thread able to tear them
      all down.

- [ ] **The frame ceiling holds and follows the display; what is left is its input latency and its reach**
      (`vexelray-gui-core` `GuiApp`, `VexelApplication.MAX_FRAME_NANOS`). *The entry this replaces asked whether a
      ceiling was the intent; it is, and it is built.* The ceiling was a timed park that any wake ended, and the krono
      clock wakes the loop every tick, so nothing was held to it: after a park the loop drew frames about 1 ms
      apart until the present queue pushed back ([what the stall probes
      found](architecture.md#what-the-stall-probes-found)), and an animation crawled and then lurched at its start.
      It now sleeps out the rest of the gap after a wake (`LockSupport.parkNanos`, anchored at the frame's start), at
      one display refresh read from the window (`maxFrameRateToDisplay`, 60 Hz where the window cannot say).
      *Since 2026-10-25* it sleeps out the gap whatever ended the park, OS input included (a pointer sweep on a
      ~240 Hz panel was a frame per mouse message, ~250 a second), and the display can only slow it: 60 Hz is the
      fastest the framework runs, on any panel. So the input-latency item below now covers input arriving faster than
      the ceiling as well, by design: at most 16.7 ms.
      **Open, in order of weight:**
      - *Input that lands in that sleep waits for it*, at most one refresh interval (6.9 ms at 144 Hz, 16.7 at 60),
        and only when a wake and not input ended the park. A Win32 event waited on beside the message queue, so a
        wake never leaves a message behind, would let the re-park be `waitEvents` again and restore *costs nothing
        in input latency*. In `vexelray-os-windows`. Not measured: how often a click lands in the sleep.
      - *The rate is the compositor's, not the window's monitor's.* Right with one display or displays of one rate; a
        per-monitor read (`MonitorFromWindow` and the display's current mode) is exact. Linux and macOS report no
        interval and keep 60 Hz.
      - *Timed parks are millisecond-grained and not locked to the vblank*, so gaps scatter by about 1.5 ms around the
        interval (5.4 to 8.5 ms at 144 Hz). Bounded and invisible beside a 20 ms lurch; it is not vsync, and
        stamping each frame with when it will be shown is the exact answer if it is ever seen.
      - *A test.* `PacingMeasurementTest` asserts no gap over 26 ms in the first 100 ms of a pulse. The old
        behaviour (21 ms) passes that too, so **nothing guards the ceiling**. A ceiling near 12 ms would, and wants the
        first pulse's cold-start gap (13 to 17 ms) excluded, or warmed.

- [ ] **`settle` says `ok` for an application that never goes quiet** (`vexelray-gui-automation`, and this
      repo's `Driver` if it grows a verb). The long-running witness's metronome ticks to itself, and `settle`
      answered `ok` between two ticks, as its javadoc says it may: it is exact about the frame loop and the
      clock and blind to application work in flight. Nothing in the socket can say *this application does
      not go quiet*, so a script that settles before a photograph of an animating window photographs it
      mid-change. Either the framework offers a way for an application to declare it is busy, which
      `settle` waits on, or the documentation says loudly that a photograph wants a landmark to wait on.

      **A second witness, and a different cause: an application that goes quiet but is not done.** Vexplore lists a
      folder on `Gui.offload()` and rebuilds a panel on a handler thread, so `settle` returns while the answer is
      still on its way and a scripted click-settle-shot photographed the state *before* the click, every time. The
      loop was quiet and the application was not. The workaround is to write one status slot last and
      `await <landmark> <text>` on it. `Lanes` already knows how deep the offload and handler queues are, so `settle`
      could wait for both to be empty as well; and `await` cannot wait for a landmark to *exist* without text,
      which is the form a script wants for "the dialog appeared".

- [ ] **The pointer lock is asked for on the press, not on a drag** (`vexelray-gui-core`).
      `InputDispatcher` calls `requestPointerLock(dragLocks.contains(...))` inside its `ButtonPressed`
      case, beside `fireDrag(START)` — so the intent arrives before the pointer has moved at all, and a
      plain click on a viewport asks for the cursor to be hidden and then released a few frames later.
      Carried out literally, that is a flicker on every click on the designer's canvas.

      Worked around downstream rather than fixed: `PointerLock` holds the intent until the pointer has
      travelled `DEFAULT_THRESHOLD_PX`, so a press that releases without moving never hides anything.
      That is the right place for *a* threshold — travel is a fact about the device, which is the
      framework's side of the seam — but it is not the right place for *this* one. The dispatcher
      already owns a recogniser that draws exactly this distinction, in `DragGesture`'s own words:
      *"distance decides whether it was a drag"*. A lock requested on the promoted drag rather than on
      the press would need no threshold here at all, and would fix it for every consumer of
      `vexelray-gui` rather than for applications that happen to run under this framework.
