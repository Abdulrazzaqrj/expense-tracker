package com.expensetracker.service;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.dto.SummaryResponse;
import com.expensetracker.exception.ExpenseNotFoundException;
import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    // Add Expense
    public Expense addExpense(ExpenseRequest request) {

        Expense expense = new Expense();

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setDate(request.getDate());

        return repository.save(expense);
    }

    // Get All Expenses
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // Filter by Category
    public List<Expense> getExpensesByCategory(String category) {
        return repository.findByCategory(category);
    }

    // Delete Expense
    public void deleteExpense(Long id) {

        Expense expense = repository.findById(id)
                .orElseThrow(() ->
                        new ExpenseNotFoundException("Expense with ID " + id + " not found"));

        repository.delete(expense);
    }

    // Expense Summary
    public SummaryResponse getSummary() {

        List<Expense> expenses = repository.findAll();

        double overallTotal = expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        Map<String, Double> categoryTotals = expenses.stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.summingDouble(Expense::getAmount)
                ));

        return new SummaryResponse(overallTotal, categoryTotals);
    }
}