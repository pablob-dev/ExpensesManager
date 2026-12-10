// app/Main.java
package com.pablo.expenses.app;

import com.pablo.expenses.exceptions.DataFileException;
import com.pablo.expenses.repo.ExpenseRepo;
import com.pablo.expenses.repo.FileExpenseRepo;
import com.pablo.expenses.service.ExpenseService;
import com.pablo.expenses.service.ReportService;

import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {
        Path dataFile = Path.of(args.length > 0 ? args[0] : "expenses.csv");

        try {
            ExpenseRepo repository = new FileExpenseRepo(dataFile);
            ExpenseService expenseService = new ExpenseService(repository);
            ReportService reportService = new ReportService(repository);

            new ConsoleMenu(expenseService, reportService, System.in, System.out).run();
        } catch (DataFileException e) {
            System.err.println("Could not start: " + e.getMessage());
            System.exit(1);
        }
    }
}
