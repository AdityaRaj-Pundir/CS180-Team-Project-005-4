import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.experimental.runners.Enclosed;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.RunWith;
import org.junit.runner.notification.Failure;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/**
 * CS 18000 - Team Project
 * Interface Tests
 * Test Cases for the Reservation System interface and Seat Reservation class
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 9 November 2025
 */

@RunWith(Enclosed.class)
public class InterfaceTests {
    private final PrintStream originalOutput = System.out;
    private final InputStream originalSysIn = System.in;

    @SuppressWarnings("FieldCanBeLocal")
    private static ByteArrayInputStream testIn;

    @SuppressWarnings("FieldCanBeLocal")
    private static ByteArrayOutputStream testOut;

    @Before
    public void outputStart() {
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
    }

    @After
    public void restoreInputAndOutput() {
        System.setIn(originalSysIn);
        System.setOut(originalOutput);
    }

    private static String getOutput() {
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));

        if (testOut != null) {
            return testOut.toString();
        }

        return "";
    }

    @SuppressWarnings("SameParameterValue")
    private static void receiveInput(String str) {
        testIn = new ByteArrayInputStream(str.getBytes());
        System.setIn(testIn);
    }

    public static void main(String[] args) {
        Result result = JUnitCore.runClasses(TestCase.class);
        if (result.wasSuccessful()) {
            System.out.println("Excellent - Test ran successfully");
        } else {
            for (Failure failure : result.getFailures()) {
                System.out.println(failure.toString());
            }
        }
    }

    public static class TestCase {

        private static final String INFILE = "input.txt";

        @Test(timeout = 1000)
        public void RegistrationExceptionDeclarationTest() {
            Class<?> clazz;
            int modifiers;
            Class<?> superclass;
            Class<?>[] superinterfaces;

            clazz = RegistrationException.class;

            modifiers = clazz.getModifiers();

            superclass = clazz.getSuperclass();

            superinterfaces = clazz.getInterfaces();

            Assert.assertTrue("Ensure that `RegistrationException` is `public`!",
                    Modifier.isPublic(modifiers));
            Assert.assertFalse("Ensure that `RegistrationException` is NOT `abstract`!",
                    Modifier.isAbstract(modifiers));
            Assert.assertEquals("Ensure that `RegistrationException` extends `Exception`!",
                    Exception.class, superclass);
            Assert.assertEquals("Ensure that `RegistrationException` implements no interfaces!",
                    0, superinterfaces.length);
        }

        @Test(timeout = 1000)
        public void SeatReservationClassDeclarationTest() {
            Class<?> clazz;
            int modifiers;
            Class<?> superclass;
            Class<?>[] superinterfaces;

            clazz = SeatReservation.class;

            modifiers = clazz.getModifiers();

            superclass = clazz.getSuperclass();

            superinterfaces = clazz.getInterfaces();

            Assert.assertTrue("Ensure that `SeatReservation` is `public`!",
                    Modifier.isPublic(modifiers));
            Assert.assertFalse("Ensure that `SeatReservation` is NOT `abstract`!",
                    Modifier.isAbstract(modifiers));
            Assert.assertEquals("Ensure that `SeatReservation` extends `Object`!",
                    Object.class, superclass);
            Assert.assertEquals("Ensure that `SeatReservation` implements two interfaces!",
                    2, superinterfaces.length);
        }

        @Test
        public void testSeatReservationConstructorExists() {
            try {
                // Get the class object
                Class<?> clazz = SeatReservation.class;

                // Get the constructor with the specific argument type
                Constructor<?> constructor = clazz.getConstructor(ArrayList.class);
                Constructor<?> defaultConstructor = clazz.getConstructor();

                // Additional checks can be added here if needed
            } catch (NoSuchMethodException e) {
                Assert.fail("Make sure you have correctly implemented the constructor!");
            }
        }

        @Test(timeout = 1000)
        public void runTestNonExistingUser() {


            String input = "1\nBlahaj\n123456789";

            String expectedDatabaseOutput = "Username,Password,Admin\nAditya,123456789,false";
            receiveInput(input);
            SeatReservation.main(new String[0]);

            String actualDatabaseOutput = "";

            try (BufferedReader reader = new BufferedReader(new FileReader("src/Users.txt"))) {
                String in = "";
                while ((in = reader.readLine()) != null) {
                    actualDatabaseOutput += in + "\n";
                }
            } catch (IOException a) {
                Assert.fail("An IO exception was encountered while reading Users.txt");
            } catch (Exception e) {
                Assert.fail("An unknown exception was encountered while reading Users.txt");
            }

            Assert.assertEquals("Make sure output file is being written to correctly",
                    expectedDatabaseOutput.trim(), actualDatabaseOutput.trim());
        }
    }
}

