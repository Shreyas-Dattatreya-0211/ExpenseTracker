import PropTypes from 'prop-types';

/**
 * Summary Component
 * Displays monthly summary with total income, expenses, and balance
 * Shows color-coded balance (green if positive, red if negative)
 */
const Summary = ({ summary, totalBalance, isLoading }) => {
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

  // Show loading state
  if (isLoading) {
    return (
      <div className="card">
        <h2>Summary</h2>
        <div className="loading">
          <div className="spinner"></div>
          <p>Loading summary...</p>
        </div>
      </div>
    );
  }

  // Show default data if not loaded yet
  const data = summary || {
    totalIncome: 0,
    totalExpense: 0,
    balance: 0,
  };

  const balance = data.balance || 0;
  const isPositive = balance >= 0;

  return (
    <>
      {/* Monthly Summary Cards */}
      <div className="summary-cards">
        {/* Income Card */}
        <div className="summary-card income">
          <h3>Total Income</h3>
          <div className="amount">
            {formatCurrency(data.totalIncome || 0)}
          </div>
        </div>

        {/* Expense Card */}
        <div className="summary-card expense">
          <h3>Total Expense</h3>
          <div className="amount">
            {formatCurrency(data.totalExpense || 0)}
          </div>
        </div>

        {/* Balance Card */}
        <div className="summary-card balance">
          <h3>Monthly Balance</h3>
          <div className="amount">
            {formatCurrency(balance)}
          </div>
        </div>
      </div>

      {/* Overall Balance Card */}
      <div className="card">
        <h2>Your Balance</h2>
        <div className="balance-display" style={{ color: totalBalance >= 0 ? '#2ecc71' : '#e74c3c' }}>
          <span>{formatCurrency(totalBalance || 0)}</span>
          <div style={{ fontSize: '14px', color: '#a8a8a8', marginTop: '8px' }}>
            {totalBalance >= 0 ? 'You are in profit' : 'You are in loss'}
          </div>
        </div>
      </div>
    </>
  );
};

Summary.propTypes = {
  summary: PropTypes.shape({
    totalIncome: PropTypes.number,
    totalExpense: PropTypes.number,
    balance: PropTypes.number,
  }),
  totalBalance: PropTypes.number,
  isLoading: PropTypes.bool,
};

Summary.defaultProps = {
  summary: null,
  totalBalance: 0,
  isLoading: false,
};

export default Summary;
