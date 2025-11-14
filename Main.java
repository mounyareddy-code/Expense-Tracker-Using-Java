import core.ExpenseManager;
import model.Expense;
import util.FileUtil;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();

        while (true) {
            System.out.println("\n=== Expense Tracker ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Filter by Category");
            System.out.println("4. Monthly Summary");
            System.out.println("5. Set Monthly Budget");
            System.out.println("6. Sort by Date");
            System.out.println("7. Delete Expense");
            System.out.println("8. Edit Expense");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addExpense(manager);
                case 2 -> manager.viewAllExpenses();
                case 3 -> filterByCategory(manager);
                case 4 -> monthlySummary(manager);
                case 5 -> setBudget(manager);
                case 6 -> sortByDate(manager);
                case 7 -> deleteExpense(manager);
                case 8 -> editExpense(manager);
                case 9 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void addExpense(ExpenseManager manager) {
        System.out.print("Enter category: ");
        String category = sc.nextLine();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(sc.nextLine(), formatter);
        System.out.print("Enter description: ");
        String description = sc.nextLine();
        manager.addExpense(category, amount, date, description);
    }

    private static void filterByCategory(ExpenseManager manager) {
        System.out.print("Enter category to filter: ");
        String category = sc.nextLine();
        manager.viewExpensesByCategory(category);
    }

    private static void monthlySummary(ExpenseManager manager) {
        System.out.print("Enter month (1–12): ");
        int month = sc.nextInt();
        System.out.print("Enter year: ");
        int year = sc.nextInt();
        manager.showMonthlySummary(month, year);
    }

    private static void setBudget(ExpenseManager manager) {
        System.out.print("Set monthly budget: ");
        double budget = sc.nextDouble();
        manager.setMonthlyBudget(budget);
        System.out.println("Budget set successfully.");
    }

    private static void sortByDate(ExpenseManager manager) {
        System.out.print("Sort by date (1: Oldest→Newest, 2: Newest→Oldest): ");
        boolean asc = sc.nextInt() == 1;
        manager.sortByDate(asc);
        System.out.println("Expenses sorted.");
    }

    private static void deleteExpense(ExpenseManager manager) {
        manager.viewAllExpenses();
        System.out.print("Enter index to delete: ");
        manager.deleteExpense(sc.nextInt());
    }

    private static void editExpense(ExpenseManager manager) {
        manager.viewAllExpenses();
        System.out.print("Enter index to edit: ");
        int index = sc.nextInt();
        sc.nextLine();
        Expense e = manager.getExpense(index);
        if (e == null) return;

        System.out.print("Enter new category (" + e.getCategory() + "): ");
        String category = sc.nextLine();
        if (category.isEmpty()) category = e.getCategory();

        System.out.print("Enter new amount (" + e.getAmount() + "): ");
        String amountStr = sc.nextLine();
        double amount = amountStr.isEmpty() ? e.getAmount() : Double.parseDouble(amountStr);

        System.out.print("Enter new date (" + e.getDate().format(formatter) + "): ");
        String dateStr = sc.nextLine();
        LocalDate date = dateStr.isEmpty() ? e.getDate() : LocalDate.parse(dateStr, formatter);

        System.out.print("Enter new description (" + e.getDescription() + "): ");
        String description = sc.nextLine();
        if (description.isEmpty()) description = e.getDescription();

        manager.editExpense(index, category, amount, date, description);
    }
}