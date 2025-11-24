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

public class SeatReservation implements ReservationSystem {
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
}