package com.pablo.expenses.model;


import java.math.BigDecimal;
import java.util.Objects;

public record Expense(BigDecimal amount) {

    public Expense {
        Objects.requireNonNull(amount,"amount cannot be null");
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Expense must be greater than zero");
        }
    }
}
