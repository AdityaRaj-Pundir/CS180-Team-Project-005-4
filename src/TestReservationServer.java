import org.junit.Test;
import static org.junit.Assert.*;
import java.lang.reflect.Method;

/**
 * CS 18000 - Team Project
 * Server Test
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 23 November 2025
 */

public class TestReservationServer {

    @Test
    public void testServerIsSubclassOfSeatReservation() {
        Server s = new Server();
        assertTrue(s instanceof SeatReservation);
    }

    @Test
    public void testServerImplementsReservationSystem() {
        Server s = new Server();
        assertTrue(s instanceof ReservationSystem);
    }

    @Test
    public void testServerHasMainMethod() throws Exception {
        Method m = Server.class.getMethod("main", String[].class);
        assertNotNull(m);
    }

    @Test
    public void testServerInitialState() {
        Server s = new Server();
        assertEquals("None", s.currentUser);
        assertEquals(100, s.seats.size());
    }
}
