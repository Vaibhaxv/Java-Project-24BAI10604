# Hostel Expense & Routine Manager

A Java console application for B.Tech hostel students to track daily expenses and manage their academic + fitness routine. Built using core Java only — no external libraries.

---

## Project Structure

```
HostelManager/
├── Expense.java      — Data model for expense entries
├── Task.java         — Data model for routine tasks
├── Manager.java      — Core logic: ArrayList storage + File I/O
├── Main.java         — Console UI: Scanner + while-loop menu
├── expenses.csv      — Auto-generated on first expense entry
└── tasks.csv         — Auto-generated on first task entry
```

---

## How to Compile and Run

### Step 1 — Make sure Java is installed
```bash
java -version
```
You need JDK 8 or higher. If not installed: `sudo apt install default-jdk` (Linux/Ubuntu).

### Step 2 — Navigate to the project folder
```bash
cd path/to/HostelManager
```

### Step 3 — Compile all four files at once
```bash
javac Expense.java Task.java Manager.java Main.java
```
This creates `.class` files in the same directory. No errors should appear.

### Step 4 — Run the application
```bash
java Main
```

---

## Features

| Feature | Description |
|---|---|
| Add Expense | Record amount, category, date, and description |
| View Expenses | See all entries with a total spend summary |
| Add Routine Task | Block a time slot for Gym, DSA Prep, or Coursework |
| View Routine | See today's full schedule with status |
| Mark Task Done | Update any task from Pending → Done |
| Data Persistence | All data saved to CSV files; survives program restarts |

---

## Notes

- The CSV files (`expenses.csv`, `tasks.csv`) are created automatically in the same folder where you run `java Main`.
- If you type letters when a number is expected, the app will display a warning and not crash.
- No internet connection or external libraries required.
