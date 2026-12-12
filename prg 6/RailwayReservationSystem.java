import java.util.*;
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}
class Reservation {
    private boolean[] seats = {false, true, false, false, false};
    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > seats.length) {
            throw new IllegalArgumentException("Invalid seat number! Choose 1 to 5.");
        }
        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked!");
        }

        seats[seatNumber - 1] = true;
        System.out.println("Seat " + seatNumber + " reserved successfully!");
    }
}
public class RailwayReservationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Reservation train = new Reservation();
        try {
            System.out.print("Enter seat number (1-5): ");
            int seat = scanner.nextInt();
            train.reserveSeat(seat);
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SeatAlreadyBookedException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction completed.");
            scanner.close();
        }
    }
}
