package util;

import model.Expense;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {
    private static final String FILE_NAME = "data.txt";

    // Read expenses from file
    public static List<Expense> readExpenses() {
        List<Expense> expenses = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    expenses.add(Expense.fromFileString(line));
                }
            }
        } catch (FileNotFoundException e) {
            // File will be created when first expense is added
        } catch (IOException e) {
            e.printStackTrace();
        }
        return expenses;
    }

    // Append a single expense to file
    public static void writeExpense(Expense expense) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(expense.toFileString());
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Overwrite the entire file with updated expenses
    public static void overwriteExpenses(List<Expense> expenses) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense expense : expenses) {
                bw.write(expense.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}