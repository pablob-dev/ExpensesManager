// test: app/ConsoleMenuTest.java
package app;

import com.pablo.expenses.app.ConsoleMenu;
import com.pablo.expenses.repo.InMemoryExpensesRepo;
import com.pablo.expenses.service.ExpenseService;
import com.pablo.expenses.service.ReportService;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleMenuTest {

    // Runs the menu with the given lines as keyboard input and returns the screen output.
    private String run(String... lines) {
        String input = String.join("\n", lines) + "\n";
        InMemoryExpensesRepo repo = new InMemoryExpensesRepo();
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();

        ConsoleMenu menu = new ConsoleMenu(
                new ExpenseService(repo),
                new ReportService(repo),
                new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)),
                new PrintStream(bytes, true, StandardCharsets.UTF_8));
        menu.run();

        return bytes.toString(StandardCharsets.UTF_8);
    }

    @Test
    void exitOptionSaysGoodbye() {
        String output = run("0");

        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void invalidOptionShowsMessageAndKeepsRunning() {
        String output = run("9", "0");

        assertTrue(output.contains("Invalid option"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void registeredExpenseAppearsInTheList() {
        // 1 = register: amount, category, description, empty date (today)
        String output = run("1","50", "1", "Lunch", "","2","1","0");
        System.out.println(output);
        assertTrue(output.contains("Saved"));
        assertTrue(output.contains("50"));

    }

    @Test
    void nonNumericAmountShowsErrorAndKeepsRunning() {
        String output = run("1", "abc", "0");

        assertTrue(output.contains("Amount must be a number"));
        assertTrue(output.contains("Goodbye!"));
    }

    @Test
    void invalidDateShowsError() {
        String output = run("1", "50", "1", "Lunch", "31/12/2026", "0");

        System.out.println(output);
        assertTrue(output.contains("Date must use the format yyyy-MM-dd'T'HH:mm"));
    }

    @Test
    void negativeAmountShowsBusinessRuleError() {
        String output = run("1", "-5", "food", "Lunch", "", "0");

        assertTrue(output.contains("Error:"));
        assertFalse(output.contains("Saved expense"));
    }

    @Test
    void deletingAMissingDateTime() {
        String output = run("3", "99", "0");

        assertTrue(output.contains("Date must use the format yyyy-MM-dd'T'HH:mm"));
    }


    @Test
    void reportWithoutExpenses() {
        String output = run("4", "0");

        assertTrue(output.contains("No expenses registered yet"));
    }

    @Test
    void reportShowsTotalsAndTopCategory() {
        String output = run("1", "100", "1", "Lunch", "2026-12-08T10:29",
                "1", "300", "3", "Cinema", "2026-12-08T10:30",
                "4",
                "0");
        System.out.println(output);
        assertTrue(output.contains("Total spent: 400.00"));

    }

    @Test
    void endOfInputStopsTheMenuInsteadOfLoopingForever() {
        String output = run("1");

        assertTrue(output.contains("Goodbye!"));
    }
}
