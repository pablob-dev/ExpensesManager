package com.pablo.expenses.service;

import com.pablo.expenses.model.Category;
import com.pablo.expenses.model.Expense;
import com.pablo.expenses.repo.ExpenseRepo;

import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class ReportService {

    private final ExpenseRepo expenseRepo;

    public ReportService(ExpenseRepo expenseRepo) {
        this.expenseRepo = expenseRepo;
    }

    //Not tested
    public double totalSpent(){
        return expenseRepo.findAllExpenses().stream()
                .mapToDouble((expense)->expense.amount())
                .sum();
    }

    //Not tested
    public Map<Category,Double> totalByCategory(){
        return expenseRepo.findAllExpenses().stream()
                .collect(Collectors.groupingBy(
                        expense -> expense.category(),
                        () -> new TreeMap<>(),
                        Collectors.summingDouble(expense -> expense.amount())
                ));
    }





}
