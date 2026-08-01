package com.expensetracker.service;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.dto.SummaryResponse;
import com.expensetracker.model.Expense;
import com.expensetracker.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExpenseServiceTest {

    private ExpenseService expenseService;

    @BeforeEach
    void setUp() {
        expenseService = new ExpenseService(new ExpenseRepository());
    }

    @Test
    void testAddExpense() {

        ExpenseRequest request = new ExpenseRequest(
                "Lunch",
                250.0,
                "Food",
                LocalDate.of(2026, 8, 1)
        );

        Expense expense = expenseService.addExpense(request);

        assertNotNull(expense);
        assertEquals(1L, expense.getId());
        assertEquals("Lunch", expense.getTitle());
        assertEquals(250.0, expense.getAmount());
        assertEquals("Food", expense.getCategory());
    }

    @Test
    void testGetAllExpenses() {

        expenseService.addExpense(
                new ExpenseRequest(
                        "Lunch",
                        250.0,
                        "Food",
                        LocalDate.now()
                )
        );

        List<Expense> expenses = expenseService.getAllExpenses();

        assertEquals(1, expenses.size());
    }

    @Test
    void testGetExpensesByCategory() {

        expenseService.addExpense(
                new ExpenseRequest(
                        "Lunch",
                        250.0,
                        "Food",
                        LocalDate.now()
                )
        );

        expenseService.addExpense(
                new ExpenseRequest(
                        "Movie",
                        500.0,
                        "Entertainment",
                        LocalDate.now()
                )
        );

        List<Expense> foodExpenses =
                expenseService.getExpensesByCategory("Food");

        assertEquals(1, foodExpenses.size());
        assertEquals("Food", foodExpenses.get(0).getCategory());
    }

    @Test
    void testSummary() {

        expenseService.addExpense(
                new ExpenseRequest(
                        "Lunch",
                        250.0,
                        "Food",
                        LocalDate.now()
                )
        );

        expenseService.addExpense(
                new ExpenseRequest(
                        "Dinner",
                        300.0,
                        "Food",
                        LocalDate.now()
                )
        );

        SummaryResponse summary = expenseService.getSummary();

        assertEquals(550.0, summary.getOverallTotal());
        assertEquals(550.0,
                summary.getCategoryTotals().get("Food"));
    }
}