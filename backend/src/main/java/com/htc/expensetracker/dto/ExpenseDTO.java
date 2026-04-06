package com.htc.expensetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * ExpenseDTO - Data Transfer Object for Expense
 * Used for API request and response to transfer expense data between client and server
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExpenseDTO {

    /**
     * Unique identifier (only in response)
     */
    private Long id;

    /**
     * Title or description of the expense
     */
    private String title;

    /**
     * Amount of the expense
     */
    private BigDecimal amount;

    /**
     * Category of the expense
     */
    private String category;

    /**
     * Type of transaction: "INCOME" or "EXPENSE"
     */
    private String type;

    /**
     * Date of the expense
     */
    private LocalDate date;
}
