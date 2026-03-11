import java.util.Date;
import java.util.ArrayList;
import java.util.List;
public class FlightInstance {
    private Date departureTime;
    private String gate;
    private FlightStatus status;
    private Aircraft aircraft;
    private Flight flight;
    private List<Pilot> pilots;
    private List<CrewMember> crew;

    public FlightInstance(Date departureTime, String gate, Aircraft aircraft) {
        this.departureTime = departureTime;
        this.gate = gate;
        this.aircraft = aircraft;
        this.flight = flight;
        this.status = FlightStatus.SCHEDULED;
        this.pilots = new ArrayList<>();
        this.crew = new ArrayList<>();
    }

    public boolean cancel() {
        this.status = FlightStatus.CANCELLED;
        return true;
    }
    public void updateStatus(FlightStatus status) {
        this.status = status;
    }

    public void assignPilot(Pilot pilot) {
        pilots.add(pilot);
    }

    public void assignCrewMember(CrewMember crewMember) {
        crew.add(crewMember);
    }
    public Date getDepartureTime() {
        return departureTime;
    }
    public void setDepartureTime(Date departureTime) {
        this.departureTime = departureTime;
    }

    public String getGate() {
        return gate;
    }
    public void setGate(String gate) {
        this.gate = gate;
    }

    public FlightStatus getStatus() {
        return status;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }
    public void setAircraft(Aircraft aircraft) {
        this.aircraft = aircraft;
    }

    public Flight getFlight() {
        return flight;
    }

    public List<Pilot> getPilots() {
        return pilots;
    }
    public List<CrewMember> getCrew() {
        return crew;
    }
}
