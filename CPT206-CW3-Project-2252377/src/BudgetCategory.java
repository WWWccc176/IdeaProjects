import java.util.ArrayList;

public class BudgetCategory {
    private final String name;
    private final double monthlyLimit;
    private double currentExpenditure;
    private final ArrayList<Expense> expenses;

    public BudgetCategory(String name, double limit) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Category name cannot be null or empty");
        }
        if (limit < 0) {
            throw new IllegalArgumentException("Monthly limit cannot be negative");
        }
        this.name = name.trim();
        this.monthlyLimit = limit;
        this.currentExpenditure = 0.0;
        this.expenses = new ArrayList<>();
    }

    //getter
    public String getName() {
        return name;
    }

    public double getMonthlyLimit() {
        return monthlyLimit;
    }

    public double getCurrentExpend() {
        return currentExpenditure;
    }

    public ArrayList<Expense> getExpense() {
        return expenses;
    }

    //Condition
    public void addExpense(double amt) {
        if (amt < 0) {
            throw new IllegalArgumentException("Expense amount must be non-negative");
        }
        currentExpenditure += amt;
    }

    public boolean isOverLimit() {
        return currentExpenditure > monthlyLimit;
    }

    public void reset() {
        currentExpenditure = 0.0;
        expenses.clear();
    }

    @Override
    public String toString() {
        String flag = isOverLimit() ? " (over limit)" : "";
        return "Category=" + name
                + ", limit=" + String.format("%.2f", monthlyLimit)
                + ", spent=" + String.format("%.2f", currentExpenditure)
                + flag;
    }
}
