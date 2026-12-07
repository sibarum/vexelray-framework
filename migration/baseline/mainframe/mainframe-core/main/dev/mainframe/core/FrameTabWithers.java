package dev.mainframe.core;

/**
 * The withers of {@link dev.mainframe.core.Frame.Tab}: one per component, each a copy with that
 * component replaced. Written by the processor for its {@code @Withers}; never edit it.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
interface FrameTabWithers {

    long id();

    java.nio.file.Path dir();

    java.lang.String line();

    boolean opened();

    java.lang.String title();

    java.lang.String name();

    boolean submitted();

    java.lang.String env();

    boolean prepared();

    int cols();

    int rows();

    java.lang.String notice();

    /** This, with {@code id} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withId(long value) {
        return new dev.mainframe.core.Frame.Tab(value, dir(), line(), opened(), title(), name(), submitted(), env(), prepared(), cols(), rows(), notice());
    }

    /** This, with {@code dir} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withDir(java.nio.file.Path value) {
        return new dev.mainframe.core.Frame.Tab(id(), value, line(), opened(), title(), name(), submitted(), env(), prepared(), cols(), rows(), notice());
    }

    /** This, with {@code line} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withLine(java.lang.String value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), value, opened(), title(), name(), submitted(), env(), prepared(), cols(), rows(), notice());
    }

    /** This, with {@code opened} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withOpened(boolean value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), line(), value, title(), name(), submitted(), env(), prepared(), cols(), rows(), notice());
    }

    /** This, with {@code title} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withTitle(java.lang.String value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), line(), opened(), value, name(), submitted(), env(), prepared(), cols(), rows(), notice());
    }

    /** This, with {@code name} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withName(java.lang.String value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), line(), opened(), title(), value, submitted(), env(), prepared(), cols(), rows(), notice());
    }

    /** This, with {@code submitted} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withSubmitted(boolean value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), line(), opened(), title(), name(), value, env(), prepared(), cols(), rows(), notice());
    }

    /** This, with {@code env} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withEnv(java.lang.String value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), line(), opened(), title(), name(), submitted(), value, prepared(), cols(), rows(), notice());
    }

    /** This, with {@code prepared} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withPrepared(boolean value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), line(), opened(), title(), name(), submitted(), env(), value, cols(), rows(), notice());
    }

    /** This, with {@code cols} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withCols(int value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), line(), opened(), title(), name(), submitted(), env(), prepared(), value, rows(), notice());
    }

    /** This, with {@code rows} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withRows(int value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), line(), opened(), title(), name(), submitted(), env(), prepared(), cols(), value, notice());
    }

    /** This, with {@code notice} replaced by {@code value}. */
    default dev.mainframe.core.Frame.Tab withNotice(java.lang.String value) {
        return new dev.mainframe.core.Frame.Tab(id(), dir(), line(), opened(), title(), name(), submitted(), env(), prepared(), cols(), rows(), value);
    }
}
