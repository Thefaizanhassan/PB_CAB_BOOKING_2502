import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RideBookingSystem {

    public List<Ride> rideList = new ArrayList<>();
    public List<User> userList = new ArrayList<>();
    public List<Booking> bookingList = new ArrayList<>();
    int booking_id=0;


    public void registerUser(String name, String email, long mobile, String password){
        User user = new User(name, email, mobile, password);
        userList.add(user);
    }

    public void login(String email, String password){

    }

    updateUser(){

    }

    deleteAccount(){

    }



    public void createRide(User user,String source, String destination, int total_seats, int available_seats, double fare){
        Ride ride = new Ride(source, destination, total_seats, available_seats, fare);
        ride.created_by = user;
        rideList.add(ride);
    }

    public List<Ride> getAllRide(){
        return rideList;
    }

    public List<Ride> searchRide(String source, String destination){
        List<Ride> result = new ArrayList<>();

        for(int i = 0; i < rideList.size(); i++){
            Ride ride = rideList.get(i);
            if(ride.source.equalsIgnoreCase(source) &&
                    ride.destination.equalsIgnoreCase(destination)){
                result.add(ride);
            }
        }
        return result;
    }



    public void bookRide(Ride ride, User user, int total_seats){
        if(total_seats>ride.available_seats){
            System.out.println("No seats available");
            return;
        }

        Booking booking = new Booking(booking_id,  ride, user,  total_seats,  ride.fare );
        bookingList.add(booking);
        ride.available_seats -=total_seats;
        booking_id++;
    }

    public void getUserBookRide(User user){
        //list of all rides booked by user
        for(Booking b:bookingList){
            if(b.getUser()==user){
                System.out.println(b);
            }
        }
    }


    public void getUserCreatedRides(User user){
        List<Ride> result = new ArrayList<>();

        for(Ride r:rideList){
            if(r.created_by == user){
                result.add(r);
            }
        }
        System.out.println(result);
    }


    updateBooking(){

    }


    public void deleteBooking(Booking booking){
        Iterator<Booking> it = bookingList.iterator();

        while(it.hasNext()){
            Booking b = it.next();
            if(b.equals(booking)){
                it.remove();
                System.out.println("Booking deleted successfully");
                return;
            }
        }

        System.out.println("Booking not found");
    }






    //authentication and authorization
    //maps
    //ai chatbot
    //ai fair recommendation
    //fair bargaining






}
