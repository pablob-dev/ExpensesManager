package com.pablo.expenses.service;

import com.pablo.expenses.exceptions.InvalidExpenseException;
import com.pablo.expenses.model.Category;
import com.pablo.expenses.model.Expense;
import com.pablo.expenses.repo.ExpenseRepo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
//Business Rules
public class ExpenseService {
    private final ExpenseRepo expenseRepo;

    public ExpenseService(ExpenseRepo expenseRepo) {
        this.expenseRepo = expenseRepo;
    }

    public boolean registerExpense(double amount, Category category, String description, LocalDateTime date) {
        if(amount<=0){
            throw new InvalidExpenseException("Amount must be greater than 0.");
        }
        if(category==null){
            throw new InvalidExpenseException("Category cannot be null.");
        }
        if(description ==null || description.trim().isEmpty()){
            throw new InvalidExpenseException("Date cannot be null.");
        }
        if(date==null){
            throw new InvalidExpenseException("Date cannot be null.");
        }
        if(date.isAfter(LocalDateTime.now())){
            throw new InvalidExpenseException("Date must be after now.");
        }
        return expenseRepo.saveExpense(new Expense(amount,category,description,date));
    }

    public List<Expense> listExpenses(){
      return expenseRepo.findAllExpenses();
    };

    public boolean deleteExpense(LocalDateTime date) {
        if(date==null){throw new  InvalidExpenseException("Date cannot be null.");}
        return expenseRepo.deleteExpenseByDate(date);
    }

}
