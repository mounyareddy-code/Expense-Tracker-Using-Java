package core;

import model.Expense;
import util.FileUtil;
import java.time.LocalDate;
import java.util.*;

public class ExpenseManager {
    private List<Expense> expenses;
    private double monthlyBudget = -1;

    public ExpenseManager() {
        // Initialize expenses from file
        expenses = FileUtil.readExpenses();
    }

    // Set monthly budget
    public void setMonthlyBudget(double budget) {
        this.monthlyBudget = budget;
    }

    // Add new expense
    public void addExpense(String category, double amount, LocalDate date, String description) {
        Expense expense = new Expense(category, amount, date, description);
        expenses.add(expense);
        FileUtil.writeExpense(expense);
        System.out.println("✅ Expense added successfully.");

        if (monthlyBudget > 0) {
            double total = getTotalForMonth(date.getMonthValue(), date.getYear());
            if (total > monthlyBudget) {
                System.out.println("⚠ WARNING: You exceeded your budget!");
            }
        }
    }

    // View all expenses
    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        }
        int index = 1;
        for (Expense e : expenses) {
            System.out.println(index + ". " + e);
            index++;
        }
    }

    // View expenses filtered by category
    public void viewExpensesByCategory(String category) {
        int index = 1;
        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                System.out.println(index + ". " + e);
                index++;
            }
        }
        if (index == 1) System.out.println("No expenses found in category: " + category);
    }

    // Get total spent for a specific month/year
    public double getTotalForMonth(int month, int year) {
        double total = 0;
        for (Expense e : expenses) {
            if (e.getDate().getMonthValue() == month && e.getDate().getYear() == year) {
                total += e.getAmount();
            }
        }
        return total;
    }

    // Show monthly summary
    public void showMonthlySummary(int month, int year) {
        double total = getTotalForMonth(month, year);
        System.out.println("Total spent in " + month + "/" + year + " = " + total);
    }

    // Sort expenses by date
    public void sortByDate(boolean ascending) {
        expenses.sort((e1, e2) -> ascending ?
                e1.getDate().compareTo(e2.getDate()) :
                e2.getDate().compareTo(e1.getDate()));
    }

    // Delete expense by index
    public void deleteExpense(int index) {
        if (index < 1 || index > expenses.size()) {
            System.out.println("Invalid index!");
            return;
        }
        expenses.remove(index - 1);
        FileUtil.overwriteExpenses(expenses);
        System.out.println("Expense deleted successfully.");
    }

    // Edit expense by index
    public void editExpense(int index, String category, double amount, LocalDate date, String description) {
        if (index < 1 || index > expenses.size()) {
            System.out.println("Invalid index!");
            return;
        }
        Expense e = expenses.get(index - 1);
        e.setCategory(category);
        e.setAmount(amount);
        e.setDate(date);
        e.setDescription(description);
        FileUtil.overwriteExpenses(expenses);
        System.out.println("Expense updated successfully.");
    }

    // Get total number of expenses
    public int getExpenseCount() {
        return expenses.size();
    }

    // Get a specific expense by index
    public Expense getExpense(int index) {
        if (index < 1 || index > expenses.size()) return null;
        return expenses.get(index - 1);
    }
}