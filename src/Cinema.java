public class Cinema {

    private MovieTicket[] tickets;
    private int count;

    public Cinema(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be positive"
            );
        }

        tickets = new MovieTicket[capacity];
        count = 0;
    }

    // Add a ticket
    public boolean addTicket(MovieTicket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null");
        }

        if (count == tickets.length) {
            return false;
        }

        tickets[count] = ticket;
        count++;
        return true;
    }

    // Find a ticket by ID
    public MovieTicket findTicketById(int id) {
        for (int i = 0; i < count; i++) {
            if (tickets[i].getId() == id) {
                return tickets[i];
            }
        }

        return null;
    }

    // Remove a ticket by ID
    public boolean removeTicketById(int id) {
        for (int i = 0; i < count; i++) {
            if (tickets[i].getId() == id) {

                for (int j = i; j < count - 1; j++) {
                    tickets[j] = tickets[j + 1];
                }

                tickets[count - 1] = null;
                count--;

                return true;
            }
        }

        return false;
    }

    // Calculate average ticket price
    public double averagePrice() {
        if (count == 0) {
            return 0;
        }

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += tickets[i].getPrice();
        }

        return total / count;
    }

    // Count available tickets
    public int countAvailableTickets() {
        int available = 0;

        for (int i = 0; i < count; i++) {
            if (tickets[i].isAvailable()) {
                available++;
            }
        }

        return available;
    }

    // Print all tickets
    public void printAllTickets() {
        if (count == 0) {
            System.out.println("Cinema is empty.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(tickets[i]);
        }
    }

    public int getCount() {
        return count;
    }
}

