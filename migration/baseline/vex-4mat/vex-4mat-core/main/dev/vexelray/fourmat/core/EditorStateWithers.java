package dev.vexelray.fourmat.core;

/**
 * The withers of {@link dev.vexelray.fourmat.core.Editor.State}: one per component, each a copy with that
 * component replaced. Written by the processor for its {@code @Withers}; never edit it.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
interface EditorStateWithers {

    dev.vexelray.fourmat.core.Doc doc();

    long ids();

    java.util.Set<java.nio.file.Path> reading();

    java.util.Map<java.lang.Long,dev.vexelray.fourmat.core.Editor.Closing> closings();

    java.util.List<dev.vexelray.fourmat.core.Editor.Restore> restoring();

    java.util.Optional<java.nio.file.Path> front();

    java.util.Optional<java.nio.file.Path> started();

    boolean armed();

    java.util.Optional<dev.vexelray.fourmat.core.Messages.Remember> last();

    /** This, with {@code doc} replaced by {@code value}. */
    default dev.vexelray.fourmat.core.Editor.State withDoc(dev.vexelray.fourmat.core.Doc value) {
        return new dev.vexelray.fourmat.core.Editor.State(value, ids(), reading(), closings(), restoring(), front(), started(), armed(), last());
    }

    /** This, with {@code ids} replaced by {@code value}. */
    default dev.vexelray.fourmat.core.Editor.State withIds(long value) {
        return new dev.vexelray.fourmat.core.Editor.State(doc(), value, reading(), closings(), restoring(), front(), started(), armed(), last());
    }

    /** This, with {@code reading} replaced by {@code value}. */
    default dev.vexelray.fourmat.core.Editor.State withReading(java.util.Set<java.nio.file.Path> value) {
        return new dev.vexelray.fourmat.core.Editor.State(doc(), ids(), value, closings(), restoring(), front(), started(), armed(), last());
    }

    /** This, with {@code closings} replaced by {@code value}. */
    default dev.vexelray.fourmat.core.Editor.State withClosings(java.util.Map<java.lang.Long,dev.vexelray.fourmat.core.Editor.Closing> value) {
        return new dev.vexelray.fourmat.core.Editor.State(doc(), ids(), reading(), value, restoring(), front(), started(), armed(), last());
    }

    /** This, with {@code restoring} replaced by {@code value}. */
    default dev.vexelray.fourmat.core.Editor.State withRestoring(java.util.List<dev.vexelray.fourmat.core.Editor.Restore> value) {
        return new dev.vexelray.fourmat.core.Editor.State(doc(), ids(), reading(), closings(), value, front(), started(), armed(), last());
    }

    /** This, with {@code front} replaced by {@code value}. */
    default dev.vexelray.fourmat.core.Editor.State withFront(java.util.Optional<java.nio.file.Path> value) {
        return new dev.vexelray.fourmat.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), value, started(), armed(), last());
    }

    /** This, with {@code started} replaced by {@code value}. */
    default dev.vexelray.fourmat.core.Editor.State withStarted(java.util.Optional<java.nio.file.Path> value) {
        return new dev.vexelray.fourmat.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), value, armed(), last());
    }

    /** This, with {@code armed} replaced by {@code value}. */
    default dev.vexelray.fourmat.core.Editor.State withArmed(boolean value) {
        return new dev.vexelray.fourmat.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), value, last());
    }

    /** This, with {@code last} replaced by {@code value}. */
    default dev.vexelray.fourmat.core.Editor.State withLast(java.util.Optional<dev.vexelray.fourmat.core.Messages.Remember> value) {
        return new dev.vexelray.fourmat.core.Editor.State(doc(), ids(), reading(), closings(), restoring(), front(), started(), armed(), value);
    }
}
