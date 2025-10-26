public class Expense extends Transaction {
    private final PaymentMethod payMethod;

    public Expense(double amount, String date, String time, PaymentMethod pm) {
        super(amount, date, time);
        if (pm == null) {
            throw new IllegalArgumentException("Payment Method cannot be null");
        }
        this.payMethod = pm;
    }

    @Override
    public double getEffectiveAmount() {
        double fee = getAmount() * payMethod.getFeeRate();
        return - (getAmount() + fee);
    }

    @Override
    public String toString() {
        return super.toString() + " pay=" + payMethod;
    }
}
