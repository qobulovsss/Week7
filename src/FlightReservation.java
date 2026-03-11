import java.util.Date;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
public class FlightReservation {
    private String reservationNumber;
    private FlightInstance flight;
    private Map<Passenger, FlightSeat> seatMap;
    private Date creationDate;
    private ReservationStatus status;
    private Payment payment;
    public FlightReservation(String reservationNumber, FlightInstance flight) {
        this.reservationNumber = reservationNumber;
        this.flight = flight;
        this.seatMap = new HashMap<>();
        this.creationDate = new Date();
        this.status = ReservationStatus.REQUESTED;
    }
    public static FlightReservation fetchReservationDetails(String reservationNumber) {
        return null;
    }

    public List<Passenger> getPassengers() {
        return new ArrayList<>(seatMap.keySet());
    }

    public void addPassengerSeat(Passenger passenger, FlightSeat seat) {
        seatMap.put(passenger, seat);
        seat.setAvailable(false);
    }

    public boolean cancel() {
        if (status == ReservationStatus.CONFIRMED || status == ReservationStatus.REQUESTED) {
            this.status = ReservationStatus.CANCELLED;
            // Free up seats
            for (FlightSeat seat : seatMap.values()) {
                seat.setAvailable(true);
            }
            return true;
        }
        return false;
    }
    public String getReservationNumber() {
        return reservationNumber;
    }

    public FlightInstance getFlight() {
        return flight;
    }

    public Map<Passenger, FlightSeat> getSeatMap() {
        return seatMap;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public ReservationStatus getStatus() {
        return status;
    }
    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public Payment getPayment() {
        return payment;
    }
    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public void addPassenger(Passenger passenger, FlightSeat seat) {
    }
}
