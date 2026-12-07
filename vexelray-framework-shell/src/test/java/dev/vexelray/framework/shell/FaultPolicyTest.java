package dev.vexelray.framework.shell;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import sibarum.atchung.Atchung;
import sibarum.atchung.Fatal;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertNotSame;

/**
 * An application runs on a fault policy the framework chose, not on the one it would otherwise inherit.
 *
 * <p>{@code Atchung.onFatal} is process-wide and its contract is <i>"call it once, at the application
 * edge"</i>. Nothing on this stack called it, so the answer to <i>what does this application do when the bus
 * cannot continue honestly</i> was {@code Fatal.HALT} by inheritance — which happens to be the right answer
 * and was nobody's decision, and those are two different things. See the runtime's
 * {@code Faults} for the decision itself, including why it is still a halt, and its {@code FaultsTest} for what the
 * sentence says.
 *
 * <p><b>The policy cannot be run from a test, by construction.</b> It does not return: it halts the JVM, which
 * would take this suite with it. So what is asserted here is that the framework installed one.
 */
final class FaultPolicyTest {

    private static final AppInfo DEMO = new AppInfo("demo", "Demo", 800, 600);

    /**
     * Put the process back on the default.
     *
     * <p>Not tidiness: this policy is global to the JVM and halts it, so a test that left the framework's one
     * installed would hand every later test in this fork a live {@code Runtime.halt}. Atchung's own javadoc
     * sanctions exactly this — a test that needs to observe a fault installs its own policy and restores it.
     */
    @AfterEach
    void restoreTheDefault() {
        Atchung.onFatal(null);
    }

    @Test
    void anApplicationNeverRunsOnTheInheritedDefault(@TempDir Path home) {
        System.setProperty(DEMO.name() + ".home", home.toString());
        assertSameDefaultAsAFreshProcess();

        Shell shell = VexelApplication.tree(new Bare(), new String[0]);
        try {
            assertNotSame(Fatal.HALT, Atchung.fatal(),
                    "starting an application left the process on the policy it inherited, so the framework's "
                            + "answer to a bus fault is whatever atchung's happens to be");
        } finally {
            shell.disposer().close();
        }
    }

    /** The precondition the first test rests on: nothing before it has moved the process off the default. */
    private static void assertSameDefaultAsAFreshProcess() {
        Atchung.onFatal(null);
    }

    /** A wiring that says who it is and builds nothing. */
    private static final class Bare extends Wiring {

        @Override
        public AppInfo app() {
            return DEMO;
        }
    }
}
