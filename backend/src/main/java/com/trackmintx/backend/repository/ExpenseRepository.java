package com.trackmintx.backend.repository;

import com.trackmintx.backend.entity.Expense;
import com.trackmintx.backend.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByDescriptionContainingIgnoreCase(String keyword);
    List<Expense> findByCategory(Category category);


    @Query("""
SELECT COALESCE(SUM(e.amount),0)
FROM Expense e
""")
    Double getTotalExpenses();

    @Query("""
SELECT COUNT(e)
FROM Expense e
""")
    Long getTotalTransactions();

    @Query("""
SELECT COALESCE(MAX(e.amount),0)
FROM Expense e
""")
    Double getHighestExpense();

    @Query("""
SELECT COALESCE(MIN(e.amount),0)
FROM Expense e
""")
    Double getLowestExpense();

    @Query("""
SELECT COALESCE(AVG(e.amount),0)
FROM Expense e
""")
    Double getAverageExpense();
}