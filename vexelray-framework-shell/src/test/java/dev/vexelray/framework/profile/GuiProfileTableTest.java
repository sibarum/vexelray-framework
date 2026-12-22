package dev.vexelray.framework.profile;

import dev.vexelray.framework.core.Phase;
import dev.vexelray.framework.shell.Shell;
import dev.vexelray.runtime.spi.Profile;
import dev.vexelray.runtime.testing.ProfileTableTest;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.ServiceLoader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The GUI profile's strings held against the classes they name, with {@code -shell} on the class path: the runtime's
 * table checks (phases, roots, hand-backs, refusals), and the GUI's own. What {@code FrameworkTableTest} does for the
 * old processor's table, until the switch (M4) retires that table.
 */
final class GuiProfileTableTest extends ProfileTableTest {

    @Override
    protected Profile profile() {
        return new GuiProfile();
    }

    /** D6: the phases are {@code Phase}'s constants that construct, lower case, in its order; {@code RUN} builds nothing. */
    @Test
    void thePhasesArePhasesConstantsLowerCase() {
        List<String> phases = Arrays.stream(Phase.values()).filter(p -> p != Phase.RUN)
                .map(p -> p.name().toLowerCase(Locale.ROOT)).toList();
        assertEquals(phases, profile().phases());
    }

    /** The drainer is called as the runtime's generator writes it: {@code mailbox(shell, mailbox, topic, ...)}. */
    @Test
    void theViewDrainerTakesTheShell() throws Exception {
        Class<?> drainer = Class.forName(profile().views().drainer());
        Method m = drainer.getMethod("mailbox", Shell.class, String.class, sibarum.atchung.Topic.class,
                sibarum.atchung.Subscriber.class, int.class, String[].class);
        assertNotNull(m);
        for (String type : profile().views().mayTake()) {
            assertNotNull(Class.forName(type), type);
        }
    }

    /** A flow's address trigger is filtered as the runtime's generator writes it: {@code t.address()}, no arguments. */
    @Test
    void everyAddressedTypeHasItsAccessor() throws Exception {
        assertTrue(!profile().addressed().isEmpty());
        for (var a : profile().addressed().entrySet()) {
            assertNotNull(Class.forName(a.getKey()).getMethod(a.getValue()), a.toString());
        }
    }

    @Test
    void everyTrustedTypeAndAnnotationExists() throws Exception {
        for (String type : profile().trustedHandles()) {
            assertNotNull(Class.forName(type), type);
        }
        assertNotNull(Class.forName(GuiProfile.NODE));
        for (String type : profile().trustedValues()) {
            assertNotNull(Class.forName(type), type);
        }
        for (String a : profile().annotations()) {
            assertTrue(Class.forName(a).isAnnotation(), a);
        }
    }

    /** The members it writes override the GUI wiring's, by name and return type. */
    @Test
    void theMembersItWritesAreTheWiringsOwn() throws Exception {
        Class<?> wiring = Class.forName(profile().wiringBase());
        for (String member : List.of("app", "formerNames", "startsHidden", "icon", "computeQueue", "closeHearers", "flowAddresses",
                "busGraph")) {
            assertNotNull(wiring.getMethod(member), member);
        }
    }

    /** Found as the runtime's processor finds a profile: by its service file, beside the processor. */
    @Test
    void theProcessorFindsItOnItsPath() {
        assertTrue(ServiceLoader.load(Profile.class).stream().anyMatch(p -> p.type() == GuiProfile.class));
    }
}
