package com.pablo.expenses.service;

import com.pablo.expenses.model.Expense;
import com.pablo.expenses.repo.ExpenseRepo;

import java.util.List;

public class ExpenseService {
    private final ExpenseRepo expenseRepo;

    public ExpenseService(ExpenseRepo expenseRepo) {
        this.expenseRepo = expenseRepo;
    }

    public void registerExpense(Expense expense) {
        //
    }

    public List<Expense> getAllExpenses() {
        return null;
    }

    public void delete(Long id) {
        //
    }

}
