import java.net.*;
import java.io.*;
import java.util.*;

/**
 * CS 18000 - Team Project
 * Server class handling the communication between client and database
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 3 December 2025
 */

public class Server implements ReservationSystem {
    String currentUser;

    public boolean isReserved(File file, int seatNumber) {
        synchronized (ReservationSystem.SEATS_LOCK) {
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

    public String getBooking(File file, int seatNumber) {
        // Accessing shared resources (file)
        synchronized (ReservationSystem.SEATS_LOCK) {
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

    public double getPrice(File file, int seatNumber) {
        synchronized (ReservationSystem.SEATS_LOCK) {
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

    public double getBalance(File file, String username) {
        synchronized (ReservationSystem.USERS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Header
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        if (data[0].equalsIgnoreCase(username)) {
                            return Double.parseDouble(data[3]);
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

    public void setBalance(File file, String username, double toAdd) {
        var listOfLines = new ArrayList<String>();

        synchronized (ReservationSystem.USERS_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(file))) {
                // Header
                String line = bfr.readLine();
                int rowNum = 0;
                while (line != null) {
                    if (rowNum++ != 0) {
                        String[] data = line.split(",");
                        if (data[0].equalsIgnoreCase(username)) {
                            double currentBalance = Double.parseDouble(data[3]);
                            double newBalance = currentBalance + toAdd;

                            listOfLines.add(String.format(
                                    "%s,%s,%s,%.1f",
                                    data[0],
                                    data[1],
                                    data[2],
                                    newBalance
                            ));

                            line = bfr.readLine();
                            continue;
                        }

                    }

                    listOfLines.add(line);
                    line = bfr.readLine();
                }

                try (var pw = new PrintWriter(new FileWriter(file))) {
                    for (String row : listOfLines) {
                        pw.println(row);
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public boolean isOpen(File file, int seatNumber) {
        synchronized (ReservationSystem.SEATS_LOCK) {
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

    public boolean isAdmin(File file, String username) {
        synchronized (ReservationSystem.USERS_LOCK) {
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

    public boolean setReserved(File seatsFile, File usersFile, int seatNumber, boolean reserved, String username) {
        var lines = new ArrayList<String>();
        var users = new ArrayList<String>();

        if (!reserved) {
            username = "None";
        }

        double balance = 0.0;
        synchronized (ReservationSystem.USERS_LOCK) {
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

        synchronized (ReservationSystem.SEATS_LOCK) {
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

        synchronized (ReservationSystem.USERS_LOCK) {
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
        synchronized (ReservationSystem.SEATS_LOCK) {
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

        synchronized (ReservationSystem.USERS_LOCK) {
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

    public ArrayList<Integer> getReserved(File file, String username) {
        var seatNumbers = new ArrayList<Integer>();
        synchronized (ReservationSystem.SEATS_LOCK) {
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

    public void setOpen(File file, int seatNumber, boolean open) {
        var lines = new ArrayList<String>();
        synchronized (ReservationSystem.SEATS_LOCK) {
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

    public void setPrice(File file, int seatNumber, double price) {
        var lines = new ArrayList<String>();
        synchronized (ReservationSystem.SEATS_LOCK) {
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

    public boolean createUser(File file, String username, String password, boolean admin)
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

        synchronized (ReservationSystem.USERS_LOCK) {
            try (var pw = new PrintWriter(new FileWriter(file, true))) {
                pw.printf("%s,%s,%b,100.0\n", username, password, admin);
            } catch (IOException e) {
                System.out.println(e.getMessage());
                return false;
            }
        }

        return true;
    }

    public void deleteUser(File file, String username, String password) {
        var users = new ArrayList<String>();

        // Check if data entered is correct
        if (!logIn(file, username, password)) {
            System.out.println("Invalid username/password combination!");
            return;
        }

        synchronized (ReservationSystem.USERS_LOCK) {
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

        var reservedSeats = getReserved(new File("src/Database/Seats.txt"), username);

        for (int seatNumber : reservedSeats) {
            setReserved(new File("src/Database/Seats.txt"), file, seatNumber, false, username);
        }

        // Overwriting
        synchronized (ReservationSystem.USERS_LOCK) {
            try (var pw = new PrintWriter(new FileWriter(file, false))) {
                for (String user : users) {
                    pw.println(user);
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        synchronized (ReservationSystem.CALENDAR_LOCK) {
            try (var bfr = new BufferedReader(new FileReader(new File("src/Database/Calendar.txt")))) {
                String line = bfr.readLine();
                var updated = new ArrayList<String>();

                updated.add(line);
                line = bfr.readLine(); // Skips header

                while (line != null) {
                    String[] data = line.split(",");
                    for (int i = 0; i < data.length; i++) {
                        if (data[i].contains(username)) {
                            data[i] = "false|None";
                        }
                    }

                    String toAdd = "";
                    for (String record : data) {
                        toAdd += record + ",";
                    }

                    toAdd = toAdd.substring(0, toAdd.length() - 1);
                    updated.add(toAdd);
                    line = bfr.readLine();
                }

                var pw = new PrintWriter(new FileWriter(new File("src/Database/Calendar.txt")));

                for (String data : updated) {
                    pw.println(data);
                    pw.flush();
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public boolean isValidUsername(File usersFile, String username) throws RegistrationException {
        for (int i = 0; i < username.length(); i++) {
            if ("_&*()^%$#@!><?/|\\}{[]`~".contains(String.valueOf(username.charAt(i)))) {
                return false;
            }
        }

        synchronized (ReservationSystem.USERS_LOCK) {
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

    public boolean logIn(File file, String username, String password) {
        synchronized (ReservationSystem.USERS_LOCK) {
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

    public boolean hasUser(File file, String username) {
        synchronized (ReservationSystem.USERS_LOCK) {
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

    public void changeLayout(File file, int columns) {
        synchronized (ReservationSystem.LAYOUT_LOCK) {
            try {
                var pw = new PrintWriter(new FileWriter(file));
                pw.println(String.format("%d", columns));
                pw.flush();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int getColumns(File file) {
        synchronized (ReservationSystem.LAYOUT_LOCK) {
            try {
                var bfr = new BufferedReader(new FileReader(file));
                String line = bfr.readLine();

                int columns = Integer.parseInt(line);
                return columns;
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        return -1;
    }

    public void changeDay(File seatsFile, File calendarFile, int currentDay, int newDay) {
        String[] reserved = new String[0];
        String currentDayReserved = "";

        synchronized (ReservationSystem.SEATS_LOCK) {
            try {
                var bfr = new BufferedReader(new FileReader(seatsFile));
                String line = bfr.readLine();
                line = bfr.readLine(); // Ignoring header

                while (line != null) {
                    String[] data = line.split(",");
                    currentDayReserved += data[2] + "|" + data[4] + ",";
                    line = bfr.readLine();
                }

                currentDayReserved = currentDayReserved.substring(0, currentDayReserved.length() - 1);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        synchronized (ReservationSystem.CALENDAR_LOCK) {
            try {
                var bfr = new BufferedReader(new FileReader(calendarFile));
                String line = bfr.readLine();

                var days = new ArrayList<String>();

                while (line != null) {
                    days.add(line);
                    line = bfr.readLine();
                }

                var pw = new PrintWriter(new FileWriter(calendarFile));

                int index = -1;
                for (String day : days) {
                    if (index++ == currentDay) {
                        pw.println(currentDayReserved);
                        continue;
                    }
                    pw.println(day);
                    pw.flush();
                }

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        synchronized (ReservationSystem.CALENDAR_LOCK) {
            try {
                var bfr = new BufferedReader(new FileReader(calendarFile));
                String line = bfr.readLine();
                line = bfr.readLine(); // Skip header

                var lines = new ArrayList<String>();

                while (line != null) {
                    lines.add(line);
                    line = bfr.readLine();
                }

                var pw = new PrintWriter(new FileWriter(calendarFile));
                pw.println(newDay);

                for (String day : lines) {
                    pw.println(day);
                }

                pw.close();

                String requested = lines.get(newDay);
                reserved = requested.split(",");
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        synchronized (SEATS_LOCK) {
            try {
                var bfr = new BufferedReader(new FileReader(seatsFile));
                String line = bfr.readLine();

                var seats = new ArrayList<String>();

                while (line != null) {
                    seats.add(line);
                    line = bfr.readLine();
                }

                var pw = new PrintWriter(new FileWriter(seatsFile));
                for (String seat : seats) {
                    String[] data = seat.split(",");

                    int index;
                    try {
                        index = Integer.parseInt(data[0]) - 1;
                    } catch (NumberFormatException e) {
                        pw.println(seat);
                        continue;
                    }
                    pw.println(String.format(
                            "%s,%s,%s,%s,%s",
                            data[0],
                            data[1],
                            reserved[index].split("\\|")[0],
                            data[3],
                            reserved[index].split("\\|")[1]
                    ));
                }

                pw.close();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public int getDay(File file) {
        try {
            var bfr = new BufferedReader(new FileReader(file));
            String line = bfr.readLine();

            int day = Integer.parseInt(line);
            return day;
        }  catch (IOException e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }

    public static void main(String[] args) {
        File seatsFile = new File("src/Database/Seats.txt");
        File usersFile = new File("src/Database/Users.txt");
        File layoutFile = new File("src/Database/Layout.txt");
        File calendarFile = new File("src/Database/Calendar.txt");
        var server = new Server();

        Socket socket = null;

        try (
                var serverSocket = new ServerSocket(4242);
        ) {
            while (true) {
                socket = serverSocket.accept();

                ClientHandler clientHandler = new ClientHandler(
                        server,
                        socket,
                        usersFile,
                        seatsFile,
                        layoutFile,
                        calendarFile
                );

                Thread clientThread = new Thread(clientHandler);
                clientThread.start();

            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * CS 180000 - Team Project
     * Client Handler
     * Communicates with a client once it connects to the server socket
     *
     * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
     * @version 7 December 2025
     */

    static class ClientHandler implements Runnable {
        Server server;
        Socket socket;
        File usersFile;
        File seatsFile;
        File layoutFile;
        File calendarFile;

        public ClientHandler(
                Server server,
                Socket socket,
                File usersFile,
                File seatsFile,
                File layoutFile,
                File calendarFile
        ) {
            this.server = server;
            this.socket = socket;
            this.usersFile = usersFile;
            this.seatsFile = seatsFile;
            this.layoutFile = layoutFile;
            this.calendarFile = calendarFile;
        }


        public void run() {
            try {
                PrintWriter writer = new PrintWriter(socket.getOutputStream());
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                String command = reader.readLine();
                switch (command) {
                    case "LOG_IN":
                        String information = reader.readLine();
                        String[] data = information.split("\\|");

                        String username = data[0];
                        String password = data[1];

                        if (server.logIn(usersFile, username, password)) {
                            server.currentUser = username;
                            writer.println("True");
                        } else {
                            writer.println("False");
                        }

                        writer.flush();
                        break;
                    case "LOG_OUT":
                        server.currentUser = "None";
                        break;
                    case "IS_ADMIN":
                        String adminCheck = reader.readLine();
                        if (server.isAdmin(usersFile, adminCheck)) {
                            writer.println("True");
                        } else {
                            writer.println("False");
                        }

                        writer.flush();
                        break;
                    case "RESERVED_BY":
                        int reservedBy = Integer.parseInt(reader.readLine());
                        writer.println(server.getBooking(seatsFile, reservedBy));

                        writer.flush();
                        break;
                    case "IS_RESERVED":
                        int reservedCheck = Integer.parseInt(reader.readLine());
                        if (server.isReserved(seatsFile, reservedCheck)) {
                            writer.println("True");
                        } else {
                            writer.println("False");
                        }

                        writer.flush();
                        break;
                    case "SET_RESERVED":
                        int toReserve = Integer.parseInt(reader.readLine());
                        if (server.setReserved(seatsFile, usersFile, toReserve, true, server.currentUser)) {
                            writer.println("True");
                        } else {
                            writer.println("False");
                        }

                        writer.flush();
                        break;
                    case "DELETE_USER":
                        String toDelete = reader.readLine();
                        String[] toDeleteData = toDelete.split("\\|");

                        String toDeleteUsername = toDeleteData[0];
                        String toDeletePassword = toDeleteData[1];

                        server.deleteUser(usersFile, toDeleteUsername, toDeletePassword);
                        break;
                    case "UNBOOK_SEAT":
                        int toUnbook = Integer.parseInt(reader.readLine());
                        if (server.setReserved(seatsFile, usersFile, toUnbook, false, "None")) {
                            writer.println("True");
                        } else {
                            writer.println("False");
                        }

                        writer.flush();
                        break;
                    case "GET_SEATS":
                        String userSeat = reader.readLine();
                        ArrayList<Integer> seats = server.getReserved(seatsFile, userSeat);

                        writer.println(seats.size());
                        writer.flush();

                        for (int i = 0; i < seats.size(); i++) {
                            writer.println(seats.get(i));
                            writer.flush();
                        }

                        break;
                    case "GET_BALANCE":
                        String toCheckBalance = reader.readLine();
                        writer.println(server.getBalance(usersFile, toCheckBalance));

                        writer.flush();
                        break;
                    case "SIGN_UP":
                        String[] info = reader.readLine().split("\\|");
                        String newUsername = info[0];
                        String newPassword = info[1];

                        String isAdmin = reader.readLine();
                        boolean admin = isAdmin.equals("1");

                        if (server.hasUser(usersFile, newUsername)) {
                            writer.println("1");
                        } else {
                            server.createUser(usersFile, newUsername, newPassword, admin);
                            writer.println("0");
                        }

                        writer.flush();
                        break;
                    case "GET_PRICE":
                        int num = Integer.parseInt(reader.readLine());
                        double price = server.getPrice(seatsFile, num);

                        writer.println(price);
                        writer.flush();
                        break;
                    case "SET_PRICE":
                        int toSet = Integer.parseInt(reader.readLine());
                        double newPrice = Double.parseDouble(reader.readLine());

                        server.setPrice(seatsFile, toSet, newPrice);
                        break;
                    case "RECHARGE_BALANCE":
                        String userToRecharge = reader.readLine();
                        double toAdd = Double.parseDouble(reader.readLine());

                        server.setBalance(usersFile, userToRecharge, toAdd);
                        break;
                    case "GET_COLUMNS":
                        writer.println(server.getColumns(layoutFile));
                        writer.flush();
                        break;
                    case "CHANGE_LAYOUT":
                        int columns = Integer.parseInt(reader.readLine());

                        server.changeLayout(layoutFile, columns);
                        break;
                    case "CHANGE_DAY":
                        int currentDay = Integer.parseInt(reader.readLine());
                        int newDay = Integer.parseInt(reader.readLine());

                        server.changeDay(seatsFile, calendarFile, currentDay, newDay);
                        break;
                    case "GET_DAY":
                        int day = server.getDay(calendarFile);
                        writer.println(day);
                        writer.flush();

                        break;
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
