import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        List<Ride> rideList = new ArrayList<>();


        RideBookingSystem rideBookingSystem = new RideBookingSystem();
        rideBookingSystem.createRide("delhi","jaipur",5,3,700);
        rideBookingSystem.createRide("noida","agra",7,4,500);
        rideBookingSystem.createRide("lucknow","kanpur",5,3,400);
        rideBookingSystem.createRide("gurgaon","faridabad",5,4,300);


        System.out.println("All Rides:");
        System.out.println(rideBookingSystem.getAllRide());

        System.out.println("\nSearching Ride Delhi → Jaipur");
        System.out.println(rideBookingSystem.searchRide("delhi","jaipur"));

        System.out.println("\nBooking Ride Delhi → Jaipur");
        rideBookingSystem.bookRide("delhi","jaipur");

        System.out.println("\nAfter booking:");
        System.out.println(rideBookingSystem.searchRide("delhi","jaipur"));


    }
}