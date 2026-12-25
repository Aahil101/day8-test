public class RegularTicket extends Ticket {
    public RegularTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public double price() {
        return 150;
    }

    @Override
    public String type() {
        return "Regular";
    }
}