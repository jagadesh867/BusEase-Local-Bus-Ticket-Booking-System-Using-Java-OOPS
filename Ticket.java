public class Ticket {
    static int counter = 1001;
    private int ticketId;
    private Passenger passenger;
    private Bus bus;

    public Ticket(Passenger passenger, Bus bus) {
        this.ticketId = counter++;
        this.passenger = passenger;
        this.bus = bus;
    }

    public void displayTicket() {
        System.out.println("Ticket ID: " + ticketId);
        passenger.displayDetails();
        System.out.println("Bus No: " + bus.getBusNo());
        System.out.println("Fare: " + bus.getFare());
    }
}
