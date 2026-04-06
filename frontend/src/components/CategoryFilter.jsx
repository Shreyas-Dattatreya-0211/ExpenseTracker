import PropTypes from 'prop-types';

/**
 * CategoryFilter Component
 * Dropdown to filter expenses by category
 */
const CategoryFilter = ({ selectedCategory, onCategoryChange, isLoading }) => {
  // List of common categories
  const categories = [
    'All',
    'Food',
    'Transport',
    'Entertainment',
    'Utilities',
    'Shopping',
    'Healthcare',
    'Education',
    'Salary',
    'Freelance',
    'Investment',
    'Other',
  ];

  return (
    <div className="filter-group">
      <h3>Filter by Category</h3>
      <select
        value={selectedCategory}
        onChange={(e) => onCategoryChange(e.target.value)}
        disabled={isLoading}
      >
        {categories.map(category => (
          <option key={category} value={category === 'All' ? '' : category}>
            {category}
          </option>
        ))}
      </select>
    </div>
  );
};

CategoryFilter.propTypes = {
  selectedCategory: PropTypes.string,
  onCategoryChange: PropTypes.func.isRequired,
  isLoading: PropTypes.bool,
};

CategoryFilter.defaultProps = {
  selectedCategory: '',
  isLoading: false,
};

export default CategoryFilter;
