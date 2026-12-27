
public class MovieTicket {

    private static int nextId = 1;

    private final int id;
    private String movieTitle;
    private double price;
    private String seatNumber;
    private boolean booked;

    // Main constructor
    public MovieTicket(String movieTitle, double price, String seatNumber) {
        this.id = nextId++;

        setMovieTitle(movieTitle);
        setPrice(price);
        setSeatNumber(seatNumber);

        this.booked = false;
    }

    // Second constructor
    public MovieTicket(String movieTitle, double price) {
        this(movieTitle, price, "Not assigned");
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public double getPrice() {
        return price;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    // Setters with validation
    public void setMovieTitle(String movieTitle) {
        if (movieTitle == null || movieTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie title cannot be empty");
        }
        this.movieTitle = movieTitle;
    }

    public void setPrice(double price) {
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Price must be a positive number");
        }
        this.price = price;
    }

    public void setSeatNumber(String seatNumber) {
        if (seatNumber == null || seatNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Seat number cannot be empty");
        }
        this.seatNumber = seatNumber;
    }

    // Behaviour method 1
    public boolean book() {
        if (booked) {
            return false;
        }

        booked = true;
        return true;
    }

    // Behaviour method 2
    public boolean cancelBooking() {
        if (!booked) {
            return false;
        }

        booked = false;
        return true;
    }

    // Behaviour method 3
    public void applyDiscount(double percentage) {
        if (percentage < 0 || percentage > 100
                || Double.isNaN(percentage)
                || Double.isInfinite(percentage)) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 100"
            );
        }

        price = price - (price * percentage / 100);
    }

    // Behaviour method 4
    public boolean isAvailable() {
        return !booked;
    }

    @Override
    public String toString() {
        return "MovieTicket{" +
                "id=" + id +
                ", movieTitle='" + movieTitle + '\'' +
                ", price=" + price +
                ", seatNumber='" + seatNumber + '\'' +
                ", booked=" + booked +
                '}';
    }
}

public class MovieTicket {

    private static int nextId = 1;

    private final int id;
    private String movieTitle;
    private double price;
    private String seatNumber;
    private boolean booked;

    // Main constructor
    public MovieTicket(String movieTitle, double price, String seatNumber) {
        this.id = nextId++;

        setMovieTitle(movieTitle);
        setPrice(price);
        setSeatNumber(seatNumber);

        this.booked = false;
    }

    // Second constructor
    public MovieTicket(String movieTitle, double price) {
        this(movieTitle, price, "Not assigned");
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public double getPrice() {
        return price;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    // Setters with validation
    public void setMovieTitle(String movieTitle) {
        if (movieTitle == null || movieTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Movie title cannot be empty");
        }
        this.movieTitle = movieTitle;
    }

    public void setPrice(double price) {
        if (price <= 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Price must be a positive number");
        }
        this.price = price;
    }

    public void setSeatNumber(String seatNumber) {
        if (seatNumber == null || seatNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Seat number cannot be empty");
        }
        this.seatNumber = seatNumber;
    }

    // Behaviour method 1
    public boolean book() {
        if (booked) {
            return false;
        }

        booked = true;
        return true;
    }

    // Behaviour method 2
    public boolean cancelBooking() {
        if (!booked) {
            return false;
        }

        booked = false;
        return true;
    }

    // Behaviour method 3
    public void applyDiscount(double percentage) {
        if (percentage < 0 || percentage > 100
                || Double.isNaN(percentage)
                || Double.isInfinite(percentage)) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 100"
            );
        }

        price = price - (price * percentage / 100);
    }

    // Behaviour method 4
    public boolean isAvailable() {
        return !booked;
    }

    @Override
    public String toString() {
        return "MovieTicket{" +
                "id=" + id +
                ", movieTitle='" + movieTitle + '\'' +
                ", price=" + price +
                ", seatNumber='" + seatNumber + '\'' +
                ", booked=" + booked +
                '}';
    }
}

