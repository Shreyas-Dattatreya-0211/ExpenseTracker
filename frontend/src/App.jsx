import { useState, useEffect } from 'react';
import ExpenseForm from './components/ExpenseForm';
import ExpenseList from './components/ExpenseList';
import Summary from './components/Summary';
import CategoryFilter from './components/CategoryFilter';
import ExpenseService from './services/ExpenseService';
import './styles/index.css';

/**
 * App Component
 * Main application component
 * Manages all state and API calls
 */
function App() {
  // State managements
  const [expenses, setExpenses] = useState([]);
  const [filteredExpenses, setFilteredExpenses] = useState([]);
  const [summary, setSummary] = useState(null);
  const [totalBalance, setTotalBalance] = useState(0);
  const [selectedCategory, setSelectedCategory] = useState('');
  const [isLoading, setIsLoading] = useState(false);
  const [error, setError] = useState('');

  /**
   * Fetch all expenses from API
   */
  const fetchExpenses = async () => {
    try {
      setIsLoading(true);
      setError('');
      const data = await ExpenseService.getAllExpenses();
      setExpenses(data);
      // Reset filter when fetching all
      setFilteredExpenses(data);
      setSelectedCategory('');
    } catch (err) {
      console.error('Error fetching expenses:', err);
      setError('Failed to load expenses. Please try again.');
    } finally {
      setIsLoading(false);
    }
  };

  /**
   * Fetch monthly summary
   */
  const fetchMonthlySummary = async () => {
    try {
      const data = await ExpenseService.getMonthlySummary();
      setSummary(data);
    } catch (err) {
      console.error('Error fetching monthly summary:', err);
    }
  };

  /**
   * Fetch total balance
   */
  const fetchTotalBalance = async () => {
    try {
      const data = await ExpenseService.getTotalBalance();
      setTotalBalance(data.balance || 0);
    } catch (err) {
      console.error('Error fetching total balance:', err);
    }
  };

  /**
   * Load initial data on component mount
   */
  useEffect(() => {
    fetchExpenses();
    fetchMonthlySummary();
    fetchTotalBalance();
  }, []);

  /**
   * Handle adding new expense
   */
  const handleAddExpense = async (expenseData) => {
    try {
      setIsLoading(true);
      await ExpenseService.createExpense(expenseData);
      // Refresh data after adding
      await fetchExpenses();
      await fetchMonthlySummary();
      await fetchTotalBalance();
    } catch (err) {
      console.error('Error adding expense:', err);
      setError('Failed to add expense. Please try again.');
      throw err;
    } finally {
      setIsLoading(false);
    }
  };

  /**
   * Handle deleting expense
   */
  const handleDeleteExpense = async (id) => {
    try {
      setIsLoading(true);
      await ExpenseService.deleteExpense(id);
      // Refresh data after deletion
      await fetchExpenses();
      await fetchMonthlySummary();
      await fetchTotalBalance();
    } catch (err) {
      console.error('Error deleting expense:', err);
      setError('Failed to delete expense. Please try again.');
    } finally {
      setIsLoading(false);
    }
  };

  /**
   * Handle category filter change
   */
  const handleCategoryChange = async (category) => {
    try {
      setIsLoading(true);
      setSelectedCategory(category);

      if (category === '') {
        // Show all expenses
        setFilteredExpenses(expenses);
      } else {
        // Fetch filtered expenses from API
        const data = await ExpenseService.getExpensesByCategory(category);
        setFilteredExpenses(data);
      }
    } catch (err) {
      console.error('Error filtering expenses:', err);
      setError('Failed to filter expenses. Please try again.');
    } finally {
      setIsLoading(false);
    }
  };

  return (
    <div className="app">
      {/* Header */}
      <div className="header">
        <div className="container">
          <h1>Expense Tracker</h1>
          <p>Track your income and expenses with elegance</p>
        </div>
      </div>

      {/* Main Content */}
      <div className="container">
        {/* Error Alert */}
        {error && (
          <div className="alert alert-error">
            {error}
          </div>
        )}

        {/* Main Layout */}
        <div className="main-content">
          {/* Sidebar */}
          <div className="sidebar">
            {/* Expense Form */}
            <ExpenseForm onAddExpense={handleAddExpense} isLoading={isLoading} />

            {/* Category Filter */}
            <CategoryFilter
              selectedCategory={selectedCategory}
              onCategoryChange={handleCategoryChange}
              isLoading={isLoading}
            />
          </div>

          {/* Main Area */}
          <div>
            {/* Summary */}
            <Summary
              summary={summary}
              totalBalance={totalBalance}
              isLoading={isLoading}
            />

            {/* Expense List */}
            <h2 style={{ marginTop: '30px', marginBottom: '20px', color: '#d4af37', textTransform: 'uppercase', letterSpacing: '0.5px' }}>
              {selectedCategory ? `${selectedCategory} Expenses` : 'All Expenses'}
            </h2>
            <ExpenseList
              expenses={filteredExpenses}
              onDeleteExpense={handleDeleteExpense}
              isLoading={isLoading}
            />
          </div>
        </div>
      </div>

      {/* Footer */}
      <footer style={{ marginTop: '50px', padding: '20px', textAlign: 'center', color: '#a8a8a8', borderTop: '1px solid rgba(212, 175, 55, 0.2)', backgroundColor: 'rgba(0, 0, 0, 0.2)' }}>
        <p style={{ color: '#d4af37', fontWeight: '600', letterSpacing: '0.5px' }}>EXPENSE TRACKER</p>
        <p style={{ fontSize: '12px', marginTop: '8px', color: '#a8a8a8' }}>Manage your finances with elegance and precision</p>
        <p style={{ fontSize: '11px', marginTop: '12px', color: '#7a7a7a' }}>© 2024 All rights reserved. Built with precision.</p>
      </footer>
    </div>
  );
}

export default App;
