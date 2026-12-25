public class ReclinerTicket extends Ticket {
    public ReclinerTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public double price() {
        return 400;
    }

    @Override
    public String type() {
        return "Recliner";
    }
}