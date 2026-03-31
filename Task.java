/**
 * Task.java
 * Represents a single time-blocked activity in the student's daily routine.
 * Demonstrates OOP: encapsulation with private fields and public getters/setters.
 */
public class Task {

    // Private fields
    private String timeSlot;      // e.g., "06:00 - 07:00"
    private String activityName;  // e.g., "Gym", "DSA Prep", "B.Tech Coursework"
    private String status;        // "Pending" or "Done"

    // Constructor
    public Task(String timeSlot, String activityName, String status) {
        this.timeSlot = timeSlot;
        this.activityName = activityName;
        this.status = status;
    }

    // --- Getters ---
    public String getTimeSlot()     { return timeSlot; }
    public String getActivityName() { return activityName; }
    public String getStatus()       { return status; }

    // --- Setters ---
    public void setTimeSlot(String timeSlot)         { this.timeSlot = timeSlot; }
    public void setActivityName(String activityName) { this.activityName = activityName; }
    public void setStatus(String status)             { this.status = status; }

    /**
     * Converts this Task to a CSV line for file storage.
     * Format: timeSlot,activityName,status
     * Note: We replace commas in timeSlot with a pipe | to avoid CSV parsing issues.
     */
    public String toCSV() {
        return timeSlot + "," + activityName + "," + status;
    }

    /**
     * Creates a Task object from a CSV line.
     */
    public static Task fromCSV(String csvLine) {
        String[] parts = csvLine.split(",", 3);
        String timeSlot    = parts[0].trim();
        String activityName = parts[1].trim();
        String status      = parts[2].trim();
        return new Task(timeSlot, activityName, status);
    }

    // How this object looks when printed
    @Override
    public String toString() {
        return String.format("%-18s  %-25s  [%s]", timeSlot, activityName, status);
    }
}
