# Threading: the message model

The rules an application and this framework both keep, stated normatively and in one place.

**Rewritten for 0.2 on 2026-10-26.** The model changed. Everything an application does is now a component
that owns its state and talks by messages. Components drain their mailboxes once per *tick*, in one order, and
the last write to a piece of state within a tick wins. The six rulings that set this up are in §0 with their
reasons. The roadmap that builds it is [ROADMAP.md](../ROADMAP.md), and its phases are what the
**owed** entries below point at. [architecture.md](architecture.md#the-concurrency-model) is the reasoning for
what survived from 0.1, and [its 0.2 section](architecture.md#the-message-model-02) records what changed and why.

**Each rule carries its enforcement**, because a threading rule that nothing enforces is the exact
condition `@MainThread` was written to cure: *"true, load-bearing, and enforced by nothing but the
reader's memory."* A rule here is one of:

| | Meaning |
| --- | --- |
| **held** | enforced now, by a test or by the type system |
| **owed** | ruled for 0.2, and the code still does the 0.1 thing. The entry names the roadmap phase that builds it |
| **processor** | the processor's to make a compile error, and it does not yet, for a reason the entry gives |
| **upstream** | cannot hold until a sibling repo changes |
| **open** | the rule is not yet decided, and the entry says what is missing |
| **read** | true, load-bearing, and enforced by the reader: the state to get things out of |
| **withdrawn** | no longer a rule. The number is kept so citations still land, and the entry says what replaced it |

**Numbers are stable.** A rule keeps its number when it is rewritten, a withdrawn rule keeps its entry, and a new
rule takes the next free number in its section. Code and documents cite these numbers, so renumbering would
silently point them at a different rule.

**Whose rule it is, since the runtime migration** ([plans/runtime-migration.md](plans/runtime-migration.md), M4,
2026-12-08). The lanes, the bus and the processor are `vexelray-runtime`'s now, and this framework is its GUI profile,
so a rule is held in one of two places. Its number, its text and its status here do not change.

- **The runtime's** (`vexelray-runtime-core`, and `vexelray-runtime-processor`'s checks on the model and on a
  component's deliveries): T1.1–T1.7 (lanes), T2.1–T2.7 (colour), T3.3–T3.7 (a component's state and the tree),
  T4.1–T4.5 and T4.8 (channels), T5.1, T5.3 and T5.5–T5.8 (completion and the tick; T5.4 is its consequence),
  T6.1–T6.5 (lifecycle, the watchdog; T6.5's window half is the GUI's), and T7.2's generic half (no callback in what a
  part is handed).
- **The GUI profile's and this framework's** (`vexelray-framework-profile`'s checks, `-shell` and `-core`): T3.1 and
  T3.2 (the main thread's device and the timeline), T3.8 and T3.9 (widgets), T4.6 and T4.7 (`Gui` trees, and the main
  thread never waiting), T5.2 (`FrameStage.APP`), T6.6 (the lent device queue), T7.1 (the refusal of application code
  on the main thread, and `@BeforeFrame`'s), T7.2's GUI half (handlers handed to `Gui`, display functions), T7.3, and
  T7.4–T7.6 (views, the dispatcher, the frame contract).

Where an entry below says a rule is *held by* `VexelProcessorTest`, `DrawCheckTest`, `StepCheckTest` or
`TechniqueCallsTest`, it names the old processor's tests, which are at the tag `archive/pre-runtime`. Their cases are
now the runtime processor's own tests for the runtime's rules, and `-shell`'s `GuiProfileTest` and `GuiRulesTest` for
the profile's.

---

## 0. The model, and the rulings it rests on

In the author's words: *"All components, be that GUI elements, controllers, or any application logic, all
communicate via the message bus system. They each get a mailbox, have their own internal state they manage, can
subscribe to any desired event streams with a filter, every mailbox gets drained every frame, and the last
chronological update within the frame wins."*

The 0.1 framework did not keep this. Its handlers ran on an unbounded pool, its public API answered through
callbacks "from any thread", its windows and dialogs guarded their state with locks, and `@BeforeFrame`,
`FrameStage.APP` and `post(Runnable)` let application code onto the main thread. The 2026-10-26 audit lists each
instance. The template's own move to messages found the cost from the other side: a close gate held as two
callbacks under a ticket because *"a callback cannot be sent to another lane"*, and a "close these tabs" protocol
with batch ids and counts because two mailboxes were not ordered with each other.

The six rulings, all taken 2026-10-26:

| # | Ruling | Reason |
| --- | --- | --- |
| 1 | Each topic is **state** (keyed; the last write per key in a tick wins) or **edge** (every message, in order), and says which | atchung already separates samples from edges (`Backpressure`, `Fold`), and a channel carrying both has no correct policy |
| 2 | **One logic lane by default.** A component gets a lane of its own only by declaring one, and every lane ticks on the same schedule | Multithreading should be something a part asks for, never the default an application author inherits |
| 3 | **A tick delivers until its mailboxes are empty or its deadline arrives**, and carries the rest to the next tick in order. The framework sets the deadline, which need not line up with a frame being drawn. A hop limit catches loops | One slow tick must not cost a frame, and logic should not run at a rate set by whichever display it happens to be on |
| 4 | **No application code on the main thread.** A **single-thread mode** for CPU-constrained and headless runs has the framework run the same ticks there, and the application cannot tell which mode it is in | The main thread is the frame. On a machine with no display and few cores a second thread buys nothing, and the message model makes switching free |
| 5 | **Sends are declared by construction**: a component is handed a typed sender per topic, never the bus | A constructor parameter is a declaration the processor already reads, so every edge of the message graph is checked |
| 6 | **Immutable collections may cross** when their elements may. *Accepted tentatively*: revisit when T2.4's check is rewritten | T2.4 refusing every collection is why the template sends five messages and a count instead of one list |

### A tick, precisely

Ruling 3 says what a tick does, and §5 states it as rules. This is the picture they describe.

1. **Arrival.** Between ticks, messages arrive from outside the logic: input the main thread published, a job's
   reply, a widget's event, a rate stepping on the timeline. Each is queued in its subscribers' mailboxes in
   arrival order. A state message replaces whatever is queued for its key.
2. **Rounds.** A tick runs in rounds. In each round, every component with anything queued is handed all of it, in
   order, one message at a time. What it publishes is queued for the *next* round. When a round ends with nothing
   queued, the tick is done.
3. **Deadline.** The framework gives each tick a deadline. Once it passes, the round in progress finishes and no
   further round starts. What is queued stays queued, in order, for the next tick. A delivery is never
   interrupted: the deadline falls between deliveries, never inside one.
4. **Hop limit.** Each message counts how many deliveries separate it from the message that started its chain. A
   chain past the limit is a loop, and a loop is a bug: the framework fails loudly, naming the topic and the inbox
   where the limit was crossed (T5.7). Counted per message, not per tick, so a deadline cannot hide one.

With one lane, the rounds deliver every message in the order it was published, because a message published in
round *k* is always later than everything delivered in round *k*. With several lanes, the lanes run a round in
parallel and meet at its end, so the order across lanes is fixed by the round and a declared tie-break rather than
by a race (T5.6).

---

## 1. Lanes

**T1.1 — The lanes are a closed list.** The **main thread**, the **logic lane**, any **declared component
lanes**, the **job lane**, the **timeline**, **a source's run**, and **a destination's writer**. A further lane is a design change, argued in
architecture.md, not a convenience added at a call site. *Restated 2026-10-30, when sources were ruled
(architecture.md, the message model; components.md section 11):* a running source has a platform thread of its own,
`vexel-source-<name>`, started when a run starts and gone when it returns. It runs only that source's `run`, which
reads from outside and sends, and hears nothing. One run per key of its request, side by side. *(held by `SourcesTest.eachKeyRunsOnAThreadOfItsOwnAndSendsAsItGoes`, built 2026-10-30)* *Restated 2026-11-01, when destinations were
ruled (components.md section 12):* a destination's open connection has a platform thread of its own,
`vexel-destination-<name>`, which opens it, then writes what the destination hears to it, in order, and nothing else.
One per key of its request, or one for the application's life when it takes none. A part that is both a source and a
destination has both threads per key, sharing the connection the framework holds for it. *(held by
`DestinationsTest.eachKeysMessagesReachItsOwnConnectionInOrderAndItsRunReadsThem`, built 2026-11-01)* The framework also runs threads that are not lanes, because they must
stand outside what they watch or serve: the watchdog, the automation sockets, and the operating system's own
dialog threads. They are listed in one place (`Lanes`' javadoc), never run application code, and reach the logic
only by publishing.

*0.1 had a **handler lane** here, an unbounded cached pool that ran every click, key and selection handler. It is
withdrawn: a widget's event is a message (T3.8), so there is no handler to run.* *(held: phase 3 took the handler from
every `Gui`, and phase 4 the pool from `Lanes`, which mints the logic lane's, the declared lanes' and the job lane's
threads and no others, `LanesTest.theLanesAreNamedApart`)*

The timeline is a lane in the sense that matters here: a confinement domain, single-threaded by construction,
entered from `FrameStage.CLOCK`. Whether it is physically the main thread or a carrier of Kronometer's own is
Kronometer's business; what is normative is T3.2.

**T1.2 — Each lane has exactly one name, used everywhere.** The logic lane is `vexel-logic`, a declared lane
`vexel-component-<name>`, the job lane `vexel-job`, a source's run `vexel-source-<name>`. *(held by `SourcesTest.eachKeyRunsOnAThreadOfItsOwnAndSendsAsItGoes` for a source's, and by `LanesTest.theLanesAreNamedApart` for the other three, the job
lane's threads being `vexel-job-<n>`; by `LogicTest.componentsOnTheLogicLaneShareOneThreadThatIsNotThePublishers`
for the logic lane's in use, and by `aLedgersStepRunsOnTheLaneAndWhatItSendsReachesADeclaredLane` for a declared
lane's. The name is load-bearing in the thread dump somebody reaches for when one lane is the problem)*

**T1.3 — Placement is decided in the wiring and never at runtime.** No work stealing, no placement
decision, nothing to tune while running. This is the restriction the rest of the model is bought with:
static assignment is what lets the processor emit thread construction and the component-to-lane mapping
as generated code, with no scheduler in the binary. *(held, by
`LogicTest.anApplicationCannotMakeAnInboxOrStartTheLaneByHand`. A `@Component`'s lane is on its
declaration, and the generated wiring places each lane once)*

**T1.4 — Lane threads are platform threads, never virtual.** Not stylistic:
`jdk.virtualThreadScheduler.parallelism` is a global JVM property and JDK 25 has *"no public per-thread
scheduler"*, so an application that takes Kronometer's single-carrier flag has no second carrier to give,
and virtual threads become the documented deadlock rather than merely slower. *(held, by
`LanesTest.everyThreadIsAPlatformDaemon`. The About intro's virtual thread went with phase 5, and the framework's
main sources start none)*

**T1.5 — The job lane is bounded, in threads.** A pool that answers a full queue by growing has refused
backpressure. A full lane makes work wait behind the work already on it. *(held, by
`LanesTest.theJobLaneIsBoundedInThreadsRatherThanGrowing`)*

**T1.6 — One logic lane by default** (ruling 2). Every component that declares no lane runs on the logic lane.
No two of them ever run at once, so no component needs to think about memory visibility, and a run can be replayed
from its message log. A component declares a lane of its own (`@Component(lane = "physics")`) only when its work is
heavy enough to want a core: a simulator's step, say. A declared lane is not a way to block. Blocking work is a
`@Job` (T5.8). *(held, phase 4, 2026-10-29: every component is on the logic
lane's tick, `Logic`. One that takes its `Inbox` is handed it there; one that declares `@Subscribe` methods has each
subscribed on an inbox the wiring makes for it (`Inboxes.mailbox`). A declared lane is a lane of the same tick, whose
share of each round a thread of its own delivers (`Crew`), meeting the others at the round's end. `Placement` and
its thread per component are gone. Held by `LogicTest` and `VexelProcessorTest`'s mailbox and inbox cases)*

**T1.7 — Where the ticks run is a deployment mode, and nothing in an application can tell** (ruling 4). By
default the logic lane is a thread of its own. In **single-thread mode**, chosen by a launch setting, the
framework runs the same ticks on the main thread between frames, or with no frames at all when headless. An
application's source is identical in both. So nothing may let a component observe its thread: no API that hands
out the current lane, no thread-local state, no difference in delivery order between modes. Declared lanes run on
the main thread too in single-thread mode, in their place in the round. *(held, phase 4: `--logic=main` (`thread` is
the default, anything else is refused at launch) runs the tick in the framework's own `FrameStage.APP` hook, or in
`VexelApplication.frame` when headless, and an arrival wakes the loop for the frame that runs it.
`LogicTest.theSameInputsGiveTheSameDeliveriesWithTheTicksOnTheirThreadOrOnTheMainThread` runs one witness, two
components on two lanes over three hops, in both modes and requires identical logs. The template's application was
driven in both modes with ottermate, 2026-10-29. vexelray-mini is not this mode's witness: that rule was revoked by
the author 2026-10-29)*

## 2. Colour

**T2.1 — Every value has exactly one owner**: the main thread, one component, or nobody, in which case it is
*shareable* and must be deeply immutable. *0.1 said "one named component thread". Under one logic lane, many
components share a thread, and what matters is that they still share no state, so the owner is the component.*
The main thread is the framework's owner only (T7.1). *(held for the main thread, by
`VexelProcessorTest.aComponentIsNotAlsoMainThread`; the component half is T2.3, T2.6 and T2.7)*

**T2.2 — A main-thread value may not be injected into anything that is not itself main-thread.** One rule, one
direction. *(held, by `VexelProcessorTest`'s T2.2 cases. Under T7.1 the only main-thread parts are the framework's
and the widgets', so in 0.2 this is what keeps a `Gui`, a window and a Vulkan handle out of every component)*

**T2.3 — A component never holds another component.** *0.1 permitted a direct reference between two components on
one lane. Withdrawn, because it made placement change meaning:* moving a component to its own lane turned a call
into a compile error, and the reason a lane is semantically neutral (architecture.md, *the mapping is static*) is
that it should cost capacity, never behaviour. Two components talk by messages whether or not they share a thread.
*(held, phase 4, on any lane: `VexelProcessorTest.componentsOnOneLaneMayNotHoldEachOther` and
`componentsOnDifferentLanesMayNotHoldEachOther`)*

**T2.4 — A value crossing between owners arrives as if it had crossed a wire**: no shared reference to the
sender's heap, anywhere in the reachable graph. Sharing a deeply immutable value is indistinguishable from copying
it, so that is how it crosses. **Identity does not survive a crossing**: `a == b` is false afterwards. *(held for
`@Subscribe` payloads, by `VexelProcessorTest`'s T2.4 cases: a payload must be primitives, strings, enums,
records, final classes of those, or a sealed type of them. **Amended by ruling 6, built 2026-10-28:** inside a
payload, a `List`, `Set` or `Map` whose elements may cross may cross too, held by
`aListSetOrMapOfShareableValuesMayCrossInAPayload` and `aCollectionOfSomethingMutableIsRefusedAndTheMessageNamesThePath`.
The JDK's own interfaces, not a framework type, so a payload meets ordinary Java code without a conversion. The type
cannot show that the collection is unmodifiable, so that is the sender's part, kept by building it with `List.copyOf`;
a record that copies in its compact constructor keeps it for every sender. That is chains.md's rule 4: the check
refuses what is certainly wrong, and a list of shareable values is not. A collection held as state, a job's field,
is still refused. The copier 0.1 planned is not needed and not built)*

**T2.5 — No closure crosses an owner.** *0.1 stated this as "a lambda that crosses a lane may capture only what
T2.4 lets cross", and could not enforce it without reading method bodies.* In 0.2 it holds by construction instead:
no framework or gui API that an application can reach takes a `Runnable`, `Consumer`, `Supplier`, `Function`,
`Executor` or other functional interface (T7.2), and slow work is a `@Job`, whose request and reply are payloads
checked as T2.4. *(held. `@Job` is built; the processor hands no application part the bus, `Senders`, the
lanes, the `Shell`, the frame hooks, the disposer or any `Executor` (`Framework.REFUSED`,
`VexelProcessorTest.theFrameworksMachineryIsNotHandedToAPart`), and `ApiWalkTest.OWED` is empty, so no type an
application part can be handed takes or returns a function. Rechecked 2026-11-15)*

**T2.6 — A provided value that more than one component can reach is shareable, or a framework service.** A
`@Provides` value injected into two components is shared state unless it is deeply immutable (T2.4). The framework
services that are safe from any thread (`Settings`, `Launch`, gui-core value types such as `Span` and `Color`) are
listed in the processor's table, beside the main-thread ones, and are the only exception. *(held, phase 4, for every
provided value a component takes: `VexelProcessorTest.aProvidedValueAComponentTakesIsShareable`. In 0.1 nothing
stopped it, and the component witness's `Bench` says so: "exactly the shape the colour rule permits")*

**T2.7 — A component's state needs no synchronisation, so its fields may not ask for any.** A field of a
component may not be `volatile`, an `Atomic*`, a `java.util.concurrent` type, a lock, or a functional interface.
Each is evidence that something other than the component's own deliveries touches it. Decidable from declarations.
*(held, phase 4: `VexelProcessorTest.aComponentsFieldAsksForNoSynchronisation`. A view's fields are not judged:
it is the GUI thread's, T7.4)*

## 3. Ownership

**T3.1 — Vulkan, the window and present are the main thread's.** The stack's constraint, not this framework's
invention: `vexelray-gui/CLAUDE.md` files it under constraints *not visible in the code*. *(held, via T2.2, by
`VexelProcessorTest.aComponentAskingForTheWindowIsAnError`, with the framework's table of what it hands out)*

**The one exception, ruled 2026-10-08: a compute queue lent to one component.** A device made with a
compute-only queue beside the one that draws lends that queue, as a `ComputeQueue`, to the one `@Component` that
takes it, and that component's lane alone submits to it. Under T1.6 that component should declare a lane of its
own: a compute submission on the shared logic lane would make every other component's tick wait on it. *(held for
the exception by `VexelProcessorTest.theComputeQueueIsLentToOneComponent` and `aProviderIsNotLentTheComputeQueue`;
for the lane, phase 4, by `theComputeQueueIsLentOnlyToAComponentOnALaneOfItsOwn`)*

**T3.2 — The timeline graph is the baton's.** A component never holds the baton and never reads or writes a
`Signal`, `Cell` or `Effect`. A component's output enters the timeline as a topic that `KronBridge` folds into a
cell, and a rate reaches a component as a message stepped into its mailbox. *(read)*

**T3.3 — A component's state is its own.** Nothing else reads it, writes it, or holds a reference to it.
*(processor, via T2.3, T2.4, T2.6 and T2.7. What 0.1 could not stop was the same thing through a send nobody
declared, and ruling 5 removes that: T4.5)*

**T3.4 — Components form a tree.** *(open. components.md records that the tree's first reason, supervision, was
answered per lane instead, so T3.4, T3.6 and T6.3 are owed a re-argument and are expected to move after v1)*

**T3.5 — The tree, if there is one, does not restrict who may message whom.** A supervision tree is about failure
and lifecycle; the message graph is about data flow; forcing them to coincide makes parents relays. *(read)*

**T3.6 — A subtree is the default thread grouping.** *(open, with T3.4)*

**T3.7 — The container is the only source of a cross-component reference, and it hands out senders and
shareable values, never a component.** *(held for providers, by `VexelProcessorTest.aProviderMayNotHoldAComponent`;
for components, T2.3)*

**T3.8 — A widget is the GUI's own kind of component.** Its state is the main thread's. It is written only through
its mailbox, which is the tree's folded write sink that `vexelray-gui` already drains at the start of each frame:
a property write folds by cell, a structural edit does not. What a widget *does* (a click, a selection, an edit, a
menu item, a chord) is published as a message, never handed to a handler. A shortcut binds a chord to a message.
Every message a widget publishes carries its **address**: the name of its tree and its own (`main.path`), so a
widget's name need only be unique in its tree, two windows' "path" fields are two addresses, and a reply goes to the
one that spoke. A widget built from widgets hears its parts through a hook of the widget library's own, in the
dispatch, rather than by message: that is the widget's interaction state (T3.9), and it is not the application's to
see. **Why the address is the tree's and not the application's to make unique:** a view built once per window would
otherwise have to put its window into every name, and the first one that forgot would answer for both. *(held, phase
3: every widget's callbacks are topics, `Button.PRESSED` to `TreeView.HOVERED`; an application hears one with
`gui.mailbox(topic, widget.address(), stage)`, and vexelray-gui's `WidgetAddressTest` holds the address. The
`Runnable` forms that remained (a dialog's or a rail's action, the title bar's mark) are the host's, on `WidgetSeams`,
out of a view's reach (T7.2's walk, step 18))*

**T3.9 — A widget's own interaction state stays in the widget.** A caret, a selection, a hover, a scroll offset and
the text being typed change inside the widget, on the main thread, with no message. Only what the application must
know crosses: the committed text, the chosen item, the command. This is what keeps typing and dragging at zero
latency under T5.4. *(read; phase 3 checks the text field against it first, because that is where a round trip
per keystroke would be felt)*

## 4. Channels

**T4.1 — A topic is state or edge, and says which** (ruling 1). A **state** topic carries what is true now: a
tab's title, a document's dirty flag, a progress value. It names a key, and within one tick a subscriber is
delivered only the last write per key. An **edge** topic carries what happened: a keystroke, Save, Close, the
answer to a question. Every message is delivered, in order. The kind belongs to the topic, so every subscriber
agrees on it. *0.1 chose a loss policy per subscription, and held only that one topic was not an edge to one
subscriber and a sample to another.* *(held. **The bus half is built** (atchung 1.4, 2026-10-26): `Topic.state(name,
type, key)` and `Topic.edge`, a `Tick` folding state by key and delivering every edge, and the bus refusing two
declarations of one channel that disagree about its kind, held by `TickTest.theLastWritePerKeyWinsAndEveryEdgeIsDelivered`
and `twoDeclarationsOfOneChannelMustAgreeAboutItsKind`. **The framework half is built, phase 4:** every
component runs on the tick, and **a channel is its payload type** (ruled 2026-10-29: no string topic names). Each is
declared once, as `static final Topic<P>` in the payload's type or the one enclosing it, named by the payload
(`Topic.edge(P.class)`, `Topic.state(P.class, key)`, atchung's name for it being P's canonical name), and every end
refers to it by the type: a `@Subscribe` method's parameter, a `Sender<P>`, a job's `run`, a class literal in `@Hears`
or `@Publishes`. So a reference to a channel that does not exist is a compile error, never a message heard by nobody;
a topic name carrying two types cannot be written; and each channel's kind is its declaration's, for every end alike.
A constant in source made with `Topic.of` or named by a string is refused, and a payload heard or sent with no
constant, or with two, is refused, a library's as well as the application's (`VexelProcessorTest`'s T4.1 cases). The
widget library's one payload shared by three widgets' menus, and its one shared by two widgets' placements, were split
into a record per widget for it. A topic whose name is made at run time, a tree's own input and node events (T4.6),
keeps its string, since the tree's name is in it by design)*

**T4.2 — An edge is never lost quietly.** An edge mailbox is bounded, and overflowing it ends the application,
naming the topic, the bound and the subscriber, as `Backpressure.FAIL` does now. A state mailbox cannot overflow:
it holds one message per key. Loss is never a policy an edge can choose. *(held: every component runs on the tick (T4.1), whose edge
mailbox has no lossy policy to choose, and overflowing it runs `Fatal`,
`TickTest.anEdgeMailboxThatOverflowsIsAFaultNamingTheTopic`)*

**T4.3 — Each `@Subscribe` gets a mailbox of its own.** *(held, by construction)*

**T4.4 — A blocking edge in a cycle.** *Withdrawn.* Under the tick, publishing never blocks: a message is queued
for the next round and the publisher carries on, so there is no blocking edge to put in a cycle and
`Backpressure.BLOCK` has no use. A cycle that keeps producing messages is caught by the hop limit (T5.7) instead.
*(held, phase 4: a tick's inbox offers no `BLOCK`, and `@Subscribe` has no `overflow` to ask for one; `Overflow` and
the processor's blocking-cycle check are gone. atchung keeps `BLOCK` for `Pump`, whose other users still choose it)*

**T4.5 — Every send is declared, by construction** (ruling 5). A component is handed a typed sender for each topic
it publishes on (`Outbox<T>`, working name) as a constructor parameter, and the generated wiring builds it. The raw
`Atchung` bus is not injectable into an application part, and `@Publishes` goes away because the constructor
already says it. So the message graph the processor checks is the whole graph: there is no send it cannot see.
*(held: the working name is atchung's own
`Sender<T>`, so a part is handed what it sends through and no new type. A component's sender is its own inbox's, so
its sends are ordered by the tick; a view's or a recipe's is an ordinary publish. The bus, `Senders` and any executor
are refused (`VexelProcessorTest.aSenderIsBuiltOnThePayloadsDeclaredTopic`, `theFrameworksMachineryIsNotHandedToAPart`),
and the graph the Inspector reads as `BUS_GRAPH` draws each sender as a `publishes` line. A ledger's steps send
through their `Out`, which no constructor shows, so a component with a ledger lists those payloads in `@Publishes`,
and `StepCheck`, which reads every step's body, holds each `out.send` to that list: a send on a payload not listed is
a compile error naming the step, the payload and the class to list it on
(`VexelProcessorTest.aStepsSendOnAChannelItsComponentDoesNotPublishIsAnError`, and on the template's own controller
`theTemplatesEditorWithoutRecallInItsPublishesIsRefusedAtTheStepThatSendsIt`; built 2026-11-15). A send whose payload
cannot be named, through a `Topic<E>` in a generic helper, is let through rather than refused; a payload listed that no
step sends is a warning, said only when the steps are certainly the component's only way to send)*

**T4.6 — Any number of `Gui` trees may share a bus, each under its own name.** A tree is named when it is built
(`new Gui(bus, "main")`), and every topic it uses for itself is named by it: its mutations, its device input
(`gui.input()`, `vexelray.gui.main.input`), its gestures, clicks, focus and key routes, and its node events; every
message its widgets publish carries an address qualified by it (T3.8). A window's input source publishes on that
window's tree's input topic. Navigation is the one topic trees share on purpose: an address names its window, and
each tree takes only its own. A second open tree of one name on one bus is refused when it is built.
**Why:** 0.1's topics were class-level, so two trees on one bus each applied the other's mutations, and the bounded
mailbox of the one not being presented filled and then blocked the other's node setters for good; two windows meant
two buses, and a message could not travel between them without a bridge. *(held: vexelray-gui's `SharedBusTest`
puts two trees on one bus and holds that each applies only its own edits, hears only its own input, and that a name
is one open tree's)*

**T4.7 — Main-thread code never waits on the logic.** *0.1 stated this as "main-thread code sends only on channels
that never block". Under T4.4 no send blocks, so the narrower rule holds by construction, and what is left is
wider: the main thread never waits for a tick, a reply or a lock.* In single-thread mode the main thread runs the
tick itself, which is not waiting on it. *(held by construction, rechecked 2026-11-15: no send blocks (T4.4), an
arrival wakes the logic lane with an unpark (`Logic.arrived`), the 0.1 locks in `Window`, `Windows`, `HeldDialogs`,
`AboutIntro` and `UndoFeedback` are gone, and nothing an application can reach hands back a future to wait on (T7.2).
The one wait is `Logic.stop`'s bounded join, on the shutdown path (T6.2). Nothing yet checks the frame path for a new
wait; T7.3's test is where it would be caught)*

**T4.8 — A subscription may filter by key.** The author's "subscribe to any desired event streams with a
filter": a subscriber to a state topic may name the keys it wants (`@Subscribe(key = ...)`), and the
wiring does the filtering, so a component is never handed a message it would discard. A filter is a declaration,
never a predicate lambda, so the processor can see it. *(held, phase 4: `@Subscribe(key = {...})`,
keys compared as strings, which is what a widget's address is, and handed to the inbox (`Inboxes.mailbox`) or the
view's frame (`Gui.mailbox` with keys). A filter on an edge constant is a compile error, and on an edge the processor
cannot read, a startup one (`VexelProcessorTest.aKeyFilterIsHandedToTheMailbox`, `aKeyFilterOnAnEdgeIsAnError`; the
bus half by `TickTest.aKeyFilterDeliversOnlyTheKeysItNames`). Filters on anything but the key are open until an application needs one)*

## 5. Completion and the tick

**T5.1 — A result arrives as a message.** Work done anywhere comes back to a component through its mailbox, and
nowhere else. Into the timeline, it comes through `KronBridge`, which folds a topic into a cell. *0.1 had a second
door, a queue drained on the main thread in `FrameStage.APP`. It is withdrawn with T7.1.* *(held, rechecked
2026-11-15: `APP` is closed to applications (T7.1, `VexelProcessorTest.aFrameHookIsRefused`); a job's, a source's and
a destination's results are replies on topics (`JobsTest`, `SourcesTest`, `DestinationsTest`); and no type an
application part can be handed takes a callback or returns a future to complete (`ApiWalkTest`, T7.2))*

**T5.2 — `FrameStage.APP` is for draining.** *Withdrawn.* `APP` is no longer open to applications (T7.1). It
survives for the framework's own use: single-thread mode runs the logic's tick there (T1.7), which is draining what
arrived, its original purpose.

**T5.3 — Nothing has to remember to wake the loop.** A publish that queues a message is work the frame loop cannot
predict, so the bus wakes the loop itself, and the next tick runs. An idle application runs no ticks: a tick with
nothing queued is skipped, never polled. *(held for the
tick, built 2026-10-28: the logic lane parks until atchung stages an arrival, and wakes the loop after a tick that
delivered anything, held by `LogicTest.aTickThatDeliveredWakesTheLoopAndAnIdleLaneDoesNot`)*

> **This rule was held twice in 0.1, and the first time was not good enough.** The first version gave the
> component a `published()` to call after publishing a result. **A rule enforced by an API you must remember to
> call is not enforced.** Kept here as the shape of the mistake, because it is the one this document is most
> likely to make again.

**T5.4 — The latency is one tick, and it is priced, not a defect.** Input published in one frame is delivered at
the next tick, and what the logic writes to widgets is applied at the start of the frame after. A widget's own
response (T3.9) costs nothing. *"It is the same price every retained-mode GUI pays."* *(read; phase 7 measures it,
input to photon, before and after, and the author accepts the number)*

**T5.5 — A tick delivers until empty or until its deadline, and carries the rest over in order** (ruling 3). The
framework schedules each tick and sets its deadline; ticks usually follow the frame loop, but they need not
coincide with a frame being drawn, and a headless run draws none. A delivery is never interrupted. What the
deadline leaves queued is delivered first in the next tick, in its original order, and a state message carried
over still folds with any newer write to its key. "The last write within the frame wins" means within the tick.
*(owed only for the number: the deadline policy is built (`Logic`, 8 ms a tick) and the value is phase 7's to
measure. The mechanism is built, atchung's
`Tick.run(deadline)`, held by `TickTest.aDeadlineStopsBetweenRoundsAndTheRestComesFirstNextTick`,
`aStateMessageCarriedOverIsStillReplacedByANewerWrite` and `aMessageFromOutsideWaitsForTheNextTickAndWakesWhoeverRunsIt`)*

**T5.6 — Delivery order is fixed, so a run replays.** Within a round, a component receives its messages in the
order they were published. Messages that arrive between ticks are ordered by arrival. Messages published in the
same round by components on different lanes are ordered by a fixed tie-break: the publishing component's position
in the wiring, then its own publish order. The same inputs in the same order produce the same deliveries, in both
modes (T1.7). *(held, phase 4, by the framework running every component on one tick, and in both modes by T1.7's
witness; built in the bus, held by `TickTest.sendsOfOneRoundArriveInInboxOrderHoweverTheLanesRan`, which
runs one round on one thread, on lanes backwards, and on a pool, and gets one order from all three. The tie-break
costs nothing: each component sends into an outbox of its own, and the outboxes are emptied in wiring order at the
round's end, so nothing is sorted)*

**T5.7 — A chain that will not settle is a loop, and a loop fails loudly.** Every message carries its hops: zero
when it arrives from outside, one more than the message whose delivery sent it. A message past the limit (64 by
default) ends the application, naming its topic and the inbox it was for, which is somewhere on the loop. Hops are
counted per message rather than rounds per tick because the deadline would otherwise hide a loop: a tick cut short
every time never reaches a round limit, and the loop runs forever across ticks. *(held, phase 4, since every
component is on the tick; built in the bus,
`TickLoop`, held by `TickTest.twoComponentsAnsweringEachOtherForeverAreALoop` and
`aLoopIsCaughtEvenWhenEveryTickIsCutShortByItsDeadline`)*

**T5.8 — Blocking work is a `@Job`, a source or a destination, and nothing else blocks.** Disk, network, a decode, a long
computation: each is a `@Job` with a request topic and a reply topic, run on the job lane. Its reply is a message like
any other, delivered at the first tick after it finishes. What does not finish, because it reads from outside for as
long as it is connected (a socket, a stream, a child process, a device), is a **source**: a run started by a request,
on a thread of its own (T1.1), that may block in its read and sends as it goes, and whose end is a reply like a job's
(components.md section 11). What writes outside, where a write may wait (a pipe whose reader is not reading), is a
**destination**: its writes run on its connection's own thread (T1.1), in the order they were sent
(components.md section 12). A component's delivery never blocks, never sleeps and never waits for a reply. *Restated
2026-10-30 to add sources, and built the same day; 2026-11-01 to add destinations, and built the same day.* *(held for the `@Job` and `@Source` mechanisms, by `JobsTest`, `SourcesTest` and `VexelProcessorTest`'s job and source cases (components.md sections 10 and 11); and for "nothing else blocks" in application code: `Gui.offload()`, `Gui.async()` and `Lanes.offload()` are
gone, no executor is handed to a part (T2.5), and a delivery (a `@Subscribe` method of a component or a view, or a
function a view hands `Gui`'s `hear`, `mailbox` or `batch`) that certainly waits (disk, the network, a sleep, a join,
a wait, a future, a latch, a queue's take), read through the helpers it certainly runs, is refused by `StepCheck` as a
ledger's steps are, naming the fix (built 2026-11-16, `VexelProcessorTest`'s delivery cases). What waits only when
contended (a lock, `synchronized`, a semaphore), a function created in the body, and a call an override may replace
are let through: the source does not say they block, and a check never refuses safe code)*

## 6. Lifecycle

**T6.1 — Start order is distinct from construction order.** No tick runs before the wiring's `ATTACH` has
returned, so nothing is delivered to a component whose publishers are still half-built. Messages published during
construction wait in their mailboxes for the first tick. *(held, phase 4, by
`LogicTest.nothingRunsUntilTheFrameworkStartsItAndWhatWaitedIsDelivered`)*

**T6.2 — Shutdown is drain-then-stop, with a timeout.** The last tick runs with no deadline but the shutdown
bound, so what was queued is delivered; then the mailboxes close. Bounded, because a process that refuses to quit
is worse than one that quits having abandoned a message. *(held, phase 4, by
`LogicTest.stoppingDeliversWhatWasQueuedAndEndsTheDeclaredLanes`)*

**T6.3 — Shutdown runs depth-first.** *(open, with T3.4)*

**T6.4 — A bus fault halts, and the framework does not save first.** Saving window placement first is refused for
upstream's reason: *"running application code on a thread that is mid-publish, holding a mailbox lock, with a full
queue behind it, is how a crash becomes a hang."* *(held, in `Faults`)*

**T6.5 — A wedged lane is reported by name, and in single-thread mode the window wedges with it.** A delivery that
runs longer than the liveness policy's threshold is reported once, by lane and component, and the policy decides.
Under T1.6 a wedged component holds the whole logic lane, so every component on it stops, while the window keeps
painting and the user can still close it: [v1.md's liveness guarantee](v1.md#the-liveness-guarantee) holds in the
default mode. **In single-thread mode it does not**: the tick is on the main thread, so a delivery that never
returns freezes the window, and the only layer left is the watchdog ending the process. That is the price of the
mode, and choosing the mode is choosing it. *(held for 0.1's lanes, by `Watchdog` and `LivenessPolicy`,
`WatchdogTest.aLaneInsideOneDeliveryTooLongIsReportedOnceByName`; for the tick, phase 4, by `LivenessTest`, each lane's
share of a round watched by its own gauge, so a wedged declared lane is reported by its name and the lanes waiting
for it at the round's end are not)*

**T6.6 — A lent device queue is given after the device and taken back before it.** *Ruled 2026-11-14* (vexelray-gui's
`docs/plans/device-feed.md` D). A part that writes on the GPU asks for a `DeviceQueue` (compute or transfer) in its
constructor, as it asks for anything else the wiring provides. The wiring hands it one once the application's device
exists, so a part holding one is built in `WINDOW`'s phase or later, and asking for it from an earlier phase is the
same compile error as any value asked for before it exists. At shutdown the queue is taken back after the part's run
has stopped (T6.2) and before the device is closed; a submission still in flight on it is waited for there, on the
shutdown path, never in a frame. **Why:** no application code holds the `GuiApp` (T7.1, T2.2), so the only other way
to a queue is `AppCompute.lend(GuiApp)` by hand, and a queue that outlives its device is a crash in the driver, not an
exception. Declared, both mistakes move left. It grows what is there: `Shell.computeQueue()`, a root from `WINDOW`
one component may take, is the first case. *(partly held, 2026-11-14. The take-back is built: `Shell.computeQueue`
registers `ComputeQueue.takeBack` with the disposer as it lends, after the application and before the component, so the
component closes, the queue is taken back, then the device closes, and a part that still asks is refused by name
(`ComputeQueueTakeBackTest`). Asked for before `WINDOW` is refused as any `WINDOW` root is. Owed, each with its first
user: the name `DeviceQueue` and a transfer kind (video, its expected user, needs none since it was staged), and one
queue per part that asks (step 6, the first application with two producers); until then the processor lets one
component take it.)*

## 7. The main thread and the API surface

**T7.1 — No application code runs on the main thread** (ruling 4). One exception is named, and only one: a
part's declared halves (T7.6), what it does when it is told something and what it answers when it is asked what to
draw. *Restated 2026-10-29: this named two exceptions, drawing and presentation (T7.4); both are that one, and so
is pacing a video, which would otherwise have been a third.* The main thread pumps input, applies widget
writes, lays out, draws and presents, and runs the framework's own frame hooks. Every door through which an
application reached it in 0.1 is closed: `@BeforeFrame`, `FrameStage.APP`, `@MainThread` on an application's
provider or type, `Window.onOpened` and `onClosed` listeners, a close gate run there, and `post(Runnable)`.
**Drawing is not logic**: a part's asked half runs on the main thread, reads only the part's own state, and that
state is written only through the part's told half, its mailbox (T3.8, T7.6). The fluid simulator's field and the
About art are a part fed frames by a component, through a feed (T7.3). In single-thread mode the framework runs ticks on this thread, and that is the
framework's choice, not a door an application opens (T1.7). *(phase 4's half held: the processor refuses
`@BeforeFrame` and `@MainThread` in application code, `VexelProcessorTest.aFrameHookIsRefused` and
`mainThreadIsRefusedOnAnApplicationsType`, and hands no part the frame hooks, which is the only way to `APP`.
Phase 5's held too: `Window.onOpened` and `onClosed` became the `WindowOpened` and `WindowClosed` messages, and the
close gate `CloseRequested` and `CloseAnswer`, so `ApiWalkTest` finds none of them)*

**T7.2 — No API an application can reach takes or returns a callback.** No public type in `-api`, `-core`,
`-shell` or `vexelray-gui` that an application part can be handed has a parameter or a return of a functional
interface, `Executor`, `CompletableFuture` or `Future`. A question is a request topic and its answer a reply
topic: a close gate is `CloseRequested` and `CloseAnswer`, a file picker is `PickFile` and `Picked`, opening a file
with the desktop is `Open` and `Opened`, a confirm is `Ask` and `Answer`. *(held for the API, rechecked 2026-11-15:
`ApiWalkTest` walks every public framework type an application part can be handed and requires that what takes or
returns a function is exactly its `OWED` list, which is now empty, so a callback added later fails the build. The
widget library's half is vexelray-gui's walk; a view's display functions are read by the processor, the second
bullet below)*
*Ruled 2026-10-27, what the rule is about:* **which thread runs the code.** A subscription is not a callback: its
code runs on the subscriber's own thread, handed an immutable message, and answers by sending. What the rule forbids
is code handed to the GUI that the GUI keeps and runs on its own thread, in the frame. So:
- **The widget library's and the host's seams** (`onClick`, `onKey`, `onDrag`, `claim` with a `Runnable`,
  `onDrop`, `reveals`, `onResize`, the host's sinks and `frame`) are on vexelray-gui's `spi.Seams`, reached by
  `Seams.of(gui)` and from nothing an application is handed. **Why:** a seam on `Gui` is a side channel a view could
  do logic through in the frame. *(held for `Gui` by vexelray-gui's `GuiSurfaceTest`: `Gui` takes a function only
  where it runs as the caller, `mailbox`, `hear` and `batch`, and returns nothing that leads to `Seams`; and for a
  view by the processor, which refuses a `@View` that names the `spi` package, imported or spelt out, `SpiBoundary`,
  2026-11-10)*
- **A view may still give a widget display functions** (a row builder, a label, an `f(x)` to plot). **Why:** they
  are presentation, which T7.4 already puts on the GUI thread, and logic can never pass one because it holds no
  widget. On two conditions: the function's shape takes the item and returns a description, with no `Gui` in hand
  (done: vexelray-gui's `Face`, `(nodes, item) -> Node`, handed a `Nodes`; a label is item to string); and the
  processor reads each such function and refuses I/O, blocking calls and mutable state no part owns. *(held
  2026-11-16: `StepCheck` reads every function handed to the widget library, or typed as one of its interfaces such
  as `Face`, and refuses every effect it lists, a send, and state no part owns: a static field written or not final,
  a volatile field, the process's own streams (`VexelProcessorTest`'s display-function cases). **What "mutable state"
  means here, accepted as recommended 2026-11-16:** not the view's own fields. They are the GUI thread's (T7.4), the
  thread the widget calls the function on, so reading them cannot race, and a face that shows the view's state is
  what a face is for (the Inspector's `Ui`); what can race is state no part owns, which is what is refused)*
- **What answers a question the logic owns** (`Reorder`, `Checkable`, a tree action's body and predicates,
  `Button.perform`, `Property`'s bindings) becomes declared data or a request and a reply, as menus (T7.5) and a
  tree's children did. *(held: every case below is done. Done for `Checkable`: a click is `TreeView.TOGGLED` and what is ticked
  comes back as `TreeView.MARKS`, held by vexelray-gui's `TreeCheckTest`. Done for `Reorder`: what a drop is offered
  is declared and decided in the frame, a landing is announced (`TreeView.PLACED`, `Deck.PLACED`,
  `ListView.LANDED`) and the application records it in its own history, so `Gui.dropHistory` is gone; held by
  `TreeReorderTest`, `TreeTransferTest`, `BoardTest` and `ListViewTransferTest`. Done for the widgets' menus: a
  tree's, a list's and a tab bar's lines are declared (`MenuAction`, an id, a mark and a label), choosing one is
  `Chosen` on the widget's `CHOSEN`, what a tree's row offers comes with its `Entry` (`hides`, `greys`), what Ctrl+F
  looks in is `Entry.find`, and a text field's lines are its node's declared `Menu`; so `onContextMenu` and `matcher`
  are gone from every widget; held by `TreeActionsTest`, `TreeFindTest`, `DefaultMenuTest` and `ListViewTest`. Done for
  `Button.perform`: a view hears `Button.PRESSED` and records the `Change` itself, and a change to data the logic owns
  is a `Change` whose apply and revert each send it a message, so the window's history stays one stack on the GUI
  thread; held by `ValueWidgetUndoTest`. Done for `Property`'s bindings: a row is told its value
  (`Inspector.VALUES`) and announces its edits (`Inspector.EDITED`); held by `InspectorTest`. Done for the `State`s `Gui`
  handed out (`drag`, `modifiers`, `viewport`, `zoom`, `dpi`, `layout`, `semantics`): a `State`'s `onCommit` runs on the
  committing thread, so they are on `Seams`, and `Gui` keeps plain snapshot reads; held by vexelray-gui's
  `GuiSurfaceTest`. Done for the display functions: an item is drawn by a `Face`, `(nodes, item) -> Node`,
  handed a `Nodes` and never the `Gui`, a control in a row is `nodes.button`, whose press is `ListView.CHOSEN`, a page
  built on first showing is the view's on `Rail.OPENED` or `Popout.POPPED`, and marks and a tooltip's text are data;
  held by `ListViewTest`, `TooltipTest` and the rail and popout tests. Done for the other types a view holds
  (vexelray-gui's step 18): a widget's motion is a `Timing` its tree's clock runs, and `KronoGui` is not an
  application's; a dialog's, a mark's and a rail action's code forms are the host's, on `WidgetSeams`; a reveal ends
  on `TreeView.REVEALED`; a widget hands out no `State` (`History.STATUS`, `TextField.CARET` instead); held by
  `GuiSurfaceTest`, `KronoGuiTest`, `ModalTest`, `TreeRevealTest` and `TextFieldKeysTest`; and a view that draws its own motion sends a `Tween` towards a value and hears each step on
  `Tween.VALUE`, held by `TweenTest`; and time is a message source, `Timer.after` and `Timer.every` publishing on a
  topic, which any part may take since it runs nothing but the publish, held by `TimerTest`)*
- **A declared step sent to the state that runs it is not a callback** *(direction ruled 2026-10-28; the design is
  [plans/chains.md](plans/chains.md); atchung's `Ledger`, `Chain` and `Undo` built, and the processor's check).* A transaction `(state, args, outbox) → state` and a chain of
  them run as the state's owner, on its lane. **Why:** the rule's objection is to code the receiver cannot see; a step
  is code the owner declares on its own state, captures nothing, and is checked at compile time. Four rules come
  with it: a step is a declared function, never a closure; a step returns an event and does not wait for what the
  event leads to; a step belongs to the module that owns its state; and the check never refuses safe code, refusing
  only what is certainly unsafe, so an author who gets past it owns the result (Java cannot express the proof). *Held by the processor's `StepCheckTest`.* *Done means* 2 gains this one exception when it
  is built.

**T7.3 — The framework's own concurrency is an allowlist.** `synchronized`, `volatile`, `java.util.concurrent` and
`Thread` appear in the framework only in the classes that implement the model: the tick, the mailboxes, the job
lane, the sources' runs, the watchdog, the timer, the automation driver, and the operating-system seams (native dialogs, input backends) where
a foreign thread hands something in. Each of those publishes; none hands a foreign thread's call to application
code. Anywhere else, they are a defect. *Added 2026-10-29 with T7.6:* **the feed**, a fixed ring of stamped slots
that one producer off the GUI thread writes and a part's asked half reads, is on the list. It is a foreign thread
handing something in, with one writer, one reader, no lock in the read and nothing called across it, and it is how
pixels made off the GUI thread reach a part without crossing the bus. *Built 2026-10-31 as vexelray-gui's `Feed`*
(frame-contract.md D): device-free, its slots in the heap, each renderer uploading the slot shown; the processor
accepts a `Feed` as a handle in a payload and in a view's drawn state, and nowhere else (`Shareable.FEED`). *Added
2026-11-14:* **the device feed** is the same entry with its slots on the application's device (vexelray-gui's
`docs/plans/device-feed.md` A). A producer on the CPU writes a slot's mapped staging on its own thread, and the frame
that first shows the slot lands it on the GPU; a producer on the GPU writes the slot on a lent queue (T6.6), has the
submission that writes it signal the feed's own timeline at a value the feed gives it, and hands it over at
submission, and the slot is shown only once that value is reached, read without waiting; the frame that reads it waits
for the value inside the GPU, which then costs nothing. *Built 2026-11-15 (device-feed.md 4d):* `Feeds.buffers`, held
by vexelray-gui's `DeviceWrittenFeedTest` and `DeviceWrittenWindowTest`. Either way a slot comes free behind a fence
taken after the frame that last sampled it. It adds no lock, no wait on the GUI thread and no call across: it is
still one writer, one reader, and a handle in a payload. It is the only new shared memory the device work brings.
*(held, 2026-11-15, by the template module's `FrameworkConcurrencyTest`, which parses `-api`, `-core`, `-shell` and
`-automation` with javac's tree API and fails, by file and line, on any of the constructs in a class not on its
`INFRASTRUCTURE` list, each entry with its reason, and on an entry whose class no longer needs it, so the list only
shrinks. The bug report, which wrote on a raw thread of its own, is a job on the job lane whose outcome comes back as a
message (`BugReportPrompt`), so `OwnAsks` is the main thread's alone. The one entry outside the running model is
`Frames`, a headless test's frames, which hands what the lanes send to the test's thread as a mailbox hands it to a
view. The template is held to none at all by `TemplateConcurrencyTest`: its tests hear and wait through `Frames`.
The list is per class, so three `volatile` fields in listed classes (`Windows.app`, `Shell.appearance`,
`VexelApplication.reported`) are judged by their class's entry, not one by one)*

**T7.4 — A view component is presentation, and it runs on the GUI thread.** *Ruled 2026-10-27, the second exception
to T7.1 beside drawing; since 2026-10-29 both are T7.6, of which a view's `@Subscribe` methods are the told half.*
Something has to turn "the editor opened a file" into "add a tab holding a text field", and
that touches widgets. A **view component** is an application's own GUI element: a component whose inbox is in the
GUI's widget tick, drained on the GUI thread at the start of each frame, after input is dispatched and before the
tree's mutations are applied, so it hears a widget's event in the frame the input arrived. It may hold widgets,
nodes and the `Gui` (they are main-thread values, and T2.2 lets them into a main-thread part), send messages, and
receive them. It may not take a `@Job`, a blocking service or a logic component, and no logic component may take it
(T2.2): the processor checks each from declarations. It hears its widgets as messages (T3.8), never through a
callback (T7.2), and a node of its own the same way: the dispatcher publishes a click, a hover, a drag, the wheel, a
key or a new size on the tree's topic for that kind, addressed to the node, and the view's inbox receives it in the
widget tick of the frame the input arrived (vexelray-gui's `Gui.hear`, held by `HearTest`). Hover and size are
state, so a pointer that crossed a row and left within a frame is heard once, where it ended. A size is laid out
after the widget tick, so it is heard in the next frame's. The node-level registrations that run during dispatch
(`onClick`, `onKey` and the rest) are the widget library's: a widget's press, caret and focus have to move in
order with the input around them, which a delivery after dispatch cannot do, and the widget library is the GUI. Its time inside the frame is the main thread's watchdog's to report, as a wedged main thread is.
**Why:** it is the author's model as stated: GUI elements are components with a mailbox drained every frame, and an
application's composite element is a GUI element. The alternative, every dynamic UI described as commands in the
widget library's vocabulary, would make each application's screens a protocol and the widget API several times its
size. *(the GUI tick and the widgets' topics built in phase 3; **the `@View` declaration built 2026-10-28**: its
`@Subscribe` methods are drained in the widget tick (`Views.mailbox`, over `Gui.mailbox`), it is built no earlier than
`TREE`, only another view may hold it, and a widget library message it hears is not a crossing, so T2.4 does not check
it. Held by `VexelProcessorTest`'s view cases and by the template, whose `View` is one and is driven in a real window.
A view is handed a `Sender` per channel it sends on, as every part is (T4.5))*

**T7.5 — What the dispatcher asks, a node declares.** *Ruled 2026-10-27.* Some input is a question the dispatcher
must answer in the frame it arrives in: what goes on this node's menu, what a drag beginning here carries, whether
a drop would land here and where its indicator goes, which part claims this chord. The application answers each one
**ahead of time, as data set on the node**: a menu is a list of items, each naming the message it sends when chosen;
a shortcut or a claim binds a chord to a message; a drag source is the payload a node carries. The dispatcher reads
the declaration itself and calls no one, and only the outcome leaves as a message (the item chosen, the chord
pressed, the drop made), which may arrive a tick later because nothing on screen waits for it. A declaration is
state: when the facts behind it change, the view declares again, as it would set a label. What it cannot be is an
answer worked out at the moment of the click. A widget that needs the application's data to draw at all asks for it
by message and is told it as data in the reply: a tree asks for a level (`ChildrenWanted`) and is answered with its
entries (`Children`), each carrying what its row is drawn from, so drawing a row calls no one (vexelray-gui's
`TreeView`, held by `TreeChildrenTest`). That reply may land frames later, and unlike a menu's it is allowed to: a
folder shows open and empty until its contents arrive, which is what a folder on a slow disk does, and nothing already
on screen moves meanwhile.
**Why:** a message's reply arrives a tick later, and a question asked as a message would open the menu a frame late
and drag the drop indicator a frame behind the pointer for the whole gesture, which is the visual discontinuity the
author has ruled out. A function answering in the frame would be a callback (T7.2) that could read anything, which
is the side channel this model removes. The widget library's own parts (a text
field's Copy and Paste, a board predicting where its card lands) still answer in code: they are the GUI, not an
application. Its containers no longer ask the application anything in the frame: a tree, a deck and a list are
told which drops to offer and announce where one landed (T7.2's walk, step 12). *(held, rechecked 2026-11-15: the
declarations are on `Gui` (`menu`, `draggable`, the claims), and the function-valued seams (`onContextMenu`'s source,
`onDrop`, `onDragSource`, a shortcut's `Runnable`) are on vexelray-gui's `spi.Seams`, which an application part may
not import (`SpiBoundary`, 2026-11-10))*

**T7.6 — A part on the GUI thread is told, and asked, and nothing else.** *Ruled 2026-10-29; the reasons are in
architecture.md's message model, the design in vexelray-gui's `docs/plans/frame-contract.md`.* Everything that runs
on the GUI thread is a **part**: a `@View`, a widget, or the framework's own motion (`PaintMotion`, `LayoutMotion`).
A part has one state and two declared halves, and the GUI thread runs those and nothing else of it:

- **Told:** when a message arrives, in the widget tick, a declared step on the part's state. It changes the state,
  builds what is costly to build (a `Picture`, a node, a request for a feed) and sends. A view's `@Subscribe`
  methods are this half (T7.4).
- **Asked:** when a frame is emitted, a declared static function of the part's state and the frame, sampled for the
  time the frame is predicted to appear. It chooses and parameterises what the part's own nodes show now (which
  picture, which slot of a feed, an offset, an alpha, a paint) and returns when it next needs asking, or never. It
  allocates nothing, blocks on nothing, logs nothing and sends nothing: what it would report, the told half derives
  from a time message. It cannot add, remove or restructure nodes.

**Told builds, asked chooses.** A part with nothing moving has no asked half. A part whose asked half returns a time
keeps the window drawing until then and no longer, so a still window draws nothing (frame-loop.md rule 2). An
asked half over its budget for a run of frames is frozen on what it last drew and reported, so a slow part shows a
stuck picture, loudly, and never stops the window. *Added 2026-11-10:* **a widget's asked half** goes through the
same seam as its input handlers, `Seams.ask`, which is the widget library's as well as the host's (vexelray-gui's
`spi`, which no `@View` may import). It is library code, so the library's tests hold it to the asked half's rules,
as they hold a widget's click and key handlers; the processor checks an application's `@Draw` only. vexelray-codec's
`ImageView` and `VideoView` are the first. Which seam is whose, and how a widget writes and tests its asked half:
vexelray-gui's `docs/reference/seams.md`. *Added 2026-11-14:* **a technique's `record`** runs on the GUI thread too,
and is not a third half. A technique view (vexelray-gui's `docs/plans/device-feed.md` C) is a node whose pixels a
`RenderTechnique` records into the frame; the asked half chooses (the slot, the camera, a blend) through `Drawn`, and
the technique draws what was chosen. A technique is declared, never called: the host realizes it, records it once per
frame the node is drawn, and closes it. It is library code, as a widget's asked half is, held to vexelray's
`techniques.md` (one thread, nothing made in `record`, never blocking) by its own tests, an application's own
technique included; the processor checks that it is declared and not called directly, and does not read `record`,
whose body is Vulkan through Panama. *Ruled 2026-11-13 (device-feed open question 2). Held 2026-11-14 by the processor's
`TechniqueCalls` (`TechniqueCallsTest`), and a view may hold a `TechniqueView` as it holds a feed.*
**Why:** drawing, presentation and pacing a video are one thing, the author's ruling, and a list of exceptions grows
by one door per kind of moving thing. A declared step is already not a callback (T7.2), and the asked half is the
same kind of declaration with a frame's conditions added. *(partly held. The host half is built in vexelray-gui
(frame-contract.md step 2, 2026-10-30): `Frame`, `Drawn`, `spi.Asked` and due times, with `PaintMotion` and
`LayoutMotion` as its first users, held by their tests and `AskedTest`. A view's asked half is built (step 3, the same
day): `@Draw`, a static method on a `@View` taking its one state field, the Frame and the Drawn, registered by the
generated wiring and read by the step check with a frame's rules besides (`new`, an array, a string built, varargs,
logging, `Thread`, the bus, a call on a node it holds), held by `DrawCheckTest`. A view of a second window says so,
`@View(window = "<key>")`, and that window's tree asks its `@Draw` (2026-11-10, Inspector FN-18: the main tree ignores a
node not in it, so a satellite's view asked there drew nothing and said nothing); its mailboxes stay on the main tree,
which ticks while a satellite is closed. Owed: the budget that freezes a slow
asked half, which waits for something in the host to report through and for step 0's number; and a view's told half
as declared steps, with `@View`'s checks in phase 4. Phase 8, with the codec: the feed and the video player as a
witness)*

---

## The matrix

The point of the column is that the unenforced rules are a list rather than an impression.

| | held | owed | processor | upstream | open | read | withdrawn |
| --- | --- | --- | --- | --- | --- | --- | --- |
| **1 Lanes** | T1.1, T1.2, T1.3, T1.4, T1.5, T1.6, T1.7 | | | | | | |
| **2 Colour** | T2.1, T2.2, T2.3, T2.4, T2.5, T2.6, T2.7 | | | | | | |
| **3 Ownership** | T3.1, T3.7, T3.8 | | T3.3 | | T3.4, T3.6 | T3.2, T3.5, T3.9 | |
| **4 Channels** | T4.1, T4.2, T4.3, T4.5, T4.6, T4.7, T4.8 | | | | | | T4.4 |
| **5 Completion** | T5.1, T5.3, T5.6, T5.7, T5.8 | T5.5 | | | | T5.4 | T5.2 |
| **6 Lifecycle** | T6.1, T6.2, T6.4, T6.5 | T6.6 | | | T6.3 | | |
| **7 Main thread** | T7.1, T7.2, T7.3, T7.4, T7.5 | T7.6 | | | | | |

Where a rule is held in part and owed in part, it is counted as owed: what the column answers is whether 0.2 is
true yet. **Rechecked 2026-11-15: thirty-eight of the fifty-one rules are held and three are owed**, each owed entry
naming what is left:

- **T5.5**: only the deadline's number, phase 7's to measure.
- **T6.6**: the name `DeviceQueue`, a transfer kind and one queue per part, each waiting on its first user.
- **T7.6**: the budget that freezes a slow asked half, and a view's told half as declared steps.

At the redesign's first commit, 2026-10-26, ten were held and thirty-one owed. The column is how progress is read:
each change moves a known set of entries to *held*, in the same commit that makes them true.

## Promoting a rule

A rule moves left when something checks it, and the entry changes in the same commit that makes it true. A rule
that cannot be checked should say what seam it would need. Deleting a rule is allowed and preferable to keeping one
that nothing believes, but its entry stays, marked **withdrawn**, with what replaced it: its number is cited
elsewhere. Re-argue it in architecture.md first, since this file holds rules and that one holds reasons.
