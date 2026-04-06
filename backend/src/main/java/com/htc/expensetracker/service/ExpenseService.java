package com.htc.expensetracker.service;

import com.htc.expensetracker.dto.ExpenseDTO;
import com.htc.expensetracker.dto.MonthlySummaryDTO;
import com.htc.expensetracker.exception.ExpenseNotFoundException;
import com.htc.expensetracker.model.Expense;
import com.htc.expensetracker.repository.ExpenseRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ExpenseService
 * Service layer for business logic related to expenses
 * Uses Java Streams for filtering and aggregation
 */
@Service
@Slf4j
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    /**
     * Get all expenses
     * @return list of all expenses as DTOs
     */
    public List<ExpenseDTO> getAllExpenses() {
        log.info("Fetching all expenses");
        return expenseRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Create a new expense
     * @param expenseDTO the expense data to create
     * @return the created expense as DTO
     */
    public ExpenseDTO createExpense(ExpenseDTO expenseDTO) {
        log.info("Creating new expense: {}", expenseDTO.getTitle());
        
        // Validate input
        validateExpenseDTO(expenseDTO);

        Expense expense = convertToEntity(expenseDTO);
        Expense savedExpense = expenseRepository.save(expense);
        
        log.info("Expense created successfully with ID: {}", savedExpense.getId());
        return convertToDTO(savedExpense);
    }

    /**
     * Get expense by ID
     * @param id the expense ID
     * @return the expense as DTO
     * @throws ExpenseNotFoundException if expense not found
     */
    public ExpenseDTO getExpenseById(Long id) {
        log.info("Fetching expense with ID: {}", id);
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with ID: " + id));
        return convertToDTO(expense);
    }

    /**
     * Update an expense
     * @param id the expense ID
     * @param expenseDTO the updated expense data
     * @return the updated expense as DTO
     * @throws ExpenseNotFoundException if expense not found
     */
    public ExpenseDTO updateExpense(Long id, ExpenseDTO expenseDTO) {
        log.info("Updating expense with ID: {}", id);
        
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with ID: " + id));

        // Validate input
        validateExpenseDTO(expenseDTO);

        // Update fields
        expense.setTitle(expenseDTO.getTitle());
        expense.setAmount(expenseDTO.getAmount());
        expense.setCategory(expenseDTO.getCategory());
        expense.setType(expenseDTO.getType());
        expense.setDate(expenseDTO.getDate());

        Expense updatedExpense = expenseRepository.save(expense);
        log.info("Expense updated successfully");
        return convertToDTO(updatedExpense);
    }

    /**
     * Delete an expense
     * @param id the expense ID
     * @throws ExpenseNotFoundException if expense not found
     */
    public void deleteExpense(Long id) {
        log.info("Deleting expense with ID: {}", id);
        
        if (!expenseRepository.existsById(id)) {
            throw new ExpenseNotFoundException("Expense not found with ID: " + id);
        }
        
        expenseRepository.deleteById(id);
        log.info("Expense deleted successfully");
    }

    /**
     * Get all expenses filtered by category
     * Uses Java Streams for filtering
     * @param category the category to filter by
     * @return list of expenses in the specified category
     */
    public List<ExpenseDTO> getExpensesByCategory(String category) {
        log.info("Fetching expenses for category: {}", category);
        
        return expenseRepository.findByCategory(category)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get monthly summary (total income, total expense, and balance)
     * Uses Java Streams for calculating aggregates
     * @return monthly summary with income, expense, and balance
     */
    public MonthlySummaryDTO getMonthlySummary() {
        log.info("Fetching monthly summary");
        
        LocalDate now = LocalDate.now();
        LocalDate firstDayOfMonth = now.withDayOfMonth(1);
        LocalDate lastDayOfMonth = now.withDayOfMonth(now.lengthOfMonth());

        List<Expense> monthlyExpenses = expenseRepository.findByDateBetween(firstDayOfMonth, lastDayOfMonth);

        // Calculate total income using Java Streams
        BigDecimal totalIncome = monthlyExpenses.stream()
                .filter(expense -> "INCOME".equalsIgnoreCase(expense.getType()))
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calculate total expense using Java Streams
        BigDecimal totalExpense = monthlyExpenses.stream()
                .filter(expense -> "EXPENSE".equalsIgnoreCase(expense.getType()))
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calculate balance
        BigDecimal balance = totalIncome.subtract(totalExpense);

        log.info("Monthly summary calculated - Income: {}, Expense: {}, Balance: {}", 
                totalIncome, totalExpense, balance);

        return new MonthlySummaryDTO(totalIncome, totalExpense, balance);
    }

    /**
     * Get total balance (sum of all incomes minus sum of all expenses)
     * Uses Java Streams for aggregation
     * @return the total balance
     */
    public BigDecimal getTotalBalance() {
        log.info("Calculating total balance");
        
        List<Expense> allExpenses = expenseRepository.findAll();

        // Calculate total income
        BigDecimal totalIncome = allExpenses.stream()
                .filter(expense -> "INCOME".equalsIgnoreCase(expense.getType()))
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calculate total expense
        BigDecimal totalExpense = allExpenses.stream()
                .filter(expense -> "EXPENSE".equalsIgnoreCase(expense.getType()))
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calculate balance
        BigDecimal balance = totalIncome.subtract(totalExpense);
        log.info("Total balance calculated: {}", balance);

        return balance;
    }

    /**
     * Validate expense DTO
     * @param expenseDTO the expense DTO to validate
     * @throws IllegalArgumentException if validation fails
     */
    private void validateExpenseDTO(ExpenseDTO expenseDTO) {
        if (expenseDTO.getTitle() == null || expenseDTO.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        
        if (expenseDTO.getAmount() == null || expenseDTO.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }
        
        if (expenseDTO.getCategory() == null || expenseDTO.getCategory().trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be null or empty");
        }
        
        if (expenseDTO.getType() == null || 
            (!expenseDTO.getType().equalsIgnoreCase("INCOME") && 
             !expenseDTO.getType().equalsIgnoreCase("EXPENSE"))) {
            throw new IllegalArgumentException("Type must be either 'INCOME' or 'EXPENSE'");
        }
        
        if (expenseDTO.getDate() == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
    }

    /**
     * Convert Expense entity to ExpenseDTO
     * @param expense the expense entity
     * @return the expense DTO
     */
    private ExpenseDTO convertToDTO(Expense expense) {
        return new ExpenseDTO(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getType(),
                expense.getDate()
        );
    }

    /**
     * Convert ExpenseDTO to Expense entity
     * @param expenseDTO the expense DTO
     * @return the expense entity
     */
    private Expense convertToEntity(ExpenseDTO expenseDTO) {
        Expense expense = new Expense();
        expense.setTitle(expenseDTO.getTitle());
        expense.setAmount(expenseDTO.getAmount());
        expense.setCategory(expenseDTO.getCategory());
        expense.setType(expenseDTO.getType());
        expense.setDate(expenseDTO.getDate());
        return expense;
    }
}
