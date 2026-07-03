package com.trackmintx.backend.dto;

public class DashboardResponseDTO {

    private Double totalExpenses;
    private Long totalTransactions;
    private Double highestExpense;
    private Double lowestExpense;
    private Double averageExpense;

    public DashboardResponseDTO() {
    }

    public Double getTotalExpenses() {
        return totalExpenses;
    }

    public void setTotalExpenses(Double totalExpenses) {
        this.totalExpenses = totalExpenses;
    }

    public Long getTotalTransactions() {
        return totalTransactions;
    }

    public void setTotalTransactions(Long totalTransactions) {
        this.totalTransactions = totalTransactions;
    }

    public Double getHighestExpense() {
        return highestExpense;
    }

    public void setHighestExpense(Double highestExpense) {
        this.highestExpense = highestExpense;
    }

    public Double getLowestExpense() {
        return lowestExpense;
    }

    public void setLowestExpense(Double lowestExpense) {
        this.lowestExpense = lowestExpense;
    }

    public Double getAverageExpense() {
        return averageExpense;
    }

    public void setAverageExpense(Double averageExpense) {
        this.averageExpense = averageExpense;
    }
}