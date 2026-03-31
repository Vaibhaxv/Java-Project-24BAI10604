/**
 * Expense.java
 * Represents a single expense entry made by the hostel student.
 * Demonstrates OOP: encapsulation with private fields and public getters/setters.
 */
public class Expense {

    // Private fields — encapsulated, not accessible directly from outside
    private double amount;
    private String category;   // e.g., "Food", "Transport", "Stationery"
    private String date;       // Format: DD-MM-YYYY (stored as String for simplicity)
    private String description;

    // Constructor: used to create a new Expense object
    public Expense(double amount, String category, String date, String description) {
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
    }

    // --- Getters (to read private fields) ---
    public double getAmount()      { return amount; }
    public String getCategory()    { return category; }
    public String getDate()        { return date; }
    public String getDescription() { return description; }

    // --- Setters (to modify private fields) ---
    public void setAmount(double amount)         { this.amount = amount; }
    public void setCategory(String category)     { this.category = category; }
    public void setDate(String date)             { this.date = date; }
    public void setDescription(String description) { this.description = description; }

    /**
     * Converts this Expense to a CSV line for file storage.
     * Format: amount,category,date,description
     */
    public String toCSV() {
        return amount + "," + category + "," + date + "," + description;
    }

    /**
     * Creates an Expense object from a CSV line read from the file.
     * This is a static "factory" method — it builds an object from raw text.
     */
    public static Expense fromCSV(String csvLine) {
        String[] parts = csvLine.split(",", 4); // max 4 parts (description may have commas)
        double amount = Double.parseDouble(parts[0].trim());
        String category = parts[1].trim();
        String date = parts[2].trim();
        String description = parts[3].trim();
        return new Expense(amount, category, date, description);
    }

    // How this object looks when printed (used in display menus)
    @Override
    public String toString() {
        return String.format("[%s] %-12s  Rs.%-8.2f  %s", date, category, amount, description);
    }
}
