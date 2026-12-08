package dev.vexelray.framework.profile;

import dev.vexelray.runtime.spi.Check;

import javax.annotation.processing.Filer;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import javax.tools.FileObject;
import javax.tools.StandardLocation;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * {@code @VexelApp(icon = ...)}: the mark is an {@code .ico} or a {@code .png}, and it is there; and it is registered for
 * native-image beside the wiring, with what the shell and the icon plugin put beside it. The old processor's
 * {@code Declarations.icon} and {@code Generator.nativeResource}, as the profile's javac half (a {@link Check}), since
 * both need javac's file manager and the model has no word for a resource.
 */
final class Icon implements Check {

    /**
     * GraalVM reads every {@code META-INF/native-image/<dir>/<dir>/reachability-metadata.json} on the class path; a
     * directory of the framework's own, keyed by the wiring, meets no application's metadata and no other wiring's.
     */
    static final String METADATA_DIR = "META-INF/native-image/dev.vexelray.framework.generated/";

    @Override
    public void check(Context context) {
        TypeElement annotation = context.env().getElementUtils().getTypeElement(GuiProfile.ENTRY);
        if (annotation == null) {
            return;
        }
        for (Element e : context.round().getElementsAnnotatedWith(annotation)) {
            if (e instanceof TypeElement app) {
                check(context, app);
            }
        }
    }

    private static void check(Context context, TypeElement app) {
        String icon = icon(app);
        if (icon.isEmpty()) {
            return;
        }
        String simple = app.getSimpleName().toString();
        String lower = icon.toLowerCase(Locale.ROOT);
        if (!lower.endsWith(".ico") && !lower.endsWith(".png")) {
            context.error(app, "@VexelApp " + simple + " names \"" + icon + "\" as its icon, and an icon is an .ico or"
                    + " a .png: the two forms the framework decodes without AWT. Prefer the .ico the executable links,"
                    + " so the window and the .exe wear the same file");
            return;
        }
        String path = path(app, icon);
        Filer filer = context.env().getFiler();
        if (!found(filer, StandardLocation.CLASS_OUTPUT, path) && !found(filer, StandardLocation.CLASS_PATH, path)) {
            context.error(app, "@VexelApp " + simple + " names \"" + icon + "\" as its icon, and there is no resource "
                    + path + " on the class output or the class path. The name is resolved as Class.getResource"
                    + " resolves one: relative to " + simple + "'s package, or absolute with a leading /. A file in"
                    + " src/main/resources/" + path + " is one it finds");
            return;
        }
        String wiring = app.getQualifiedName() + "Wiring";
        String file = METADATA_DIR + wiring + "/reachability-metadata.json";
        try (Writer out = filer.createResource(StandardLocation.CLASS_OUTPUT, "", file, app).openWriter()) {
            out.write(metadata(globs(path)));
        } catch (IOException ex) {
            context.error(app, "could not write " + file + ": " + ex.getMessage());
        }
    }

    /**
     * The mark and what is looked for beside it: its window and background variants ({@code pix-window.ico},
     * {@code pix-background.ico}), which the shell is not obliged to find, and what the icon plugin's pair goal makes
     * from the same drawing ({@code pix.sdgb}, {@code pix.pair}, {@code pix-104.vxpx} and so on). A glob that matches
     * nothing registers nothing.
     */
    static List<String> globs(String path) {
        int dot = path.lastIndexOf('.');
        if (dot <= path.lastIndexOf('/') + 1) {
            return List.of(path);
        }
        String stem = path.substring(0, dot);
        String ext = path.substring(dot);
        return List.of(path, stem + "-window" + ext, stem + "-background" + ext, stem + ".sdgb", stem + ".pair",
                stem + "-*.vxpx");
    }

    static String metadata(List<String> globs) {
        StringBuilder out = new StringBuilder();
        for (String g : globs) {
            out.append(out.isEmpty() ? "" : ",\n").append("    {\n      \"glob\": ")
                    .append(GuiProfile.literal(g)).append("\n    }");
        }
        return "{\n  \"resources\": [\n" + out + "\n  ]\n}\n";
    }

    /** The class path path of a resource named as {@code Class.getResource} names one, from {@code app}'s class. */
    static String path(TypeElement app, String name) {
        if (name.startsWith("/")) {
            return name.substring(1);
        }
        Element pkg = app.getEnclosingElement();
        while (pkg.getKind() != ElementKind.PACKAGE) {
            pkg = pkg.getEnclosingElement();
        }
        String qualified = ((PackageElement) pkg).getQualifiedName().toString();
        return qualified.isEmpty() ? name : qualified.replace('.', '/') + "/" + name;
    }

    private static String icon(TypeElement app) {
        for (AnnotationMirror m : app.getAnnotationMirrors()) {
            if (((TypeElement) m.getAnnotationType().asElement()).getQualifiedName().contentEquals(GuiProfile.ENTRY)) {
                for (Map.Entry<? extends ExecutableElement, ? extends AnnotationValue> v
                        : m.getElementValues().entrySet()) {
                    if (v.getKey().getSimpleName().contentEquals("icon")) {
                        return String.valueOf(v.getValue().getValue());
                    }
                }
            }
        }
        return "";
    }

    private static boolean found(Filer filer, StandardLocation where, String path) {
        try {
            FileObject f = filer.getResource(where, "", path);
            try (InputStream in = f.openInputStream()) {
                return in != null;
            }
        } catch (IOException | IllegalArgumentException | IllegalStateException e) {
            return false;
        }
    }
}
