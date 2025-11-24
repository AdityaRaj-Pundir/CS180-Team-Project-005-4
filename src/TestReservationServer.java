import org.junit.Test;
import static org.junit.Assert.*;
import java.io.*;

public class TestReservationServer {

    @Test
    public void testServerConstructor() {
        // TODO: Change constructor based  implementation
        // Example:
        // ReservationServer server = new ReservationServer(5555, new SeatReservation());
        // assertNotNull(server);
    }

    @Test
    public void testServerImplementsInterface() {
        // TODO: When server is pushed, ensure:
        // assertTrue(server instanceof ReservationServerInterface);
    }

    @Test
    public void testServerHasSeatReservationAttached() {
        // TODO: After code is pushed, test that server stores the backend reference correctly
        // Example:
        // SeatReservation sr = new SeatReservation();
        // ReservationServer server = new ReservationServer(5555, sr);
        // assertEquals(sr, server.getReservationSystem());
    }

    @Test
    public void testServerNonIOHelperMethods() {
        // TODO: Sample Methods like:
        // handleRequest(), parseMessage(), buildResponse()
        // Add tests here when code is pushed.
    }
}
