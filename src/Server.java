import java.net.*;
import java.io.*;
import java.util.*;

public class Server implements ReservationSystem {
    String currentUser;

    public static void main(String[] args) {
        File seatsFile = new File("src/Seats.txt");
        File usersFile = new File("src/Users.txt");
        File layoutFile = new File("src/Layout.txt");
        var server = new Server();

        Socket socket = null;
        PrintWriter writer = null;
        BufferedReader reader = null;

        try (
                var serverSocket = new ServerSocket(4242);
        ) {
            while (true) {
                socket = serverSocket.accept();
                writer = new PrintWriter(socket.getOutputStream());
                reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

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
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                if (socket != null) socket.close();
                if (writer != null) writer.close();
                if (reader != null) reader.close();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
