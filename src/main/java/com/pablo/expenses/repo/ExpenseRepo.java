package com.pablo.expenses.repo;

import com.pablo.expenses.model.Expense;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepo {
    boolean saveExpense(Expense expense);
    Optional<Expense> findExpenseByDate(LocalDateTime date);
    List<Expense> findAllExpenses();
    boolean deleteExpenseByDate(LocalDateTime date);
}
