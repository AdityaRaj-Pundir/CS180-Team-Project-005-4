import java.io.*;
import java.util.*;

public class SeatReservation implements ReservationSystem {
    ArrayList<Integer> seats;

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
        return;
    }
}