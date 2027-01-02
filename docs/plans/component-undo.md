# Undo of what a component holds

**Status: proposed 2027-01-02, nothing built.** It answers the *Needs a design first* of
[TODO.md](../TODO.md)'s *Undo of what a component holds*. Distinction Graphs met it first (its FN-8) and QBites copied
the workaround (its *Met again* table).

## The problem

A document lives in a component, on the logic lane, so its past does too. Ctrl+Z belongs to the window's `History`, on
the GUI thread, where a focused field claims it first. Each application has bridged the two by hand:

- the component keeps two lists, `past` and `next`, in its state, and every step that changes the document pushes one;
- its board carries how many changes were ever made, and an *era* that moves when the past is forgotten;
- `View.remember` compares those with what it saw last and records one stand-in per change in the window's history;
- a stand-in, undone, sends the component *undo*.

It is some 40 lines in the view and as many in the component. One stand-in too many is a Ctrl+Z that does nothing, and
one too few is a change that cannot be undone. No test outside the application can see either.

## What is there already

- **atchung has the component's half.** `Ledger.Builder.undoable(Undo)` records each committed change under the run that
  made it, and `Undo` puts the latest group back, over every ledger it reached. Nothing in the runtime or the framework
  offers it, which is why three applications wrote their own.
- **vexelray-gui has the window's half.** `History.record(Change)`, `forget`, `discard`, and a `Target` that can be an
  address.

Two things keep them apart:

1. **`Undo` takes the whole state.** QBites' state also holds the page, the selection, whether it is playing, and results
   that jobs bring back. Any of those moving after a change makes the next undo a `CONFLICT`, since the ledger no
   longer holds what the group left; and undoing would put back an old page.
2. **Nothing tells the window.** A group is recorded on the logic lane and the window's history never hears of it.

## The proposal

**1. Say which part is the document** (`vexelray-runtime-api`, its processor; atchung).

```java
@Withers
public record State(Page page, @Undoable Document document, int selected, boolean playing, ...) { }
```

`@Undoable` goes on one component of a `@Component`'s state record. The processor already writes the withers, so it can
write the two functions atchung needs: the part, and the state with another part. In atchung that is one overload:

```java
<D> Builder<T> undoable(Undo undo, Function<T, D> part, BiFunction<T, D, T> with)
```

A commit that leaves the part equal records nothing. The conflict check compares the part alone. A restore changes the
part alone, in the state as it then is. The existing `undoable(Undo)` is this with the identity, so nothing that uses it
changes.

**2. The component hears that it was put back.** A restore is not a step, so a component that asks for work after each
change (QBites runs the circuit again) would not ask. The framework sends it `Restored(kind)` as a message, after the
restore, and its step does what it does after any change. A component with no such step gets a compiler note.

**3. The framework puts the stand-ins in the window's history** (`-shell`). For each new group, one `Change` in the
history of the window the group's cause came from, or the main window's. Applied, it asks for *that group* by its
number: `undo.undo(group)` goes on only if the group is on top, so the two can never be one apart. When the component's
history forgets, or its depth drops the oldest, the shell forgets those stand-ins. An application writes none of it.

**4. Forgetting is said, not inferred.** Opening another document ends the past: a step says `out.forgetPast()`. That
replaces the era.

What an application deletes: `past`, `next`, the counts and the era from its state; the undo and redo steps; the count on
its board; and `View.remember` with its record.

## To rule

Each has a recommendation. None is decided.

| | Question | Recommended |
| --- | --- | --- |
| **U1** | Typing and a component's change can reach the window in another order than the person made them, since one crosses a lane. Is order kept by when it arrived, or by cause? | By cause. Each stand-in carries the cause of the gesture that made the change, and is placed by it. By arrival, typing straight after a click can be undone before the click |
| **U2** | A stand-in is applied in the frame and the component answers later. What if the answer is `CONFLICT`? | The shell takes the entry out (`discard`) and says it through `UndoFeedback`, as it does for a target that is gone |
| **U3** | May a component have more than one `@Undoable` part? | No, for now. One part may be a record of several. Allowing more later breaks nobody |
| **U4** | How deep? | 100, as atchung's example. A snapshot shares what did not change, so depth costs what the changes cost |
| **U5** | Is it before v1? | After. It only adds, and an application with its own past keeps working |

## Order of work

1. atchung: the overload, `undo(group)`, and `forget`, with `UndoTest`'s cases for a part.
2. runtime: `@Undoable`, `Restored`, `out.forgetPast()`.
3. shell: the stand-ins and the feedback.
4. QBites and Distinction Graphs: delete theirs. That is the acceptance test: both have tests of undo already, and those
   must pass unchanged.
