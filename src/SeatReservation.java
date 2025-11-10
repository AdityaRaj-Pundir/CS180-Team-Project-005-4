package main.java;
import java.io.*;
import java.util.*;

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
        var seatReservation = new SeatReservation();

        synchronized (lock) {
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

                boolean isAdmin = adminPrivileges == 1; // Assuming user only enters 0 or 1 (since there are only limited buttons in GUI)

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

        while (loggedIn) {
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
                    seatReservation.setReserved(seatsFile, seatNumber, true, currentUser);
                } else {
                    System.out.println("Sorry, that seat has already been reserved!");
                }
            } else {
                System.out.println("Sorry, the booking timeslot for this seat is closed.");
            }

            int nextChoice;
            do {
                System.out.println("What next?\n1. Log Out\n2. Reserve another seat");
                nextChoice = scan.nextInt();
                scan.nextLine();

                if (nextChoice != 1 && nextChoice != 2) {
                    System.out.println("Invalid input!");
                }

            } while (nextChoice != 1 && nextChoice != 2);

            if (nextChoice == 1) {
                loggedIn = false;
            }
        }

        System.out.println("Thanks for using the Seat Reserver!");
    }
}