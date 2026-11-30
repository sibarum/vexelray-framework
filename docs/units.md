# Units of position and size

An audit of every public API on the stack that takes or returns a position, size, offset or scale, done on
2026-10-05 after the text editor's [FN-20](https://github.com/sibarum/text-editor-vexel-demo/blob/develop/docs/framework-notes.md) put it as
*"the public geometry API speaking three units"*. It turned out to be more than three. Below: what exists, what is
wrong today, why most of it is invisible, and a recommended unified system. **All nine are ruled (U6 on 2026-10-15, the rest on 2026-11-29); only U6 is built.**
The proposal at the end is a recommendation for the user to accept, change or reject, and each decision in it says
which [v1](v1.md) question it answers. Every defect below was rechecked against `vexelray-gui` `26d0feeb` on
2026-11-29 and is still there.

## The short version

- **The write side is mostly coherent.** `Length` (em, rem, dp, %, vw, vh) is a good model, and the rule for
  em versus dp ("glyphs scale with zoom, chrome does not") is written down in `vexelray-gui`'s
  architecture.md §6.
- **The read side has no units at all, only px.** Every number an application reads back is a bare `float` in
  px: `NodeLayout`, events, `Table.columnWidth`. But "px" means at least four different spaces, and the one
  number that converts between px and what the application wrote is private: `FlexLayout.emBasis`.
- **Conversion is therefore done by hand, in eleven places.** Five widgets and one application convert px back
  into a `Length`, and four widgets rebuild a `LayoutContext` from three getters. Three of those conversions are
  wrong.
- **None of the bugs show, because `dpi` is always 1.0.** Nothing feeds the display scale into `Gui.dpi`, by
  design until engine gap E4 lands (`vexelray-gui` architecture.md §"E4"). While dpi = 1, px = dp, and every
  confusion of the two is invisible. **They all surface the day E4 is wired**, which is why this is a v1 question
  and not a polish item.

## The spaces that actually exist

The docs use "px", "pixels", "root space", "client space", "screen px", "logical" and "physical" for these, and
not consistently. Naming them is half the fix.

| Space | What it is | Who speaks it |
| --- | --- | --- |
| **layout px** | Root-space pixels after `rootEmPx · zoom · dpi`, origin at the window's drawable top-left. Equal to tactroller's `CLIENT` space and to the canvas, but only while dpi = 1 | `NodeLayout`, `Rect`, `ClickEvent`, `DragEvent`, `DragState`, `Drop`, `HitTest`, `TextMetrics`, `Gui.viewport`, `WindowControls.width/height/resize`, automation's `tree`/`click`/`resize`, `Table.columnWidth` |
| **box-local px** | Layout px with the origin at a node's top-left | `Picture`/`Sketch` marks, `Cue.Box`, `DropIndicator.paint`. `TitleBar`'s instrument mark is handed a root-space `Rect` instead (below) |
| **run-local px** | Measured from the start of a text run | `TextMeasurer.offsetAt` (every other text API takes layout px) |
| **density-1 px** | `rootEmPx · zoom`, no dpi: that is, dp | typeset's `Placed`, `ToneMap` and `TypesetBlock` (documented as "pixels") and `Tooltip.GAP_PX` (documented as "px at density 1") |
| **dp** | `v · dpi`, no zoom | `Length.dp`, `SplitPane.sizeDp`/`onResize`, and every widget's `Length.dp(px / dpi)` |
| **em-multiple** | A bare float × the root em (`rootEmPx · zoom · dpi`) | `Node.translate`, `Rail.slide(travel)`, `Tabs`'s travel |
| **window outer px** | The OS outer rect including the frame, in the process's DPI-awareness space (logical while unaware) | `@VexelApp.width/height`, `AppInfo`, `GuiApp(title, w, h)`, `WindowConfig`, `requestPopup`, `Modal.size`, `WindowMemory` |
| **screen px** | Virtual-desktop coordinates | `WorkArea` ("physical"), `NativeWindow.screenX/Y`, `WindowMemory`'s `x`/`y` |
| **notches** | Wheel detents; 1.0 per click | tactroller's `Scrolled`, automation's `scroll`; × 3 em in the dispatcher |
| **fractions** | 0..1 | `DragEvent.fractionX/Y`, `Slider`, `Ramp`, `Cue.at`, `ImageRegion`, plot's `Frame` (downward) and `Camera.project` (**upward**) |

## What an application writes, reads and animates in today

| Operation | Unit | Example |
| --- | --- | --- |
| Lay out | `Length` | `width(rem(16))`, `padding(dp(6))` |
| Read where something is | layout px | `node.layout().rect()` |
| React to the pointer | layout px | `DragEvent.x/dx/nodeX` |
| Animate a displacement | em-multiple (`translate`), or layout px (`LayoutMotion`) | `Workspace.slideMarkTo`, `Transitions.moved` |
| Animate a size | `Length`, but only within one unit class | krono `Lengths.LERP` steps rather than blends `em(1) → rem(2)` |
| Place an overlay at a point | `Length.dp(px / dpi)`, by hand | `ContextMenu`, `Tooltip`, `Select`, `DragChapter` |
| Draw | box-local px | every `Picture` |
| Get a widget's size back | dp float (`SplitPane`), px float (`Table`) | `Ui.navigatorDp` |
| Size a window | window outer px ints for the first run, `Length` em for the minimum | template `App.W`/`H` vs `MIN_W_EM` |
| Persist | outer px (`WindowMemory`), px (mainframe `font.px`), nothing (text editor's navigator width) | |

## Defects found

Each was checked against the source. File paths are relative to the repo named.

### Wrong numbers, hidden by dpi = 1 or by default settings

1. **`SplitPane.size(Length)` resolves against a fake context** (`vexelray-gui-widget/.../SplitPane.java:174`).
   `LayoutContext.of(em*100, em*100)` hard-codes root em 16, zoom 1 and dpi 1, and its arguments only set the
   viewport. So `sizeDp()` and `onResize` misreport any em size once zoom ≠ 1 or dpi ≠ 1, and a `percent` size
   resolves to 0. Then `sized(pane)` calls `place(dp(sizeDp))`, so `size(percent(30)).sized(SECOND)` collapses
   the pane.
2. **`SplitPane`'s drag uses the same fake context** (`SplitPane.java:241`). The gutter, `minFirst` and
   `minSecond` resolve at zoom 1 and dpi 1, then get compared with real layout px. The default `rem(6)` minimum
   is 96 px at every zoom.
3. **A dragged `SplitPane` or `Table` column changes unit.** After a drag the size is stored as `dp(px / dpi)`
   (`SplitPane.java:252`, `Table.java:375/442/505`). A pane declared in rem (zooms) becomes dp (does not zoom).
   The text editor carries the same drift into its own state: the navigator starts as `rem(16)` and comes back
   from hide/show as `dp(navigatorDp)` (`Ui.java:123`).
4. **`Tooltip`'s gap is added before dividing by dpi** (`Tooltip.java:186`). It is documented as "px at
   density 1", so at dpi 2 it is 3 dp.
5. **Hand-built `LayoutContext`s use the window rather than the canvas** (`Select.java:481`,
   `ListView.java:347`, `Table.java:564`). Layout resolves vw/vh against the clamped canvas
   (`Metrics.java:143`), so the two disagree whenever `Gui.minSize` clamps.
6. **px constants that do not scale with density:** `InputDispatcher.DRAG_DISTANCE_PX = 6` (its neighbour
   `LOCK_EDGE_EPS_EM` is in em), `NodeLayout.CLIP_EPS = 0.5`, `DropIndicator.SEAM_MAX_PX = 4` (public),
   `TreeView.SEAM_PX`, `TreeRenderer`'s 2 px bevel floor, and `Modals.CHAR_WIDTH = 8` (which also ignores zoom).
7. **`Popout`'s window size ignores its own `size(Length)`.** It is hard-coded to `WindowConfig.of(title, 480,
   360)` (`Popout.java:395`), although its javadoc says the size is also the popped-out window's size. Its
   header is `dp(28)` "matching TitleBar's", but `TitleBar` uses `dp(32)`.
8. **`TitleBar` hands an instrument mark a root-space `Rect`** (`TitleBar.java:191`) where the contract says
   "the button's box". `Cue.Box` exists precisely to avoid handing out root-space x/y.
9. **Window geometry is persisted with no scale** (`WindowMemory.poll`). Once the process is DPI-aware, a window
   saved on a 200% monitor restores at twice its physical size on a 100% one.

### Docs that contradict the code

**Fixed 2026-10-05**, all of this list but `status.html` (below): in `vexelray-gui`, `vexelray` (`NativeWindow`, `WindowConfig`),
`tactroller` (`InputEvent`, `PointerState`), `vexplore` and here. `RetainedNode` also no longer calls layout px
"screen px". What was fixed is the docs alone, not any code. `docs/status.html` listed `zoom` and
`resize` as missing until it was regraded on 2026-10-10. Two items above are a mismatch between doc
and code where the doc states the intent, so they are defects rather than doc errors (`Tooltip.GAP_PX`, and
`Popout.size` claiming to set the window size).

- **`LayoutMotion.displacementX/Y` says "left of" and "above"** (`LayoutMotion.java:89-95`). The code adds it
  (`Displacement.java:117`), so a positive value moves the node right and down, as `Transitions` assumes.
- **`Placed` (typeset) says "zoom and DPI included"** (`Placed.java:18-21`). `TypesetBlock.basisPx()` deliberately
  leaves dpi out, and `Length.dp` adds it.
- **"Multiples of its own em"** (`Node.translate`, `PropKey`, `RetainedNode`, `Rail`, `Tabs`, architecture.md §7).
  `emPx` is the flat root em, the same on every node and independent of `textSize`, which is the opposite of
  the CSS meaning. The text editor's FN-20 conversion is correct, but only because the doc is wrong.
- **em and rem were identical in code.** **Fixed 2026-10-15 by U6:** em is now the node's own text size, and
  every caller of the old em was moved to rem first. `Rail.slide`'s "the panel's own em" is still a float in root
  ems, the translate case above.
- **`Gui.zoom()` says anything that does not move with zoom "is still pinned to device pixels".** dp exists
  precisely not to move with zoom.
- **`NativeWindow.width()` says "framebuffer width in pixels (after DPI scaling)".** The demo and the framework
  both document the canvas as logical, and dpi is held at 1 because of that.
- **tactroller's `InputEvent` says "virtual-screen pixels"** for coordinates that are in the selected
  `CoordinateSpace`, which is `CLIENT` here.
- **`Appearance.ZoomRange` says `Gui`'s own range is 0.25–4.** It has been 0.5–3 since `vexelray-gui` todo §6.3.
- **`Gui.viewport()` has no javadoc.** The one meant for it (`Gui.java:438`) is orphaned above `modifiers()`.
- **The `Length` doc's list of percent bases omits text size** (root em), elevation (own width) and `floatAt`
  (parent width for x, parent height for y). `FlexLayout.measure`'s list of basis-free units omits dp.
- **`Camera`'s class doc mentions a magnification it does not have,** and its `v` runs upward while plot's
  `Frame` and `Span` run downward.

### What applications pay

From the witnesses (`text-editor-vexel-demo`, `calculator-vexel-demo`, `mainframe`, `vexplore`,
`vexelray-sim-fluid`, `vexelray-gui-demo`):

- **The em basis rebuilt by hand:** `rootEmPx × zoom × dpi` in the text editor's `Workspace.java:384`, and in
  automation's `size`/`resize`.
- **px read back and turned into a `Length`:** sim-fluid's `fit()` converts px to percent so that it never has
  to convert to em, and uses the sidebar's px width as a stand-in for the em. The gui demo's `DragChapter`
  passes event px straight into `dp`, which is right only while dpi = 1.
- **Text sizes hard-coded in px inside pictures,** so they do not zoom: the calculator `Plot` (`11` fallback,
  `0.6 * text` glyph guess) and the gui demo's `Chart`. A picture has no way to ask for "0.75 em" in px.
- **Design px converted to rem in comments, and wrong:** vexplore's `Type.java` says `rem(1.0625)` is 18 px.
  It is 17.
- **Sizes persisted in px:** mainframe's `font.px`. Nothing persists em or dp.

## Recommended: one system

The principle, from FN-20: **an application reads in the units it writes.** px stays underneath. It is correct
for `NodeLayout` as a transport and hit-test model, and for pictures, which are drawn. But it should be
something an application can convert out of in one call, never by knowing the formula.

**U1 — One scale object, published.** **Ruled 2026-11-29, amended from the recommendation below in two places.**
`Gui.scale()` → `State<Scale>`, on `Gui` and not only on `Seams`, where `Scale` is a **final class** with a private
constructor (not a record) holding the root em, zoom, dpi and the canvas size, and answering `remPx()`, `dpPx()`,
`px(Length)`, **`rem(float px)`** and `dp(float px)`; `context()` gives the `LayoutContext` the last frame actually
used. **Reasons:** an application reads in the units it writes (FN-20), so the conversion has to be reachable from
application code, which is `Gui` and not the widgets' `Seams`; a class rather than a record because `NodeLayout` has
broken its constructor three times since this audit by gaining components, and `Shape`, `Density` and `Type` became
classes for the same reason (the `Span` lesson), so a field added later (a monitor's own scale, with E4) is additive;
and `rem`, not `em`, because U6 made em the node's own text size, which one object for the window cannot know: the
node-local conversion is U2's, from `NodeLayout.textSizePx`. **Cost:** one more public type on `Gui`, frozen once
used; it republishes on a zoom or dpi change, never per frame. **Where to doubt it:** if applications should only
ever convert through `NodeLayout`, `scale()` belongs on `Seams` and this is plumbing for widgets.

As first recommended: `record Scale(float rootEmPx, float zoom, float dpi, float canvasW, float canvasH)` answering
`emPx()`, `dpPx()`, `px(Length)`, `em(float px)` and `dp(float px)`. It replaces the private
`emBasis`, the four hand-built contexts (defect 5), the text editor's product and automation's copy. It is a
`State`, so a picture or a cached size can rebuild on change rather than polling three getters. Today `zoom`, `dpi`
and `viewport` are three separate `State`s on `Seams` (checked 2026-11-29), so nothing an application holds puts
them together.
*v1:* additive, but it is what every other item uses, so it goes first.

**U2 — `NodeLayout` carries its scale.** **Ruled 2026-11-29, amended from the recommendation below.**
`NodeLayout` becomes a final class with the accessors it has today (`rect()`, `content()`, `textSizePx()` and the
rest) and hand-written `equals`, `hashCode` and `toString`, so nothing behaves differently. It carries the U1 `Scale`
it was laid out in (`layout.scale().rem(px)`), and answers the node-local conversion itself from its text size:
`emPx()` and `em(float px)`. The scrollbar's size goes on `Scale` (additive, since that is a class), not here,
because the layout sizes the scrollbar from the root and not the node. **Reasons:** the record has gained three
components since this audit and broken its constructor each time, and a class makes the next one additive (the
`Span` lesson, as for `Scale`, `Shape`, `Density` and `Type`); a census on 2026-11-29 found nothing outside
`vexelray-gui` constructing or deconstructing one (inside it: `ReadModels`, `ABSENT` and `ClipTest`) and nothing
comparing whole layouts, so no application's source changes; and a `Scale` reference, not three loose floats, is one
object shared by every node of a frame, and the node-local em is the half U1 left here when it chose `rem`.
**Cost:** a record's generated equality and its deconstruction pattern are given up, though nothing on disk uses
either. Off the frame-budget paths, and no allocation per node beyond the snapshot's own.

As first recommended: add `emPx` and `dpi` (and `scrollbarPx`) so a reader converts with no
`Gui` in hand: `layout.em(rect.x())`, and picture text as `layout.emPx() * 0.75`. That fixes the calculator's and
the demo's px label sizes.
*v1:* `NodeLayout` is a public record, so adding a component breaks its constructor and any deconstruction
pattern. **Do it before the freeze**, or make it a class first.

**U3 — `translate` takes a `Length`.** **Ruled 2026-11-29, as recommended below with one change of wording.**
`translate(Length x, Length y)` takes rem, em and dp and refuses a percent rather than guessing its basis; the float
overload stays and means **rem**, its parameters renamed `remX`/`remY`, and every "own em" in the docs (`Node`,
`PropKey`, `RetainedNode`, `Rail`, `Tabs`, `vexelray-gui`'s architecture §7) says rem. `Rail.slide` and `Tabs` keep
their float, documented as rem, until something asks for a `Length` there. **Reasons:** translate is what an
animation drives every frame, and the renderer can resolve rem, em and dp from floats already on the node plus one
`dpPx`, so there is no layout pass or allocation added; the wording follows U6, after which "em" means the node's own
text size and the float has always meant root ems. **Cost:** one float per node and one overload on `Node`, frozen
once used. **Where to doubt it:** a percent translate (of the node's own size, as CSS does) is left out because
nothing asks for it.

As first recommended: `translate(Length x, Length y)` accepts em and dp. The renderer resolves
it from values already baked onto the node: `emPx` exists, and `dpPx` would be one more float, so it is still
no layout pass and no allocation per frame. The float overload stays and means em. Fix the "own em" wording
wherever it appears.
*v1:* additive. The wording fix is free.

**U4 — Widgets report sizes as `Length`, in the unit the author used.** **Ruled 2026-11-29, amended for what had
moved.** By then `SplitPane.onResize(Consumer<Float>)` was gone: a split publishes `RESIZED` with `Resized(String
split, float dp)` and keeps `sizeDp()`; `Table.columnWidth(int)` returns px "for tests and tools"; and the editor's
`navigatorDp` went with the old editor. The ruling: `Resized(String split, Length size)` and `SplitPane.size()` →
`Length` replace `float dp` and `sizeDp()`; a dragged size is kept in the unit it was declared in (rem by the scale's
rem, em by the pane's own em, dp as dp, a percent as a percent of the frame); the split resolves its size and drag
limits against U1's `gui.scale().context()` rather than a fake context; a dragged `Table` column likewise keeps its
unit, and `columnWidth(int)` returns that `Length` (a tool wanting px reads the header cell's `NodeLayout`). **Added:**
`Length.parse(String)` and a canonical text form (`16rem`, `30%`), with `Settings.getLength`/`putLength`, because
`RESIZED`'s javadoc offers its size for `Settings`, which stores only strings and numbers, so a `Length` could only
be saved by flattening it back to a float, which is the unit drift again. **Reasons:** a census of every repo on disk
on 2026-11-29 found no application reading either size back, so the break costs nothing now and something after v1;
it removes defects 1–3 at the root. `Resized` stays a record, as bus payloads are across the stack. **Cost:** three
signatures change in `vexelray-gui`, whose own tests are their only callers. **Where to doubt it:** the canonical
text form becomes persisted data, frozen once written, like U8's window geometry; and a third field on `Resized`
would break its constructor.

As first recommended: `SplitPane.size()` → `Length` and
`onResize(Consumer<Length>)`: a pane declared in rem stays rem after a drag (px ÷ the scale's em). The same goes
for `Table` columns. This removes `sizeDp`, fixes defects 1–3 at the root, and lets the text editor delete
`navigatorDp`.
*v1:* **breaking** (`sizeDp`, `onResize(Consumer<Float>)`, `columnWidth` in px). Before the freeze.

**U5 — Place at a point without converting.** **Ruled 2026-11-29: `Node.floatAt(Point)`.** `Point` is a new value
type in gui-core for a root-space point in layout px (the space `NodeLayout` and the pointer events already give),
and layout subtracts the parent's position when it places the node, so an overlay is right under any parent,
scrolled or not. A width copied from another node (`Select`'s popup, `CommandPalette`'s panel) uses U1's
`scale().dp(px)` instead. **Reasons:** by 2026-11-29 six widgets wrote `floatAt(Length.dp(x / dpi), …)`
(`ContextMenu`, `Tooltip`, `Select`, `ListView`'s drag ghost, `CommandPalette`, `Board`), each converting by hand
and each assuming it is a root child, since `floatAt` measures from the parent; U1's conversion fixes the first and
not the second, and so would `Scale.at`, which is why it was not chosen. It is not a px `Length`: architecture.md
§6's rule stands, because a `Point` is a value read back and handed on, never authored. **Cost:** one type, one
overload on `Node`, one subtraction in layout for floating nodes only. **Where to doubt it:** a `Point` kept across
frames is in the old frame's coordinates, so an open menu does not follow its anchor through a resize; no worse
than today.

As first recommended: something like `Node.floatAt(Point)`, or a `Scale.at(x, y)`
returning the two `Length`s for a root-space point. It covers the context menu, tooltip, select popup and drag
ghost, which today each write `dp(px / dpi)` and silently assume they are root children.
*v1:* additive.

**U6 — Decide what em means, and write it down.** **Ruled 2026-10-15: (b), done in two steps.** Every `Length.em`
on the stack was first moved to `Length.rem`, which changed no pixel because the two were the same number; then `em`
was given its new meaning, the node's own resolved text size, so nothing that existed moved. **Reason:** the
typography entry in TODO wants widgets whose padding and gaps follow their own text, and a local em is the unit for
that; two names for one number is what v1 calls legacy; and a meaning given to `em` after v1 would move pixels with
no compile error, while giving it now, with no caller left on the old meaning, moves none. Text size is not
inherited, so this is a local em and not a cascade: a node's em is the text size it declares, never its parent's.
The options as first written:
- **(a)** declare it permanent: em is the root em, there is no cascade, ever. Then make krono blend `em ↔ rem`,
  and consider deprecating one of the two names; or
- **(b)** make em mean the node's own text size, as in CSS. That changes every widget's em padding (TreeView's
  indent, ContextMenu's gap, TextMetrics' insets) wherever the text size is not 1 rem.

Recommended: (a). A cascade is exactly the kind of change v1 promises never to make, so if it is coming it has
to come now, and nothing has asked for it.
*v1:* this is the decision with the most blast radius, and it costs nothing to make before the freeze.

**U7 — Constants scale with density.** **Ruled 2026-11-29, amended: not every px constant is a size.** A census
that day found eleven in `vexelray-gui`, of four kinds. A pointer distance (`DRAG_DISTANCE_PX`,
`PointerRide.SLACK_PX`) and a drawn size (`TreeView.SEAM_PX`, `DropIndicator.SEAM_MAX_PX`, `Board.RIM_PX`,
`ColorPicker.BAND_PX`/`CHECKER_PX`, `Tooltip.GAP_PX`, `TreeRenderer`'s bevel floor) become **dp**, named `_DP`. A
rounding tolerance (`NodeLayout.CLIP_EPS`, `ScrollGlide.ARRIVED_PX`, `Progress.HOLD_PX`) **stays device px**, keeps
`_PX` and says why. `Modals.CHAR_WIDTH` becomes a measure. `DropIndicator.SEAM_MAX_PX`, the one public constant,
becomes `Length SEAM_MAX = Length.dp(4)` (nothing outside `vexelray-gui` uses it); `Tooltip` adds its gap after
converting, through U5; the drag threshold, an int that tactroller's `DragGesture` takes in px, is converted at the
current dpi when the gesture is built and rebuilt when dpi changes. **Reasons:** a hand moves the same physical
distance and a seam is meant to look the same on any display, as `Shape.hairline` already is in dp; but a rounding
tolerance is about float error in device pixels, as true at dpi 2, and scaling it would loosen a clip test on a dense
display for nothing. That third kind is the amendment: the recommendation below put `CLIP_EPS` with the sizes.
**Cost:** pixels move only where dpi ≠ 1, which is nowhere until E4 feeds dpi. **Where to doubt it:** a pointer
distance could follow the operating system's own threshold (`SM_CXDRAG`, which tracks accessibility settings), more
correct and per backend; dp is the portable half and that can replace it later without a break.

As first recommended: make `DRAG_DISTANCE_PX`, `CLIP_EPS`, `SEAM_MAX_PX`, `SEAM_PX`, the
bevel floor and `Tooltip.GAP_PX` dp. Fix `Tooltip`'s order of operations. Replace `Modals.CHAR_WIDTH` with a
measure.
*v1:* not API, except `DropIndicator.SEAM_MAX_PX`. It moves pixels only when dpi ≠ 1, which is never today.

**U8 — Window geometry is dp, and says so.** **Ruled 2026-11-29, and brought forward from E4.** Every window int
(`@VexelApp.width/height`, `AppInfo`, `WindowConfig`, `GuiApp`, `Modal.size`, `WindowMemory`) is dp and its
javadoc says so; the engine multiplies by the window's monitor scale where it creates or moves a window and divides
where it reports bounds, so `WindowMemory` stores dp and a window survives a monitor move. The ints keep their type.
The first-run size stays dp, not em: it is sized against the screen, while the minimum is em because it has to fit
the content. `WindowControls.resize` and automation's `resize` stay in layout px. Feeding the display scale into
`dpi`, so the content is drawn at the display's scale, is E4's other half and not this item. **Reason, and why
now rather than with E4:** the premise below, that the process is DPI-unaware so the OS hands up logical units, has
been false since 2026-10-14, when `c2b39b5` linked a `PerMonitorV2` manifest into every generated executable (as
`java.exe` already declares). An aware process is handed physical pixels, and on 2026-11-29 nothing in `vexelray`
read a monitor's scale (no `GetDpiForWindow`, `WM_DPICHANGED` or `contentScale`), so as read from the source:
`WindowMemory` is saving physical px today (defect 9 is live), `@VexelApp(width = 800)` is 800 physical px, and with
`dpi` pinned at 1 the UI is drawn at 100% on a scaled display (this machine is 125%). **Unverified** in a running
application. **Cost:** an engine change in `vexelray-os-windows` now; bounds already saved on a scaled display
restore wrong once and are corrected by the next save, accepted rather than migrated because nothing has shipped.
**Where to doubt it:** if the engine scales somewhere this reading missed, U8 goes back to javadoc only.

As first recommended: OS logical coordinates *are* dp: one unit per 1/96 inch on
Windows, one point on macOS. Name every `int width`/`x` on `WindowConfig`, `GuiApp`, `@VexelApp`, `Modal` and
`WindowMemory` as dp in the javadoc now. When E4 makes the process DPI-aware, divide by the monitor's scale
where the engine hands px up, so `WindowMemory` keeps storing dp and survives a monitor move. Separately, decide
whether `@VexelApp`'s first-run size should be in em like its minimum. Not on that list: `WindowControls.resize`
and automation's `resize`, which take drawable layout px and should stay that way.
*v1:* the persisted format is application data, so get it into dp before anything ships. The ints keep their
type.

**U9 — Fix the docs.** **Ruled 2026-11-29.** The contradictions were fixed on 2026-10-05 and `status.html` regraded on
2026-10-10, so what is left is vocabulary. The names in the table at the top are the stack's, in javadoc and docs;
"root space", "client space" and "screen px" are renamed where they mean layout px (about 38 uses across
`vexelray-gui`, `vexelray`, `tactroller` and this repo on that day), and "screen px" stays where it means the
desktop (`WorkArea`, `NativeWindow.screenX`). The javadoc each ruled item changes (translate's rem, the window ints'
dp, `NodeLayout`'s coordinates) is rewritten when that item is built, not ahead of it, so no doc describes code that
does not exist. **No lint:** "screen px" and "client" each have a right use and a wrong one, and a check that cannot
tell them apart would refuse correct text. **Reason:** one name per space is half the fix, as this audit's opening
says, and a word is cheaper to fix than a number. **Where to doubt it:** "root space" reads better in prose than
"layout px"; keeping it as the name of the frame, with layout px its unit, would shrink the pass.

As first recommended: fix the contradictions listed above, and adopt the space names from the table at the top
in javadoc: "layout px" rather than "root space", "client space" and "absolute screen px", which are used today
for the same thing.

**Not recommended:** a px `Length`. The rule against it (architecture.md §6) is right, and every case that
seemed to need one is U1, U2 or U5.

## Order

U6 and U9 cost nothing and settle vocabulary. U1 next: everything else uses it. U2 and U4 are the two
**breaking** ones and so the only ones the freeze forces. U3, U5 and U7 can follow at leisure. U8's javadoc is
now, and its arithmetic lands with E4. Nearly all of it is upstream in `vexelray-gui`. The framework's own share
is `AppInfo`/`@VexelApp` naming their unit (`Appearance`'s zoom doc was fixed on 2026-10-05), and the template's `App.W`/`H`.
