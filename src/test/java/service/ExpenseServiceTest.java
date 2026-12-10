package service;

import com.pablo.expenses.exceptions.InvalidExpenseException;
import com.pablo.expenses.model.Category;
import com.pablo.expenses.model.Expense;
import com.pablo.expenses.repo.ExpenseRepo;
import com.pablo.expenses.service.ExpenseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExpenseServiceTest {

    private static final LocalDateTime date = LocalDateTime.now();

    @Mock
    private ExpenseRepo expenseRepo;

    @InjectMocks
    private ExpenseService expenseService;

    @Test
    void registerExpenseGeneralTest(){
        Expense saved = new Expense(50, Category.ENTERTAINMENT,"For Cinema",date);
        when(expenseRepo.saveExpense(any(Expense.class))).thenReturn(true);

        assertEquals(true,expenseService.registerExpense(50.0, Category.ENTERTAINMENT.toString(),"For Cinema",date));

        verify(expenseRepo).saveExpense(any(Expense.class));

    }

    @ParameterizedTest
    @ValueSource(doubles = {0,-1,-50.5})
    void registerExpenseValuesAmountTest(double amount){
        assertThrows(InvalidExpenseException.class,() ->
                expenseService.registerExpense(amount,Category.ENTERTAINMENT.toString(),"For Cinema",date)
                );
        //Expecting is never called
        verify(expenseRepo,never()).saveExpense(any());
    }

    @Test
    void registerExpenseValuesCategoryTest(){
        assertThrows(InvalidExpenseException.class,() ->
                expenseService.registerExpense(50.0,null,"For Cinema",date)
        );
        //Expecting is never called
        verify(expenseRepo,never()).saveExpense(any());
    }

    @ParameterizedTest
    @ValueSource(strings = {" ", "   "})
    void registerExpenseValuesDescriptionTest(String description) {
        assertThrows(InvalidExpenseException.class,
                () -> expenseService.registerExpense(50.0, Category.ENTERTAINMENT.toString(), description, date));

        verify(expenseRepo, never()).saveExpense(any());
    }

    @Test
    void registerExpenseDateTest(){
        assertThrows(InvalidExpenseException.class,
                () -> expenseService.registerExpense(50.0, Category.ENTERTAINMENT.toString(), "d", null));

        verify(expenseRepo, never()).saveExpense(any());
    }

    @Test
    void registerExpenseDateNowTest(){
        Expense saved = new Expense(50, Category.ENTERTAINMENT,"For Cinema",LocalDateTime.now());
        when(expenseRepo.saveExpense(any(Expense.class))).thenReturn(true);
        assertTrue(expenseService.registerExpense(50.0, Category.ENTERTAINMENT.toString(), "d", LocalDateTime.now()));

        verify(expenseRepo).saveExpense(any(Expense.class));
    }

    @Test
    void registerExpenseDateAfterTest(){
        assertThrows(InvalidExpenseException.class,
                () -> expenseService.registerExpense(50.0, Category.ENTERTAINMENT.toString(), "d", LocalDateTime.MAX));

        verify(expenseRepo, never()).saveExpense(any());
    }







}
