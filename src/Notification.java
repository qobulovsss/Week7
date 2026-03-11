import java.util.Date;
import java.util.UUID;
public class Notification {
    private String notificationId;
    private String recipientEmail;
    private String subject;
    private String message;
    private Date sentDate;
    private NotificationType type;
    public enum NotificationType {
        RESERVATION_CONFIRMATION,
        RESERVATION_CANCELLATION,
        FLIGHT_UPDATE,
        PAYMENT_CONFIRMATION,
        FLIGHT_CANCELLATION
    }

    public Notification(String recipientEmail, String subject, String message, NotificationType type) {
        this.notificationId = UUID.randomUUID().toString();
        this.recipientEmail = recipientEmail;
        this.subject = subject;
        this.message = message;
        this.sentDate = new Date();
        this.type = type;
    }

    public void send() {
        System.out.println("Sending notification to: " + recipientEmail);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
        System.out.println("Type: " + type);
    }
    public String getNotificationId() {
        return notificationId;
    }
    public String getRecipientEmail() {
        return recipientEmail;
    }
    public String getSubject() {
        return subject;
    }
    public String getMessage() {
        return message;
    }
    public Date getSentDate() {
        return sentDate;
    }
    public NotificationType getType() {
        return type;
    }
}
