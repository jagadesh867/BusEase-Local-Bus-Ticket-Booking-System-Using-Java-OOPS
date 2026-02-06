public class Bus {
    private int busNo;
    private String route;
    private int seatsAvailable;
    private double fare;

    public Bus(int busNo, String route, int seatsAvailable, double fare) {
        this.busNo = busNo;
        this.route = route;
        this.seatsAvailable = seatsAvailable;
        this.fare = fare;
    }

    public int getBusNo() { return busNo; }
    public int getSeatsAvailable() { return seatsAvailable; }
    public void reduceSeat() { seatsAvailable--; }
    public double getFare() { return fare; }

    public void displayBus() {
        System.out.println(busNo + " | " + route + " | Seats: " + seatsAvailable + " | Fare: " + fare);
    }
}
