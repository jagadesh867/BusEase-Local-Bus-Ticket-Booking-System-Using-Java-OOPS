import java.util.ArrayList;

public class BookingService {

    // Store buses
    private ArrayList<Bus> busList = new ArrayList<>();

    // Store booked tickets
    private ArrayList<Ticket> ticketList = new ArrayList<>();

    // Add new bus
    public void addBus(Bus b) {
        busList.add(b);
    }

    // View all buses
    public void viewBuses() {

        if (busList.isEmpty()) {
            System.out.println("No buses available.");
            return;
        }

        System.out.println("\nBusNo | Route | Seats | Fare");
        for (Bus b : busList) {
            b.displayBus();
        }
    }

    // Book ticket
    public void bookTicket(Passenger p, int busNo) {

        for (Bus b : busList) {

            if (b.getBusNo() == busNo) {

                if (b.getSeatsAvailable() > 0) {

                    b.reduceSeat();

                    Ticket t = new Ticket(p, b);
                    ticketList.add(t);

                    System.out.println("\nTicket Booked Successfully!");
                    t.displayTicket();
                    return;
                }
                else {
                    System.out.println("No Seats Available!");
                    return;
                }
            }
        }

        System.out.println("Bus Not Found!");
    }

    // View all booked tickets
    public void viewTickets() {

        if (ticketList.isEmpty()) {
            System.out.println("No Tickets Booked.");
            return;
        }

        for (Ticket t : ticketList) {
            System.out.println("--------------------");
            t.displayTicket();
        }
    }
}
