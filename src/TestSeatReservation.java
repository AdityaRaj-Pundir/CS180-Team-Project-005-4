import org.junit.Test;
import static org.junit.Assert.*;
import java.io.*;
import java.util.*;

/**
 * CS 18000 - Team Project
 * Test Seat Reservation 
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 23 November 2025
 */

public class TestSeatReservation {

    private File usersFile = new File("src/Users_TEST.txt");
    private File seatsFile = new File("src/Seats_TEST.txt");

    private void resetFiles() throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(usersFile, false))) {
            pw.println("Username,Password,Admin,Balance");
            pw.println("user1,password123,false,100.0");
            pw.println("admin1,adminpass,true,100.0");
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(seatsFile, false))) {
            pw.println("SeatNumber,Price,Reserved,Open,User");
            for (int i = 1; i <= 10; i++) {
                pw.printf("%d,20.0,false,true,None\n", i);
            }
        }
    }

    @Test
    public void testConstructor() {
        SeatReservation sr = new SeatReservation();
        assertEquals(100, sr.seats.size());
    }

    @Test
    public void testCreateUserValid() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        boolean ok = sr.createUser(usersFile, "newUser", "abcdefgh", false);
        assertTrue(ok);
        assertTrue(sr.hasUser(usersFile, "newUser"));
    }

    @Test(expected = RegistrationException.class)
    public void testCreateUserDuplicate() throws RegistrationException, IOException {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        sr.createUser(usersFile, "admin1", "adminpass", true);
    }

    @Test
    public void testLoginSuccess() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        assertTrue(sr.logIn(usersFile, "user1", "password123"));
    }

    @Test
    public void testLoginFailure() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        assertFalse(sr.logIn(usersFile, "user1", "wrong"));
    }

    @Test
    public void testIsReservedFalseInitially() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        assertFalse(sr.isReserved(seatsFile, 1));
    }

    @Test
    public void testSetReserved() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        sr.setReserved(seatsFile, usersFile, 3, true, "user1");
        assertTrue(sr.isReserved(seatsFile, 3));
        assertEquals("user1", sr.getBooking(seatsFile, 3));
    }

    @Test
    public void testCancelReservation() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        sr.setReserved(seatsFile, usersFile, 5, true, "user1");
        sr.setReserved(seatsFile, usersFile, 5, false, "user1");
        assertFalse(sr.isReserved(seatsFile, 5));
        assertEquals("None", sr.getBooking(seatsFile, 5));
    }

    @Test
    public void testGetReservedSeats() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        sr.setReserved(seatsFile, usersFile, 1, true, "user1");
        sr.setReserved(seatsFile, usersFile, 2, true, "user1");
        ArrayList<Integer> list = sr.getReserved(seatsFile, "user1");
        assertEquals(2, list.size());
        assertTrue(list.contains(1));
        assertTrue(list.contains(2));
    }

    @Test
    public void testSetPrice() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        sr.setPrice(seatsFile, 2, 55.0);
        assertEquals(55.0, sr.getPrice(seatsFile, 2), 0.001);
    }

    @Test
    public void testSetOpen() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        sr.setOpen(seatsFile, 4, false);
        assertFalse(sr.isOpen(seatsFile, 4));
    }

    @Test
    public void testDeleteUser() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        sr.deleteUser(usersFile, "user1", "password123");
        assertFalse(sr.hasUser(usersFile, "user1"));
    }

    @Test
    public void testPersistence() throws Exception {
        resetFiles();
        SeatReservation sr = new SeatReservation();
        sr.createUser(usersFile, "persist", "abcdefgh", false);
        SeatReservation sr2 = new SeatReservation();
        assertTrue(sr2.hasUser(usersFile, "persist"));
    }
}
