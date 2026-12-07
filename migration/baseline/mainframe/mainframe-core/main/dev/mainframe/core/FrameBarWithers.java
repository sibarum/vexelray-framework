package dev.mainframe.core;

/**
 * The withers of {@link dev.mainframe.core.Frame.Bar}: one per component, each a copy with that
 * component replaced. Written by the processor for its {@code @Withers}; never edit it.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
interface FrameBarWithers {

    java.util.List<dev.mainframe.core.Messages.Macro> macros();

    long ids();

    java.util.Map<java.lang.Long,dev.mainframe.core.Frame.Playing> playing();

    java.util.Map<java.lang.Long,dev.mainframe.core.Frame.Deleting> deleting();

    long editing();

    long saves();

    boolean saving();

    boolean unsaved();

    /** This, with {@code macros} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Bar withMacros(java.util.List<dev.mainframe.core.Messages.Macro> value) {
        return new dev.mainframe.core.Frame.Bar(value, ids(), playing(), deleting(), editing(), saves(), saving(), unsaved());
    }

    /** This, with {@code ids} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Bar withIds(long value) {
        return new dev.mainframe.core.Frame.Bar(macros(), value, playing(), deleting(), editing(), saves(), saving(), unsaved());
    }

    /** This, with {@code playing} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Bar withPlaying(java.util.Map<java.lang.Long,dev.mainframe.core.Frame.Playing> value) {
        return new dev.mainframe.core.Frame.Bar(macros(), ids(), value, deleting(), editing(), saves(), saving(), unsaved());
    }

    /** This, with {@code deleting} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Bar withDeleting(java.util.Map<java.lang.Long,dev.mainframe.core.Frame.Deleting> value) {
        return new dev.mainframe.core.Frame.Bar(macros(), ids(), playing(), value, editing(), saves(), saving(), unsaved());
    }

    /** This, with {@code editing} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Bar withEditing(long value) {
        return new dev.mainframe.core.Frame.Bar(macros(), ids(), playing(), deleting(), value, saves(), saving(), unsaved());
    }

    /** This, with {@code saves} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Bar withSaves(long value) {
        return new dev.mainframe.core.Frame.Bar(macros(), ids(), playing(), deleting(), editing(), value, saving(), unsaved());
    }

    /** This, with {@code saving} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Bar withSaving(boolean value) {
        return new dev.mainframe.core.Frame.Bar(macros(), ids(), playing(), deleting(), editing(), saves(), value, unsaved());
    }

    /** This, with {@code unsaved} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Bar withUnsaved(boolean value) {
        return new dev.mainframe.core.Frame.Bar(macros(), ids(), playing(), deleting(), editing(), saves(), saving(), value);
    }
}
