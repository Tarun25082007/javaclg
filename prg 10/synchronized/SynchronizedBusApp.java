class BusReservation {
    private int availableSeats = 1; 
    public synchronized void bookSeat(String customerName) {
        System.out.println(customerName + " is checking seat availability...");
        
        if (availableSeats > 0) {
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            availableSeats--;
            System.out.println("SUCCESS: " + customerName + " booked the seat! Seats left: " + availableSeats);
        } else {
            System.out.println("FAILED: Sorry " + customerName + ", no seats available.");
        }
    }
}

class Customer extends Thread {
    private BusReservation reservation;
    private String customerName;

    public Customer(BusReservation reservation, String customerName) {
        this.reservation = reservation;
        this.customerName = customerName;
    }

    @Override
    public void run() {
        reservation.bookSeat(customerName);
    }
}

public class SynchronizedBusApp {
    public static void main(String[] args) {
        BusReservation sharedBus = new BusReservation();
        Customer c1 = new Customer(sharedBus, "Alice");
        Customer c2 = new Customer(sharedBus, "Bob");

        c1.start();
        c2.start();
    }
}
