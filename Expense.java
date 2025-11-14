package model;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Expense {
    private String category;
    private double amount;
    private LocalDate date;
    private String description;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Expense(String category, double amount, LocalDate date, String description) {
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String toFileString() {
        return category + "," + amount + "," + date.format(formatter) + "," + description;
    }

    @Override
    public String toString() {
        return category + " | " + amount + " | " + date.format(formatter) + " | " + description;
    }

    public static Expense fromFileString(String line) {
        String[] parts = line.split(",", 4);
        String category = parts[0];
        double amount = Double.parseDouble(parts[1]);
        LocalDate date = LocalDate.parse(parts[2], formatter);
        String description = parts[3];
        return new Expense(category, amount, date, description);
    }
}