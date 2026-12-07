package dev.sibarum.vexplore.core;

/**
 * The withers of {@link dev.sibarum.vexplore.core.Explorer.State}: one per component, each a copy with that
 * component replaced. Written by the processor for its {@code @Withers}; never edit it.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
interface ExplorerStateWithers {

    dev.sibarum.vexplore.core.Pane from();

    java.util.Optional<dev.sibarum.vexplore.core.Pane> to();

    dev.sibarum.vexplore.core.Messages.Side used();

    long tickets();

    dev.sibarum.vexplore.core.Suggestions.Pick pick();

    dev.sibarum.vexplore.core.Suggestions.Rail rail();

    java.util.Optional<java.nio.file.Path> started();

    boolean armed();

    java.util.Optional<dev.sibarum.vexplore.core.Messages.Remember> last();

    dev.sibarum.vexplore.core.Work work();

    dev.vexelray.framework.core.Modifiers held();

    /** This, with {@code from} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withFrom(dev.sibarum.vexplore.core.Pane value) {
        return new dev.sibarum.vexplore.core.Explorer.State(value, to(), used(), tickets(), pick(), rail(), started(), armed(), last(), work(), held());
    }

    /** This, with {@code to} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withTo(java.util.Optional<dev.sibarum.vexplore.core.Pane> value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), value, used(), tickets(), pick(), rail(), started(), armed(), last(), work(), held());
    }

    /** This, with {@code used} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withUsed(dev.sibarum.vexplore.core.Messages.Side value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), to(), value, tickets(), pick(), rail(), started(), armed(), last(), work(), held());
    }

    /** This, with {@code tickets} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withTickets(long value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), to(), used(), value, pick(), rail(), started(), armed(), last(), work(), held());
    }

    /** This, with {@code pick} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withPick(dev.sibarum.vexplore.core.Suggestions.Pick value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), to(), used(), tickets(), value, rail(), started(), armed(), last(), work(), held());
    }

    /** This, with {@code rail} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withRail(dev.sibarum.vexplore.core.Suggestions.Rail value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), to(), used(), tickets(), pick(), value, started(), armed(), last(), work(), held());
    }

    /** This, with {@code started} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withStarted(java.util.Optional<java.nio.file.Path> value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), to(), used(), tickets(), pick(), rail(), value, armed(), last(), work(), held());
    }

    /** This, with {@code armed} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withArmed(boolean value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), to(), used(), tickets(), pick(), rail(), started(), value, last(), work(), held());
    }

    /** This, with {@code last} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withLast(java.util.Optional<dev.sibarum.vexplore.core.Messages.Remember> value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), to(), used(), tickets(), pick(), rail(), started(), armed(), value, work(), held());
    }

    /** This, with {@code work} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withWork(dev.sibarum.vexplore.core.Work value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), to(), used(), tickets(), pick(), rail(), started(), armed(), last(), value, held());
    }

    /** This, with {@code held} replaced by {@code value}. */
    default dev.sibarum.vexplore.core.Explorer.State withHeld(dev.vexelray.framework.core.Modifiers value) {
        return new dev.sibarum.vexplore.core.Explorer.State(from(), to(), used(), tickets(), pick(), rail(), started(), armed(), last(), work(), value);
    }
}
