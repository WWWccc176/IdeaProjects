public class Income extends Transaction {
    private final String source;

    public Income(double amount, String date, String time, String source) {
        super(amount, date, time);
        if (source == null) {
            throw new IllegalArgumentException("Income source cannot be null");
        }
        if (source.trim().isEmpty()){
            throw new IllegalArgumentException("Income source cannot be empty");
        }
        this.source = source.trim();
    }

    @Override
    public double getEffectiveAmount() {
        return getAmount();
    }

    @Override
    public String toString() {
        return super.toString() + " source=" + source;
    }
}
