public class MovieTicketTest {

    public static void main(String[] args) {

        // Test 1: Normal - ticket is created
        MovieTicket ticket =
                new MovieTicket("Avatar", 3000, "A1");

        check("Ticket is created",
                ticket.getPrice() == 3000);

        // Test 2: Normal - title is saved
        check("Movie title is saved",
                ticket.getMovieTitle().equals("Avatar"));

        // Test 3: Normal - ticket is available initially
        check("New ticket is available",
                ticket.isAvailable());

        // Test 4: Normal - booking works
        check("Booking works",
                ticket.book() && ticket.isBooked());

        // Test 5: Boundary - cannot book twice
        check("Already booked ticket cannot be booked again",
                !ticket.book());

        // Test 6: Normal - cancellation works
        check("Cancellation works",
                ticket.cancelBooking() && ticket.isAvailable());

        // Test 7: Normal - discount works
        ticket.applyDiscount(10);
        check("10 percent discount works",
                Math.abs(ticket.getPrice() - 2700) < 0.001);

        // Test 8: Boundary - zero discount is accepted
        ticket.applyDiscount(0);
        check("Zero discount is accepted",
                Math.abs(ticket.getPrice() - 2700) < 0.001);

        // Test 9: Boundary - 100 percent discount is accepted
        ticket.applyDiscount(100);
        check("100 percent discount is accepted",
                ticket.getPrice() == 0);

        // Test 10: Invalid - negative price is rejected
        try {
            new MovieTicket("Invalid", -100, "B1");
            check("Negative price is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Negative price is rejected", true);
        }

        // Test 11: Invalid - empty title is rejected
        try {
            new MovieTicket("   ", 2000, "B2");
            check("Empty title is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Empty title is rejected", true);
        }

        // Test 12: Invalid - discount above 100 is rejected
        try {
            ticket.applyDiscount(150);
            check("Invalid discount is rejected", false);
        } catch (IllegalArgumentException e) {
            check("Invalid discount is rejected", true);
        }

        // Test 13: Normal - ticket can be added
        Cinema cinema = new Cinema(2);
        MovieTicket ticket2 =
                new MovieTicket("Dune", 2500, "C1");

        check("Ticket can be added",
                cinema.addTicket(ticket2));

        // Test 14: Normal - search works
        check("Search by ID works",
                cinema.findTicketById(ticket2.getId()) == ticket2);


        // Test 15: Boundary - full cinema rejects another ticket
        MovieTicket ticket3 =
                new MovieTicket("Avatar", 3000, "C2");

        cinema.addTicket(ticket3);

        check("Full cinema rejects another ticket",
                !cinema.addTicket(
                        new MovieTicket("Batman", 2800, "C3")
                ));

        // Test 16: Normal - remove works
        check("Ticket can be removed",
                cinema.removeTicketById(ticket2.getId()));

        // Create a separate empty cinema
        Cinema emptyCinema = new Cinema(2);

        // Test 17: Boundary - empty cinema has zero average
        check("Empty cinema average is zero",
                emptyCinema.averagePrice() == 0);

        // Test 18: Boundary - empty cinema has no available tickets
        check("Empty cinema has zero available tickets",
                emptyCinema.countAvailableTickets() == 0);

        System.out.println("\nTesting completed.");
    }

    public static void check(String name, boolean result) {
        if (result) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}
