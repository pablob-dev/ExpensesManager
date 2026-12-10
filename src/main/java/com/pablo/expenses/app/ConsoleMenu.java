package com.pablo.expenses.app;

import com.pablo.expenses.exceptions.DataFileException;
import com.pablo.expenses.exceptions.InvalidExpenseException;
import com.pablo.expenses.model.Category;
import com.pablo.expenses.model.Expense;
import com.pablo.expenses.service.ExpenseService;
import com.pablo.expenses.service.ReportService;

import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class ConsoleMenu {

    private final ExpenseService expenseService;
    private final ReportService reportService;
    private final Scanner in;
    private final PrintStream out;

    public ConsoleMenu(ExpenseService expenseService, ReportService reportService,
                       InputStream input, PrintStream out) {
        this.expenseService = expenseService;
        this.reportService = reportService;
        this.in = new Scanner(input, StandardCharsets.UTF_8);
        this.out = out;
    }

    public void run() {
        boolean running = true;
        while (running && in.hasNextLine()) {
            printMenu();
            String option = prompt("Choose an option: ").trim();
            switch (option) {
                case "1" -> handle(() -> registerExpense());
                case "2" -> handle(() -> listExpenses());
                case "3" -> handle(() -> deleteExpense());
                case "4" -> handle(() -> showReport());
                case "0" -> running = false;
                default -> out.println("Invalid option. Try again.");
            }
        }
        out.println("Goodbye!");
    }

    private void printMenu() {
        out.println();
        out.println("=== Expense Tracker ===");
        out.println("1) Register expense");
        out.println("2) List expenses");
        out.println("3) Delete expense");
        out.println("4) Report");
        out.println("0) Exit");
    }

    // Single place where errors become friendly messages.
    private void handle(Runnable action) {
        try {
            action.run();
        } catch (InvalidExpenseException | DataFileException e) {
            out.println("Error: " + e.getMessage());
        } catch (RuntimeException e) {
            out.println("Unexpected error: " + e.getMessage());
        }
    }

    private void registerExpense() {
        double amount = readAmount();
        String category = readCategory();
        String description = prompt("Description: ").trim();
        LocalDateTime date = readDate();

        boolean saved = expenseService.registerExpense(amount, category, description, date);
        out.println(saved ? "Saved" : "Not saved");
    }

    private void listExpenses() {
        out.println("1) All   2) By category Food " +
                "3) By Entertainment " +
                "4) By Education " +
                "5) Travel");
        String choice = prompt("Filter: ").trim();

        List<Expense> expenses;
        switch (choice) {
            case "1" -> expenses = expenseService.listExpenses();
            case "2" -> expenses = expenseService.listByCategory(Category.FOOD);
            case "3" -> expenses = expenseService.listByCategory(Category.ENTERTAINMENT);
            case "4" -> expenses = expenseService.listByCategory(Category.EDUCATION);
            case "5" -> expenses = expenseService.listByCategory(Category.TRAVEL);
            default -> {
                out.println("Invalid option.");
                return;
            }
        }
        printExpenses(expenses);
    }

    private void deleteExpense() {
        LocalDateTime date = readDate();
        boolean saved = expenseService.deleteExpense(date);
        out.println("Deleted expense " + saved);
    }

    private void showReport() {
        if (expenseService.listExpenses().isEmpty()) {
            out.println("No expenses registered yet.");
            return;
        }
        out.println(String.format(Locale.US, "Total spent: %.2f", reportService.totalSpent()));
        out.println("By category:");
        for (Map.Entry<Category, Double> entry : reportService.totalByCategory().entrySet()) {
            out.println(String.format(Locale.US, "  %-12s %10.2f", entry.getKey(), entry.getValue()));
        }
    }

    private void printExpenses(List<Expense> expenses) {
        if (expenses.isEmpty()) {
            out.println("No expenses found.");
            return;
        }
        out.println(String.format("%4s  %8s %s %10s",
                "AMOUNT", "CATEGORY", "DESCRIPTION","DATE"));
        for (Expense e : expenses) {
            out.println(String.format(Locale.US, "%4s  %8s %s %10s",
                    e.amount(), e.category(),e.description(),e.date()));
        }
    }

    // For converting bad texts into the specify format
    private String prompt(String message) {
        out.print(message);
        return in.hasNextLine() ? in.nextLine() : "";
    }

    private double readAmount() {
        String text = prompt("Amount: ").trim();
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new InvalidExpenseException("Amount must be a number");
        }
    }

    private LocalDateTime readDate() {
        String text = prompt("Date (yyyy-MM-dd'T'HH:mm, empty for now): ").trim();
        if (text.isEmpty()) {
            return LocalDateTime.now();
        }
        try {
            return LocalDateTime.parse(text);
        } catch (DateTimeParseException e) {
            throw new InvalidExpenseException("Date must use the format yyyy-MM-dd'T'HH:mm");
        }
    }

    private String readCategory(){
            String text = prompt("Insert Category Number " +
                "0/Entertaiment" +
                "1/Food" +
                "2/Education" +
                "3/Travel" ).trim();
            if(text.isEmpty()){
                throw new InvalidExpenseException("Category number must not be empty");
            }
            try{
                return Category.getCategoryByNumber(Integer.parseInt(text)).toString();
            }catch(IllegalArgumentException e ){
                 throw new  InvalidExpenseException("Category must be on the range ");
            }

    }




}