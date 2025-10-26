import java.util.UUID;

public abstract class Transaction {
    private final UUID id;
    private final double amount;//must be positive
    private final String date;//"YYYY-MM-DD"
    private final String time;//"HH:MM"

    //condition
    public Transaction(double amount, String date, String time) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Date cannot be empty");
        }
        if (time == null || time.trim().isEmpty()) {
            throw new IllegalArgumentException("Time cannot be empty");
        }
        this.id = UUID.randomUUID();
        this.amount = amount;
        this.date = date.trim();
        this.time = time.trim();
    }

    //getter
    public UUID getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public abstract double getEffectiveAmount();

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + " [id=" + id.toString()
                + ", date=" + date
                + ", time=" + time
                + ", raw=" + String.format("%.2f", amount)
                + ", net=" + String.format("%.2f", getEffectiveAmount())
                + "]";
    }
}
