import org.junit.Test;
import static org.junit.Assert.*;

/**
 * CS 18000 - Team Project
 * Client Test
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 23 November 2025
 */

public class TestReservationClient {

    @Test
    public void testClientImplementsRunnable() {
        Client c = new Client();
        assertTrue(c instanceof Runnable);
    }

    @Test
    public void testClientConstructor() {
        Client c = new Client();
        assertNotNull(c);
    }
}
