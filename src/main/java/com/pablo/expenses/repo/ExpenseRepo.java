package com.pablo.expenses.repo;

import com.pablo.expenses.model.Expense;

import java.util.List;

public interface ExpenseRepo {
    void saveExpense(Expense expense);
    Expense findExpenseById(int id);
    List<Expense> findAllExpenses();
    void deleteExpenseById(int id);
}
