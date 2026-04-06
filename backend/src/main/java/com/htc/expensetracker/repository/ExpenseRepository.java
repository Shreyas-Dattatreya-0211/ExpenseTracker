package com.htc.expensetracker.repository;

import com.htc.expensetracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

/**
 * ExpenseRepository
 * JPA repository for Expense entity
 * Provides CRUD operations and custom query methods for filtering and aggregating expenses
 */
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    /**
     * Find all expenses by category
     * @param category the category to filter by
     * @return list of expenses in the specified category
     */
    List<Expense> findByCategory(String category);

    /**
     * Find all expenses by type (INCOME or EXPENSE)
     * @param type the type to filter by
     * @return list of expenses of the specified type
     */
    List<Expense> findByType(String type);

    /**
     * Find expenses by category and type
     * @param category the category to filter by
     * @param type the type to filter by
     * @return list of expenses matching both criteria
     */
    List<Expense> findByCategoryAndType(String category, String type);

    /**
     * Find expenses within a date range
     * @param startDate the start date
     * @param endDate the end date
     * @return list of expenses within the specified date range
     */
    List<Expense> findByDateBetween(LocalDate startDate, LocalDate endDate);

    /**
     * Find expenses by category within a date range
     * @param category the category to filter by
     * @param startDate the start date
     * @param endDate the end date
     * @return list of expenses matching the criteria
     */
    List<Expense> findByCategoryAndDateBetween(String category, LocalDate startDate, LocalDate endDate);

    /**
     * Find expenses by type within a date range
     * @param type the type to filter by
     * @param startDate the start date
     * @param endDate the end date
     * @return list of expenses matching the criteria
     */
    List<Expense> findByTypeAndDateBetween(String type, LocalDate startDate, LocalDate endDate);
}
