package dev.vexelray.framework.profile;

import dev.vexelray.runtime.processor.RuntimeProcessor;
import dev.vexelray.runtime.testing.Compilation;
import dev.vexelray.runtime.testing.Compilation.Compiled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** The frame's rules are for the method that is {@code @Draw}, whatever else its view calls by the same name. */
final class DrawNameTest {

    @TempDir
    Path out;

    private Compiled compile(String drawn, String other) {
        return Compilation.of(GuiProfileTest.APP, GuiProfileTest.IMPORTS + """
                @View
                public final class Panel {
                    public record State(int n) {}
                    public State state = null;
                    private int[] kept;
                    public Panel(dev.vexelray.gui.core.Gui gui) {}
                    @Draw public static long draw(State state, dev.vexelray.gui.core.Frame frame,
                            dev.vexelray.gui.core.Drawn out) {
                        %s
                        return 0;
                    }
                    void draw() {
                        %s
                    }
                }
                """.formatted(drawn, other)).processors(new RuntimeProcessor()).in(out).run();
    }

    @Test
    void anotherMethodOfItsNameMayAllocate() {
        Compiled c = compile("", "kept = new int[4];");
        assertTrue(c.ok(), c.toString());
    }

    @Test
    void andTheDrawItselfStillMayNot() {
        assertFalse(compile("int[] a = new int[4];", "").ok());
    }
}
