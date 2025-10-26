import java.util.ArrayList;

public class BudgetManager {
    private final ArrayList<Transaction> transactions;
    private final ArrayList<BudgetCategory> categories;

    public BudgetManager() {
        transactions = new ArrayList<>();
        categories = new ArrayList<>();
    }

    public void addBudgetCategory(BudgetCategory cat) {
        if (cat == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
        for (BudgetCategory c : categories) {
            if (c.getName().equals(cat.getName())) {
                throw new IllegalArgumentException("Category already exists: " + cat.getName());
            }
        }
        categories.add(cat);
    }

    public BudgetCategory deleteBudgetCategory(String name) {
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).getName().equals(name)) {
                return categories.remove(i);
            }
        }
        return null;
    }

    public void resetCategory(String name) {
        for (BudgetCategory c : categories) {
            if (c.getName().equals(name)) {
                c.reset();
                return;
            }
        }
        throw new IllegalArgumentException("Category not found: " + name);
    }

    public void addTransaction(Income inc) {
        if (inc == null) {
            throw new IllegalArgumentException("Income cannot be null");
        }
        transactions.add(inc);
    }

    public void addTransaction(Expense exp, String categoryName)
            throws MonthlyLimitExceededException {
        if (exp == null || categoryName == null) {
            throw new IllegalArgumentException("Expense or Category name cannot be null");
        }

        BudgetCategory found = null;
        for (BudgetCategory c : categories) {
            if (c.getName().equals(categoryName)) {
                found = c;
                break;
            }
        }
        if (found == null) {
            throw new IllegalArgumentException("Category not found: " + categoryName);
        }

        double cost = -exp.getEffectiveAmount();

        double projected = found.getCurrentExpend() + cost;
        if (projected > found.getMonthlyLimit()) {
            String msg = String.format(
                    "Category \"%s\" exceeded limit, limit=%.2f, spent=%.2f",
                    found.getName(), found.getMonthlyLimit(), found.getCurrentExpend()
            );
            throw new MonthlyLimitExceededException(msg);
        }

        // 3) 校验通过后真正记账
        found.addExpense(cost);
        transactions.add(exp);
        found.getExpense().add(exp);
    }

    public ArrayList<Expense> getExpenseByCategory(String name) {
        for (BudgetCategory c : categories) {
            if (c.getName().equals(name)) {
                return new ArrayList<>(c.getExpense());
            }
        }
        throw new IllegalArgumentException("Category not found: " + name);
    }

    public ArrayList<Expense> getExpenseExceed(double thresh) {
        ArrayList<Expense> result = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t instanceof Expense) {
                double cost = -t.getEffectiveAmount();  // net 负值取反
                if (cost > thresh) {
                    result.add((Expense) t);
                }
            }
        }
        return result;
    }

    public ArrayList<Transaction> getAllTransac() {
        return new ArrayList<>(transactions);
    }
}
