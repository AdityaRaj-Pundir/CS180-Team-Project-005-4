import org.junit.Test;
import static org.junit.Assert.*;
import java.io.*;
import java.util.*;

/**
 * CS 18000 - Team Project
 * Test Server
 * Tests to ensure that Server communicates with the database properly
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 23 November 2025
 */

public class TestServer {

    private File usersFile = new File("src/TestDatabase/Users_TEST.txt");
    private File seatsFile = new File("src/TestDatabase/Seats_TEST.txt");
    private File layoutFile = new File("src/TestDatabase/Layout_TEST.txt");

    private void resetFiles() throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(usersFile, false))) {
            pw.println("Username,Password,Admin,Balance");
            pw.println("user1,password123,false,100.0");
            pw.println("admin1,adminpass,false,100.0");
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(seatsFile, false))) {
            pw.println("SeatNumber,Price,Reserved,Open,User");
            for (int i = 1; i <= 10; i++) {
                pw.printf("%d,20.0,false,true,None\n", i);
            }
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(layoutFile, false))) {
            pw.println("10");
        }
    }

    @Test
    public void testCreateUserValid() throws Exception {
        resetFiles();
        Server sr = new Server();
        boolean ok = sr.createUser(usersFile, "newUser", "abcdefgh", false);
        assertTrue(ok);
        assertTrue(sr.hasUser(usersFile, "newUser"));
    }

    @Test(expected = RegistrationException.class)
    public void testCreateUserDuplicate() throws Exception {
        resetFiles();
        Server sr = new Server();
        sr.createUser(usersFile, "user1", "abcdefgh", false);
    }

    @Test
    public void testLoginSuccess() throws Exception {
        resetFiles();
        Server sr = new Server();
        assertTrue(sr.logIn(usersFile, "user1", "password123"));
    }

    @Test
    public void testLoginFailure() throws Exception {
        resetFiles();
        Server sr = new Server();
        assertFalse(sr.logIn(usersFile, "user1", "wrong"));
    }

    @Test
    public void testIsReservedFalseInitially() throws Exception {
        resetFiles();
        Server sr = new Server();
        assertFalse(sr.isReserved(seatsFile, 1));
    }

    @Test
    public void testSetReserved() throws Exception {
        resetFiles();
        Server sr = new Server();
        sr.setReserved(seatsFile, usersFile, 3, true, "user1");
        assertTrue(sr.isReserved(seatsFile, 3));
        assertEquals("user1", sr.getBooking(seatsFile, 3));
    }

    @Test
    public void testCancelReservation() throws Exception {
        resetFiles();
        Server sr = new Server();
        sr.setReserved(seatsFile, usersFile, 5, true, "user1");
        sr.setReserved(seatsFile, usersFile, 5, false, "user1");
        assertFalse(sr.isReserved(seatsFile, 5));
        assertEquals("None", sr.getBooking(seatsFile, 5));
    }

    @Test
    public void testGetReservedSeats() throws Exception {
        resetFiles();
        Server sr = new Server();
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
        Server sr = new Server();
        sr.setPrice(seatsFile, 2, 55.0);
        assertEquals(55.0, sr.getPrice(seatsFile, 2), 0.001);
    }

    @Test
    public void testSetOpen() throws Exception {
        resetFiles();
        Server sr = new Server();
        sr.setOpen(seatsFile, 4, false);
        assertFalse(sr.isOpen(seatsFile, 4));
    }

    @Test
    public void testDeleteUser() throws Exception {
        resetFiles();
        Server sr = new Server();
        sr.deleteUser(usersFile, "user1", "password123");
        assertFalse(sr.hasUser(usersFile, "user1"));
    }

    @Test
    public void testPersistence() throws Exception {
        resetFiles();
        Server sr = new Server();
        sr.createUser(usersFile, "persist", "abcdefgh", false);
        Server sr2 = new Server();
        assertTrue(sr2.hasUser(usersFile, "persist"));
    }

    @Test
    public void testChangeLayout() throws Exception {
        resetFiles();
        Server sr = new Server();
        sr.changeLayout(layoutFile, 12);
        assertEquals(12, sr.getColumns(layoutFile));
    }
}