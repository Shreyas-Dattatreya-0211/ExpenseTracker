import PropTypes from 'prop-types';

/**
 * ExpenseList Component
 * Displays list of all expenses in a table format
 * Allows deletion and editing of expenses
 */
const ExpenseList = ({ expenses, onDeleteExpense, isLoading }) => {
  /**
   * Format currency
   */
  const formatCurrency = (amount) => {
    return new Intl.NumberFormat('en-IN', {
      style: 'currency',
      currency: 'INR',
      minimumFractionDigits: 2,
      maximumFractionDigits: 2,
    }).format(amount);
  };

  /**
   * Format date
   */
  const formatDate = (dateString) => {
    return new Date(dateString).toLocaleDateString('en-IN', {
      year: 'numeric',
      month: 'short',
      day: 'numeric',
    });
  };

  /**
   * Handle delete with confirmation
   */
  const handleDelete = (id, title) => {
    if (window.confirm(`Are you sure you want to delete "${title}"?`)) {
      onDeleteExpense(id);
    }
  };

  // Show empty state if no expenses
  if (!expenses || expenses.length === 0) {
    return (
      <div className="expense-list">
        <div className="empty-state">
          <p>No expenses yet. Start by adding your first expense!</p>
        </div>
      </div>
    );
  }

  return (
    <div className="expense-list">
      {/* Table Header */}
      <div className="expense-list-header">
        <div>Title</div>
        <div>Category</div>
        <div>Amount</div>
        <div>Date</div>
        <div>Actions</div>
      </div>

      {/* Expense Items */}
      {expenses.map(expense => (
        <div key={expense.id} className="expense-item">
          {/* Title */}
          <div className="expense-item-title">
            {expense.title}
          </div>

          {/* Category */}
          <div>
            <span className="expense-item-category">
              {expense.category}
            </span>
          </div>

          {/* Amount */}
          <div className="expense-item-amount">
            <span className={`type-${expense.type.toLowerCase()}`}>
              {expense.type === 'INCOME' ? '+' : '-'}{formatCurrency(expense.amount)}
            </span>
          </div>

          {/* Date */}
          <div className="expense-item-date">
            {formatDate(expense.date)}
          </div>

          {/* Actions */}
          <div className="expense-item-actions">
            <button
              className="btn btn-danger"
              onClick={() => handleDelete(expense.id, expense.title)}
              disabled={isLoading}
              title="Delete Expense"
            >
              Delete
            </button>
          </div>
        </div>
      ))}

      {/* Total items count */}
      <div style={{ padding: '15px 20px', backgroundColor: 'rgba(0, 0, 0, 0.2)', borderTop: '1px solid rgba(212, 175, 55, 0.2)', color: '#a8a8a8', fontSize: '12px', textTransform: 'uppercase', letterSpacing: '0.5px' }}>
        Total: {expenses.length} {expenses.length === 1 ? 'expense' : 'expenses'}
      </div>
    </div>
  );
};

ExpenseList.propTypes = {
  expenses: PropTypes.arrayOf(
    PropTypes.shape({
      id: PropTypes.number.isRequired,
      title: PropTypes.string.isRequired,
      amount: PropTypes.number.isRequired,
      category: PropTypes.string.isRequired,
      type: PropTypes.string.isRequired,
      date: PropTypes.string.isRequired,
    })
  ),
  onDeleteExpense: PropTypes.func.isRequired,
  isLoading: PropTypes.bool,
};

ExpenseList.defaultProps = {
  expenses: [],
  isLoading: false,
};

export default ExpenseList;
