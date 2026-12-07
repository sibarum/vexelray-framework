package dev.mainframe.core;

/**
 * The withers of {@link dev.mainframe.core.Frame.State}: one per component, each a copy with that
 * component replaced. Written by the processor for its {@code @Withers}; never edit it.
 */
@javax.annotation.processing.Generated("dev.vexelray.framework.processor.VexelProcessor")
interface FrameStateWithers {

    java.util.List<dev.mainframe.core.Frame.Tab> tabs();

    long front();

    long ids();

    java.util.Map<java.lang.Long,dev.mainframe.core.Frame.Closing> closings();

    dev.mainframe.core.Messages.Preferences prefs();

    java.util.List<dev.mainframe.core.Messages.ShellChoice> shells();

    java.lang.String override();

    java.nio.file.Path home();

    long saves();

    boolean saving();

    boolean unsaved();

    java.lang.String workspace();

    java.util.List<java.lang.String> workspaces();

    long spare();

    dev.mainframe.core.Frame.Bar bar();

    /** This, with {@code tabs} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withTabs(java.util.List<dev.mainframe.core.Frame.Tab> value) {
        return new dev.mainframe.core.Frame.State(value, front(), ids(), closings(), prefs(), shells(), override(), home(), saves(), saving(), unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code front} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withFront(long value) {
        return new dev.mainframe.core.Frame.State(tabs(), value, ids(), closings(), prefs(), shells(), override(), home(), saves(), saving(), unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code ids} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withIds(long value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), value, closings(), prefs(), shells(), override(), home(), saves(), saving(), unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code closings} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withClosings(java.util.Map<java.lang.Long,dev.mainframe.core.Frame.Closing> value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), value, prefs(), shells(), override(), home(), saves(), saving(), unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code prefs} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withPrefs(dev.mainframe.core.Messages.Preferences value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), value, shells(), override(), home(), saves(), saving(), unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code shells} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withShells(java.util.List<dev.mainframe.core.Messages.ShellChoice> value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), value, override(), home(), saves(), saving(), unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code override} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withOverride(java.lang.String value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), shells(), value, home(), saves(), saving(), unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code home} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withHome(java.nio.file.Path value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), shells(), override(), value, saves(), saving(), unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code saves} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withSaves(long value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), shells(), override(), home(), value, saving(), unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code saving} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withSaving(boolean value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), shells(), override(), home(), saves(), value, unsaved(), workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code unsaved} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withUnsaved(boolean value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), shells(), override(), home(), saves(), saving(), value, workspace(), workspaces(), spare(), bar());
    }

    /** This, with {@code workspace} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withWorkspace(java.lang.String value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), shells(), override(), home(), saves(), saving(), unsaved(), value, workspaces(), spare(), bar());
    }

    /** This, with {@code workspaces} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withWorkspaces(java.util.List<java.lang.String> value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), shells(), override(), home(), saves(), saving(), unsaved(), workspace(), value, spare(), bar());
    }

    /** This, with {@code spare} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withSpare(long value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), shells(), override(), home(), saves(), saving(), unsaved(), workspace(), workspaces(), value, bar());
    }

    /** This, with {@code bar} replaced by {@code value}. */
    default dev.mainframe.core.Frame.State withBar(dev.mainframe.core.Frame.Bar value) {
        return new dev.mainframe.core.Frame.State(tabs(), front(), ids(), closings(), prefs(), shells(), override(), home(), saves(), saving(), unsaved(), workspace(), workspaces(), spare(), value);
    }
}
