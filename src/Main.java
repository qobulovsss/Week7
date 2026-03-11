import java.util.*;
public class Main {

    public static void main(String[] args) {

        Address address = new Address("Street 1", "Tashkent", "Uzbekistan");

        Airport tashkent = new Airport("Tashkent Airport",  address, "TAS");
        Airport dubai = new Airport("Dubai Airport", address, "DXB");

        Aircraft aircraft = new Aircraft("Boeing", "737", 2018);

        Flight flight = new Flight("HY101", tashkent, dubai, 180);

        FlightInstance instance =
                new FlightInstance(new Date(), "A1", aircraft);

        Passenger passenger =
                new Passenger("Ali", "AB12345");

        FlightSeat seat =
                new FlightSeat("12A", SeatType.REGULAR, SeatClass.ECONOMY, 250);

        FlightReservation reservation =
                new FlightReservation("RES1001", instance);

        reservation.addPassenger(passenger, seat);

        Payment payment = new Payment(250) {
            @Override
            public boolean processPayment() {
                return false;
            }
        };
        payment.processPayment();

        System.out.println("Reservation created for passenger: "
                + passenger.getName());
        System.out.println("Seat: " + seat.getSeatNumber());
        System.out.println("Payment Status: " + payment.getStatus());
    }
}