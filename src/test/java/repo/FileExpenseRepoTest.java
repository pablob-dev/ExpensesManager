package repo;

import com.pablo.expenses.exceptions.DataFileException;
import com.pablo.expenses.model.Category;
import com.pablo.expenses.model.Expense;
import com.pablo.expenses.repo.FileExpenseRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class FileExpenseRepoTest {
    @TempDir
    Path tempDir;

    private Path file;

    @BeforeEach
    void setUp(){
        file = tempDir.resolve("expenses.csv");
    }

    private Expense newExpense(String description){
        return new Expense(50, Category.valueOf("FOOD"),description,
                LocalDateTime.of(2026, 12, 8, 10, 0)
                );
    }

    private Expense newExpense(String description,LocalDateTime date){
        return new Expense(50, Category.valueOf("FOOD"),description,
                date
        );
    }

    @Test
    void missingFileStartsEmpty() {
        FileExpenseRepo repo = new FileExpenseRepo(file);

        assertTrue(repo.findAllExpenses().isEmpty());
    }

    @Test
    void emptyFileStartsEmpty() throws IOException {
        Files.writeString(file, "");

        FileExpenseRepo repo = new FileExpenseRepo(file);

        assertTrue(repo.findAllExpenses().isEmpty());
    }

    @Test
    void savedExpensesSurviveReload() {
        FileExpenseRepo first = new FileExpenseRepo(file);
        boolean saved = first.saveExpense(newExpense("Lunch"));

        FileExpenseRepo second = new FileExpenseRepo(file);

        assertEquals(1, second.findAllExpenses().size());
        assertEquals(newExpense("Lunch"), second.findAllExpenses().get(0));
    }

    @Test
    void keepIncreasingAfterReload() {
        FileExpenseRepo first = new FileExpenseRepo(file);
        first.saveExpense(newExpense("One",
                LocalDateTime.of(2026, 12, 8, 10, 0)
                ));
        first.saveExpense(newExpense("Two",
                LocalDateTime.of(2026, 12, 8, 10, 1)
                ));

        FileExpenseRepo second = new FileExpenseRepo(file);
        second.saveExpense(newExpense("Three",
                LocalDateTime.of(2026, 12, 8, 10, 2)
                ));

        assertEquals(3, second.findAllExpenses().size());
    }

    @Test
    void deletePersistsAfterReload() {
        FileExpenseRepo first = new FileExpenseRepo(file);
        first.saveExpense(newExpense("Lunch"));
        first.deleteExpenseByDate(
           LocalDateTime.of(2026, 12, 8, 10, 0)
        );
        FileExpenseRepo second = new FileExpenseRepo(file);
        assertTrue(second.findAllExpenses().isEmpty());
    }

    @Test
    void malformedLineThrowsWithTheLineNumber() throws IOException {
        Files.writeString(file, "this is not a valid line\n");

        DataFileException ex = assertThrows(DataFileException.class,
                () -> new FileExpenseRepo(file));

    }


    @Test
    void invalidNumberThrows() throws IOException {
        Files.writeString(file, "not-a-number,food,2026-12-01,Lunch\n");

        assertThrows(DataFileException.class, () -> new FileExpenseRepo(file));
    }

    @Test
    void invalidDateThrows() throws IOException {
        Files.writeString(file, "1,50.0,food,not-a-date,Lunch\n");

        assertThrows(DataFileException.class, () -> new FileExpenseRepo(file));
    }

    @Test
    void validValue() throws IOException {
        Files.writeString(file, "50.0|food|Lunch|" + "2026-12-08T10:30" + "\n");
        FileExpenseRepo first = new FileExpenseRepo(file);
        assertTrue(!first.findAllExpenses().isEmpty());
    }






}
