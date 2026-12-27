public class Main {

    public static void main(String[] args) {

        Cinema cinema = new Cinema(5);

        // Create tickets using both constructors
        MovieTicket ticket1 =
                new MovieTicket("Avatar", 3000, "A1");

        MovieTicket ticket2 =
                new MovieTicket("Interstellar", 2500);

        MovieTicket ticket3 =
                new MovieTicket("Inception", 2800, "B3");

        // Demonstrate setters
        ticket2.setSeatNumber("A2");

        // Demonstrate adding tickets
        System.out.println("Adding tickets:");
        System.out.println(cinema.addTicket(ticket1));
        System.out.println(cinema.addTicket(ticket2));
        System.out.println(cinema.addTicket(ticket3));

        // Print all tickets
        System.out.println("\nAll tickets:");
        cinema.printAllTickets();

        // Demonstrate booking
        System.out.println("\nBooking ticket 1:");
        System.out.println("Available before booking: "
                + ticket1.isAvailable());
        System.out.println("Booking successful: "
                + ticket1.book());
        System.out.println("Available after booking: "
                + ticket1.isAvailable());

        // Demonstrate cancelling a booking
        System.out.println("\nCancelling booking:");
        System.out.println("Cancellation successful: "
                + ticket1.cancelBooking());

        // Demonstrate discount
        System.out.println("\nApplying discount:");
        ticket1.applyDiscount(10);
        System.out.println("New price: " + ticket1.getPrice());

        // Demonstrate searching
        System.out.println("\nSearching for ticket ID "
                + ticket2.getId() + ":");
        System.out.println(cinema.findTicketById(ticket2.getId()));

        // Demonstrate statistics
        System.out.println("\nCinema statistics:");
        System.out.println("Average price: " + cinema.averagePrice());
        System.out.println("Available tickets: "
                + cinema.countAvailableTickets());

        // Demonstrate removing a ticket
        System.out.println("\nRemoving ticket 3:");
        System.out.println(cinema.removeTicketById(ticket3.getId()));

        System.out.println("Tickets after removal:");
        cinema.printAllTickets();

        // Demonstrate invalid input
        System.out.println("\nTesting validation:");

        try {
            new MovieTicket("Invalid Movie", -100, "C1");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // Demonstrate full array
        System.out.println("\nTesting full cinema:");

        Cinema smallCinema = new Cinema(1);
        smallCinema.addTicket(
                new MovieTicket("Dune", 3200, "C1")
        );

        boolean added = smallCinema.addTicket(
                new MovieTicket("Batman", 2900, "C2")
        );

        System.out.println("Second ticket added: " + added);

        // Demonstrate empty cinema
        System.out.println("\nTesting empty cinema:");

        Cinema emptyCinema = new Cinema(2);
        emptyCinema.printAllTickets();
        System.out.println("Average price: "
                + emptyCinema.averagePrice());
        System.out.println("Available tickets: "
                + emptyCinema.countAvailableTickets());
    }
}
