public class StudentTicket extends RegularTicket implements Discountable {
    public StudentTicket(int seatNumber, Customer customer) {
        super(seatNumber, customer);
    }

    @Override
    public double discountPercent() {
        return 0.20;
    }

    @Override
    public double price() {
        return applyDiscount(super.price());
    }

    @Override
    public String type() {
        return "Student";
    }
}