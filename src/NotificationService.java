import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notificationHistory;
    public NotificationService() {
        this.notificationHistory = new ArrayList<>();
    }

    public void sendReservationConfirmation(Customer customer, Itinerary itinerary) {
        String subject = "Reservation Confirmation";
        String message = "Your itinerary " + itinerary.getItineraryId() +
                " has been confirmed with " + itinerary.getReservations().size() + " flights.";

        Notification notification = new Notification(
                customer.getEmail(),
                subject,
                message,
                Notification.NotificationType.RESERVATION_CONFIRMATION
        );

        notification.send();
        notificationHistory.add(notification);
    }

    public void sendReservationCancellation(Customer customer, Itinerary itinerary) {
        String subject = "Reservation Cancellation";
        String message = "Your itinerary " + itinerary.getItineraryId() + " has been cancelled.";

        Notification notification = new Notification(
                customer.getEmail(),
                subject,
                message,
                Notification.NotificationType.RESERVATION_CANCELLATION
        );

        notification.send();
        notificationHistory.add(notification);
    }

    public void sendFlightUpdate(Customer customer, FlightInstance flightInstance, String update) {
        String subject = "Flight Update";
        String message = "Flight " + flightInstance.getFlight().getFlightNumber() +
                " update: " + update;

        Notification notification = new Notification(
                customer.getEmail(),
                subject,
                message,
                Notification.NotificationType.FLIGHT_UPDATE
        );

        notification.send();
        notificationHistory.add(notification);
    }

    public void sendFlightCancellation(Customer customer, FlightInstance flightInstance) {
        String subject = "Flight Cancellation";
        String message = "Flight " + flightInstance.getFlight().getFlightNumber() +
                " on " + flightInstance.getDepartureTime() + " has been cancelled.";
        Notification notification = new Notification(
                customer.getEmail(),
                subject,
                message,
                Notification.NotificationType.FLIGHT_CANCELLATION
        );

        notification.send();
        notificationHistory.add(notification);
    }

    public List<Notification> getNotificationHistory() {
        return notificationHistory;
    }
}
