import org.junit.Test;
import static org.junit.Assert.*;

/**
 * CS 18000 - Team Project
 * Client Test
 * Checks to see if Client is constructed properly
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 23 November 2025
 */

public class TestClient {

    @Test
    public void testClientImplementsRunnable() {
        Client c = new Client();
        assertTrue(c instanceof Runnable);
    }

    @Test
    public void testClientConstructor() {
        Client c = new Client();
        assertNotNull(c);
        assertNotNull(c.logInButton);
        assertNotNull(c.signUpButton);
        assertNotNull(c.logOutButton);
        assertNotNull(c.reserveButton);
        assertNotNull(c.unbookButton);
        assertNotNull(c.deleteButton);
        assertNotNull(c.setPricesButton);
        assertNotNull(c.accountInfoButton);
        assertNotNull(c.changeLayoutButton);
        assertNotNull(c.message);
        assertNotNull(c.usernameField);
        assertNotNull(c.passwordField);
        assertNotNull(c.functionContainer);
        assertNotNull(c.changeDayButton);
    }
}