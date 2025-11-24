import java.net.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

/**
 * CS 18000 - Team Project
 * Server
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 23 November 2025
 */

public class Server extends SeatReservation {
    public static void main(String[] args) {
        File seatsFile = new File("src/Seats.txt");
        File usersFile = new File("src/Users.txt");
        var server = new Server();

        try (var serverSocket = new ServerSocket(4242);
             var socket = serverSocket.accept();
             var writer = new PrintWriter(socket.getOutputStream());
             var reader = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            while (true) {

                boolean loggedIn = false;
                writer.flush();

                writer.println("Welcome to the Seat Reservation System!");
                writer.flush();

                String response = reader.readLine();
                int ch = Integer.parseInt(response);

                switch (ch) {
                    case JOptionPane.YES_OPTION:
                        writer.println("1");
                        writer.flush();

                        writer.println("Enter username:");
                        writer.flush();

                        String username = reader.readLine();
                        if (username.isEmpty()) continue;

                        writer.println("Enter password:");
                        writer.flush();

                        String password = reader.readLine();
                        if (password.isEmpty()) continue;

                        var userDatabase = new File("src/Users.txt");
                        if (!server.logIn(userDatabase, username, password)) {
                            writer.println("Invalid");
                            writer.flush();

                            writer.println("Invalid Username/Password Combination");
                            writer.flush();
                            continue;
                        }

                        server.currentUser = username;
                        writer.println("Successfully logged in!");
                        writer.flush();

                        writer.printf("Welcome back, %s!\n", server.currentUser);
                        writer.flush();

                        loggedIn = true;
                        break;
                    case JOptionPane.NO_OPTION:
                        writer.println("2");
                        writer.flush();

                        writer.println("Enter username:");
                        writer.flush();

                        String newUsername = reader.readLine();
                        if (newUsername.isEmpty()) continue;

                        writer.println("Enter password:");
                        writer.flush();

                        String newPassword = reader.readLine();
                        if (newPassword.isEmpty()) continue;

                        writer.println("Is this user an admin?");
                        writer.flush();
                        int adminPrivileges = Integer.parseInt(reader.readLine());

                        boolean isAdmin = adminPrivileges == JOptionPane.YES_OPTION;

                        var newUserDatabase = new File("src/Users.txt");
                        try {
                            server.createUser(newUserDatabase, newUsername, newPassword, isAdmin);
                        } catch (RegistrationException e) {
                            writer.println("Invalid");
                            writer.flush();

                            writer.println(e.getMessage());
                            writer.flush();
                            continue;
                        }

                        server.currentUser = newUsername;
                        writer.println("Signed Up successfully!");
                        writer.flush();

                        writer.printf("Welcome, %s!\n", server.currentUser);
                        writer.flush();

                        loggedIn = true;
                        break;
                    default:
                        writer.println("Invalid");
                        writer.flush();
                }

                if (loggedIn && !server.isAdmin(usersFile, server.currentUser)) {
                    while (loggedIn) {
                        writer.println("What do you want to do?");
                        writer.flush();

                        writer.println("4");
                        writer.flush();

                        writer.println("Reserve a Seat");
                        writer.flush();

                        writer.println("Unbook a Seat");
                        writer.flush();

                        writer.println("Delete Account");
                        writer.flush();

                        writer.println("Log Out");
                        writer.flush();

                        int nextChoice = Integer.parseInt(reader.readLine());

                        if (nextChoice == 4) {
                            loggedIn = false;
                        } else if (nextChoice == 1) {
                            writer.println("Which seat do you wish to reserve?");
                            writer.flush();

                            int seatNumber;
                            try {
                                seatNumber = Integer.parseInt(reader.readLine());
                            } catch (NumberFormatException e) {
                                continue;
                            }

                            if (server.isOpen(seatsFile, seatNumber)) {
                                if (!server.isReserved(seatsFile, seatNumber)) {
                                    boolean reserved = server.setReserved(
                                            seatsFile,
                                            usersFile,
                                            seatNumber,
                                            true,
                                            server.currentUser
                                    );

                                    if (reserved) {
                                        writer.println("Seat reserved successfully!");
                                        writer.flush();
                                    } else {
                                        writer.println("Invalid");
                                        writer.flush();

                                        writer.println("Insufficient Balance!");
                                        writer.flush();
                                    }
                                } else {
                                    writer.println("Invalid");
                                    writer.flush();

                                    writer.println("Sorry, that seat has already been reserved!");
                                    writer.flush();
                                }
                            } else {
                                writer.println("Invalid");
                                writer.flush();

                                writer.println("Sorry, this seat can not be booked at this time.");
                                writer.flush();
                            }
                        } else if (nextChoice == 2) {
                            ArrayList<Integer> userSeats = server.getReserved(seatsFile, server.currentUser);

                            if (userSeats.isEmpty()) {
                                writer.println("Invalid");
                                writer.flush();

                                writer.println("You haven't reserved any seats!");
                                writer.flush();
                                continue;
                            }

                            writer.println(userSeats.size());
                            writer.flush();

                            for (Integer seatNumber : userSeats) {
                                writer.println(seatNumber);
                                writer.flush();
                            }

                            writer.println("Which seat do you wish to unbook?");
                            writer.flush();

                            int seatNumber;
                            try {
                                seatNumber = Integer.parseInt(reader.readLine());
                            } catch (NumberFormatException e) {
                                continue;
                            }

                            server.setReserved(seatsFile, usersFile, seatNumber, false, server.currentUser);

                            writer.println("Seat unbooked successfully!");
                            writer.flush();

                        } else if (nextChoice == 3) {
                            writer.println("Enter password to confirm:");
                            writer.flush();

                            String password = reader.readLine();

                            if (password.equals("Cancel")) continue;

                            server.deleteUser(usersFile, server.currentUser, password);
                            if (!server.hasUser(usersFile, server.currentUser)) {
                                server.currentUser = "None";
                                loggedIn = false;

                                writer.println("Done");
                                writer.flush();
                                break;
                            } else {
                                writer.println("Invalid");
                                writer.flush();

                                writer.println("Unable to delete account! Please try again later!");
                                writer.flush();
                                continue;
                            }
                        }
                    }
                } else if (loggedIn && server.isAdmin(usersFile, server.currentUser)) {
                    while (loggedIn) {
                        writer.println("What do you want to do?");
                        writer.flush();

                        writer.println("6");
                        writer.flush();

                        writer.println("Reserve a Seat");
                        writer.flush();

                        writer.println("Unbook a Seat");
                        writer.flush();

                        writer.println("Delete Account");
                        writer.flush();

                        writer.println("Log Out");
                        writer.flush();

                        writer.println("See All Seat Bookings");
                        writer.flush();

                        writer.println("See All Users");
                        writer.flush();

                        int nextChoice = Integer.parseInt(reader.readLine());

                        if (nextChoice == 4) {
                            loggedIn = false;
                        } else if (nextChoice == 1) {
                            writer.println("Which seat do you wish to reserve?");
                            writer.flush();

                            int seatNumber;
                            try {
                                seatNumber = Integer.parseInt(reader.readLine());
                            } catch (NumberFormatException e) {
                                continue;
                            }

                            if (server.isOpen(seatsFile, seatNumber)) {
                                if (!server.isReserved(seatsFile, seatNumber)) {
                                    boolean reserved = server.setReserved(
                                            seatsFile,
                                            usersFile,
                                            seatNumber,
                                            true,
                                            server.currentUser
                                    );

                                    if (reserved) {
                                        writer.println("Seat reserved successfully!");
                                        writer.flush();
                                    } else {
                                        writer.println("Invalid");
                                        writer.flush();

                                        writer.println("Insufficient Balance!");
                                        writer.flush();
                                    }
                                } else {
                                    writer.println("Invalid");
                                    writer.flush();

                                    writer.println("Sorry, that seat has already been reserved!");
                                    writer.flush();
                                }
                            } else {
                                writer.println("Invalid");
                                writer.flush();

                                writer.println("Sorry, this seat can not be booked at this time.");
                                writer.flush();
                            }
                        } else if (nextChoice == 2) {
                            ArrayList<Integer> userSeats = server.getReserved(seatsFile, server.currentUser);

                            if (userSeats.isEmpty()) {
                                writer.println("Invalid");
                                writer.flush();

                                writer.println("You haven't reserved any seats!");
                                writer.flush();
                                continue;
                            }

                            writer.println(userSeats.size());
                            writer.flush();

                            for (Integer seatNumber : userSeats) {
                                writer.println(seatNumber);
                                writer.flush();
                            }

                            writer.println("Which seat do you wish to unbook?");
                            writer.flush();

                            int seatNumber;
                            try {
                                seatNumber = Integer.parseInt(reader.readLine());
                            } catch (NumberFormatException e) {
                                continue;
                            }

                            server.setReserved(seatsFile, usersFile, seatNumber, false, server.currentUser);

                            writer.println("Seat unbooked successfully!");
                            writer.flush();

                        } else if (nextChoice == 3) {
                            writer.println("Enter password to confirm:");
                            writer.flush();

                            String password = reader.readLine();

                            if (password.equals("Cancel")) continue;

                            server.deleteUser(usersFile, server.currentUser, password);

                            if (!server.hasUser(usersFile, server.currentUser)) {
                                server.currentUser = "None";
                                loggedIn = false;

                                writer.println("Done");
                                writer.flush();
                                break;
                            } else {
                                writer.println("Invalid");
                                writer.flush();

                                writer.println("Unable to delete account! Please try again later!");
                                writer.flush();
                                continue;
                            }
                        } else if (nextChoice == 5) {
                            server.printReservedSeats(seatsFile);
                        } else if (nextChoice == 6) {
                            server.printUsers(usersFile);
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}