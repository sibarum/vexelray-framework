package ${packageName}.core;

import sibarum.atchung.Topic;

import java.nio.file.Path;
import java.util.List;

/**
 * What the view and the {@link Editor} say to each other about the tabs: what the person did to them, and what the
 * editor decided. The editor's other conversations are in their own files, one per feature: the disk in
 * {@link FileMessages}, the session in {@link SessionMessages}, the navigator in {@link NavigatorMessages}, and
 * Markdown's colours in {@link MarkdownMessages}.
 *
 * <p>Each record sits beside its topic, and the topic is named by the record's type, so a part refers to it by the
 * type alone. Each record crosses as itself (README, <i>Messages</i>).
 */
public final class EditorMessages {

    private EditorMessages() {
    }

    /** The id of no tab: nothing is in front. */
    public static final long NO_TAB = -1;

    // ------------------------------------------------------------------ the view tells the editor

    /** A file was chosen in the navigator. {@code focus}: whether its tab takes the keyboard. */
    public static final Topic<Open> OPEN_TOPIC = Topic.edge(Open.class);

    public record Open(Path path, boolean focus) {
    }

    /** A different tab is in front. */
    public static final Topic<Fronted> FRONTED_TOPIC = Topic.edge(Fronted.class);

    public record Fronted(long id) {
    }

    /** A tab's text went unsaved, or came back to what is on disk. */
    public static final Topic<Edited> EDITED_TOPIC = Topic.edge(Edited.class);

    public record Edited(long id, boolean dirty) {
    }

    /**
     * Close these tabs: one, the others, or all of them. The editor asks first if any is unsaved. Whether one is
     * unsaved is the editor's to know, from the {@link Edited}s the view sent before this, which arrive first because
     * one sender's messages to one receiver keep their order.
     */
    public static final Topic<Close> CLOSE_TOPIC = Topic.edge(Close.class);

    public record Close(List<Long> tabs) {
        public Close {
            tabs = List.copyOf(tabs);
        }
    }

    /**
     * A tab's text, to be written: after Ctrl+S, or because the editor asked with {@link Flush}. The view has already
     * marked the text saved at this point, so typing that lands while it is written stays unsaved. {@code open} is
     * false when the tab had gone by the time it was asked for.
     */
    public static final Topic<Save> SAVE_TOPIC = Topic.edge(Save.class);

    public record Save(long id, String text, boolean open) {
    }

    // ------------------------------------------------------------------ the editor tells the view

    /** Open a tab for a file the editor has read, in front. */
    public static final Topic<AddTab> ADD_TAB_TOPIC = Topic.edge(AddTab.class);

    public record AddTab(long id, Path path, String text, boolean focus) {
    }

    /** Bring a tab that is already open to the front, and ring it so the eye finds it. */
    public static final Topic<FrontTab> FRONT_TAB_TOPIC = Topic.edge(FrontTab.class);

    public record FrontTab(long id, boolean focus) {
    }

    /**
     * Close these tabs; the editor has asked whatever had to be asked. One message for a whole closing, so closing a
     * hundred tabs is one delivery, not a hundred waiting in the view's mailbox.
     */
    public static final Topic<CloseTabs> CLOSE_TABS_TOPIC = Topic.edge(CloseTabs.class);

    public record CloseTabs(List<Long> tabs) {
        public CloseTabs {
            tabs = List.copyOf(tabs);
        }
    }

    /**
     * What a tab's header says: its file's name, with a bullet while it is unsaved. State, one per tab: only what a
     * tab says now matters, so the view is handed the last title per tab in a tick and never a backlog of them.
     */
    public static final Topic<Retitle> RETITLE_TOPIC = Topic.state(Retitle.class, Retitle::id);

    public record Retitle(long id, String title) {
    }

    /** The front tab's title, for the title bar and the status line; empty when nothing is open. */
    public static final Topic<Caption> CAPTION_TOPIC = Topic.edge(Caption.class);

    public record Caption(String file) {
    }

    /** Say something on the status line. {@code alert}: something was refused or failed, so draw the eye to it. */
    public static final Topic<Status> STATUS_TOPIC = Topic.edge(Status.class);

    public record Status(String message, boolean alert) {
    }

    /**
     * Send the text of each of these tabs back as a {@link Save}: the editor is saving them before closing or
     * quitting. One message however many are unsaved.
     */
    public static final Topic<Flush> FLUSH_TOPIC = Topic.edge(Flush.class);

    public record Flush(List<Long> tabs) {
        public Flush {
            tabs = List.copyOf(tabs);
        }
    }

    /** The write a {@link Save} asked for did not land, so the tab is unsaved whatever its history says. */
    public static final Topic<SaveFailed> SAVE_FAILED_TOPIC = Topic.edge(SaveFailed.class);

    public record SaveFailed(long id) {
    }
}
