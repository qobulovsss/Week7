public class CheckPayment extends Payment {
    private String checkNumber;
    private String bankName;

    public CheckPayment(double amount, String checkNumber, String bankName) {
        super(amount);
        this.checkNumber = checkNumber;
        this.bankName = bankName;
    }

    @Override
    public boolean processPayment() {
        setStatus(PaymentStatus.PENDING);
        return true;
    }
}
