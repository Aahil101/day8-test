public class Show {
    private final String name;
    private final Ticket[] seats = new Ticket[10];

    public Show(String name) {
        this.name = name;
    }

    public void book(Ticket ticket) throws SeatAlreadyBookedException {
        int seatNumber = ticket.getSeatNumber();

        if (seatNumber < 1 || seatNumber > seats.length) {
            throw new InvalidSeatException(
                    "Seat " + seatNumber + " does not exist"
            );
        }

        int index = seatNumber - 1;

        if (seats[index] != null) {
            throw new SeatAlreadyBookedException(
                    "Seat " + seatNumber + " is already booked"
            );
        }

        seats[index] = ticket;
        System.out.println("Booked: " + ticket);
    }

    public int availableSeats() {
        int available = 0;

        for (int i = 0; i < seats.length; i++) {
            if (seats[i] == null) {
                available++;
            }
        }

        return available;
    }

    public double totalCollection() {
        double total = 0;

        for (int i = 0; i < seats.length; i++) {
            if (seats[i] != null) {
                total += seats[i].price();
            }
        }

        return total;
    }

    public int ticketsFor(Customer customer) {
        int count = 0;

        for (int i = 0; i < seats.length; i++) {
            if (seats[i] != null
                    && seats[i].getCustomer().equals(customer)) {
                count++;
            }
        }

        return count;
    }
}