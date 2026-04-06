package com.htc.expensetracker.controller;

import com.htc.expensetracker.dto.ExpenseDTO;
import com.htc.expensetracker.dto.MonthlySummaryDTO;
import com.htc.expensetracker.service.ExpenseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ExpenseController
 * REST API endpoints for managing expenses
 * Provides endpoints for CRUD operations and filtering
 */
@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174", "http://localhost:5175", "http://localhost:5176"}, allowCredentials = "true")
@Slf4j
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    /**
     * GET all expenses
     * Endpoint: GET /api/expenses
     * @return list of all expenses with 200 OK status
     */
    @GetMapping
    public ResponseEntity<List<ExpenseDTO>> getAllExpenses() {
        log.info("GET request received for all expenses");
        List<ExpenseDTO> expenses = expenseService.getAllExpenses();
        return ResponseEntity.ok(expenses);
    }

    /**
     * GET expense by ID
     * Endpoint: GET /api/expenses/{id}
     * @param id the expense ID
     * @return the expense with 200 OK status
     */
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseDTO> getExpenseById(@PathVariable Long id) {
        log.info("GET request received for expense with ID: {}", id);
        ExpenseDTO expense = expenseService.getExpenseById(id);
        return ResponseEntity.ok(expense);
    }

    /**
     * POST create a new expense
     * Endpoint: POST /api/expenses
     * @param expenseDTO the expense data to create
     * @return the created expense with 201 Created status
     */
    @PostMapping
    public ResponseEntity<ExpenseDTO> createExpense(@RequestBody ExpenseDTO expenseDTO) {
        log.info("POST request received to create expense: {}", expenseDTO.getTitle());
        ExpenseDTO createdExpense = expenseService.createExpense(expenseDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdExpense);
    }

    /**
     * PUT update an expense
     * Endpoint: PUT /api/expenses/{id}
     * @param id the expense ID
     * @param expenseDTO the updated expense data
     * @return the updated expense with 200 OK status
     */
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseDTO> updateExpense(@PathVariable Long id, @RequestBody ExpenseDTO expenseDTO) {
        log.info("PUT request received to update expense with ID: {}", id);
        ExpenseDTO updatedExpense = expenseService.updateExpense(id, expenseDTO);
        return ResponseEntity.ok(updatedExpense);
    }

    /**
     * DELETE an expense
     * Endpoint: DELETE /api/expenses/{id}
     * @param id the expense ID
     * @return success message with 200 OK status
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteExpense(@PathVariable Long id) {
        log.info("DELETE request received for expense with ID: {}", id);
        expenseService.deleteExpense(id);
        
        Map<String, String> response = new HashMap<>();
        response.put("message", "Expense deleted successfully");
        response.put("id", String.valueOf(id));
        
        return ResponseEntity.ok(response);
    }

    /**
     * GET expenses filtered by category
     * Endpoint: GET /api/expenses/category/{category}
     * @param category the category to filter by
     * @return list of expenses in the specified category
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ExpenseDTO>> getExpensesByCategory(@PathVariable String category) {
        log.info("GET request received for expenses in category: {}", category);
        List<ExpenseDTO> expenses = expenseService.getExpensesByCategory(category);
        return ResponseEntity.ok(expenses);
    }

    /**
     * GET monthly summary
     * Endpoint: GET /api/expenses/summary/monthly
     * @return monthly summary with total income, expense, and balance
     */
    @GetMapping("/summary/monthly")
    public ResponseEntity<MonthlySummaryDTO> getMonthlySummary() {
        log.info("GET request received for monthly summary");
        MonthlySummaryDTO summary = expenseService.getMonthlySummary();
        return ResponseEntity.ok(summary);
    }

    /**
     * GET total balance
     * Endpoint: GET /api/expenses/balance
     * @return total balance (income - expense)
     */
    @GetMapping("/balance")
    public ResponseEntity<Map<String, BigDecimal>> getTotalBalance() {
        log.info("GET request received for total balance");
        BigDecimal balance = expenseService.getTotalBalance();
        
        Map<String, BigDecimal> response = new HashMap<>();
        response.put("balance", balance);
        
        return ResponseEntity.ok(response);
    }
}
