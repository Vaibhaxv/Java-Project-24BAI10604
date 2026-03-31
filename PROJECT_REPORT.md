# Project Report — Hostel Expense & Routine Manager

## Problem Statement

Hostel life for a B.Tech student involves managing three competing demands simultaneously: keeping up with academic coursework, preparing for competitive coding and DSA interviews, and maintaining personal health through regular gym workouts — all while operating within a tight monthly budget. Without a dedicated system, expenses go untracked, leading to overspending on canteen food and auto fares, and daily schedules remain unstructured, causing important study or fitness sessions to be skipped. Existing mobile apps are either too complex or require internet access, making a simple, offline, command-line tool the most practical solution for hostel environments.

## Proposed Solution

The Hostel Expense & Routine Manager is a Java-based console application that solves both problems in a unified interface. The Expense Tracker module allows students to log daily out-of-pocket expenses with a category (Food, Transport, Stationery), a date, and a short description, and displays a running total to maintain budget awareness. The Routine Manager module lets students block specific time slots for activities such as "DSA Prep (08:00–10:00)" or "Gym (06:00–07:00)" and mark them as Done once completed. All data is automatically persisted to CSV files on disk, so records survive application restarts without requiring any database setup.

## Technical Concepts Used

This project demonstrates four core Java concepts required in the curriculum. First, **Object-Oriented Programming**: the application is structured into four classes — `Expense`, `Task`, `Manager`, and `Main` — with full encapsulation (private fields, public getters/setters) and single-responsibility design. Second, **Collections**: `ArrayList<Expense>` and `ArrayList<Task>` from `java.util` are used for dynamic in-memory storage, with enhanced for-loops and index-based access. Third, **File Handling (I/O)**: `BufferedReader` and `FileReader` read persistent data from CSV files on startup, while `PrintWriter` and `FileWriter` write updates immediately after every change, using try-with-resources to ensure streams are always closed. Fourth, **Exception Handling**: `try-catch` blocks around all file operations and user input parsing (using `NumberFormatException`) prevent the application from crashing due to missing files, corrupted data, or invalid user input, ensuring a robust and user-friendly experience.
