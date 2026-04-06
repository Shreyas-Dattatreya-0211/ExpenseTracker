# Expense Tracker - Frontend (React + Vite)

## Project Overview
A modern web application for tracking income and expenses with real-time updates, category filtering, and financial summaries.

## Tech Stack
- **Framework**: React 18.2.0
- **Build Tool**: Vite
- **HTTP Client**: Axios
- **Styling**: CSS3 with Responsive Design
- **Node.js**: 14+ (for development)
- **NPM**: 6+ (for package management)

## Features
1. **Add Expenses** - Simple form to add income and expenses
2. **View Expenses** - Display all expenses in a clean table format
3. **Delete Expenses** - Remove expenses with confirmation
4. **Category Filter** - Filter expenses by category (Food, Transport, etc.)
5. **Monthly Summary** - View total income, expenses, and monthly balance
6. **Overall Balance** - See your total balance across all time
7. **Responsive Design** - Works on desktop, tablet, and mobile devices
8. **Error Handling** - User-friendly error messages
9. **Loading States** - Smooth loading indicators

## Project Structure
```
frontend/
├── src/
│   ├── components/
│   │   ├── ExpenseForm.jsx      # Form to add new expenses
│   │   ├── ExpenseList.jsx      # Display list of expenses
│   │   ├── Summary.jsx          # Show income/expense summary
│   │   └── CategoryFilter.jsx   # Filter expenses by category
│   ├── services/
│   │   └── ExpenseService.js    # API calls to backend
│   ├── styles/
│   │   └── index.css            # Global styles
│   ├── App.jsx                  # Main application component
│   └── main.jsx                 # Entry point
├── index.html                   # HTML template
├── package.json                 # Dependencies
├── vite.config.js              # Vite configuration
└── README.md                    # Documentation
```

## Prerequisites
- Node.js 14 or higher
- NPM 6 or higher
- Backend API running on `http://localhost:8080`

## Installation & Setup

### Step 1: Install Dependencies
```bash
cd frontend
npm install
```

### Step 2: Verify Backend Connection
Update the API base URL in `src/services/ExpenseService.js` if needed:
```javascript
const API_BASE_URL = 'http://localhost:8080/api/expenses';
```

### Step 3: Run Development Server
```bash
npm run dev
```

The application will start on `http://localhost:5173`

### Step 4: Build for Production
```bash
npm run build
```

The optimized build will be created in the `dist/` folder.

### Step 5: Preview Production Build
```bash
npm run preview
```

## Available Scripts

### `npm run dev`
Runs the app in development mode with hot module replacement (HMR).
- Frontend: http://localhost:5173
- Backend: http://localhost:8080

### `npm run build`
Builds the app for production and optimizes it.
- Output: `dist/` folder
- Ready to deploy

### `npm run preview`
Preview the production build locally.

## Component Documentation

### ExpenseForm Component
Allows users to add new expenses with validation.

**Features:**
- Form validation for all fields
- Category selection
- Income/Expense type selection
- Error messages
- Success confirmation
- Auto-fill today's date

**Props:**
- `onAddExpense` (function) - Callback when expense is added
- `isLoading` (boolean) - Show loading state

### ExpenseList Component
Displays all expenses in a table format.

**Features:**
- List of all expenses
- Delete functionality with confirmation
- Currency formatting
- Date formatting
- Category badges
- Empty state message
- Total count display

**Props:**
- `expenses` (array) - List of expense objects
- `onDeleteExpense` (function) - Callback when expense is deleted
- `isLoading` (boolean) - Show loading state

### Summary Component
Shows monthly summary and total balance.

**Features:**
- Monthly income card
- Monthly expenses card
- Monthly balance card
- Overall balance display
- Color-coded balance (green/red)
- Profit/loss indication

**Props:**
- `summary` (object) - Monthly summary data
- `totalBalance` (number) - Overall balance
- `isLoading` (boolean) - Show loading state

### CategoryFilter Component
Dropdown to filter expenses by category.

**Features:**
- Dropdown selector
- All categories option
- Custom category list
- Loading state

**Props:**
- `selectedCategory` (string) - Currently selected category
- `onCategoryChange` (function) - Callback when category changes
- `isLoading` (boolean) - Show loading state

## API Integration

### ExpenseService Functions

```javascript
// Get all expenses
ExpenseService.getAllExpenses()

// Create new expense
ExpenseService.createExpense(expenseData)

// Update expense
ExpenseService.updateExpense(id, expenseData)

// Delete expense
ExpenseService.deleteExpense(id)

// Filter by category
ExpenseService.getExpensesByCategory(category)

// Get monthly summary
ExpenseService.getMonthlySummary()

// Get total balance
ExpenseService.getTotalBalance()
```

## Styling

### Color Scheme
- **Primary**: `#667eea` (Purple)
- **Secondary**: `#764ba2` (Dark Purple)
- **Income**: `#2ed573` (Green)
- **Expense**: `#ff4757` (Red)
- **Background**: Gradient (Purple to Dark Purple)
- **Text**: `#333` (Dark Gray)

### Responsive Breakpoints
- **Desktop**: 1200px and above
- **Tablet**: 768px to 1199px
- **Mobile**: Below 768px

## Troubleshooting

### CORS Errors
Ensure the backend has CORS enabled for `http://localhost:5173`:
```java
@CrossOrigin(origins = "http://localhost:5173")
```

### API Connection Issues
1. Verify backend is running on port 8080
2. Check the API base URL in `ExpenseService.js`
3. Check browser console for error messages
4. Verify firewall settings

### Dependencies Installation Issues
```bash
# Clear npm cache
npm cache clean --force

# Reinstall dependencies
rm -rf node_modules package-lock.json
npm install
```

### Port Already in Use
Change Vite port in `vite.config.js`:
```javascript
server: {
  port: 3000,
  host: 'localhost'
}
```

## Performance Optimization
- Lazy loading with code splitting
- Optimized bundle size
- Minified CSS and JavaScript
- Image optimization
- Caching strategies

## Browser Support
- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Security Considerations
- Input validation before sending to API
- XSS protection through React
- CSRF token support (optional)
- Sensitive data not stored in localStorage

## Future Enhancements
- User authentication
- Export to CSV/PDF
- Charts and analytics
- Budget tracking
- Recurring expenses
- Dark mode
- Multi-language support
- Mobile app (React Native)

## Development Tips

### Debug Expenses State
```javascript
console.log('Expenses:', expenses);
console.log('Filtered Expenses:', filteredExpenses);
console.log('Summary:', summary);
```

### Test API Calls
Use browser DevTools Network tab to monitor API calls.

### React DevTools
Install React DevTools browser extension for component inspection.

## Deployment

### Netlify
```bash
npm run build
# Drag and drop dist folder to Netlify
```

### Vercel
```bash
npm run build
# Deploy using Vercel CLI
```

### Traditional Server
```bash
npm run build
# Copy dist folder to web server
```

## Clean Code Practices
- Clear component names and file organization
- Consistent naming conventions
- Comments for complex logic
- Prop validation with PropTypes
- Reusable utility functions
- Error boundary implementation
- Accessible HTML elements

## Contact & Support
For issues or questions, please refer to the project documentation.

---

**Created**: April 2024
**Version**: 1.0.0

## Getting Started Quickly

1. **Backend Setup**
   ```bash
   cd backend
   mvn clean install
   mvn spring-boot:run
   ```

2. **Frontend Setup**
   ```bash
   cd frontend
   npm install
   npm run dev
   ```

3. **Access Application**
   - Frontend: http://localhost:5173
   - Backend API: http://localhost:8080/api/expenses

4. **Test the Application**
   - Add an expense using the form
   - View it in the expense list
   - Filter by category
   - Check monthly summary
   - Delete an expense
