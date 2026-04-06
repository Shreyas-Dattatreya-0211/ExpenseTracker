package com.htc.expensetracker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Expense Entity
 * Represents an expense record in the database.
 * Contains details like title, amount, category, type (income/expense), and date.
 */
@Entity
@Table(name = "expenses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Expense {

    /**
     * Unique identifier for the expense
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Title or description of the expense
     * Required field, cannot be null
     */
    @Column(nullable = false, length = 100)
    private String title;

    /**
     * Amount of the expense
     * Must be a positive number, cannot be null
     */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    /**
     * Category of the expense (e.g., Food, Transport, Entertainment, Utilities, Salary, etc.)
     * Required field, cannot be null
     */
    @Column(nullable = false, length = 50)
    private String category;

    /**
     * Type of transaction: either "INCOME" or "EXPENSE"
     * Default is "EXPENSE"
     */
    @Column(nullable = false, length = 20)
    private String type;

    /**
     * Date when the expense was occurred
     * Required field, cannot be null
     */
    @Column(nullable = false)
    private LocalDate date;

    /**
     * Timestamp when the record was created
     * Auto-set by database
     */
    @Column(nullable = false, updatable = false)
    private LocalDate createdAt;

    /**
     * Initializes createdAt with current date before persisting
     */
    @PrePersist
    protected void onCreate() {
        if (this.createdAt == null) {
            this.createdAt = LocalDate.now();
        }
    }
}
