public class CashPayment extends Payment {
    private double cashTendered;

    public CashPayment(double amount, double cashTendered) {
        super(amount);
        this.cashTendered = cashTendered;
    }

    @Override
    public boolean processPayment() {
        if (cashTendered >= getAmount()) {
            setStatus(PaymentStatus.COMPLETED);
            return true;
        }
        return false;
    }
}
