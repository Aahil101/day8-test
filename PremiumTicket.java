public class PremiumTicket extends Ticket {
    public PremiumTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public double price() {
        return 250;
    }

    @Override
    public String type() {
        return "Premium";
    }
}