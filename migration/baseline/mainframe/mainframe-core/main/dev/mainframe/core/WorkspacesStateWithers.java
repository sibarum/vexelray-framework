package dev.mainframe.core;

/**
 * The withers of {@link dev.mainframe.core.Workspaces.State}: one per component, each a copy with that
 * component replaced. Written by the processor for its {@code @Withers}; never edit it.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
interface WorkspacesStateWithers {

    java.util.List<dev.mainframe.core.Workspace> all();

    java.lang.String selected();

    dev.mainframe.core.Messages.Preferences prefs();

    java.lang.String problem();

    java.lang.String said();

    java.util.Map<java.lang.Long,dev.mainframe.core.Workspaces.Change> journal();

    long entries();

    java.util.List<dev.mainframe.core.Workspaces.Op> queue();

    boolean busy();

    boolean pruned();

    boolean making();

    /** This, with {@code all} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withAll(java.util.List<dev.mainframe.core.Workspace> value) {
        return new dev.mainframe.core.Workspaces.State(value, selected(), prefs(), problem(), said(), journal(), entries(), queue(), busy(), pruned(), making());
    }

    /** This, with {@code selected} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withSelected(java.lang.String value) {
        return new dev.mainframe.core.Workspaces.State(all(), value, prefs(), problem(), said(), journal(), entries(), queue(), busy(), pruned(), making());
    }

    /** This, with {@code prefs} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withPrefs(dev.mainframe.core.Messages.Preferences value) {
        return new dev.mainframe.core.Workspaces.State(all(), selected(), value, problem(), said(), journal(), entries(), queue(), busy(), pruned(), making());
    }

    /** This, with {@code problem} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withProblem(java.lang.String value) {
        return new dev.mainframe.core.Workspaces.State(all(), selected(), prefs(), value, said(), journal(), entries(), queue(), busy(), pruned(), making());
    }

    /** This, with {@code said} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withSaid(java.lang.String value) {
        return new dev.mainframe.core.Workspaces.State(all(), selected(), prefs(), problem(), value, journal(), entries(), queue(), busy(), pruned(), making());
    }

    /** This, with {@code journal} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withJournal(java.util.Map<java.lang.Long,dev.mainframe.core.Workspaces.Change> value) {
        return new dev.mainframe.core.Workspaces.State(all(), selected(), prefs(), problem(), said(), value, entries(), queue(), busy(), pruned(), making());
    }

    /** This, with {@code entries} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withEntries(long value) {
        return new dev.mainframe.core.Workspaces.State(all(), selected(), prefs(), problem(), said(), journal(), value, queue(), busy(), pruned(), making());
    }

    /** This, with {@code queue} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withQueue(java.util.List<dev.mainframe.core.Workspaces.Op> value) {
        return new dev.mainframe.core.Workspaces.State(all(), selected(), prefs(), problem(), said(), journal(), entries(), value, busy(), pruned(), making());
    }

    /** This, with {@code busy} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withBusy(boolean value) {
        return new dev.mainframe.core.Workspaces.State(all(), selected(), prefs(), problem(), said(), journal(), entries(), queue(), value, pruned(), making());
    }

    /** This, with {@code pruned} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withPruned(boolean value) {
        return new dev.mainframe.core.Workspaces.State(all(), selected(), prefs(), problem(), said(), journal(), entries(), queue(), busy(), value, making());
    }

    /** This, with {@code making} replaced by {@code value}. */
    default dev.mainframe.core.Workspaces.State withMaking(boolean value) {
        return new dev.mainframe.core.Workspaces.State(all(), selected(), prefs(), problem(), said(), journal(), entries(), queue(), busy(), pruned(), value);
    }
}
