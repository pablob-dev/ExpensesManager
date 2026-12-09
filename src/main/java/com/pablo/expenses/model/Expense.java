package com.pablo.expenses.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public record Expense(double amount, Category category, String description, LocalDateTime date) {
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if(o instanceof Expense other) {
            return Objects.equals(this.date,other.date);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(date);
    }

}


//Distinguish by exact hout exactly as LocalDateTime.of(2026,12,8,14,30,0);