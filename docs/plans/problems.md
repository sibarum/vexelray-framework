# Problems: a failure that says what happens next

Status: **plan**. No code has been written. The author proposed a dedicated error queue on 2026-11-17, after
Rasterware's videos froze on Linux with nothing said. §7 lists what is still open.

The proposal, in the author's words (2026-11-17): *"How about a dedicated error queue? And error messages could
indicate what the resolution is. It could be: ask the user to retry. Or: show this message. Or: Unrecoverable,
offer to generate a bug report then exit. Etc."*

So this plan adds one message, a **`Problem`**, that any part can publish when something has gone wrong. It
carries the words for the person and a **remedy**: what should happen now. The part that caught the failure
chooses the remedy, because it is the only one that knows. The framework carries the remedy out. That keeps the
deciding and the doing in the places that can do each.

---

## 0. What happened, and why nothing was said

Rasterware's Linux native image was built without the FFM registration for `vkCmdBlitImage`. Opening a video,
the player's thread failed while staging its feed:

```
ERROR [player big_buck_bunny_1080p_stereo.avi] uncaught - uncaught exception in thread player ...
NativeException: native call failed: vkGetDeviceProcAddr(vkCmdBlitImage)
  at dev.vexelray.vulkan.present.FeedSlots.<init>(FeedSlots.java:333)
  ...
  at dev.vexelray.codec.image.gui.Player.open(Player.java:624)
Caused by: MissingForeignRegistrationError: Cannot perform downcall with leaf type (long,long,long,int,long,int,int,long,int)void
```

The poster stayed up, the timeline never moved, and the person saw nothing wrong but a video that would not
play. Two gaps lined up:

1. **`Player.open()` guards opening the file, and the frame loop is guarded, but staging is in neither.** After
   `opener.open(...)` returns, `m.mips(...)`, `m.decodeInto(...)` (and through it `feed.stageLent(...)`) and
   `feed.stage(...)` run outside any `try`. A throw there leaves `open()` and `run()` both: `failure` is never
   set, `changed.run()` is never called, the opened `Playable` (decoder, file and sound device) is never closed,
   and the thread dies.
2. **Rasterware never reads a video's failure.** `Player.failure()` exists, but `View` only reads
   `track.failure()`, for sound files (`Pix/pix-gui/.../View.java:1680`). So even a failure the player *had*
   caught would not have reached the screen.

The only trace was the line atchung-probe's default uncaught handler writes (`Logging`, `Log.of("uncaught")`).
That handler is right to exist, but a log line is not something a person reads while a video does not play.

## 1. What exists, and what this adds

| Exists | What it covers | Where |
| --- | --- | --- |
| **The 2026-10-18 ruling** | *"a failure is declared and handled, or it ends the application."* A job's expected failure is in its reply; a job or a `@Subscribe` that throws goes to the fault policy and halts | `Jobs`, `Logic` |
| **`Faults`** | A bus that cannot continue honestly halts, and the framework saves nothing first (T6.4) | `-shell/Faults.java` |
| **`HookFailures`** | A frame hook that throws is stopped and logged once, with its stack | `-shell/HookFailures.java` |
| **`BugReportPrompt`** | After a run that did not close, the *next* start offers a bug report zip | `-shell/BugReportPrompt.java`, `BugReport.java` |
| **`OwnAsks`** | The framework's own questions, as `Ask`s answered by the application's `Dialogs` | `-shell/OwnAsks.java` |
| **atchung-probe's uncaught handler** | Logs a thread that died of an exception, and nothing else | `atchung-probe/.../Logging.java` |

What is missing is the middle of the range. Today a failure either halts the process (lanes, jobs, the bus) or
is said only in the log (a hook, a thread the framework does not own). There is no common way for a failure the
application *survives* to reach the person, and no way for the part that caught it to say what should happen
next.

`Problem` adds that middle. It does **not** change the 2026-10-18 ruling or T6.4: a lane that throws still
halts, and a bus fault still halts without saving. `Problem` is for a failure that has been *caught*, by
whoever is in a position to say what it means.

## 2. The message

```java
/** Something went wrong that the person should know about, and what happens now. */
public record Problem(String from, String said, Remedy remedy, String key, long logged) {
    public static final Topic<Problem> TOPIC = Topic.edge(Problem.class);
}
```

- **`from`**: who caught it (a part, a library's thread), for the log and the bug report.
- **`said`**: the sentence for the person. It comes from what is already written for this (`Reasons.failed`,
  a job reply's reason), not from `Throwable.toString()`.
- **`remedy`**: §3.
- **`key`**: what makes two problems the same one, for coalescing (§5). For example `from` plus the file.
- **`logged`**: an id the publisher stamped on the log line that holds the stack, so the bug report and the
  Inspector can point straight at it.

**It is a value. It carries no `Throwable`.** The stack is logged where the failure was caught, on that
thread, and the message only points at it. A `Throwable` is mutable, holds references into whatever threw, and
would be the first non-value to cross the bus.

It sits beside `Ask` and `Answer` in `dev.vexelray.framework.core`. When the framework moves onto
`vexelray-runtime` ([runtime-migration.md](runtime-migration.md)), the message and the non-visual remedies (§3) move there, and the remedies that need a
window stay here as the GUI profile's.

## 3. The remedies

Each remedy is a record implementing `Remedy`, and carries itself out through one method the framework calls
(`apply(Remedies to)`, with `Remedies` the framework's sink of what it can do). There is no `switch` over them,
sealed or otherwise, per the house rule.

| Remedy | What happens | Example |
| --- | --- | --- |
| **`Retry(Topic<T>, T again)`** | An `Ask` with Retry and Cancel. Retry publishes `again` on its topic: the original request, re-sent | A read that hit a file someone else holds (Rasterware FN-42) |
| **`Note`** | One line where the application shows notices; nothing modal | "This video's codec is not supported" |
| **`Degrade(String without)`** | A `Note` once, saying what continues without what | No sound device: the video plays silently |
| **`Bug`** | A `Note`, and a bug report offered *now*; the application keeps running | The `vkCmdBlitImage` failure: a defect, but only one part of the application broke |
| **`Fatal`** | A bug report offered, then the orderly close (drain, stop, save) | The device was lost, and nothing can be drawn again |

**`Fatal` is not T6.4.** A `Problem` is published by a part that caught its failure, on a bus that is still
working, so there is no mailbox mid-publish, and the orderly close with window placement saved is safe. A bus
fault still halts at once through `Faults`, and its report is still offered at the next start by
`BugReportPrompt`. The two meet in the bug report: both write the same zip (`BugReport.write`), one now and one
later.

**`Bug` reuses `BugReportPrompt`'s second half.** It asks through `OwnAsks`, picks a place through `PickFile`,
and writes the zip on the framework's job lane. What changes is only when it is asked: now, by a `Problem`,
rather than at the next start, after an unclean exit.

## 4. Who publishes a `Problem`

**The rule: whoever caught the failure, and only them.** The catcher knows whether a retry can help and whether
the rest of the application is still sound. The framework does not.

- **A component or a view** that catches something publishes a `Problem` directly.
- **A job** still puts its expected failure in its reply (2026-10-18). Whoever hears the reply decides whether
  that failure is a `Problem`, and which remedy it has. Rasterware's viewer, hearing a `Pictured` that failed,
  is the one that knows whether to offer a retry.
- **A library with no bus** (the codec's `Player`, `Sound`, `Footage`) keeps reporting the way it does now,
  through its own `failure()` and `changed` callback, and its owner turns that into a `Problem`. The codec does
  not learn about the framework.
- **The backstop: a thread the framework does not own that dies of an exception.** The framework sets the
  default uncaught handler (wrapping atchung-probe's, which still logs), and turns the death into a `Problem`
  with the remedy `Bug`: *"part of {app} stopped working: {thread}. You can keep using it, or save a bug report
  for us."* A thread on a framework lane never gets here, because its throw already halts.

The backstop is what would have caught this incident even with gap 1 in place. It is a backstop, not the
mechanism: a part that reaches it has failed to catch something it could have, and the bug report says so.

## 5. Coalescing

A failure in a loop can repeat every frame. Problems with the same `key` arriving while the first is still shown
are counted, not shown again: the note gains *"(×12)"*, and an ask already open is not asked twice. One whose
remedy is `Bug` or `Fatal` is offered once per run per `key`.

The topic is an edge, so none are dropped on the way. Coalescing happens where they are shown, which is the only
place that knows what is already showing.

## 6. Steps

| Step | What | Where | Depends on |
| --- | --- | --- | --- |
| **P1** | `Player.open()`: the staging after `opener.open` gets the opener's own catch (`RuntimeException \| LinkageError \| OutOfMemoryError`): log, close the `Playable`, set `failure`, return `false`, so `run()` calls `changed.run()`. A test whose opener's `Playable` throws in `decodeInto` checks that `failure` is set, the owner is told, and the playable is closed | `vexelray-codec` | nothing: do it now |
| **P2** | Rasterware's `View` reads `player.failure()` when the player reports a change, and shows it on the note line the way a sound file's failure is shown | `Pix` | P1 |
| **P3** | `Problem`, `Remedy`, and the framework's handler, with `Note`, `Degrade`, `Bug` and `Fatal`; coalescing | `vexelray-framework` | nothing |
| **P4** | The backstop: the framework's uncaught handler for threads it does not own | `vexelray-framework` | P3 |
| **P5** | `Retry` | `vexelray-framework` | P3 |
| **P6** | Rasterware moves P2 and its sound file's failure onto `Problem`; FN-42's locked file becomes its first `Retry` | `Pix` | P3, P5 |

P1 and P2 are worth doing before the rest, because they fix the incident on their own, and P1 is needed
whatever the queue becomes.

## 7. Open

1. **Does a `Bug` interrupt?** A modal `Ask` is honest but stops whatever the person was doing. A note with a
   *Report…* action is gentler, but easy to miss. Leaning: a note with an action for `Bug`, and the modal only for
   `Fatal`, which interrupts anyway.
2. **Is any retry automatic?** For example, one quiet retry after a short wait before asking, for a file someone
   else holds. If so, the policy belongs in `Retry`'s fields (how many, how long), chosen by the publisher.
3. **Should a foreign thread's death halt instead, for symmetry with the 2026-10-18 ruling?** This plan says no:
   a lane is the application's own state, and a thread that dies there leaves it untrustworthy, but a library's
   worker dying (a player, a decoder) usually takes only its own feature with it. That is the difference this plan
   rests on, and it should be ruled on rather than inherited.
4. **Where does a `Note` show by default?** Rasterware has a note line; the framework has none. Either the
   framework adds one (a strip under the title bar, say) or a `Note` is an `Ask` with one button until the
   application says where its notices go.
5. **The name.** `Faults` is taken by the bus-fault policy, so this is `Problem`. `Trouble` and `Notice` were the
   other candidates.
