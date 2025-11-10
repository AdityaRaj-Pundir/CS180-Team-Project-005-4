package main.java;
import java.io.*;
import java.util.*;

/**
 * CS 18000 - Team Project
 * Seat Reservation
 * Implementation of the Reservation System interface for reserving Cinema seats
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 9 November 2025
 */

public class SeatReservation implements ReservationSystem, Runnable {
    public ArrayList<Integer> seats;
    public String currentUser;

    public SeatReservation(ArrayList<Integer> seats) {
        this.seats = seats;
        currentUser = "None";
    }

    public SeatReservation() {
        seats = new ArrayList<Integer>();
        currentUser = "None";

        // Default seats
        for (int i = 1; i <= 100; i++) {
            seats.add(i);
        }
    }

    public static void main(String[] args) {
        var seatReservation = new SeatReservation();
        Thread mainThread = new Thread(seatReservation);

        mainThread.start();
    }

    public void run() {
        File seatsFile = new File("src/Seats.txt");
        File usersFile = new File("src/Users.txt");
        var seatReservation = new SeatReservation();

        synchronized (SEATS_LOCK) {
            String fileContents = "";
            try (var bfr = new BufferedReader(new FileReader(seatsFile))) {
                String line = bfr.readLine();
                while (line != null) {
                    fileContents += line;
                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }

            if (fileContents.equals("SeatNumber,Price,Reserved,Open,User")) {
                ReservationSystem.mapSeats(seatsFile, this.seats);
            }
        }

        // To be replaced by GUI input later
        var scan = new Scanner(System.in);
        System.out.println("Log In (1)/Sign Up(2)?"); // I'll make this a dialog or something
        int ch = scan.nextInt(); // This will be a button return value when the GUI is figured out
        scan.nextLine();

        boolean loggedIn = false;

        switch (ch) {
            case 1:
                System.out.println("Enter username:");
                String username = scan.nextLine();
                System.out.println("Enter password:");
                String password = scan.nextLine();
                var userDatabase = new File("src/Users.txt");
                if (!seatReservation.logIn(userDatabase, username, password)) {
                    System.out.println("Invalid Username/Password Combination");
                    return;
                }

                currentUser = username;
                System.out.println("Successfully logged in!");
                System.out.printf("Welcome back, %s!\n", currentUser);
                loggedIn = true;
                break;
            case 2:
                System.out.println("Enter username:");
                String newUsername = scan.nextLine();
                System.out.println("Enter password:");
                String newPassword = scan.nextLine();
                System.out.println("Is this user an admin? (1/0)");
                int adminPrivileges = scan.nextInt();
                scan.nextLine();

                // Assuming user only enters 0 or 1 (since there are only limited buttons in GUI)
                boolean isAdmin = adminPrivileges == 1;

                var newUserDatabase = new File("src/Users.txt");
                try {
                    createUser(newUserDatabase, newUsername, newPassword, isAdmin);
                } catch (RegistrationException e) {
                    System.out.println(e.getMessage());
                    return;
                }

                currentUser = newUsername;
                System.out.println("Signed Up successfully!");
                System.out.printf("Welcome, %s!\n", currentUser);

                loggedIn = true;
                break;
            default:
                System.out.println("Invalid Input!");
        }

        if (loggedIn && !isAdmin(usersFile, currentUser)) {
            while (loggedIn) {
                int nextChoice;
                do {
                    System.out.println("What next?" +
                            "\n1. Log Out" +
                            "\n2. Reserve a seat" +
                            "\n3. Unbook a seat" +
                            "\n4. Delete account");
                    nextChoice = scan.nextInt();
                    scan.nextLine();
                    int length = String.valueOf(nextChoice).length();

                    // Later we'll have GUIs with button return values, so we probably don't have to validate input
                    if (nextChoice != 1
                        && nextChoice != 2
                        && nextChoice != 3
                        && nextChoice != 4) {
                        System.out.println("Invalid input!");
                    }

                } while (nextChoice != 1
                        && nextChoice != 2
                        && nextChoice != 3
                        && nextChoice != 4);

                if (nextChoice == 1) {
                    loggedIn = false;
                } else if (nextChoice == 2) {
                    System.out.println("Enter seat number you wish to reserve (1-100) [Enter -1 to cancel]:");
                    int seatNumber = scan.nextInt();
                    scan.nextLine();

                    if (seatNumber == -1) {
                        currentUser = "None";
                        loggedIn = false;
                        break;
                    }

                    if (isOpen(seatsFile, seatNumber)) {
                        if (!isReserved(seatsFile, seatNumber)) {
                            seatReservation.setReserved(seatsFile, usersFile, seatNumber, true, currentUser);
                        } else {
                            System.out.println("Sorry, that seat has already been reserved!");
                        }
                    } else {
                        System.out.println("Sorry, the booking timeslot for this seat is closed.");
                    }
                } else if (nextChoice == 3) {
                    ArrayList<Integer> userSeats = getReserved(seatsFile, currentUser);
                    System.out.println("Enter seat number you wish to unbook (1-100) [Enter -1 to cancel]:");
                    int seatNumber = scan.nextInt();
                    scan.nextLine();

                    if (!userSeats.contains(seatNumber)) {
                        System.out.println("You haven't reserved that seat!");
                    } else {
                        setReserved(seatsFile, usersFile, seatNumber, false, currentUser);
                    }
                } else if (nextChoice == 4) {
                    System.out.println("Enter password to confirm:");
                    String password = scan.nextLine();

                    deleteUser(usersFile, currentUser, password);
                    if (!hasUser(usersFile, currentUser)) {
                        currentUser = "None";
                        loggedIn = false;
                        break;
                    }
                }
            }
        } else if (loggedIn && isAdmin(usersFile, currentUser)) {
            while (loggedIn) {
                int nextChoice;
                do {
                    System.out.println("What do you want to do?" +
                            "\n1. Log Out" +
                            "\n2. Reserve a seat" +
                            "\n3. Unbook a seat" +
                            "\n4. See all seat bookings" +
                            "\n5. See all users" +
                            "\n6. Delete account");
                    nextChoice = scan.nextInt();
                    scan.nextLine();

                    // Later we'll have GUIs with button return values, so we probably don't have to validate input
                    if (nextChoice != 1
                        && nextChoice != 2
                        && nextChoice != 3
                        && nextChoice != 4
                        && nextChoice != 5
                        && nextChoice != 6) {
                        System.out.println("Invalid input!");
                    }

                } while (nextChoice != 1
                        && nextChoice != 2
                        && nextChoice != 3
                        && nextChoice != 4
                        && nextChoice != 5
                        && nextChoice != 6);

                if (nextChoice == 1) {
                    loggedIn = false;
                } else if (nextChoice == 2) {
                    System.out.println("Enter seat number you wish to reserve (1-100) [Enter -1 to cancel]:");
                    int seatNumber = scan.nextInt();
                    scan.nextLine();

                    if (seatNumber == -1) {
                        currentUser = "None";
                        loggedIn = false;
                        break;
                    }

                    if (isOpen(seatsFile, seatNumber)) {
                        if (!isReserved(seatsFile, seatNumber)) {
                            seatReservation.setReserved(seatsFile, usersFile, seatNumber, true, currentUser);
                        } else {
                            System.out.println("Sorry, that seat has already been reserved!");
                        }
                    } else {
                        System.out.println("Sorry, the booking timeslot for this seat is closed.");
                    }
                } else if (nextChoice == 3) {
                    ArrayList<Integer> userSeats = getReserved(seatsFile, currentUser);
                    System.out.println("Enter seat number you wish to unbook (1-100) [Enter -1 to cancel]:");
                    int seatNumber = scan.nextInt();
                    scan.nextLine();

                    if (!userSeats.contains(seatNumber)) {
                        System.out.println("You haven't reserved that seat!");
                    } else {
                        setReserved(seatsFile, usersFile, seatNumber, false, currentUser);
                    }
                } else if (nextChoice == 4) {
                    printReservedSeats(seatsFile);
                } else if (nextChoice == 5) {
                    printUsers(usersFile);
                } else if (nextChoice == 6) {
                    System.out.println("Enter password to confirm:");
                    String password = scan.nextLine();

                    deleteUser(usersFile, currentUser, password);
                    if (!hasUser(usersFile, currentUser)) {
                        currentUser = "None";
                        loggedIn = false;
                        break;
                    }
                }
            }
        }

        System.out.println("Thanks for using the Seat Reserver!");
    }
}