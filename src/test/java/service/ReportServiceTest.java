package service;

import com.pablo.expenses.model.Category;
import com.pablo.expenses.model.Expense;
import com.pablo.expenses.repo.ExpenseRepo;
import com.pablo.expenses.service.ReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ReportServiceTest {

    private static final LocalDateTime date1 = LocalDateTime.of(2026, 12, 8, 10, 0);
    private static final LocalDateTime date2 = LocalDateTime.of(2026, 12, 8, 11, 0);
    private static final LocalDateTime date3 = LocalDateTime.of(2026, 12, 8, 11, 2);

    @Mock
    private ExpenseRepo repository;

    @InjectMocks
    private ReportService service;

    private Expense expense(double amount, Category category, String description,LocalDateTime date) {
        return new Expense(amount,category,description,date);
    }


    @Test
    void totalSpentTest(){
        when(repository.findAllExpenses()).thenReturn(List.of(
                expense(50.0,Category.ENTERTAINMENT,"g",date1),
                expense(80.0,Category.FOOD,"a",date2)
        ));

        assertEquals(130,service.totalSpent());
    }

    @Test
    void totalByCategory(){
        when(repository.findAllExpenses()).thenReturn(List.of(
                expense(50.0,Category.ENTERTAINMENT,"g",date1),
                expense(80.0,Category.FOOD,"a",date2),
                expense(80.0,Category.FOOD,"a",date3)
        ));

        assertEquals(50,service.totalByCategory().get(Category.ENTERTAINMENT));
        assertEquals(160,service.totalByCategory().get(Category.FOOD));




    }



}
