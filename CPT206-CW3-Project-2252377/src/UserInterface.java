import java.util.Scanner;
import java.util.ArrayList;

public class UserInterface {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BudgetManager manager = new BudgetManager();
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        addCategory(scanner, manager);
                        break;
                    case "2":
                        deleteCategory(scanner, manager);
                        break;
                    case "3":
                        addIncome(scanner, manager);
                        break;
                    case "4":
                        addExpense(scanner, manager);
                        break;
                    case "5":
                        viewByCategory(scanner, manager);
                        break;
                    case "6":
                        viewExceeding(scanner, manager);
                        break;
                    case "7":
                        viewInPeriod(scanner, manager);
                        break;
                    case "8":
                        listAllTransactions(manager);
                        break;
                    case "9":
                        resetCategory(scanner, manager);
                        break;
                    case "0":
                        running = false;
                        System.out.println("Exiting application.");
                        break;
                    default:
                        System.out.println("Invalid choice, please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== Budget Management Menu ===");
        System.out.println("1. Add Budget Category");
        System.out.println("2. Delete Budget Category");
        System.out.println("3. Add Income");
        System.out.println("4. Add Expense");
        System.out.println("5. View Expenses by Category");
        System.out.println("6. View Expenses Exceeding Threshold");
        System.out.println("7. View Transactions in Date Range");
        System.out.println("8. List All Transactions");
        System.out.println("9. Reset Category Expenditure");
        System.out.println("0. Exit");
        System.out.print("Please select: ");
    }

    private static void addCategory(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter category name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter monthly limit: ");
        double limit = Double.parseDouble(scanner.nextLine().trim());
        manager.addBudgetCategory(new BudgetCategory(name, limit));
        System.out.println("Category added.");
    }

    private static void deleteCategory(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter category name to delete: ");
        String name = scanner.nextLine().trim();
        BudgetCategory removed = manager.deleteBudgetCategory(name);

        if (removed != null) {
            System.out.println("Deleted category: " + removed);
        } else {
            System.out.println("Category not found.");
        }
    }

    private static void addIncome(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter income amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Enter income source: ");
        String source = scanner.nextLine().trim();
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine().trim();
        System.out.print("Enter time (HH:MM): ");
        String time = scanner.nextLine().trim();
        manager.addTransaction(new Income(amount, date, time, source));
        System.out.println("Income added.");
    }

    private static void addExpense(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter expense amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Enter payment method (cash/card/alipay/wechat): ");
        PaymentMethod method = PaymentMethod.fromString(scanner.nextLine().trim());
        System.out.print("Enter category name: ");
        String category = scanner.nextLine().trim();
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine().trim();
        System.out.print("Enter time (HH:MM): ");
        String time = scanner.nextLine().trim();
        try {
            manager.addTransaction(new Expense(amount, date, time, method), category);
            System.out.println("Expense added.");
        } catch (MonthlyLimitExceededException e) {
            System.out.println("Limit exceeded: " + e.getMessage());
        }
    }

    private static void viewByCategory(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter category name to view: ");
        String category = scanner.nextLine().trim();
        ArrayList<Expense> list = manager.getExpenseByCategory(category);
        System.out.println("Expenses in category \"" + category + "\":");

        for (Expense exp : list) {
            System.out.println("  " + exp);
        }
    }

    private static void viewExceeding(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter threshold amount: ");
        double threshold = Double.parseDouble(scanner.nextLine().trim());
        ArrayList<Expense> list = manager.getExpenseExceed(threshold);
        System.out.println("Expenses exceeding " + threshold + ":");

        for (Expense exp : list) {
            System.out.println("  " + exp);
        }
    }

    private static void viewInPeriod(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter start date (YYYY-MM-DD): ");
        String start = scanner.nextLine().trim();
        System.out.print("Enter end date (YYYY-MM-DD): ");
        String end = scanner.nextLine().trim();
        ArrayList<Transaction> all = manager.getAllTransac();
        System.out.println("Transactions from " + start + " to " + end + ":");

        for (Transaction t : all) {
            String d = t.getDate();
            if (d.compareTo(start) >= 0 && d.compareTo(end) <= 0) {
                System.out.println("  " + t);
            }
        }
    }

    private static void listAllTransactions(BudgetManager manager) {
        System.out.println("All transactions:");
        for (Transaction t : manager.getAllTransac()) {
            System.out.println("  " + t);
        }
    }

    private static void resetCategory(Scanner scanner, BudgetManager manager) {
        System.out.print("Enter category name to reset: ");
        String category = scanner.nextLine().trim();
        manager.resetCategory(category);
        System.out.println("Category \"" + category + "\" has been reset.");
    }
}
