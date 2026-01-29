public class Booking {
    private int booking_id;
    private Ride ride;
    private User user;
    private int total_seats;
    private double total_fare;

    public User getUser() {
        return user;
    }

    public Ride getRide() {
        return ride;
    }

    public int getTotalSeats() {
        return total_seats;
    }

    public double getTotalFare() {
        return total_fare;
    }
    public Booking(int booking_id, Ride ride,User user, int total_seats, double total_fare ) {
        this.booking_id = booking_id;
        this.ride = ride;
        this.total_seats = total_seats;
        this.total_fare = total_fare;
        this.user = user;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "booking_id=" + booking_id +
                ", ride=" + ride +
                ", user=" + user +
                ", total_seats=" + total_seats +
                ", total_fare=" + total_fare +
                '}';
    }
}
