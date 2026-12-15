class BusReservation {
    int availableSeats = 1;

    void bookSeatUnsafe(String customerName) {
        if (availableSeats > 0) {
            System.out.println(customerName + " checked availability: Seat is available.");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            availableSeats--;
            System.out.println(customerName + " successfully booked the seat! Remaining seats: " + availableSeats);
        } else {
            System.out.println(customerName + " failed to book: Seat already taken.");
        }
    }

    synchronized void bookSeatSafe(String customerName) {
        if (availableSeats > 0) {
            System.out.println(customerName + " checked availability: Seat is available.");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            availableSeats--;
            System.out.println(customerName + " successfully booked the seat! Remaining seats: " + availableSeats);
        } else {
            System.out.println(customerName + " failed to book: Seat already taken.");
        }
    }
}

class CustomerThread extends Thread {
    BusReservation bus;
    String customerName;
    boolean useSync;

    CustomerThread(BusReservation bus, String customerName, boolean useSync) {
        this.bus = bus;
        this.customerName = customerName;
        this.useSync = useSync;
    }

    @Override
    public void run() {
        if (useSync) {
            bus.bookSeatSafe(customerName);
        } else {
            bus.bookSeatUnsafe(customerName);
        }
    }
}

public class BusReservationDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Without Synchronization (Race Condition) ---");
        BusReservation unsafeBus = new BusReservation();
        CustomerThread t1 = new CustomerThread(unsafeBus, "Customer 1", false);
        CustomerThread t2 = new CustomerThread(unsafeBus, "Customer 2", false);
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("\n--- With Synchronization (Thread Safe) ---");
        BusReservation safeBus = new BusReservation();
        CustomerThread t3 = new CustomerThread(safeBus, "Customer 1", true);
        CustomerThread t4 = new CustomerThread(safeBus, "Customer 2", true);
        t3.start();
        t4.start();
        t3.join();
        t4.join();
    }
}
