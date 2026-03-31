import java.util.ArrayList;
import java.io.*;

/**
 * Manager.java
 * The brain of the application. Handles:
 *   - ArrayLists of Expense and Task objects (Collections)
 *   - Reading and writing data to CSV files (File Handling / I/O)
 *   - All business logic (add, view, mark done, summarise)
 *
 * Demonstrates: Collections (ArrayList), File I/O (BufferedReader / PrintWriter),
 *               Exception Handling (try-catch-finally).
 */
public class Manager {

    // ── File paths (files will be created in the same folder as the .class files)
    private static final String EXPENSES_FILE = "expenses.csv";
    private static final String TASKS_FILE    = "tasks.csv";

    // ── In-memory storage using ArrayList (a dynamic array from java.util)
    private ArrayList<Expense> expenses;
    private ArrayList<Task>    tasks;

    // Constructor — loads existing data from files when the app starts
    public Manager() {
        expenses = new ArrayList<>();
        tasks    = new ArrayList<>();
        loadExpenses();
        loadTasks();
    }

    // ═══════════════════════════════════════════════════════════
    //  EXPENSE METHODS
    // ═══════════════════════════════════════════════════════════

    /** Adds a new expense to the list and immediately saves to file. */
    public void addExpense(Expense e) {
        expenses.add(e);
        saveExpenses();
        System.out.println("✔ Expense added successfully.");
    }

    /** Prints all stored expenses with a running total. */
    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("\n────────────────────────────────────────────────────");
        System.out.printf("  %-10s  %-12s  %-10s  %s%n", "DATE", "CATEGORY", "AMOUNT", "DESCRIPTION");
        System.out.println("────────────────────────────────────────────────────");
        double total = 0;
        for (Expense e : expenses) {          // enhanced for-loop over ArrayList
            System.out.println("  " + e.toString());
            total += e.getAmount();
        }
        System.out.println("────────────────────────────────────────────────────");
        System.out.printf("  TOTAL SPENT: Rs. %.2f%n%n", total);
    }

    /** Returns the number of expenses stored. */
    public int getExpenseCount() { return expenses.size(); }

    // ═══════════════════════════════════════════════════════════
    //  TASK / ROUTINE METHODS
    // ═══════════════════════════════════════════════════════════

    /** Adds a new task to the routine and saves to file. */
    public void addTask(Task t) {
        tasks.add(t);
        saveTasks();
        System.out.println("✔ Task added to your routine.");
    }

    /** Prints all tasks for today's routine. */
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled yet.");
            return;
        }
        System.out.println("\n──────────────────────────────────────────────────────");
        System.out.printf("  %-18s  %-25s  %s%n", "TIME SLOT", "ACTIVITY", "STATUS");
        System.out.println("──────────────────────────────────────────────────────");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.printf("  %2d. %s%n", (i + 1), tasks.get(i).toString());
        }
        System.out.println("──────────────────────────────────────────────────────\n");
    }

    /**
     * Marks a task as "Done" by its 1-based index number.
     * @param index 1-based task number shown in viewTasks()
     * @return true if successful, false if index out of range
     */
    public boolean markTaskDone(int index) {
        if (index < 1 || index > tasks.size()) {
            return false;  // invalid index
        }
        tasks.get(index - 1).setStatus("Done");  // convert to 0-based index
        saveTasks();
        return true;
    }

    /** Returns the number of tasks stored. */
    public int getTaskCount() { return tasks.size(); }

    // ═══════════════════════════════════════════════════════════
    //  FILE I/O — SAVE METHODS
    // ═══════════════════════════════════════════════════════════

    /**
     * Writes all expenses to expenses.csv.
     * Uses PrintWriter wrapped in try-with-resources for automatic close.
     */
    private void saveExpenses() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(EXPENSES_FILE))) {
            for (Expense e : expenses) {
                pw.println(e.toCSV());
            }
        } catch (IOException ex) {
            System.out.println("⚠ Warning: Could not save expenses. " + ex.getMessage());
        }
    }

    /**
     * Writes all tasks to tasks.csv.
     */
    private void saveTasks() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(TASKS_FILE))) {
            for (Task t : tasks) {
                pw.println(t.toCSV());
            }
        } catch (IOException ex) {
            System.out.println("⚠ Warning: Could not save tasks. " + ex.getMessage());
        }
    }

    // ═══════════════════════════════════════════════════════════
    //  FILE I/O — LOAD METHODS
    // ═══════════════════════════════════════════════════════════

    /**
     * Reads expenses from expenses.csv on startup.
     * If the file doesn't exist yet, it silently skips (first run).
     * Demonstrates: BufferedReader, try-catch for FileNotFoundException.
     */
    private void loadExpenses() {
        File file = new File(EXPENSES_FILE);
        if (!file.exists()) return;  // first run — no file yet, that's fine

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    try {
                        expenses.add(Expense.fromCSV(line));
                    } catch (Exception e) {
                        // Skip corrupted lines without crashing the whole app
                        System.out.println("⚠ Skipped unreadable expense record.");
                    }
                }
            }
        } catch (IOException ex) {
            System.out.println("⚠ Could not load expenses file: " + ex.getMessage());
        }
    }

    /**
     * Reads tasks from tasks.csv on startup.
     * Same pattern as loadExpenses().
     */
    private void loadTasks() {
        File file = new File(TASKS_FILE);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    try {
                        tasks.add(Task.fromCSV(line));
                    } catch (Exception e) {
                        System.out.println("⚠ Skipped unreadable task record.");
                    }
                }
            }
        } catch (IOException ex) {
            System.out.println("⚠ Could not load tasks file: " + ex.getMessage());
        }
    }
}
