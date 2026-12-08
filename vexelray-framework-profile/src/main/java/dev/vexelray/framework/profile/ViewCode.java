package dev.vexelray.framework.profile;

import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.ImportTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MemberReferenceTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.NewClassTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.TreePath;
import com.sun.source.util.TreePathScanner;
import com.sun.source.util.Trees;
import dev.vexelray.runtime.processor.BodyCheck;
import dev.vexelray.runtime.spi.Check;

import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Set;

/**
 * The GUI's rules on code a view runs, read from javac's trees once each class is analyzed, through the runtime's body
 * reader (framework migration plan D9): the old processor's {@code StepCheck} GUI subjects, {@code SpiBoundary} and
 * {@code TechniqueCalls}, which clean-slate §2.2 gave the GUI profile.
 *
 * <ul>
 *   <li><b>A view's delivery</b>, a {@code @Subscribe} method of a {@code @View}, runs on the GUI thread, in the frame,
 *       and never blocks (T5.8, T7.4). The runtime reads a component's; a view's is the GUI's.</li>
 *   <li><b>A view's handler</b>, a function handed to {@code Gui}, which takes one only where it runs it on the GUI
 *       thread as the caller ({@code hear}, {@code mailbox}, {@code batch}), is read as a view's delivery.</li>
 *   <li><b>A display function</b> (T7.2): handed to a method or constructor of the widget library
 *       ({@code dev.vexelray.gui.widget}, not its {@code spi}), or whose own type is one of its functional interfaces
 *       ({@code Face}) wherever it is handed. Presentation: no effects, no sends, no state another thread can see.</li>
 *   <li><b>A technique is declared, never called</b> (T7.6): {@code realize}, {@code record} and {@code close} on a
 *       {@code RenderTechnique} are the host's, except from inside a technique, which records its parts.</li>
 *   <li><b>A view names nothing in {@code dev.vexelray.gui.core.spi}</b>, the widget libraries' seam (Rasterware
 *       FN-34): what it registered there would run on the GUI thread with none of these checks.</li>
 * </ul>
 *
 * A function held in a variable and handed on later, or handed to any other library, is not read: where and when it
 * runs is not something the source says.
 */
final class ViewCode implements Check {

    static final String GUI = "dev.vexelray.gui.core.Gui";
    static final String WIDGETS = "dev.vexelray.gui.widget";
    static final String WIDGET_SEAMS = "dev.vexelray.gui.widget.spi";
    static final String SPI = "dev.vexelray.gui.core.spi";
    static final String TECHNIQUE = "dev.vexelray.engine.RenderTechnique";
    static final String SUBSCRIBE = "dev.vexelray.runtime.api.Subscribe";
    static final String BEFORE_FRAME = "dev.vexelray.framework.api.BeforeFrame";

    /** What only the host that runs a technique calls: its lifecycle. */
    private static final Set<String> HOSTS = Set.of("realize", "record", "close");

    /** The fix for a send in a display function, which sends nothing. */
    private static final String SILENT = "send from a delivery; a control in a row is described, nodes.button, and"
            + " the widget announces its press";

    @Override
    public void check(Context context) {
        TypeElement beforeFrame = context.env().getElementUtils().getTypeElement(BEFORE_FRAME);
        if (beforeFrame != null) {
            for (Element e : context.round().getElementsAnnotatedWith(beforeFrame)) {
                context.error(e, "@BeforeFrame " + e.getEnclosingElement().getSimpleName() + "." + e.getSimpleName()
                        + ": no application code runs on the main thread (T7.1), and a frame hook is exactly that. Work"
                        + " done over time belongs to a @Component that hears a Timer's beat; what changes on screen"
                        + " every frame is a view's, told by messages, or a widget's motion (vexelray-gui's Tween); and"
                        + " a picture paced by the display is the frame contract's (vexelray-gui"
                        + " docs/plans/frame-contract.md)");
            }
        }
        Types types = context.env().getTypeUtils();
        TypeElement t = context.env().getElementUtils().getTypeElement(TECHNIQUE);
        TypeMirror technique = t == null ? null : types.erasure(t.asType());
        BodyCheck.watch(context.env(), (type, bodies) -> read(type, bodies, types, technique));
    }

    static BodyCheck.Rules delivery(String name) {
        return new BodyCheck.Rules(name,
                "A view's delivery runs on the GUI thread, in the frame, and never blocks, sleeps or waits"
                        + " (docs/threading.md T5.8, T7.4)",
                "keep it in the view's state",
                "send the request a @Job hears (docs/components.md section 10), or a @Source's or a @Destination's if"
                        + " it reads or writes for as long as it is connected (sections 11 and 12), and show what the"
                        + " reply says when it arrives",
                "", false, false, true, false, false, true, null);
    }

    static BodyCheck.Rules display(String name) {
        return new BodyCheck.Rules(name,
                "A display function is presentation: it takes the item and returns a description, on the GUI thread,"
                        + " whenever the widget asks (docs/threading.md T7.2)",
                "take it from the item, or keep it in the view's state",
                "a display function makes no effects and never waits: do it in a @Job, and hand the widget what it"
                        + " found in the item",
                SILENT, false, true, false, true, true, true, null);
    }

    private static void read(TypeElement type, BodyCheck.Bodies bodies, Types types, TypeMirror technique) {
        Trees trees = bodies.trees();
        TreePath path = trees.getPath(type);
        if (path == null) {
            return;
        }
        CompilationUnitTree unit = path.getCompilationUnit();
        if (Draws.annotated(type, Draws.VIEW) != null) {
            for (ImportTree i : unit.getImports()) {
                if (inSpi(i.getQualifiedIdentifier().toString())) {
                    seam(trees, type, i, unit);
                }
            }
        }
        new TreePathScanner<Void, Void>() {
            /** The classes this tree is inside: whether each is a view, and whether it is a technique. */
            private final Deque<TypeElement> classes = new ArrayDeque<>();

            @Override
            public Void visitClass(ClassTree tree, Void unused) {
                if (!(trees.getElement(getCurrentPath()) instanceof TypeElement te)) {
                    return super.visitClass(tree, unused);
                }
                classes.push(te);
                try {
                    return super.visitClass(tree, unused);
                } finally {
                    classes.pop();
                }
            }

            private boolean inView() {
                return !classes.isEmpty() && Draws.annotated(classes.peek(), Draws.VIEW) != null;
            }

            private boolean inTechnique() {
                for (TypeElement c : classes) {
                    if (technique != null && types.isSubtype(types.erasure(c.asType()), technique)) {
                        return true;
                    }
                }
                return false;
            }

            @Override
            public Void visitMethod(MethodTree tree, Void unused) {
                if (tree.getBody() != null && inView() && trees.getElement(getCurrentPath()) instanceof ExecutableElement m
                        && Draws.annotated(m, SUBSCRIBE) != null) {
                    bodies.read(m, delivery("@Subscribe " + classes.peek().getSimpleName() + "."
                            + m.getSimpleName()));
                }
                return super.visitMethod(tree, unused);
            }

            @Override
            public Void visitMemberSelect(MemberSelectTree select, Void unused) {
                if (inView() && inSpi(select.toString())) {
                    seam(trees, classes.peek(), select, unit);
                    return null;   // its own prefix is the package again: once is enough
                }
                return super.visitMemberSelect(select, unused);
            }

            @Override
            public Void visitMethodInvocation(MethodInvocationTree call, Void unused) {
                if (technique != null && !inTechnique()
                        && trees.getElement(getCurrentPath()) instanceof ExecutableElement method
                        && HOSTS.contains(method.getSimpleName().toString())
                        && method.getEnclosingElement() instanceof TypeElement owner
                        && types.isSubtype(types.erasure(owner.asType()), technique)) {
                    trees.printMessage(Diagnostic.Kind.ERROR, type.getSimpleName() + " calls " + owner.getSimpleName()
                            + "." + method.getSimpleName() + "(), which only the host that runs a technique calls: on"
                            + " the thread that records frames, inside a frame. Hand the"
                            + " technique to a TechniqueView (Node.image(view)), tell it its numbers through the view's"
                            + " Params from the @Draw (Drawn.param), and bind what it reads (TechniqueView.bind); the"
                            + " host realises, records and closes it (threading.md T7.6)", call, unit);
                }
                return super.visitMethodInvocation(call, unused);
            }

            @Override
            public Void visitLambdaExpression(LambdaExpressionTree lambda, Void unused) {
                BodyCheck.Rules handed = handed(trees, getCurrentPath());
                if (handed != null) {
                    bodies.read(new TreePath(getCurrentPath(), lambda.getBody()), handed);
                }
                return super.visitLambdaExpression(lambda, unused);
            }

            @Override
            public Void visitMemberReference(MemberReferenceTree ref, Void unused) {
                BodyCheck.Rules handed = handed(trees, getCurrentPath());
                if (handed != null && trees.getElement(getCurrentPath()) instanceof ExecutableElement target) {
                    bodies.read(target, handed);
                }
                return super.visitMemberReference(ref, unused);
            }
        }.scan(path, null);
    }

    /** What a function at {@code at} is read as, or null for one this does not read. */
    private static BodyCheck.Rules handed(Trees trees, TreePath at) {
        TreePath up = at.getParentPath();
        Tree parent = up.getLeaf();
        List<? extends ExpressionTree> arguments = parent instanceof MethodInvocationTree call ? call.getArguments()
                : parent instanceof NewClassTree create ? create.getArguments() : List.of();
        if (arguments.contains(at.getLeaf()) && trees.getElement(up) instanceof ExecutableElement m
                && m.getEnclosingElement() instanceof TypeElement owner) {
            String receiver = m.getKind() == ElementKind.CONSTRUCTOR ? "new " + owner.getSimpleName()
                    : owner.getSimpleName() + "." + m.getSimpleName();
            if (owner.getQualifiedName().contentEquals(GUI)) {
                return delivery("the handler handed to " + receiver + " in " + where(trees, at));
            }
            if (widget(owner)) {
                return display("the display function handed to " + receiver + " in " + where(trees, at));
            }
        }
        if (trees.getTypeMirror(at) instanceof DeclaredType d && d.asElement() instanceof TypeElement function
                && widget(function)) {
            return display("the " + function.getSimpleName() + " in " + where(trees, at));
        }
        return null;
    }

    /** The method, constructor or class whose code {@code at} is in, as an author would look for it. */
    private static String where(Trees trees, TreePath at) {
        for (TreePath p = at; p != null; p = p.getParentPath()) {
            if (p.getLeaf() instanceof MethodTree && trees.getElement(p) instanceof ExecutableElement m) {
                return m.getKind() == ElementKind.CONSTRUCTOR ? m.getEnclosingElement().getSimpleName() + "'s constructor"
                        : m.getEnclosingElement().getSimpleName() + "." + m.getSimpleName();
            }
            if (p.getLeaf() instanceof ClassTree && trees.getElement(p) instanceof TypeElement t) {
                return t.getSimpleName().toString();
            }
        }
        return "?";
    }

    /** Whether {@code type} is the widget library's, and not its seam. */
    private static boolean widget(TypeElement type) {
        String name = type.getQualifiedName().toString();
        return (name.startsWith(WIDGETS + ".")) && !name.startsWith(WIDGET_SEAMS + ".");
    }

    private static boolean inSpi(String name) {
        return name.equals(SPI) || name.startsWith(SPI + ".");
    }

    private static void seam(Trees trees, Element view, Tree where, CompilationUnitTree unit) {
        trees.printMessage(Diagnostic.Kind.ERROR, "@View " + view.getSimpleName() + " names " + SPI + ", the widget"
                + " libraries' seam, which an application does not reach: what it registers there runs on the GUI thread"
                + " with none of the checks a view's code has. A view moves its nodes in its @Draw, hears its widgets"
                + " with @Subscribe, and sets them through their own API (vexelray-gui's docs/reference/seams.md, If you"
                + " want to...)", where, unit);
    }
}
