import java.util.Scanner;

/**
 * Main.java
 * Entry point of the Hostel Expense & Routine Manager.
 *
 * Demonstrates:
 *   - Scanner for user input
 *   - while loop for the interactive menu
 *   - try-catch for invalid input (e.g., typing "abc" when a number is expected)
 *   - Calling methods on the Manager object (composition)
 */
public class Main {

    // Single Scanner instance shared across all input — good practice
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Create the Manager — this also loads saved data from CSV files
        Manager manager = new Manager();

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Hostel Expense & Routine Manager  v1.0 ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("  Data auto-loads from file. Changes are saved instantly.\n");

        boolean running = true;

        // ── MAIN MENU LOOP ──────────────────────────────────────────
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1:
                    handleAddExpense(manager);
                    break;
                case 2:
                    manager.viewExpenses();
                    break;
                case 3:
                    handleAddTask(manager);
                    break;
                case 4:
                    manager.viewTasks();
                    break;
                case 5:
                    handleMarkDone(manager);
                    break;
                case 6:
                    System.out.println("\n  Goodbye! Keep coding and stay fit. 💪\n");
                    running = false;
                    break;
                default:
                    System.out.println("  Invalid option. Please choose 1–6.\n");
            }
        }

        sc.close();  // Always close the Scanner when done
    }

    // ── MENU DISPLAY ────────────────────────────────────────────
    private static void printMainMenu() {
        System.out.println("┌─────────────────────────────────┐");
        System.out.println("│           MAIN MENU             │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  1. Add Expense                 │");
        System.out.println("│  2. View All Expenses           │");
        System.out.println("│  3. Add Routine Task            │");
        System.out.println("│  4. View Today's Routine        │");
        System.out.println("│  5. Mark Task as Done           │");
        System.out.println("│  6. Exit                        │");
        System.out.println("└─────────────────────────────────┘");
    }

    // ── EXPENSE HANDLERS ────────────────────────────────────────

    /**
     * Collects expense details from the user and creates an Expense object.
     * Exception handling ensures the app doesn't crash on bad input.
     */
    private static void handleAddExpense(Manager manager) {
        System.out.println("\n  ── Add New Expense ──");

        double amount = readDouble("  Enter amount (Rs.): ");
        if (amount <= 0) {
            System.out.println("  Amount must be greater than 0. Cancelled.\n");
            return;
        }

        System.out.print("  Enter category (Food/Transport/Stationery/Other): ");
        String category = sc.nextLine().trim();
        if (category.isEmpty()) category = "Other";

        System.out.print("  Enter date (DD-MM-YYYY): ");
        String date = sc.nextLine().trim();
        if (date.isEmpty()) date = "Unknown";

        System.out.print("  Enter description: ");
        String desc = sc.nextLine().trim();
        if (desc.isEmpty()) desc = "-";

        // Build the Expense object and pass it to the Manager
        Expense expense = new Expense(amount, category, date, desc);
        manager.addExpense(expense);
        System.out.println();
    }

    // ── TASK HANDLERS ───────────────────────────────────────────

    /**
     * Collects task details from the user and creates a Task object.
     */
    private static void handleAddTask(Manager manager) {
        System.out.println("\n  ── Add Routine Task ──");

        System.out.print("  Enter time slot (e.g. 06:00 - 07:00): ");
        String timeSlot = sc.nextLine().trim();
        if (timeSlot.isEmpty()) timeSlot = "Unspecified";

        System.out.println("  Activity suggestions: Gym | DSA Prep | B.Tech Coursework | Self-Study | Meal");
        System.out.print("  Enter activity name: ");
        String activity = sc.nextLine().trim();
        if (activity.isEmpty()) activity = "General";

        // New tasks always start as Pending
        Task task = new Task(timeSlot, activity, "Pending");
        manager.addTask(task);
        System.out.println();
    }

    /**
     * Lets the user mark a specific task as Done by entering its number.
     */
    private static void handleMarkDone(Manager manager) {
        if (manager.getTaskCount() == 0) {
            System.out.println("\n  No tasks to mark. Add some tasks first.\n");
            return;
        }
        manager.viewTasks();  // show the list with numbers first
        int taskNum = readInt("  Enter task number to mark as Done: ");
        boolean success = manager.markTaskDone(taskNum);
        if (success) {
            System.out.println("  ✔ Task marked as Done!\n");
        } else {
            System.out.println("  Invalid task number. Please try again.\n");
        }
    }

    // ── HELPER METHODS ──────────────────────────────────────────

    /**
     * Safely reads an integer from the user.
     * If they type something that isn't a number, catches InputMismatchException
     * and returns -1 instead of crashing.
     */
    private static int readInt(String prompt) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(sc.nextLine().trim());
            return value;
        } catch (NumberFormatException e) {
            // User typed a non-integer — handle gracefully
            System.out.println("  ⚠ Invalid input. Please enter a whole number.");
            return -1;
        }
    }

    /**
     * Safely reads a double (decimal number) from the user.
     * Catches NumberFormatException and returns -1 if input is invalid.
     */
    private static double readDouble(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  ⚠ Invalid amount. Please enter a number like 45 or 12.50.");
            return -1;
        }
    }
}
