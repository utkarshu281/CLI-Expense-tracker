# Expense Tracker CLI

A command-line Expense Tracker application built in **Java** using **Picocli** for command-line parsing. The application allows users to record, manage, and summarize their daily expenses directly from the terminal while storing data locally in a text file.

This project was built as a solution to the **roadmap.sh Expense Tracker** project.

**Project URL:**  
https://roadmap.sh/projects/expense-tracker

---

## Features

- Add a new expense with a description and amount.
- Automatically assign a unique ID to every expense.
- Automatically record the current date for each expense.
- Display all expenses in a formatted table.
- Delete an expense using its unique ID.
- Calculate the total amount spent across all expenses.
- Display expense summaries for a specific month.
- Store all expense data persistently in a local text file.
- Command-line interface powered by Picocli.

---

## Tech Stack

- **Language:** Java
- **CLI Library:** Picocli
- **Storage:** Plain Text File
- **Date API:** LocalDate
- **I/O:** BufferedReader, BufferedWriter, FileReader, FileWriter

---

## Project Structure

```
ExpenseTracker
│
├── ExpenseTracker.java      # CLI entry point
├── ExpenseLogic.java        # Business logic
├── storage.txt              # Expense data
└── README.md
```

---

## Usage

### Add an Expense

```bash
java -cp "lib/picocli-4.7.6.jar:src" ExpenseTracker add --amount 200 --description "Food"
```

### List Expenses

```bash
java -cp "lib/picocli-4.7.6.jar:src" ExpenseTracker list
```

### Delete an Expense

```bash
java -cp "lib/picocli-4.7.6.jar:src" ExpenseTracker delete --id 1
```

### View Total Summary

```bash
java -cp "lib/picocli-4.7.6.jar:src" ExpenseTracker summary
```

### View Monthly Summary

```bash
java -cp "lib/picocli-4.7.6.jar:src" ExpenseTracker summary --month 7
```

---

## Example Output

### List

```
| ID   | DATE       | DESCRIPTION          | AMOUNT |
|------|------------|----------------------|--------|
| 1    | 2026-07-08 | Food                 | 200    |
| 2    | 2026-07-08 | Laptop               | 60000  |
| 3    | 2026-07-09 | Electricity          | 1200   |
```

### Summary

```
Total Expense: 61400
```

### Monthly Summary

```
Total expenses for JULY: 61400
```

---

## What I Learned

Building this project helped me gain hands-on experience with several important Java concepts and software development practices.

- Working with Java File I/O to persist application data.
- Reading and writing files using `BufferedReader` and `BufferedWriter`.
- Using the `LocalDate` API for working with dates.
- Building command-line applications with the **Picocli** library.
- Understanding and using Java annotations in a real project.
- Parsing and validating user input.
- Formatting console output using `printf()`.
- Debugging file handling and command-line parsing issues.
- Organizing application logic into separate classes.
- Reading documentation to integrate a third-party library instead of relying solely on tutorials.

---

## Future Improvements

- Edit existing expenses.
- Expense categories.
- Search expenses by description.
- Export data to CSV.
- Store data in SQLite or PostgreSQL.
- Improve input validation.
- Better exception handling.
- Add unit tests with JUnit.
- Develop a JavaFX GUI version.
- Generate monthly and yearly reports.

---

## Author

**Utkarsh Upadhyay**

Built as part of the **roadmap.sh Backend Projects** roadmap to strengthen Java programming, object-oriented programming, file handling, and command-line application development.
