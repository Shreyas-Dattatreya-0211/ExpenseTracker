# 💰 Expense Tracker - Full Stack Application

A comprehensive full-stack expense tracking application built with **Spring Boot** (Backend) and **React** (Frontend) with MySQL database. Manage your income and expenses efficiently with category filters, monthly summaries, and balance calculations.

## 🎯 Project Features

### Backend Features (Spring Boot)
- ✅ RESTful APIs for CRUD operations
- ✅ Category-based expense filtering
- ✅ Monthly income/expense summaries
- ✅ Total balance calculation using Java Streams
- ✅ Global exception handling
- ✅ Input validation and error handling
- ✅ MySQL database integration with JPA/Hibernate
- ✅ Comprehensive logging
- ✅ CORS support for frontend communication

### Frontend Features (React)
- ✅ Modern responsive UI design
- ✅ Add new expenses with validation
- ✅ View all expenses in table format
- ✅ Delete expenses with confirmation
- ✅ Filter expenses by category
- ✅ Display monthly summary (income, expense, balance)
- ✅ Show overall balance with color indicators
- ✅ Real-time API integration with Axios
- ✅ Loading states and error handling
- ✅ Currency formatting and date localization

## 📁 Project Structure

```
Expe Tracker/
├── backend/                          # Spring Boot Backend
│   ├── src/main/java/com/htc/expensetracker/
│   │   ├── controller/               # REST API endpoints
│   │   │   └── ExpenseController.java
│   │   ├── service/                  # Business logic layer
│   │   │   └── ExpenseService.java
│   │   ├── repository/               # Data access layer
│   │   │   └── ExpenseRepository.java
│   │   ├── model/                    # JPA entities
│   │   │   └── Expense.java
│   │   ├── dto/                      # Data Transfer Objects
│   │   │   ├── ExpenseDTO.java
│   │   │   └── MonthlySummaryDTO.java
│   │   ├── exception/                # Exception handling
│   │   │   ├── ExpenseNotFoundException.java
│   │   │   └── GlobalExceptionHandler.java
│   │   └── ExpenseTrackerApplication.java
│   ├── src/main/resources/
│   │   └── application.properties    # Configuration
│   ├── database/
│   │   └── create_expenses_table.sql # Database schema
│   ├── pom.xml                       # Maven dependencies
│   ├── .gitignore
│   └── README.md
│
├── frontend/                         # React Frontend
│   ├── src/
│   │   ├── components/
│   │   │   ├── ExpenseForm.jsx       # Form to add expenses
│   │   │   ├── ExpenseList.jsx       # Display expense list
│   │   │   ├── Summary.jsx           # Show summary & balance
│   │   │   └── CategoryFilter.jsx    # Filter by category
│   │   ├── services/
│   │   │   └── ExpenseService.js     # API service with Axios
│   │   ├── styles/
│   │   │   └── index.css             # Global styles
│   │   ├── App.jsx                   # Main component
│   │   └── main.jsx                  # Entry point
│   ├── index.html                    # HTML template
│   ├── package.json                  # Dependencies
│   ├── vite.config.js               # Vite configuration
│   ├── .gitignore
│   └── README.md
│
└── README.md                         # This file
```

## 🚀 Quick Start

### Prerequisites
- **Backend**: Java 17+, Maven 3.6+, MySQL Server
- **Frontend**: Node.js 14+, NPM 6+

### Step 1: Database Setup

Execute the SQL script to create the expenses table:

```bash
mysql -u htctrnguser -p12345Welcome hms < backend/database/create_expenses_table.sql
```

Or manually run in MySQL:
```sql
CREATE TABLE IF NOT EXISTS expenses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    category VARCHAR(50) NOT NULL,
    type VARCHAR(20) NOT NULL CHECK (type IN ('INCOME', 'EXPENSE')),
    date DATE NOT NULL,
    created_at DATE NOT NULL DEFAULT CURDATE(),
    INDEX idx_category (category),
    INDEX idx_type (type),
    INDEX idx_date (date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

### Step 2: Start Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Backend runs on: `http://localhost:8080`

### Step 3: Start Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on: `http://localhost:5173`

### Step 4: Access Application
Open your browser and navigate to: `http://localhost:5173`

## 📡 API Endpoints

All endpoints are prefixed with `/api/expenses`

### Expense Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/` | Get all expenses |
| GET | `/{id}` | Get expense by ID |
| POST | `/` | Create new expense |
| PUT | `/{id}` | Update expense |
| DELETE | `/{id}` | Delete expense |

### Filtering & Summary

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/category/{category}` | Get expenses by category |
| GET | `/summary/monthly` | Get monthly summary |
| GET | `/balance` | Get total balance |

### Example Requests

**Create Expense:**
```bash
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Office Lunch",
    "amount": 500,
    "category": "Food",
    "type": "EXPENSE",
    "date": "2024-04-02"
  }'
```

**Get Monthly Summary:**
```bash
curl http://localhost:8080/api/expenses/summary/monthly
```

**Filter by Category:**
```bash
curl http://localhost:8080/api/expenses/category/Food
```

## 🏗️ Architecture

### Backend Architecture (Clean Code)
```
Controller Layer (REST APIs)
    ↓
Service Layer (Business Logic with Java Streams)
    ↓
Repository Layer (JPA Data Access)
    ↓
Database (MySQL)
```

### Frontend Architecture
```
App Component (State Management)
    ├── ExpenseForm (Add expenses)
    ├── ExpenseList (Display list)
    ├── Summary (Show summaries)
    └── CategoryFilter (Filter expenses)
         ↓
    ExpenseService (Axios API calls)
         ↓
    Backend API
```

## 💾 Database Schema

```sql
Table: expenses
├── id (BIGINT, AUTO_INCREMENT, PRIMARY KEY)
├── title (VARCHAR(100), NOT NULL)
├── amount (DECIMAL(10,2), NOT NULL)
├── category (VARCHAR(50), NOT NULL)
├── type (VARCHAR(20), NOT NULL) - 'INCOME' or 'EXPENSE'
├── date (DATE, NOT NULL)
├── created_at (DATE, NOT NULL)
└── Indexes: category, type, date
```

## 🎨 UI Design

### Color Scheme
- **Primary Gradient**: Purple (`#667eea`) to Dark Purple (`#764ba2`)
- **Income**: Green (`#2ed573`)
- **Expense**: Red (`#ff4757`)
- **Balance Positive**: Green
- **Balance Negative**: Red

### Responsive Design
- **Desktop**: Optimized for 1200px+ screens
- **Tablet**: Works well on 768px-1199px screens
- **Mobile**: Fully responsive below 768px

## 🛠️ Technology Stack

### Backend
- **Framework**: Spring Boot 3.2.4
- **Language**: Java 17
- **Database**: MySQL with JPA/Hibernate
- **Build Tool**: Maven
- **Logging**: SLF4J
- **Validation**: Spring Boot Validation

### Frontend
- **Library**: React 18.2.0
- **Build Tool**: Vite
- **HTTP Client**: Axios
- **Styling**: CSS3
- **Package Manager**: NPM

## 📝 Clean Code Principles Applied

### Backend
- ✅ **Single Responsibility**: Each class has one reason to change
- ✅ **DRY**: Reusable utility methods and service layer
- ✅ **SOLID Principles**: Well-separated concerns
- ✅ **Error Handling**: Global exception handler with meaningful messages
- ✅ **Logging**: Comprehensive logging at all levels
- ✅ **Documentation**: JavaDoc and inline comments
- ✅ **Validation**: Input validation before processing
- ✅ **Java Streams**: Functional programming for data processing

### Frontend
- ✅ **Component Separation**: Each component has single responsibility
- ✅ **Prop Validation**: PropTypes for type safety
- ✅ **Error Handling**: Try-catch blocks and error states
- ✅ **Code Organization**: Logical folder structure
- ✅ **Accessibility**: Semantic HTML and ARIA labels
- ✅ **Comments**: Clear documentation of complex components
- ✅ **Reusability**: Shared CSS and utility functions

## 📚 Documentation

For detailed documentation:
- **Backend**: See [backend/README.md](./backend/README.md)
- **Frontend**: See [frontend/README.md](./frontend/README.md)

## 🐛 Troubleshooting

### Backend Issues

**Database Connection Error**
```
Solution: Verify MySQL credentials in application.properties
```

**Port 8080 Already in Use**
```
Change in application.properties:
server.port=8081
```

**Build Failures**
```bash
mvn clean install -DskipTests
```

### Frontend Issues

**CORS Errors**
```
Ensure backend has CORS enabled for http://localhost:5173
```

**Dependencies Not Installing**
```bash
npm cache clean --force
npm install
```

**API Connection Issues**
- Verify backend is running on port 8080
- Check URL in src/services/ExpenseService.js
- Open browser console for error details

## 📊 Data Validation

### Expense Object Validation
- **Title**: Required, max 100 characters, non-empty
- **Amount**: Required, must be > 0, decimal (10,2)
- **Category**: Required, max 50 characters, non-empty
- **Type**: Required, must be "INCOME" or "EXPENSE"
- **Date**: Required, valid date format (YYYY-MM-DD)

## 🔐 Security Considerations

- ✅ Input validation on frontend and backend
- ✅ XSS protection through React
- ✅ SQL injection prevention via JPA
- ✅ CORS configuration for API
- ✅ Error message sanitization
- ✅ No sensitive data in localStorage

## 🚢 Deployment

### Backend Deployment
```bash
# Build
mvn clean package

# Deploy JAR
java -jar target/expense-tracker-0.0.1-SNAPSHOT.jar
```

### Frontend Deployment
```bash
# Build
npm run build

# Deploy dist folder to:
# - Netlify
# - Vercel
# - AWS S3 + CloudFront
# - Traditional web server
```

## 📈 Future Enhancements

### Phase 2
- User authentication and authorization
- Recurring expenses
- Budget limits and alerts
- Data export (CSV, PDF)
- Charts and analytics
- Multi-user support

### Phase 3
- Voice input for expenses
- Receipt OCR scanning
- Mobile app (React Native)
- Progressive Web App (PWA)
- Offline support

## 👥 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

## 📄 License

This project is open source and available under the MIT License.

## 📞 Support

For issues, questions, or suggestions:
1. Check the documentation in individual README files
2. Review API endpoint specifications
3. Check component prop documentation
4. Refer to error messages in logs

## 🎓 Learning Resources

This project demonstrates:
- **Backend**: Spring Boot architecture, REST APIs, JPA, exception handling
- **Frontend**: React hooks, component composition, state management
- **Full Stack**: API integration, CORS, request/response handling
- **Clean Code**: SOLID principles, separation of concerns
- **Database**: MySQL schema design, indexing strategies

## 📅 Version History

**Version 1.0.0** (April 2024)
- Initial project setup
- Core CRUD operations
- Category filtering
- Monthly summaries
- Responsive UI design
- Full documentation

---

## ✨ Getting Help

### For Backend Issues
```
1. Check backend/README.md
2. Review Spring Boot logs
3. Verify MySQL connection
4. Check API responses with cURL or Postman
```

### For Frontend Issues
```
1. Check frontend/README.md
2. Open browser DevTools (F12)
3. Check Network tab for API calls
4. Review React component props
```

---

**Happy Tracking! 💸**

Made with ❤️ by [HTC Training] - April 2024
