import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
public class Itinerary {
    private String itineraryId;
    private String customerId;
    private Airport startingAirport;
    private Airport finalAirport;
    private Date creationDate;
    private List<FlightReservation> reservations;

    public Itinerary(String customerId, Airport startingAirport, Airport finalAirport) {
        this.itineraryId = UUID.randomUUID().toString();
        this.customerId = customerId;
        this.startingAirport = startingAirport;
        this.finalAirport = finalAirport;
        this.creationDate = new Date();
        this.reservations = new ArrayList<>();
    }

    public List<FlightReservation> getReservations() {
        return reservations;
    }

    public boolean makeReservation(FlightReservation reservation) {
        return reservations.add(reservation);
    }

    public boolean makePayment(Payment payment) {
        for (FlightReservation reservation : reservations) {
            if (reservation.getStatus() != ReservationStatus.REQUESTED) {
                return false;
            }
            reservation.setPayment(payment);
            reservation.setStatus(ReservationStatus.CONFIRMED);
        }
        return true;
    }

    public boolean cancelItinerary() {
        boolean allCancelled = true;
        for (FlightReservation reservation : reservations) {
            if (!reservation.cancel()) {
                allCancelled = false;
            }
        }
        return allCancelled;
    }
    public String getItineraryId() {
        return itineraryId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Airport getStartingAirport() {
        return startingAirport;
    }

    public Airport getFinalAirport() {
        return finalAirport;
    }

    public Date getCreationDate() {
        return creationDate;
    }
}
