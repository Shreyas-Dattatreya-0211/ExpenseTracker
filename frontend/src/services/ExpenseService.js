import axios from 'axios';

/**
 * Axios API service for Expense Tracker
 * Provides methods to communicate with the backend API
 */

// Create axios instance with base URL
const API_BASE_URL = 'http://localhost:8080/api/expenses';

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

/**
 * Expense Service
 * Contains all API methods for expense operations
 */
const ExpenseService = {
  /**
   * Get all expenses
   * GET /api/expenses
   * @returns Promise with list of expenses
   */
  getAllExpenses: async () => {
    try {
      const response = await apiClient.get('/');
      return response.data;
    } catch (error) {
      console.error('Error fetching expenses:', error);
      throw error;
    }
  },

  /**
   * Get expense by ID
   * GET /api/expenses/{id}
   * @param {number} id - Expense ID
   * @returns Promise with expense details
   */
  getExpenseById: async (id) => {
    try {
      const response = await apiClient.get(`/${id}`);
      return response.data;
    } catch (error) {
      console.error(`Error fetching expense with ID ${id}:`, error);
      throw error;
    }
  },

  /**
   * Create a new expense
   * POST /api/expenses
   * @param {object} expenseData - Expense object
   * @returns Promise with created expense
   */
  createExpense: async (expenseData) => {
    try {
      const response = await apiClient.post('/', expenseData);
      return response.data;
    } catch (error) {
      console.error('Error creating expense:', error);
      throw error;
    }
  },

  /**
   * Update an expense
   * PUT /api/expenses/{id}
   * @param {number} id - Expense ID
   * @param {object} expenseData - Updated expense object
   * @returns Promise with updated expense
   */
  updateExpense: async (id, expenseData) => {
    try {
      const response = await apiClient.put(`/${id}`, expenseData);
      return response.data;
    } catch (error) {
      console.error(`Error updating expense with ID ${id}:`, error);
      throw error;
    }
  },

  /**
   * Delete an expense
   * DELETE /api/expenses/{id}
   * @param {number} id - Expense ID
   * @returns Promise with deletion confirmation
   */
  deleteExpense: async (id) => {
    try {
      const response = await apiClient.delete(`/${id}`);
      return response.data;
    } catch (error) {
      console.error(`Error deleting expense with ID ${id}:`, error);
      throw error;
    }
  },

  /**
   * Get expenses filtered by category
   * GET /api/expenses/category/{category}
   * @param {string} category - Category name
   * @returns Promise with filtered expenses
   */
  getExpensesByCategory: async (category) => {
    try {
      const response = await apiClient.get(`/category/${category}`);
      return response.data;
    } catch (error) {
      console.error(`Error fetching expenses for category ${category}:`, error);
      throw error;
    }
  },

  /**
   * Get monthly summary
   * GET /api/expenses/summary/monthly
   * @returns Promise with monthly summary (totalIncome, totalExpense, balance)
   */
  getMonthlySummary: async () => {
    try {
      const response = await apiClient.get('/summary/monthly');
      return response.data;
    } catch (error) {
      console.error('Error fetching monthly summary:', error);
      throw error;
    }
  },

  /**
   * Get total balance
   * GET /api/expenses/balance
   * @returns Promise with total balance
   */
  getTotalBalance: async () => {
    try {
      const response = await apiClient.get('/balance');
      return response.data;
    } catch (error) {
      console.error('Error fetching total balance:', error);
      throw error;
    }
  },
};

export default ExpenseService;
