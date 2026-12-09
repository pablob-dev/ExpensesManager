package com.pablo.expenses.repo;

import com.pablo.expenses.exceptions.DataFileException;
import com.pablo.expenses.model.Category;
import com.pablo.expenses.model.Expense;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.*;

public class FileExpenseRepo implements ExpenseRepo {
    private final Path file;
    private final Set<Expense> expenses = new HashSet<>();


    public FileExpenseRepo(Path file) {
        this.file = file;
        load();

    }

    @Override
    public boolean saveExpense(Expense expense){
        if(expense == null){
            throw new IllegalArgumentException("Expense cannot be null");
        }
        Expense saved = new Expense(expense.amount(),expense.category(),expense.description(),expense.date());
        boolean result = expenses.add(saved);
        persist();
        return result;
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
        boolean result = expenses.removeIf(expense->expense.date().equals(date));
        persist();
        return result;
    }

    private void load(){
        if(!Files.exists(file)){
            return;
        }
        List<String> lines;
        try{
            lines = Files.readAllLines(file);
        } catch (IOException e) {
            throw new DataFileException("Could not read" + file,e);
        }
        for(int i = 0;i<lines.size();i++){
            String line = lines.get(i);
            if(line.isBlank()){
                continue;
            }
            //Converting a line into an object
            Expense expense = parse(line,i+1);
            expenses.add(expense);
        }
    }

    private Expense parse(String line,int lineNumber){
        String[] parts = line.split("\\|",4);
        if(parts.length!=4){
            throw new DataFileException("Line " + lineNumber + " isnt constructed correctly");
        }
        try{
            return new Expense(Double.parseDouble(
                    parts[0].trim()),
                    Category.getCategory(parts[1]),
                    parts[2].trim(),
                    LocalDateTime.parse(parts[3].trim())
                    );
        } catch(Exception e){
            throw new DataFileException("Line" + lineNumber + " isnt constructed correctly"
            + parts[0].trim() +" "
            + Category.getCategory(parts[1]) + " "
            + parts[2].trim() + " "
            + LocalDateTime.parse(parts[3].trim())

            );
        }
    }

    private void persist(){
        List<String> lines = expenses.stream()
                .map(expense -> format(expense))
                .toList();
        try{
            Path parent = file.getParent();
            if(parent != null){
                Files.createDirectories(parent);
            }
            Files.write(file, lines);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private String format(Expense e){
        //[\\r\\n]+ means changing all newline or window style component all occurences
        String description = e.description() == null
                ? "" : e.description().replaceAll("[\\r\\n]+"," ");
        return e.amount() + "|" + e.category() + "|" + description + "|" + e.date();
    }


}
