public class BookingApp {
    static void tryBooking(Show show, Ticket ticket) {
        try {
            show.book(ticket);
        } catch (SeatAlreadyBookedException | InvalidSeatException e) {
            System.out.println("Booking failed: " + e.getMessage());
        } finally {
            System.out.println("Seats left: " + show.availableSeats());
        }
    }

    public static void main(String[] args) {
        Customer asha = new Customer("Asha", "9876500001");
        Customer ashaAgain = new Customer("Asha", "9876500001");
        Customer ravi = new Customer("Ravi", "9876500002");
        Customer meena = new Customer("Meena", "9876500003");

        System.out.println("asha == ashaAgain: " + (asha == ashaAgain));
        System.out.println("asha.equals(ashaAgain): " + asha.equals(ashaAgain));

        Show show = new Show("Night Show");

        tryBooking(show, new RegularTicket(1, ravi));
        tryBooking(show, new PremiumTicket(2, asha));
        tryBooking(show, new ReclinerTicket(3, ashaAgain));
        tryBooking(show, new StudentTicket(4, meena));
        tryBooking(show, new PremiumTicket(2, meena));
        tryBooking(show, new RegularTicket(15, ravi));

        System.out.println("Total collection: Rs " + show.totalCollection());
        System.out.println("Asha's tickets: "
                + show.ticketsFor(new Customer("Asha", "9876500001")));

        try {
            new Customer("Ravi", "12345");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid customer: " + e.getMessage());
        }
    }
}