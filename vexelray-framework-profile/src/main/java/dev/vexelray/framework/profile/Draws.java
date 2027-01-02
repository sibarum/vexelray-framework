package dev.vexelray.framework.profile;

import dev.vexelray.runtime.model.Generator;
import dev.vexelray.runtime.processor.BodyCheck;
import dev.vexelray.runtime.processor.Shareable;
import dev.vexelray.runtime.spi.Check;

import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.ElementFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * A view's asked half, {@code @Draw} (T7.6): its shape checked, its body read by the frame's rules, and its registration
 * written after the view is built (framework migration plan D8, D9). The old processor's {@code Declarations.draw},
 * {@code StepCheck}'s asked-half subject and {@code Generator}'s {@code Views.draw} line, through the SPI alone.
 *
 * <p>One per compilation: what its check finds is what its {@link #after} writes, so the profile holds one and the
 * check forgets what an earlier compilation found.
 */
final class Draws implements Check {

    static final String VIEW = "dev.vexelray.runtime.api.View";
    static final String FRAME_TYPE = "dev.vexelray.gui.core.Frame";
    static final String DRAWN = "dev.vexelray.gui.core.Drawn";

    /** A draw found: the view, its static method, the view's one field of its state, and the window it is in. */
    record Draw(String view, String method, String field, String window) {
    }

    static final BodyCheck.Frame FRAME = new BodyCheck.Frame("build it in the view's @Subscribe method and keep it in"
            + " the state", List.of(new BodyCheck.Refused(GuiProfile.NODE, "A node in an asked half is a handle, held"
            + " in the view's state so that it can be named, and what it shows changes only through the Drawn",
            "set it with out.offset(...), or change the node in a @Subscribe method")));

    private final List<Draw> found = new ArrayList<>();

    @Override
    public void check(Context context) {
        found.clear();
        TypeElement draw = context.env().getElementUtils().getTypeElement(GuiProfile.DRAW);
        if (draw == null) {
            return;
        }
        String app = appPackage(context);
        Set<TypeElement> views = new HashSet<>();
        for (Element e : context.round().getElementsAnnotatedWith(draw)) {
            if (e instanceof ExecutableElement m && views.add((TypeElement) m.getEnclosingElement())) {
                shape(context, (TypeElement) m.getEnclosingElement(), app);
            }
        }
        // By name: javac enters a round's classes afresh, so the elements a round gave are not the ones analyzed.
        BodyCheck.watch(context.env(), (type, bodies) -> {
            for (Draw d : List.copyOf(found)) {
                if (d.view().equals(type.getQualifiedName().toString())) {
                    for (ExecutableElement m : ElementFilter.methodsIn(type.getEnclosedElements())) {
                        // The one annotated: a view may have another method of its name, which no frame runs.
                        if (m.getSimpleName().contentEquals(d.method()) && annotated(m, GuiProfile.DRAW) != null) {
                            bodies.read(m, rules(type, m));
                        }
                    }
                }
            }
        });
    }

    /** Each draw found, handed its view's state on every frame by the tree of the window the view is in. */
    List<Generator.After> after() {
        List<Generator.After> out = new ArrayList<>();
        for (Draw d : found) {
            String tree = d.window().isEmpty() ? "host.gui()"
                    : GuiProfile.VIEWS + ".tree(host, " + GuiProfile.literal(d.window()) + ")";
            out.add(new Generator.After(d.view(), GuiProfile.VIEWS + ".draw(" + tree + ", (frame, out) -> " + d.view()
                    + "." + d.method() + "(" + Generator.After.FIELD + "." + d.field() + ", frame, out));"));
        }
        return out;
    }

    /**
     * On a {@code @View}, one per view, {@code static long draw(S state, Frame, Drawn)}, throwing nothing, with
     * {@code S} deeply immutable but for the nodes and handles it names, and held by exactly one of the view's instance
     * fields; kept when it is all of that.
     */
    private void shape(Context context, TypeElement view, String app) {
        List<ExecutableElement> draws = new ArrayList<>();
        for (ExecutableElement m : ElementFilter.methodsIn(view.getEnclosedElements())) {
            if (annotated(m, GuiProfile.DRAW) != null) {
                draws.add(m);
            }
        }
        ExecutableElement method = draws.get(0);
        String where = view.getSimpleName() + "." + method.getSimpleName() + "()";
        if (annotated(view, VIEW) == null) {
            context.error(method, "@Draw " + where + " is not on a @View. An asked half belongs to a view, which the GUI"
                    + " thread runs; a component decides on its lane and has nothing drawn to choose");
            return;
        }
        if (draws.size() > 1) {
            for (ExecutableElement m : draws) {
                context.error(m, "@Draw " + view.getSimpleName() + "." + m.getSimpleName() + "(): "
                        + view.getSimpleName() + " has more than one. A view has one asked half, which sets everything"
                        + " it shows that changes from frame to frame");
            }
            return;
        }
        boolean ok = true;
        if (!method.getModifiers().contains(Modifier.STATIC)) {
            context.error(method, "@Draw " + where + " is not static. An asked half reads the view's state and the"
                    + " frame and nothing else, so it has no view to read: make it static, taking the state as its"
                    + " first parameter");
            ok = false;
        }
        if (method.getReturnType().getKind() != TypeKind.LONG) {
            context.error(method, "@Draw " + where + " returns " + method.getReturnType() + ", and must return a long:"
                    + " when the view next needs asking, on the frame's clock, or Frame.NEVER once it is at rest");
            ok = false;
        }
        if (!method.getThrownTypes().isEmpty()) {
            context.error(method, "@Draw " + where + " declares " + method.getThrownTypes() + ". A frame has nowhere"
                    + " to send a checked exception; an asked half that can fail is doing work the told half should"
                    + " have done");
            ok = false;
        }
        List<? extends VariableElement> params = method.getParameters();
        if (params.size() != 3 || !named(params.get(1).asType(), FRAME_TYPE)
                || !named(params.get(2).asType(), DRAWN)) {
            context.error(method, "@Draw " + where + " must take (state, Frame, Drawn): the view's state, then"
                    + " vexelray-gui's " + FRAME_TYPE + " and " + DRAWN);
            return;
        }
        TypeMirror state = params.get(0).asType();
        Set<String> handles = new HashSet<>(GuiProfile.HANDLES);
        handles.add(GuiProfile.NODE);
        String why = Shareable.crossing(state, new Shareable.Trust(GuiProfile.PAINTS, handles));
        if (why != null) {
            context.error(method, "@Draw " + where + " takes its state as " + state + ", which is not deeply"
                    + " immutable: " + why + ". The view replaces its state with a new value and never changes it in"
                    + " place, so what one frame is asked with is what it was told: a record of primitives, strings,"
                    + " enums, lists of those and records of those, and the Nodes it shows, which it holds as handles");
            ok = false;
        }
        List<VariableElement> holders = new ArrayList<>();
        for (VariableElement f : ElementFilter.fieldsIn(view.getEnclosedElements())) {
            if (!f.getModifiers().contains(Modifier.STATIC)
                    && context.env().getTypeUtils().isSameType(f.asType(), state)) {
                holders.add(f);
            }
        }
        if (holders.size() != 1) {
            context.error(method, "@Draw " + where + " takes a " + state + ", and " + view.getSimpleName() + " has "
                    + holders.size() + " instance fields of that type. A view keeps its state in exactly one field,"
                    + " which its @Subscribe methods replace and the generated wiring hands to this method on every"
                    + " frame");
            return;
        }
        VariableElement field = holders.get(0);
        if (app != null && !app.equals(packageOf(view)) && (!method.getModifiers().contains(Modifier.PUBLIC)
                || !field.getModifiers().contains(Modifier.PUBLIC))) {
            context.error(method, "@Draw " + where + " or its state field " + field.getSimpleName() + " is not"
                    + " visible from " + app + ", where the generated wiring calls the one with the other. Make both"
                    + " public");
            ok = false;
        }
        if (ok) {
            found.add(new Draw(view.getQualifiedName().toString(), method.getSimpleName().toString(),
                    field.getSimpleName().toString(), window(view)));
        }
    }

    static BodyCheck.Rules rules(TypeElement view, ExecutableElement m) {
        return new BodyCheck.Rules("@Draw " + view.getSimpleName() + "." + m.getSimpleName() + "()",
                "An asked half reads only its state, the Frame and its Drawn, and allocates nothing, since it runs in"
                        + " every frame (vexelray-gui docs/plans/frame-contract.md, B)",
                "take it from the view's state",
                "an asked half makes no effects and never waits: do it in a @Subscribe method or a @Job, and keep what"
                        + " it found in the view's state",
                "send from a @Subscribe method", true, true, false, true, false, false, FRAME);
    }

    /** The view's {@code @InWindow} key, or empty for the main window. */
    private static String window(TypeElement view) {
        AnnotationMirror in = annotated(view, GuiProfile.IN_WINDOW);
        if (in == null) {
            return "";
        }
        for (Map.Entry<? extends ExecutableElement, ? extends AnnotationValue> v : in.getElementValues().entrySet()) {
            if (v.getKey().getSimpleName().contentEquals("value")) {
                return String.valueOf(v.getValue().getValue());
            }
        }
        return "";
    }

    /** The package of this compilation's {@code @VexelApp}, where the wiring is written; null when there is none. */
    private static String appPackage(Context context) {
        TypeElement entry = context.env().getElementUtils().getTypeElement(GuiProfile.ENTRY);
        if (entry == null) {
            return null;
        }
        for (Element e : context.round().getElementsAnnotatedWith(entry)) {
            return packageOf(e);
        }
        return null;
    }

    private static String packageOf(Element e) {
        Element at = e;
        while (at.getKind() != ElementKind.PACKAGE) {
            at = at.getEnclosingElement();
        }
        return ((PackageElement) at).getQualifiedName().toString();
    }

    static AnnotationMirror annotated(Element e, String annotation) {
        for (AnnotationMirror m : e.getAnnotationMirrors()) {
            if (((TypeElement) m.getAnnotationType().asElement()).getQualifiedName().contentEquals(annotation)) {
                return m;
            }
        }
        return null;
    }

    private static boolean named(TypeMirror type, String qualified) {
        return type instanceof DeclaredType d && d.asElement() instanceof TypeElement t
                && t.getQualifiedName().contentEquals(qualified);
    }
}
