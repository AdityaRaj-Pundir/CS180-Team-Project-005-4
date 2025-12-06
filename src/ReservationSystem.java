import java.io.*;
import java.util.*;

/**
 * CS 18000 - Team Project
 * Reservation System
 * Interface for reservation systems that has helper methods for reserving seats
 *
 * @author Aditya Raj Pundir, Advait Bharathulwar, Sreevar Rao Patiyara, Ryan Hutchek, Majed Alkhouri
 * @version 3 December 2025
 */

public interface ReservationSystem {
    Object SEATS_LOCK = new Object();
    Object USERS_LOCK = new Object();
    Object LAYOUT_LOCK = new Object();
    Object CALENDAR_LOCK = new Object();

    // Checking if a seat is already reserved
    boolean isReserved(File file, int seatNumber);

    // Get the username of the person that booked this seat
    String getBooking(File file, int seatNumber);

    // Get the price of a seat
    double getPrice(File file, int seatNumber);

    // Get the balance of a user
    double getBalance(File file, String username);

    // Set the balance of a user
    void setBalance(File file, String username, double toAdd);

    // Check if booking timeslot for a seat is open
    boolean isOpen(File file, int seatNumber);

    // Check if user is admin
    boolean isAdmin(File file, String username);

    // Set reserved/unreserved for a seat number
    boolean setReserved(File seatsFile, File usersFile, int seatNumber, boolean reserved, String username);

    // Get all seats reserved by a user
    ArrayList<Integer> getReserved(File file, String username);

    // Set the booking timeslot for a seat open/closed
    void setOpen(File file, int seatNumber, boolean open);

    // Set the price of a seat
    void setPrice(File file, int seatNumber, double price);

    // User registration and validation
    // Text file Users.txt will be the database, and the database will have the format "Username,Password"

    // User registration
    // Write into file using append
    boolean createUser(File file, String username, String password, boolean admin) throws RegistrationException;

    // Delete a user account
    void deleteUser(File file, String username, String password);

    // Username validation
    // Check username characters, username already exists
    boolean isValidUsername(File usersFile, String username) throws RegistrationException;

    // Password validation
    // Check password length
    default boolean isValidPassword(String password) {
        return (password.length() >= 8);
    }

    // Logging in
    // Read file and find username and password combination, check if valid, return true if valid, false if not
    boolean logIn(File file, String username, String password);

    // Check if database has this user (i.e. if user exists)
    boolean hasUser(File file, String username);

    // Change seat grid layout (change number of columns)
    void changeLayout(File file, int columns);

    // Get number of columns in seat grid layout
    int getColumns(File file);

    // Change day the user is looking at
    void changeDay(File seatsFile, File calendarFile, int currentDay, int newDay);

    // Get the current day
    int getDay(File file);
}
