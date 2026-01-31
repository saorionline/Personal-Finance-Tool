import java.time.LocalDate;

public class Expense {
    private int id;
    private double amount;
    private String description;
    private LocalDate date;
    private String category;

    // Constructor
    public Expense(double amount, String description, String category) {
        this.amount = amount;
        this.description = description;
        this.category = category;
        this.date = LocalDate.now(); // Default to today
    }

    // Getters and Setters would go here...
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public LocalDate getDate() { return date; }
}