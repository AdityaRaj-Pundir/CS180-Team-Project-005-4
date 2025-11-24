import java.io.*;
import java.util.*;

/**
 * CS 18000 - Team Project
 * Reservation System
 * Interface for reservation systems that has default implementations of helper methods for reserving seats
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 9 November 2025
 */

public interface ReservationSystem {
    Object SEATS_LOCK = new Object();
    Object USERS_LOCK = new Object();

    // Checking if a seat is already reserved
    default boolean isReserved(File file, int seatNumber) {
        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Read heading (SeatNumber,Price,Reserved,Open,User)
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        int seat = Integer.parseInt(data[0]);
                        boolean open = Boolean.parseBoolean(data[2]);
                        if (seatNumber == seat) {
                            return open;
                        }
                    }

                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return false;
    }

    // Get the username of the person that booked this seat
    default String getBooking(File file, int seatNumber) {
        // Accessing shared resources (file)
        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Read heading (SeatNumber,Price,Reserved,Open,User)
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        int seat = Integer.parseInt(data[0]);
                        String username = data[4];
                        if (seatNumber == seat) {
                            return username;
                        }
                    }

                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return "";
    }

    // Get the price of a seat
    default double getPrice(File file, int seatNumber) {
        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Read heading (SeatNumber,Price,Reserved,Open,User)
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        int seat = Integer.parseInt(data[0]);
                        double price = Double.parseDouble(data[1]);
                        if (seatNumber == seat) {
                            return price;
                        }
                    }

                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return -1;
    }

    // Check if booking timeslot for a seat is open
    default boolean isOpen(File file, int seatNumber) {
        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Read heading (SeatNumber,Price,Reserved,Open,User)
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        int seat = Integer.parseInt(data[0]);
                        boolean open = Boolean.parseBoolean(data[3]);
                        if (seatNumber == seat) {
                            return open;
                        }
                    }

                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return false;
    }

    // Check if user is admin
    default boolean isAdmin(File file, String username) {
        synchronized (USERS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Read heading (Username,Password,Admin)
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        String user = data[0];
                        boolean isAdmin = Boolean.parseBoolean(data[2]);
                        if (user.equalsIgnoreCase(username)) {
                            return isAdmin;
                        }
                    }

                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return false;
    }

    // Map Seats
    static void mapSeats(File file, ArrayList<Integer> seats) {
        try (var pw = new PrintWriter(new FileWriter(file, true))) {
            for (int seatNumber : seats) {
                pw.printf("%d,20.0,false,true,None\n", seatNumber);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    default void printReservedSeats(File file) {
        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Header
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");

                        if (Boolean.parseBoolean(data[2])) {
                            System.out.println("\nSeats");
                            System.out.println("------------------------");
                            System.out.printf("Seat Number: %s\n", data[0]);
                            System.out.printf("Price: %s\n", data[1]);
                            System.out.printf("Reserved: %s\n", data[2]);
                            System.out.printf("Open: %s\n", data[3]);
                            System.out.printf("Reserved By: %s\n", data[4]);
                        }
                    }

                    line = bfr.readLine();
                }

                System.out.println("------------------------");
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    default void printSeats(File file) {
        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Header
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        System.out.println("\nSeats");
                        System.out.println("------------------------");
                        System.out.printf("Seat Number: %s\n", data[0]);
                        System.out.printf("Price: %s\n", data[1]);
                        System.out.printf("Reserved: %s\n", data[2]);
                        System.out.printf("Open: %s\n", data[3]);
                        System.out.printf("Reserved By: %s\n", data[4]);
                    }

                    line = bfr.readLine();
                }

                System.out.println("------------------------");
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    default void printUsers(File file) {
        synchronized (USERS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Header
                String line = bfr.readLine();
                int rowNum = 0;
                System.out.println("\nUsers");
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        System.out.println("------------------------");
                        System.out.printf("Username: %s\n", data[0]);
                        System.out.printf("Admin: %s\n", data[2]);
                        System.out.printf("Balance: %s\n", data[3]);
                    }

                    line = bfr.readLine();
                }

                System.out.println("------------------------");
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Set reserved/unreserved for a seat number
    default boolean setReserved(File seatsFile, File usersFile, int seatNumber, boolean reserved, String username) {
        var lines = new ArrayList<String>();
        var users = new ArrayList<String>();

        if (!reserved) {
            username = "None";
        }

        double balance = 0.0;
        synchronized (USERS_LOCK) {
            if (!username.equals("None")) {
                try (var bfr = new BufferedReader(new FileReader(usersFile))) {
                    String line = bfr.readLine();
                    int rowNum = 0;
                    while (line != null) {
                        if (rowNum++ != 0) {
                            String[] data = line.split(",");
                            if (username.equalsIgnoreCase(data[0])) {
                                balance = Double.parseDouble(data[3]);
                            }
                        }

                        line = bfr.readLine();
                    }
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(seatsFile))) {
                // Get header (SeatNumber,Price,Reserved,Open,User)
                // Adding to new ArrayList so we can rewrite the rest of the data
                String line = bfr.readLine();
                while (line != null) {
                    lines.add(line);
                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        synchronized (USERS_LOCK) {
            if (!username.equals("None")) {
                try (var bfr = new BufferedReader(new FileReader(usersFile))) {
                    // Get header (SeatNumber,Price,Reserved,Open,User)
                    // Adding to new ArrayList so we can rewrite the rest of the data
                    String line = bfr.readLine();
                    while (line != null) {
                        users.add(line);
                        line = bfr.readLine();
                    }
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        }


        boolean bought = false;
        synchronized (SEATS_LOCK) {
            // Overwriting
            double spent = 0.0;
            try (var pw = new PrintWriter(new FileWriter(seatsFile, false))) {
                int rowNum = 0;
                for (String line : lines) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        if (Integer.parseInt(data[0]) == seatNumber) {
                            spent = Double.parseDouble(data[1]);
                            if (!username.equals("None") && spent > balance) {
                                System.out.println("Insufficient balance!");
                                bought = false;
                                pw.println(line);
                                continue;
                            }

                            balance -= spent;
                            pw.printf("%s,%s,%s,%s,%s\n", data[0], data[1], reserved, data[3], username);
                            bought = true;
                        } else {
                            pw.println(line);
                        }
                    } else {
                        pw.println(line);
                    }
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        synchronized (USERS_LOCK) {
            if (!username.equals("None")) {
                try (var pw = new PrintWriter(new FileWriter(usersFile, false))) {
                    int rowNum = 0;
                    for (String user : users) {
                        if (rowNum++ != 0) {
                            String[] data = user.split(",");
                            if (username.equalsIgnoreCase(data[0])) {
                                pw.printf("%s,%s,%s,%.1f\n", data[0], data[1], data[2], balance);
                            } else {
                                pw.println(user);
                            }
                        } else {
                            pw.println(user);
                        }
                    }
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        return bought;
    }

    default ArrayList<Integer> getReserved(File file, String username) {
        var seatNumbers = new ArrayList<Integer>();
        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Header
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        if (data[4].equalsIgnoreCase(username)) seatNumbers.add(Integer.parseInt(data[0]));
                    }

                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return seatNumbers;
    }

    // Set the booking timeslot for a seat open/closed
    default void setOpen(File file, int seatNumber, boolean open) {
        var lines = new ArrayList<String>();
        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Get header (SeatNumber,Price,Reserved,Open,User)
                // Adding to new ArrayList so we can rewrite the rest of the data
                String line = bfr.readLine();
                while (line != null) {
                    lines.add(line);
                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }

            // Overwriting
            try (var pw = new PrintWriter(new FileWriter(file, false))) {
                int rowNum = 0;
                for (String line : lines) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        if (Integer.parseInt(data[0]) == seatNumber) {
                            pw.printf("%s,%s,%s,%s,%s\n", data[0], data[1], data[2], open, data[4]);
                        } else {
                            pw.println(line);
                        }
                    } else {
                        pw.println(line);
                    }
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Set the price of a seat
    default void setPrice(File file, int seatNumber, double price) {
        var lines = new ArrayList<String>();
        synchronized (SEATS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Get header (SeatNumber,Price,Reserved,Open,User)
                // Adding to new ArrayList so we can rewrite the rest of the data
                String line = bfr.readLine();
                while (line != null) {
                    lines.add(line);
                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }

            // Overwriting
            try (var pw = new PrintWriter(new FileWriter(file, false))) {
                int rowNum = 0;
                for (String line : lines) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        if (Integer.parseInt(data[0]) == seatNumber) {
                            pw.printf("%s,%s,%s,%s,%s\n", data[0], price, data[2], data[3], data[4]);
                        } else {
                            pw.println(line);
                        }
                    } else {
                        pw.println(line);
                    }
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // User registration and validation
    // Text file Users.txt will be the database, and the database will have the format "Username,Password"

    // User registration
    // Write into file using append
    default boolean createUser(File file, String username, String password, boolean admin)
            throws RegistrationException {
        try {
            if (!isValidUsername(file, username)) {
                throw new RegistrationException("Invalid Username!");
            } else if (!isValidPassword(password)) {
                throw new RegistrationException("Invalid Password!");
            }
        } catch (RegistrationException e) {
            throw new RegistrationException(e.getMessage());
        }

        synchronized (USERS_LOCK) {
            try (var pw = new PrintWriter(new FileWriter(file, true))) {
                pw.printf("%s,%s,%b,100.0\n", username, password, admin);
            } catch (IOException e) {
                System.out.println(e.getMessage());
                return false;
            }
        }

        return true;
    }

    default void deleteUser(File file, String username, String password) {
        var users = new ArrayList<String>();

        // Check if data entered is correct
        if (!logIn(file, username, password)) {
            System.out.println("Invalid username/password combination!");
            return;
        }

        synchronized (USERS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Get header (SeatNumber,Price,Reserved,Open,User)
                // Adding to new ArrayList so we can rewrite the rest of the data
                String line = bfr.readLine();
                while (line != null) {
                    String[] data = line.split(",");

                    if (username.equals(data[0]) && password.equals(data[1])) {
                        line = bfr.readLine();
                        continue;
                    }

                    users.add(line);
                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        var reservedSeats = getReserved(new File("src/Seats.txt"), username);

        for (int seatNumber : reservedSeats) {
            setReserved(new File("src/Seats.txt"), file, seatNumber, false, username);
        }

        // Overwriting
        synchronized (USERS_LOCK) {
            try (var pw = new PrintWriter(new FileWriter(file, false))) {
                for (String user : users) {
                    pw.println(user);
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Username validation
    // Check username characters, username already exists
    default boolean isValidUsername(File usersFile, String username) throws RegistrationException {
        for (int i = 0; i < username.length(); i++) {
            if ("_&*()^%$#@!><?/|\\}{[]`~".contains(String.valueOf(username.charAt(i)))) {
                return false;
            }
        }

        synchronized (USERS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(usersFile))) {
                // Reading in header (User,Password)
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        if (data[0].equalsIgnoreCase(username)) {
                            throw new RegistrationException("User already exists!");
                        }
                    }

                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return true;
    }

    // Password validation
    // Check password length
    default boolean isValidPassword(String password) {
        return (password.length() >= 8);
    }

    // Logging in
    // Read file and find username and password combination, check if valid, return true if valid, false if not
    default boolean logIn(File file, String username, String password) {
        synchronized (USERS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Header <==> Username,Password,Admin
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        if (data[0].equalsIgnoreCase(username)) {
                            if (data[1].equals(password)) {
                                return true;
                            }
                        }
                    }

                    line = bfr.readLine();
                }

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return false;
    }

    default boolean hasUser(File file, String username) {
        synchronized (USERS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                String line = bfr.readLine();
                while (line != null) {
                    String[] data = line.split(",");

                    if (username.equals(data[0])) {
                        return true;
                    }

                    line = bfr.readLine();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return false;
    }

    default void changePassword(File file, String username, String newPassword) throws IOException {
        List<String> lines = new ArrayList<>();
        boolean userFound = false;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Username,") || line.isBlank()) {
                    lines.add(line);
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[0].equals(username)) {
                    parts[1] = newPassword; // update password
                    line = String.join(",", parts);
                    userFound = true;
                }
                lines.add(line);
            }
        }

        if (!userFound) {
            throw new IOException("User not found: " + username);
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, false))) {
            for (String line : lines) {
                bw.write(line);
                bw.newLine();
            }
        }

        System.out.println("Password updated successfully for user: " + username);
    }
}
