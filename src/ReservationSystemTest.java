import org.junit.*;
import java.io.*;
import java.util.ArrayList;

/**
 * CS 18000 - Team Project
 * Reservation System Test
 * Interface and class test cases
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 9 November 2025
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

    private void receiveInput(String input) {
        ByteArrayInputStream inContent = new ByteArrayInputStream(input.getBytes());
        System.setIn(inContent);
    }

    private String getOutput() {
        return outContent.toString().trim();
    }

    // =============== RegistrationException Tests ===============

    @Test
    public void testRegistrationExceptionClassStructure() {
        Assert.assertTrue("Should extend Exception",
                Exception.class.isAssignableFrom(RegistrationException.class));
    }

    @Test
    public void testRegistrationExceptionMessage() {
        RegistrationException ex = new RegistrationException("Invalid Username!");
        Assert.assertEquals("Invalid Username!", ex.getMessage());
    }

    // =============== SeatReservation Constructor Tests ===============

    @Test
    public void testDefaultConstructorInitializesSeats() {
        SeatReservation sr = new SeatReservation();
        Assert.assertEquals("Should initialize 100 seats", 100, sr.seats.size());
    }

    @Test
    public void testParameterizedConstructorStoresSeats() {
        ArrayList<Integer> customSeats = new ArrayList<>();
        for (int i = 1; i <= 5; i++) customSeats.add(i);
        SeatReservation sr = new SeatReservation(customSeats);
        Assert.assertEquals(customSeats, sr.seats);
    }

    // =============== ReservationSystem Functional Tests ===============

    @Test
    public void testCreateUserAddsToFile() throws Exception {
        File usersFile = new File("src/Users.txt");
        ReservationSystem system = new SeatReservation();

        // backup file
        String original = new String(java.nio.file.Files.readAllBytes(usersFile.toPath()));

        try {
            system.createUser(usersFile, "JUnitUser", "password123", false);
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

            Assert.assertTrue("New user should be added to file", found);

        } finally {
            // restore original file content
            PrintWriter pw = new PrintWriter(new FileWriter(usersFile, false));
            pw.print(original);
            pw.close();
        }
    }

    @Test
    public void testInvalidPasswordThrowsException() {
        ReservationSystem system = new SeatReservation();
        Assert.assertFalse("Short password should be invalid", system.isValidPassword("12345"));
    }

    @Test
    public void testDuplicateUsernameThrowsRegistrationException() throws Exception {
        ReservationSystem system = new SeatReservation();
        File usersFile = new File("src/Users.txt");

        try {
            system.createUser(usersFile, "Aditya", "newpassword", false);
            Assert.fail("Expected RegistrationException for duplicate username");
        } catch (RegistrationException e) {
            Assert.assertTrue(e.getMessage().contains("User already exists"));
        }
    }

    @Test
    public void testLogInValidUser() {
        ReservationSystem system = new SeatReservation();
        File usersFile = new File("src/Users.txt");

        boolean result = system.logIn(usersFile, "Aditya", "123456789");
        Assert.assertTrue("Valid user should log in successfully", result);
    }

    @Test
    public void testLogInInvalidUser() {
        ReservationSystem system = new SeatReservation();
        File usersFile = new File("src/Users.txt");

        boolean result = system.logIn(usersFile, "FakeUser", "wrongpassword");
        Assert.assertFalse("Invalid login should fail", result);
    }

    // =============== Integration Test ===============

    @Test(timeout = 2000)
    public void testSeatReservationSignUpFlow() {
        String simulatedInput = "2\nTestUser\nTestPass123\n0\n-1\n";
        receiveInput(simulatedInput);
        SeatReservation.main(new String[0]);
        String output = getOutput();

        Assert.assertTrue("Should display sign up success message", 
            output.contains("Signed Up successfully!") || output.contains("Welcome"));
    }
}
