import java.net.*;
import java.io.*;
import java.util.*;
import javax.swing.*;
import java.awt.*;

/**
 * CS 18000 - Team Project
 * Client
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 23 November 2025
 */

public class Client implements Runnable {
    public static void main(String[] args) {
        Client client = new Client();
        Thread newThread = new Thread(client);

        newThread.start();
    }

    public void run() {
        try (var socket = new Socket("localhost", 4242);
             var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             var writer = new PrintWriter(socket.getOutputStream())) {

            writer.flush();
            boolean loggedIn = false;

            while (!loggedIn) {
                String prompt = reader.readLine();
                String[] options = {"Log In", "Sign Up"};
                int response = JOptionPane.showOptionDialog(
                        null,
                        prompt,
                        "Client",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        options,
                        options[0]
                );

                writer.println(response);
                writer.flush();

                String path = reader.readLine();
                switch (path) {
                    case "1":
                        String usernamePrompt = reader.readLine();
                        String username = JOptionPane.showInputDialog(
                                null,
                                usernamePrompt,
                                "Client",
                                JOptionPane.QUESTION_MESSAGE
                        );

                        if (username == null || username.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Invalid Input!",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            writer.println("");
                            writer.flush();
                            continue;
                        }

                        writer.println(username);
                        writer.flush();

                        String passwordPrompt = reader.readLine();

                        String password = JOptionPane.showInputDialog(
                                null,
                                passwordPrompt,
                                "Client",
                                JOptionPane.QUESTION_MESSAGE
                        );

                        if (password == null || password.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Invalid Input!",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            writer.println("");
                            writer.flush();
                            continue;
                        }

                        writer.println(password);
                        writer.flush();

                        String next = reader.readLine();
                        if (next.equals("Invalid")) {
                            String message = reader.readLine();
                            throw new RegistrationException(message);
                        } else {
                            String title = reader.readLine();

                            JOptionPane.showMessageDialog(
                                    null,
                                    next,
                                    title,
                                    JOptionPane.INFORMATION_MESSAGE
                            );

                            loggedIn = true;
                        }

                        break;
                    case "2":
                        String newUsernamePrompt = reader.readLine();
                        String newUsername = JOptionPane.showInputDialog(
                                null,
                                newUsernamePrompt,
                                "Client",
                                JOptionPane.QUESTION_MESSAGE
                        );

                        if (newUsername == null || newUsername.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Invalid Input!",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            break;
                        }

                        writer.println(newUsername);
                        writer.flush();

                        String newPasswordPrompt = reader.readLine();
                        String newPassword = JOptionPane.showInputDialog(
                                null,
                                newPasswordPrompt,
                                "Client",
                                JOptionPane.QUESTION_MESSAGE
                        );

                        if (newPassword == null || newPassword.isEmpty()) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Invalid Input!",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            writer.println("");
                            writer.flush();
                            continue;
                        }

                        writer.println(newPassword);
                        writer.flush();

                        String adminPrompt = reader.readLine();
                        int admin = JOptionPane.showConfirmDialog(
                                null,
                                adminPrompt,
                                "Client",
                                JOptionPane.YES_NO_OPTION
                        );

                        writer.println(admin);
                        writer.flush();

                        String invalid = reader.readLine();
                        if (invalid.equals("Invalid")) {
                            String message = reader.readLine();
                            throw new RegistrationException(message);
                        } else {
                            String title = reader.readLine();
                            JOptionPane.showMessageDialog(
                                    null,
                                    invalid,
                                    title,
                                    JOptionPane.INFORMATION_MESSAGE
                            );
                        }

                        writer.println("");
                        writer.flush();
                        continue;
                    default:
                        JOptionPane.showMessageDialog(
                                null,
                                "Invalid Input!",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                }
            }

            while (loggedIn) {
                String prompt = reader.readLine();
                int numberOfOptions = Integer.parseInt(reader.readLine());

                var listOfOptions = new ArrayList<String>();
                for (int i = 0; i < numberOfOptions; i++) {
                    listOfOptions.add(reader.readLine());
                }

                Object[] optionsArray = listOfOptions.toArray();

                String choice = (String) JOptionPane.showInputDialog(
                        null,
                        prompt,
                        "Client",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        optionsArray,
                        optionsArray[0]
                );

                if (choice == null) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    continue;
                }

                switch (choice) {
                    case "Reserve a Seat":
                        writer.println("1");
                        writer.flush();

                        prompt = reader.readLine();

                        Integer[] seatNumbers = new Integer[100];
                        int value = 1;
                        for (int i = 0; i < 100; i++) {
                            seatNumbers[i++] = value++;
                        }

                        Integer seatNumber = (Integer) JOptionPane.showInputDialog(
                                null,
                                prompt,
                                "Client",
                                JOptionPane.QUESTION_MESSAGE,
                                null,
                                seatNumbers,
                                seatNumbers[0]
                        );

                        if (seatNumber == null) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Cancelled reserving seats",
                                    "Cancelled",
                                    JOptionPane.INFORMATION_MESSAGE
                            );

                            writer.println("Cancelled");
                            writer.flush();
                            continue;
                        }

                        writer.println(seatNumber);
                        writer.flush();

                        String result = reader.readLine();
                        if (result.equals("Invalid")) {
                            String message = reader.readLine();
                            JOptionPane.showMessageDialog(
                                    null,
                                    message,
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        } else {
                            JOptionPane.showMessageDialog(
                                    null,
                                    result,
                                    "Client",
                                    JOptionPane.INFORMATION_MESSAGE
                            );
                        }

                        break;
                    case "Unbook a Seat":
                        writer.println("2");
                        writer.flush();

                        String next = reader.readLine();
                        if (next.equals("Invalid")) {
                            String message = reader.readLine();
                            JOptionPane.showMessageDialog(
                                    null,
                                    message,
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        } else {
                            int size = Integer.parseInt(next);
                            var optionsList = new ArrayList<String>();

                            for (int i = 0; i < size; i++) {
                                optionsList.add(reader.readLine());
                            }

                            Object[] seatsArray = optionsList.toArray();
                            prompt = reader.readLine();

                            String unbook = (String) JOptionPane.showInputDialog(
                                    null,
                                    prompt,
                                    "Client",
                                    JOptionPane.QUESTION_MESSAGE,
                                    null,
                                    seatsArray,
                                    seatsArray[0]
                            );

                            if (unbook == null) {
                                JOptionPane.showMessageDialog(
                                        null,
                                        "Cancelled unbooking seats",
                                        "Cancelled",
                                        JOptionPane.INFORMATION_MESSAGE
                                );

                                writer.println("Cancelled");
                                writer.flush();
                                continue;
                            }

                            writer.println(unbook);
                            writer.flush();

                            next = reader.readLine();
                            JOptionPane.showMessageDialog(
                                    null,
                                    next,
                                    "Client",
                                    JOptionPane.INFORMATION_MESSAGE
                            );
                        }

                        break;
                    case "Delete Account":
                        writer.println("3");
                        writer.flush();

                        prompt = reader.readLine();

                        String password = JOptionPane.showInputDialog(
                                null,
                                prompt,
                                "Client",
                                JOptionPane.QUESTION_MESSAGE
                        );

                        System.out.println(password);

                        if (password == null) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Cancelled deleting account!",
                                    "Error",
                                    JOptionPane.INFORMATION_MESSAGE
                            );

                            writer.println("Cancel");
                            writer.flush();
                            continue;
                        }

                        writer.println(password);
                        writer.flush();

                        String output = reader.readLine();
                        System.out.println(output);
                        if (output.equals("Done")) {
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Deleted account successfully!",
                                    "Client",
                                    JOptionPane.INFORMATION_MESSAGE
                            );

                            loggedIn = false;
                        } else {
                            String message = reader.readLine();
                            System.out.println(message);
                            JOptionPane.showMessageDialog(
                                    null,
                                    message,
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );

                            continue;
                        }

                        break;
                    case "See All Seat Bookings":
                        writer.println("5");
                        writer.flush();
                        break;
                    case "See All Users":
                        writer.println("6");
                        writer.flush();
                        break;
                    case "Log Out":
                        loggedIn = false;
                        break;
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        JOptionPane.showMessageDialog(
                null,
                "Thanks for using the Seat Reservation system!",
                "Client",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
