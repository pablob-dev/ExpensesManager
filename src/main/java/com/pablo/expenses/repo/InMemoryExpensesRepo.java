package com.pablo.expenses.repo;

import com.pablo.expenses.model.Expense;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class InMemoryExpensesRepo implements ExpenseRepo{

    private final Set<Expense> expenses=new HashSet<Expense>();

    @Override
    public boolean saveExpense(Expense expense) {
        Objects.requireNonNull(expense);
        return expenses.add(
                new Expense(expense.amount(),expense.category(),expense.description(),expense.date())
                );
    }

    @Override
    public Optional<Expense> findExpenseByDate(LocalDateTime date) {
        return Optional.ofNullable(expenses.stream().filter(expense->expense.date().equals(date)).findFirst().orElse(null));
    }

    @Override
    public List<Expense> findAllExpenses() {
        return new ArrayList<>((expenses.stream().toList())); //empty ArrayList if values() -> 0
    }

    @Override
    public boolean deleteExpenseByDate(LocalDateTime date) {
        return expenses.removeIf(expense->expense.date().equals(date));
    }
}
