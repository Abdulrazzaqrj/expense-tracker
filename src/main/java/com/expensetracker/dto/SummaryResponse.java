package com.expensetracker.dto;

import java.util.Map;

public class SummaryResponse {

    private Double overallTotal;
    private Map<String, Double> categoryTotals;

    public SummaryResponse() {
    }

    public SummaryResponse(Double overallTotal, Map<String, Double> categoryTotals) {
        this.overallTotal = overallTotal;
        this.categoryTotals = categoryTotals;
    }

    public Double getOverallTotal() {
        return overallTotal;
    }

    public void setOverallTotal(Double overallTotal) {
        this.overallTotal = overallTotal;
    }

    public Map<String, Double> getCategoryTotals() {
        return categoryTotals;
    }

    public void setCategoryTotals(Map<String, Double> categoryTotals) {
        this.categoryTotals = categoryTotals;
    }
}