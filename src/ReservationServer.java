import java.io.*;
import java.net.*;
import java.util.*;

public class ReservationServer implements ReservationServerInterface, Runnable {
    private ServerSocket serverSocket;
    private boolean running;
    private File seatsFile;
    private File usersFile;
    private ArrayList<Integer> seats;

    public ReservationServer(File seatsFile, File usersFile, ArrayList<Integer> seats) {
        this.seatsFile = seatsFile;
        this.usersFile = usersFile;
        this.seats = seats;
    }

    @Override
    public void startServer(int port) throws IOException {
        serverSocket = new ServerSocket(port);
        running = true;
        System.out.println("Server started on port " + port);
    }

    @Override
    public void stopServer() throws IOException {
        running = false;
        if (serverSocket != null) serverSocket.close();
    }

    @Override
    public void run() {
        try {
            startServer(12345);
            while (running) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: " + clientSocket.getInetAddress());
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            System.out.println("Server stopped.");
        }
    }

    @Override
    public void handleClient(Socket clientSocket) {
        try (
                ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream());
        ) {
            Object request;
            while ((request = in.readObject()) != null) {
                // Handle request from client
                // Example: Map request type to your SeatReservation methods
                if (request instanceof String) {
                    String command = (String) request;
                    switch (command) {
                        case "GET_SEATS":
                            synchronized (ReservationSystem.seatsLock) {
                                out.writeObject(seats); // Send seat numbers
                            }
                            break;
                        case "GET_USERS":
                            synchronized (ReservationSystem.usersLock) {
                                // Send a list of usernames
                                ArrayList<String> usernames = new ArrayList<>();
                                try (var bfr = new BufferedReader(new FileReader(usersFile))) {
                                    String line = bfr.readLine(); // header
                                    while ((line = bfr.readLine()) != null) {
                                        usernames.add(line.split(",")[0]);
                                    }
                                }
                                out.writeObject(usernames);
                            }
                            break;
                        // Add more commands like RESERVE, UNBOOK, LOGIN, SIGNUP
                    }
                }
                out.flush();
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Client disconnected.");
        }
    }
}
