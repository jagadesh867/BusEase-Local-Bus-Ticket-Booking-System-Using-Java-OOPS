import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Service object
        BookingService service = new BookingService();1


        // Sample buses
        service.addBus(new Bus(101, "Town - Market", 5, 20));
        service.addBus(new Bus(102, "Market - Station", 4, 25));
        service.addBus(new Bus(103, "Station - College", 6, 30));

        while (true) {

            System.out.println("\n--- Bus Ticket Booking System ---");
            System.out.println("1. View Buses");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Tickets");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    service.viewBuses();
                    break;

                case 2:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Bus Number: ");
                    int busNo = sc.nextInt();

                    Passenger p = new Passenger(name, phone);
                    service.bookTicket(p, busNo);
                    break;

                case 3:
                    service.viewTickets();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
