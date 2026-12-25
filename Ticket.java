public abstract class Ticket {
    private final int seatNumber;
    private final Customer customer;

    public Ticket(int seatNumber, Customer customer) {
        this.seatNumber = seatNumber;
        this.customer = customer;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public abstract double price();

    public abstract String type();

    @Override
    public String toString() {
        return "Seat " + seatNumber
                + " | " + type()
                + " | Rs " + price()
                + " | " + customer.getName();
    }
}