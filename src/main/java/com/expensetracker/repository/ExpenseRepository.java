package com.expensetracker.repository;

import com.expensetracker.model.Expense;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ExpenseRepository {

    private final List<Expense> expenses = new ArrayList<>();
    private Long idCounter = 1L;

    public Expense save(Expense expense) {
        expense.setId(idCounter++);
        expenses.add(expense);
        return expense;
    }

    public List<Expense> findAll() {
        return new ArrayList<>(expenses);
    }

    public Optional<Expense> findById(Long id) {
        return expenses.stream()
                .filter(expense -> expense.getId().equals(id))
                .findFirst();
    }

    public void delete(Expense expense) {
        expenses.remove(expense);
    }

    public List<Expense> findByCategory(String category) {
        return expenses.stream()
                .filter(expense -> expense.getCategory().equalsIgnoreCase(category))
                .toList();
    }
}