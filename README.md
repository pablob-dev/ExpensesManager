
## Expense Manager 

![CI](https://github.com/pablob-dev/ExpensesManager/actions/workflows/ci.yml/badge.svg)

Command-line app in Java to register and count personal expenses.
The idea is simple but uses a professional-type architecture, automated 
testing and C
Built to demostrate the uses of professional software practice for the 
development of Systems

## Features
- Register expenses (amount, category, description, date)
- List all expenses, or filter by category or month
- Delete an expense by Date
- Report: total spent, total per category 
- Data is saved to a CSV file, loads and persists

Uses an identifier based on the date, with minute level precision,
so the only constraint is that there can be only one expense per minute,
it can store your current time but if you can to type it manually
do it this way 2026, 12, 8, 10, 30 -> 2026-12-08T10:30


## Tech stack
Java 17 · Maven · JUnit 5 · Mockito · GitHub Actions

## Getting started

Requirements: JDK 17 and Maven.

```bash
git clone https://github.com/pablob-dev/ExpensesManager.git
cd ExpensesManager
mvn test
mvn compile exec:java
```

By default data is stored in `expenses.csv` in the working directory.

## Project structure
```
src/main/java/com/pablo/expenses/
  model/        Expense (record),Category (enum)
  exceptions/   InvalidExpenseException,DataFileException
  repo/         ExpenseRepo (interface), InMemoryExpensesRepo, FileExpenseRepo
  service/      ExpenseService (business rules), ReportService (reports)
  app/          ConsoleMenu, Main
```

## Design decisions
- **Layers with a single responsibility.** 
  Menu just reads and prints information, services specify the data constraints,
  and repo specifies how the data is stored
- **Services depend on an interface** (`ExpenseRepo`), 
  This is inyected throught the constructor, so service doesnt know 
  anything about how to store it but knows that happens, by doing this
  i can change the implementations of the interface without breaking
  anything
- **`ConsoleMenu` receives its input and output streams** 
  instead of using `System.in`/`System.out`, it uses InputStream and
  PrintStream, so it doesnt care about the source of the data,just
  that the data exists
- **Custom exceptions**
  Instead of the old reliable Expection, this uses custom exceptions
  for better handling
- **limitation**
  For a professional use the operations need to be done with BigDecimal
## Testing
35 Tests Done using Junit and Mockito

## Development notes
For this, i used an AI assistant to guide my process toward a one more
professional, with me adapting and reviewing everything.The console menu
is not fully finished but my intention is to use another type of 
interface for my real applications, this project was made strictly 
for practicing a professional backend workflow.  

