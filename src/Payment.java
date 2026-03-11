import java.util.Date;
import java.util.UUID;
public abstract class Payment {
    private String paymentId;
    private double amount;
    private Date paymentDate;
    private PaymentStatus status;

    public Payment(double amount) {
        this.paymentId = UUID.randomUUID().toString();
        this.amount = amount;
        this.paymentDate = new Date();
        this.status = PaymentStatus.UNPAID;
    }
    public abstract boolean processPayment();
    public boolean refundPayment() {
        if (status == PaymentStatus.COMPLETED) {
            this.status = PaymentStatus.REFUNDED;
            return true;
        }
        return false;
    }
    public String getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Date getPaymentDate() {
        return paymentDate;
    }

    public PaymentStatus getStatus() {
        return status;
    }
    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
