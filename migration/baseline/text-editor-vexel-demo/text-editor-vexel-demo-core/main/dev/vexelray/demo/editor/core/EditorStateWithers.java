package dev.vexelray.demo.editor.core;

/**
 * The withers of {@link dev.vexelray.demo.editor.core.Editor.State}: one per component, each a copy with that
 * component replaced. Written by the processor for its {@code @Withers}; never edit it.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
interface EditorStateWithers {

    dev.vexelray.demo.editor.core.Doc doc();

    long ids();

    java.util.Set<java.nio.file.Path> reading();

    java.util.Map<java.lang.Long,dev.vexelray.demo.editor.core.Editor.Closing> closings();

    java.util.List<dev.vexelray.demo.editor.core.Editor.Restore> restoring();

    java.util.Optional<java.nio.file.Path> front();

    java.util.Optional<java.nio.file.Path> started();

    boolean armed();

    boolean keeps();

    java.util.Optional<dev.vexelray.demo.editor.core.Messages.Remember> last();

    java.util.Set<java.nio.file.Path> fresh();

    java.util.Optional<dev.vexelray.demo.editor.core.Editor.Welcoming> welcoming();

    java.util.Optional<java.nio.file.Path> home();

    java.util.Set<java.nio.file.Path> untitled();

    java.util.Map<java.lang.Long,java.lang.String> savingAs();

    /** This, with {@code doc} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withDoc(dev.vexelray.demo.editor.core.Doc value) {
        return new dev.vexelray.demo.editor.core.Editor.State(value, ids(), reading(), closings(), restoring(), front(), started(), armed(), keeps(), last(), fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code ids} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withIds(long value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), value, reading(), closings(), restoring(), front(), started(), armed(), keeps(), last(), fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code reading} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withReading(java.util.Set<java.nio.file.Path> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), value, closings(), restoring(), front(), started(), armed(), keeps(), last(), fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code closings} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withClosings(java.util.Map<java.lang.Long,dev.vexelray.demo.editor.core.Editor.Closing> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), value, restoring(), front(), started(), armed(), keeps(), last(), fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code restoring} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withRestoring(java.util.List<dev.vexelray.demo.editor.core.Editor.Restore> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), value, front(), started(), armed(), keeps(), last(), fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code front} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withFront(java.util.Optional<java.nio.file.Path> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), value, started(), armed(), keeps(), last(), fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code started} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withStarted(java.util.Optional<java.nio.file.Path> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), value, armed(), keeps(), last(), fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code armed} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withArmed(boolean value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), value, keeps(), last(), fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code keeps} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withKeeps(boolean value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), armed(), value, last(), fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code last} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withLast(java.util.Optional<dev.vexelray.demo.editor.core.Messages.Remember> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), armed(), keeps(), value, fresh(), welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code fresh} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withFresh(java.util.Set<java.nio.file.Path> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), armed(), keeps(), last(), value, welcoming(), home(), untitled(), savingAs());
    }

    /** This, with {@code welcoming} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withWelcoming(java.util.Optional<dev.vexelray.demo.editor.core.Editor.Welcoming> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), armed(), keeps(), last(), fresh(), value, home(), untitled(), savingAs());
    }

    /** This, with {@code home} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withHome(java.util.Optional<java.nio.file.Path> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), armed(), keeps(), last(), fresh(), welcoming(), value, untitled(), savingAs());
    }

    /** This, with {@code untitled} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withUntitled(java.util.Set<java.nio.file.Path> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), armed(), keeps(), last(), fresh(), welcoming(), home(), value, savingAs());
    }

    /** This, with {@code savingAs} replaced by {@code value}. */
    default dev.vexelray.demo.editor.core.Editor.State withSavingAs(java.util.Map<java.lang.Long,java.lang.String> value) {
        return new dev.vexelray.demo.editor.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), armed(), keeps(), last(), fresh(), welcoming(), home(), untitled(), value);
    }
}
