package repo;

import com.pablo.expenses.model.Category;
import com.pablo.expenses.model.Expense;
import com.pablo.expenses.repo.InMemoryExpensesRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryExpensesRepoTest {

    private InMemoryExpensesRepo inMemoryExpensesRepo;
    private Expense expense;

    @BeforeEach
    public void setUp(){
        inMemoryExpensesRepo = new InMemoryExpensesRepo();
        expense = new Expense(0, Category.ENTERTAINMENT,"Just Cinema", LocalDateTime.now());
    }

    @Test
    public void saveExpenseTest(){
        assertThrows(NullPointerException.class, ()->{inMemoryExpensesRepo.saveExpense(null);});
        assertEquals(true,inMemoryExpensesRepo.saveExpense(expense));
        assertEquals(false,inMemoryExpensesRepo.saveExpense(expense));
    }

    @Test
    public void findExpenseByDateTest(){
        assertThrows(NoSuchElementException.class,() -> inMemoryExpensesRepo.findExpenseByDate(null).get());
        inMemoryExpensesRepo.saveExpense(expense);
        assertEquals(expense.date(),inMemoryExpensesRepo.findExpenseByDate(expense.date()).get().date());
    }

    @Test
    public void findAllExpensesTest(){
        assertTrue (inMemoryExpensesRepo.findAllExpenses().isEmpty());
        inMemoryExpensesRepo.saveExpense(expense);
        assertTrue (!inMemoryExpensesRepo.findAllExpenses().isEmpty());
    }

    @Test
    public void deleteExpenseByDateTest(){
        assertFalse(inMemoryExpensesRepo.deleteExpenseByDate(expense.date()));
        inMemoryExpensesRepo.saveExpense(expense);
        assertTrue(inMemoryExpensesRepo.deleteExpenseByDate(expense.date()));
    }


}
