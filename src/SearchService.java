import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class SearchService {
    private List<Flight> allFlights;

    public SearchService() {
        this.allFlights = new ArrayList<>();
    }

    public void addFlight(Flight flight) {
        allFlights.add(flight);
    }

    public List<Flight> searchFlights(String sourceAirportCode, String destinationAirportCode, Date date) {
        return allFlights.stream()
                .filter(flight ->
                        flight.getDeparture().getCode().equals(sourceAirportCode) &&
                                flight.getArrival().getCode().equals(destinationAirportCode)
                )
                .filter(flight ->
                        flight.getFlightInstances().stream()
                                .anyMatch(instance ->
                                        isSameDay(instance.getDepartureTime(), date) &&
                                                instance.getStatus() != FlightStatus.CANCELLED
                                )
                )
                .collect(Collectors.toList());
    }

    public List<FlightInstance> searchFlightInstances(String sourceAirportCode,
                                                      String destinationAirportCode,
                                                      Date date,
                                                      SeatClass seatClass,
                                                      int numberOfPassengers) {
        List<FlightInstance> availableInstances = new ArrayList<>();

        for (Flight flight : allFlights) {
            if (flight.getDeparture().getCode().equals(sourceAirportCode) &&
                    flight.getArrival().getCode().equals(destinationAirportCode)) {

                for (FlightInstance instance : flight.getFlightInstances()) {
                    if (isSameDay(instance.getDepartureTime(), date) &&
                            instance.getStatus() != FlightStatus.CANCELLED) {

                        // Check seat availability
                        int availableSeats = 0;
                        for (Seat seat : instance.getAircraft().getSeats()) {
                            if (seat instanceof FlightSeat) {
                                FlightSeat flightSeat = (FlightSeat) seat;
                                if (flightSeat.getSeatClass() == seatClass &&
                                        flightSeat.isAvailable()) {
                                    availableSeats++;
                                }
                            }
                        }

                        if (availableSeats >= numberOfPassengers) {
                            availableInstances.add(instance);
                        }
                    }
                }
            }
        }

        return availableInstances;
    }

    private boolean isSameDay(Date date1, Date date2) {
        return date1.getDate() == date2.getDate() &&
                date1.getMonth() == date2.getMonth() &&
                date1.getYear() == date2.getYear();
    }
}