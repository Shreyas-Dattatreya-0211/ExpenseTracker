# 🚀 Expense Tracker - Quick Reference Guide

A quick reference for using the Expense Tracker application.

## 📋 Table of Contents
- [Getting Started](#getting-started)
- [Using the Application](#using-the-application)
- [API Reference](#api-reference)
- [Keyboard Shortcuts](#keyboard-shortcuts)
- [Common Tasks](#common-tasks)
- [Troubleshooting Tips](#troubleshooting-tips)

---

## Getting Started

### Prerequisites
- Java 17+, Maven 3.6+, MySQL Server (Backend)
- Node.js 14+, NPM 6+ (Frontend)

### Quick Start (3 Steps)

**Step 1: Start Backend**
```bash
cd backend
mvn spring-boot:run
# Backend runs on http://localhost:8080
```

**Step 2: Start Frontend**
```bash
cd frontend
npm install    # First time only
npm run dev
# Frontend runs on http://localhost:5173
```

**Step 3: Open Application**
```
Open: http://localhost:5173 in your browser
```

### Or One-Click Start
```bash
# Windows
start.bat

# Linux/macOS
./start.sh
```

---

## Using the Application

### Adding an Expense

1. **Fill the Form (Left Panel)**
   - **Title**: Enter a short description
     - Example: "Office Lunch", "Gas", "Salary"
   - **Amount**: Enter the amount
     - Example: 500, 1500, 50000
   - **Category**: Select from dropdown
     - Common: Food, Transport, Entertainment, Utilities, Salary
   - **Type**: Choose Income or Expense
   - **Date**: Pick date (defaults to today)

2. **Submit**
   - Click "Add Expense" button
   - Wait for success message
   - Form clears automatically

3. **Verify**
   - Check expense appears in list
   - Summary updates automatically

### Viewing Expenses

- **All Expenses**: Listed in table on right side
- **Show Details**: Title, Category, Amount, Date shown
- **Color Coding**: Income (Green), Expense (Red)
- **Count**: Total number displayed at bottom

### Filtering Expenses

1. **Click Category Filter** (Left side dropdown)
2. **Select Category**: Food, Transport, etc.
3. **View Results**: List updates automatically
4. **Reset**: Select "All" to see all expenses

### Deleting an Expense

1. **Find Expense**: Locate in the list
2. **Click Delete**: Red delete button
3. **Confirm**: Click OK in confirmation dialog
4. **Done**: Expense removed, summary updates

### Checking Summary

- **Top 3 Cards**:
  - Total Income (Green)
  - Total Expense (Red)
  - Monthly Balance (Blue)
  
- **Overall Balance Card**:
  - Your complete balance
  - Green if positive, Red if negative
  - Shows profit/loss status

---

## API Reference

### Base URL
```
http://localhost:8080/api/expenses
```

### Create Expense
```bash
POST /api/expenses
Content-Type: application/json

{
  "title": "Office Lunch",
  "amount": 500,
  "category": "Food",
  "type": "EXPENSE",
  "date": "2024-04-02"
}

Response: 201 Created
{
  "id": 1,
  "title": "Office Lunch",
  "amount": 500,
  "category": "Food",
  "type": "EXPENSE",
  "date": "2024-04-02"
}
```

### Get All Expenses
```bash
GET /api/expenses

Response: 200 OK
[
  { expense 1 },
  { expense 2 },
  ...
]
```

### Get by Category
```bash
GET /api/expenses/category/Food

Response: 200 OK
[ expenses in Food category ]
```

### Get Monthly Summary
```bash
GET /api/expenses/summary/monthly

Response: 200 OK
{
  "totalIncome": 70000.00,
  "totalExpense": 4800.00,
  "balance": 65200.00
}
```

### Get Total Balance
```bash
GET /api/expenses/balance

Response: 200 OK
{
  "balance": 65200.00
}
```

### Delete Expense
```bash
DELETE /api/expenses/1

Response: 200 OK
{
  "message": "Expense deleted successfully",
  "id": "1"
}
```

---

## Using with Tools

### cURL Examples

**Add Expense:**
```bash
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Lunch",
    "amount": 500,
    "category": "Food",
    "type": "EXPENSE",
    "date": "2024-04-02"
  }'
```

**Get All:**
```bash
curl http://localhost:8080/api/expenses
```

**Get Summary:**
```bash
curl http://localhost:8080/api/expenses/summary/monthly
```

### Postman

1. **Import Collection** (Optional)
   - Create requests manually

2. **Request Setup**:
   - Method: GET/POST/DELETE
   - URL: http://localhost:8080/api/expenses
   - Headers: Content-Type: application/json
   - Body: JSON (for POST)

---

## Keyboard Shortcuts

| Shortcut | Action |
|----------|--------|
| F12 | Open DevTools (Debug) |
| Ctrl+Shift+I | Open DevTools (Windows) |
| Cmd+Option+I | Open DevTools (macOS) |
| Ctrl+F | Find (Browser) |

---

## Common Tasks

### Task 1: Track Monthly Expenses
1. Add expenses daily with "EXPENSE" type
2. Check summary cards for monthly overview
3. Filter by category to see breakdown
4. Balance shows profit/loss

### Task 2: Track Income
1. Add income with "INCOME" type
2. Use category like "Salary" or "Freelance"
3. Summary shows income in totalIncome field
4. Balance calculation = Income - Expense

### Task 3: Budget Analysis
1. View monthly summary
2. Compare income vs expense
3. Check balance (positive or negative)
4. Filter by category to analyze spending
5. Delete incorrect entries if needed

### Task 4: Category Management
1. Use dropdown to select category
2. Common categories provided
3. Can use custom categories in form
4. Filter shows all entries for selected category

### Task 5: Data Export (Future)
- Coming in Phase 2
- Will support CSV and PDF export

---

## Troubleshooting Tips

### Application Won't Start

**Check Backend is Running**
```bash
# Test API
curl http://localhost:8080/api/expenses

# If error: Backend not running
# Navigate to backend folder and run: mvn spring-boot:run
```

**Check Frontend is Running**
```bash
# Should see: http://localhost:5173 running
# If not: npm run dev in frontend folder
```

### Can't Add Expense

1. **Validation Error**
   - Ensure all fields filled
   - Amount must be > 0
   - Check for error messages

2. **API Error**
   - Check backend is running
   - Open DevTools (F12) → Network tab
   - Look for failed requests

3. **Database Error**
   - Verify MySQL is running
   - Check database credentials

### Expenses Not Showing

1. **Refresh Page**: Press F5
2. **Check Filter**: Might be filtered by category
3. **Check Database**: Expense might not be saved
4. **Clear Cache**: Ctrl+Shift+Delete

### Filter Not Working

1. Verify backend is running
2. Check DevTools → Network tab
3. Try selecting "All" to reset
4. Refresh page if needed

### Styling Issues

1. Clear browser cache: Ctrl+Shift+Delete
2. Hard refresh: Ctrl+F5
3. Close and reopen application
4. Check DevTools → Console for errors

---

## FAQ

**Q: Where is my data stored?**
A: In MySQL database (table: expenses)

**Q: Can I edit an expense?**
A: Currently delete and re-add. Edit feature coming in Phase 2.

**Q: Is my data backed up?**
A: Only in your local MySQL database. Manual backup recommended.

**Q: Can multiple users access this?**
A: Currently single-user. Multi-user support coming in Phase 2.

**Q: Can I export data?**
A: Export feature (CSV, PDF) coming in Phase 2.

**Q: How to reset all data?**
A: Delete all records from expenses table in MySQL.

**Q: Can I run on different ports?**
A: Yes, update application.properties (backend) and vite.config.js (frontend)

**Q: Is it secure?**
A: Implements input validation and error handling. Enable authentication for security.

---

## Tips & Tricks

### Best Practices

1. **Use Descriptive Titles**
   - "Office Lunch" instead of "Food"
   - "Uber to Airport" instead of "Transport"

2. **Consistent Categories**
   - Use same category names
   - Helps with filtering and analysis

3. **Update Daily**
   - Add expenses same day
   - Easier to remember amounts

4. **Review Weekly**
   - Check monthly summary
   - Analyze spending patterns
   - Adjust budget if needed

5. **Use Correct Types**
   - INCOME for salary, freelance, investment
   - EXPENSE for spending

### Performance Tips

1. **Delete Old Entries**
   - Keep database lean
   - Query runs faster

2. **Use Filters**
   - Instead of scrolling, filter by category
   - Faster data review

3. **Regular Backups**
   - Export data periodically
   - Prevents data loss

---

## Keyboard Movements

### In Application

- **Tab**: Move between form fields
- **Enter**: Submit form or select option
- **Arrow Keys**: Navigate dropdown menu
- **Escape**: Close confirmation dialog (sometimes)

---

## Browser Compatibility

| Browser | Status |
|---------|--------|
| Chrome | ✅ Full support |
| Firefox | ✅ Full support |
| Safari | ✅ Full support |
| Edge | ✅ Full support |
| IE 11 | ❌ Not supported |

---

## Mobile Usage

### Responsive Design

- Works on phones, tablets, desktops
- Single column layout on mobile
- Touch-friendly buttons
- Optimized form inputs

### Tips for Mobile

1. Use landscape for better table view
2. Tap category filter to scroll categories
3. Use date picker for date selection
4. Larger spacing for touch targets

---

## Need Help?

### Documentation
- Read `README.md` for overview
- Check `SETUP_GUIDE.md` for setup help
- See individual README files for details

### Debugging
1. Open DevTools (F12)
2. Check Console tab for errors
3. Check Network tab for API calls
4. Review application logs

### Contact
- Check error messages for hints
- Review documentation thoroughly
- Try restarting the application
- Check browser console for errors

---

## Performance Metrics

### Typical Response Times
- **Add Expense**: 200-500ms
- **Get All Expenses**: 100-300ms
- **Filter by Category**: 150-400ms
- **Get Summary**: 100-250ms

### Common Limits
- Title: Max 100 characters
- Amount: Max 10 digits
- Category: Max 50 characters
- Date: Valid date format only

---

## Updates & Maintenance

### Current Version
**v1.0.0** - April 2024

### Known Limitations
- Single user only
- No authentication
- No data backup feature
- Basic UI

### Coming Soon (Phase 2)
- User authentication
- Edit functionality
- Budget alerts
- Data export
- Charts and analytics
- Multi-user support

---

## Getting Support

1. **Check Documentation**: Most answers in README files
2. **Read Error Messages**: Descriptive error text provided
3. **Check Logs**: Browser console and terminal logs
4. **Restart Application**: Often fixes issues
5. **Clear Cache**: Remove old data if issues persist

---

## Quick Links

| Resource | Location |
|----------|----------|
| Main README | `/README.md` |
| Setup Guide | `/SETUP_GUIDE.md` |
| Backend Docs | `/backend/README.md` |
| Frontend Docs | `/frontend/README.md` |
| Project Summary | `/PROJECT_SUMMARY.md` |
| API Endpoints | `/backend/README.md` |

---

**Happy Tracking! 💰**

For detailed information, refer to the full documentation.

Last Updated: April 2024
Version: 1.0.0
