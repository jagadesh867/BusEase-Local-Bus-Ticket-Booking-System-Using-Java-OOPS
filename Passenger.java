public class Passenger extends User {

    public Passenger(String name, String phone) {
        super(name, phone);
    }

    @Override
    public void displayDetails() {
        System.out.println("Passenger: " + name + ", Phone: " + phone);
    }
}
