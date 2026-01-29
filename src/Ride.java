public class Ride {
    String source;
    String destination;
    int total_seats;
    int available_seats;
    double fare;
    User created_by;


    public Ride(String source, String destination, int total_seats, int available_seats, double fare) {
        this.source = source;
        this.destination = destination;
        this.total_seats = total_seats;
        this.available_seats = available_seats;
        this.fare = fare;
    }


    @Override
    public String toString() {
        return "Ride{" +
                "available_seats=" + available_seats +
                ", destination='" + destination + '\'' +
                ", fare=" + fare +
                ", source='" + source + '\'' +
                ", total_seats=" + total_seats +
                '}';
    }
}
