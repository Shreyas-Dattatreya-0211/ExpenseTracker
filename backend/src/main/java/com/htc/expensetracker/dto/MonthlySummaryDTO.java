package com.htc.expensetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/**
 * MonthlySummaryDTO - Data Transfer Object for Monthly Summary
 * Contains aggregated monthly income, expenses, and balance information
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MonthlySummaryDTO {

    /**
     * Total income for the month
     */
    private BigDecimal totalIncome;

    /**
     * Total expenses for the month
     */
    private BigDecimal totalExpense;

    /**
     * Net balance (totalIncome - totalExpense)
     * Positive value indicates profit, negative indicates loss
     */
    private BigDecimal balance;
}
