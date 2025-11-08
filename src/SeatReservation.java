import java.io.*;
import java.util.*;

public class SeatReservation implements ReservationSystem, Runnable {
    public ArrayList<Integer> seats;
    public String currentUser;

    public SeatReservation(ArrayList<Integer> seats) {
        this.seats = seats;
    }

    public SeatReservation() {
        seats = new ArrayList<Integer>();
    }

    @Override
    public void mapSeats(File file, ArrayList<Integer> seats) {
        try (var pw = new PrintWriter(new FileWriter(file))) {
            for (int seatNumber : seats) {
                pw.printf("%d,0.0,false,false,None\n", seatNumber);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        var seatReservation = new SeatReservation();
        Thread mainThread = new Thread(seatReservation);

        mainThread.start();
    }

    public void run() {
        var seatReservation = new SeatReservation();

        // To be replaced by GUI input later
        var scan = new Scanner(System.in);
        System.out.println("Log In (1)/Sign Up(2)?"); // I'll make this a dialog or something
        int ch = scan.nextInt(); // This will be a button return value when the GUI is figured out
        scan.nextLine();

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

                System.out.println("Successfully logged in!");
                System.out.printf("Welcome back, %s\n", username);
                seatReservation.currentUser = username;
                break;
            case 2:
                System.out.println("Enter username:");
                String newUsername = scan.nextLine();
                System.out.println("Enter password:");
                String newPassword = scan.nextLine();
                var newUserDatabase = new File("src/Users.txt");
                try {
                    createUser(newUserDatabase, newUsername, newPassword);
                } catch (RegistrationException e) {
                    System.out.println(e.getMessage());
                    return;
                }

                System.out.println("Signed Up successfully!");
                System.out.printf("Welcome, %s\n", newUsername);
                break;
            default:
                System.out.println("Invalid Input!");
        }
    }
}