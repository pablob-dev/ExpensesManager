package com.pablo.expenses.model;

public enum Category{
    ENTERTAINMENT,FOOD,EDUCATION,TRAVEL;

    public static Category getCategory(String category){
        if(category.trim().toUpperCase().equals("ENTERTAINMENT"))
            return Category.ENTERTAINMENT;
        else if(category.trim().toUpperCase().equals("FOOD"))
            return Category.FOOD;
        else if(category.trim().toUpperCase().equals("EDUCATION"))
            return Category.EDUCATION;
        else if(category.trim().toUpperCase().equals("TRAVEL"))
            return Category.TRAVEL;
        throw new IllegalArgumentException("Invalid category" + category);
    }

}
