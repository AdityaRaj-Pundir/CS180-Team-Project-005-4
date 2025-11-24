import org.junit.*;
import java.io.*;
import java.util.ArrayList;

/**
 * CS 18000 - Team Project
 * Reservation System Test
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 23 November 2025
 */


public class ReservationSystemTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final InputStream originalIn = System.in;

    @Before
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @After
    public void restoreStreams() {
        System.setOut(originalOut);
        System.setIn(originalIn);
    }

    private String getOutput() {
        return outContent.toString().trim();
    }

    @Test
    public void testRegistrationExceptionClassStructure() {
        Assert.assertTrue(Exception.class.isAssignableFrom(RegistrationException.class));
    }

    @Test
    public void testRegistrationExceptionMessage() {
        RegistrationException ex = new RegistrationException("Invalid Username!");
        Assert.assertEquals("Invalid Username!", ex.getMessage());
    }

    @Test
    public void testDefaultConstructorInitializesSeats() {
        SeatReservation sr = new SeatReservation();
        Assert.assertEquals(100, sr.seats.size());
    }

    @Test
    public void testParameterizedConstructorStoresSeats() {
        ArrayList<Integer> custom = new ArrayList<>();
        for (int i = 1; i <= 5; i++) custom.add(i);
        SeatReservation sr = new SeatReservation(custom);
        Assert.assertEquals(custom, sr.seats);
    }

    @Test
    public void testCreateUserAddsToFile() throws Exception {
        File usersFile = new File("src/Users.txt");
        ReservationSystem rs = new SeatReservation();

        String original = new String(java.nio.file.Files.readAllBytes(usersFile.toPath()));

        try {
            rs.createUser(usersFile, "JUnitUser", "password123", false);
            boolean found = false;

            try (BufferedReader br = new BufferedReader(new FileReader(usersFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.contains("JUnitUser,password123,false")) {
                        found = true;
                        break;
                    }
                }
            }

            Assert.assertTrue(found);
        } finally {
            PrintWriter pw = new PrintWriter(new FileWriter(usersFile, false));
            pw.print(original);
            pw.close();
        }
    }

    @Test
    public void testInvalidPassword() {
        ReservationSystem rs = new SeatReservation();
        Assert.assertFalse(rs.isValidPassword("123"));
    }

    @Test
    public void testDuplicateUsernameThrowsException() throws Exception {
        ReservationSystem rs = new SeatReservation();
        File usersFile = new File("src/Users.txt");

        try {
            rs.createUser(usersFile, "Aditya", "abc12345", false);
            Assert.fail();
        } catch (RegistrationException e) {
            Assert.assertTrue(e.getMessage().contains("User already exists"));
        }
    }

    @Test
    public void testLogInValidUser() {
        ReservationSystem rs = new SeatReservation();
        File usersFile = new File("src/Users.txt");
        Assert.assertTrue(rs.logIn(usersFile, "Aditya", "123456789"));
    }

    @Test
    public void testLogInInvalidUser() {
        ReservationSystem rs = new SeatReservation();
        File usersFile = new File("src/Users.txt");
        Assert.assertFalse(rs.logIn(usersFile, "Fake", "wrong"));
    }

    @Test(timeout = 2000)
    public void testSeatReservationSignUpFlow() throws Exception {
        File usersFile = new File("src/Users.txt");
        ReservationSystem rs = new SeatReservation();

        String original = new String(java.nio.file.Files.readAllBytes(usersFile.toPath()));

        try {
            boolean ok = rs.createUser(usersFile, "JUnitSignUp", "abcdefgh", false);
            Assert.assertTrue(ok);
            Assert.assertTrue(rs.logIn(usersFile, "JUnitSignUp", "abcdefgh"));
        } finally {
            PrintWriter pw = new PrintWriter(new FileWriter(usersFile, false));
            pw.print(original);
            pw.close();
        }
    }
}
