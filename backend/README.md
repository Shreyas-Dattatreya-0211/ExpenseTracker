# Expense Tracker - Backend (Spring Boot)

## Project Overview
A comprehensive expense tracking REST API built with Spring Boot that allows users to:
- Track income and expenses
- Categorize transactions
- Get monthly summaries
- Filter expenses by category
- Calculate total balance

## Tech Stack
- **Framework**: Spring Boot 3.2.4
- **Language**: Java 17
- **Database**: MySQL
- **Build Tool**: Maven
- **ORM**: Spring Data JPA (Hibernate)

## Project Structure
```
backend/
├── src/main/java/com/htc/expensetracker/
│   ├── controller/           # REST API endpoints
│   ├── service/              # Business logic layer
│   ├── repository/           # Data access layer
│   ├── model/                # Entity classes
│   ├── dto/                  # Data Transfer Objects
│   ├── exception/            # Custom exceptions and handlers
│   └── ExpenseTrackerApplication.java  # Main application class
├── src/main/resources/
│   └── application.properties # Configuration
├── database/
│   └── create_expenses_table.sql  # Database schema
└── pom.xml                   # Maven dependencies
```

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL Server
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## Database Setup

### Step 1: Create Database Table
Execute the SQL script in your MySQL database:

```bash
mysql -u htctrnguser -p12345Welcome hms < database/create_expenses_table.sql
```

Or run the SQL manually in MySQL Workbench:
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
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
```

## Installation & Setup

### Step 1: Clone/Download the Project
Navigate to the backend directory in your workspace.

### Step 2: Install Dependencies
```bash
cd backend
mvn clean install
```

### Step 3: Configure Database Connection
Update `src/main/resources/application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://172.16.51.88:3306/hms
spring.datasource.username=htctrnguser
spring.datasource.password=12345Welcome
```

### Step 4: Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Expense Management

#### 1. Get All Expenses
```
GET /api/expenses
Response: [
  {
    "id": 1,
    "title": "Monthly Salary",
    "amount": 50000.00,
    "category": "Salary",
    "type": "INCOME",
    "date": "2024-04-01"
  }
]
```

#### 2. Get Expense by ID
```
GET /api/expenses/{id}
Response: { expense object }
```

#### 3. Create Expense
```
POST /api/expenses
Request Body: {
  "title": "Office Lunch",
  "amount": 500.00,
  "category": "Food",
  "type": "EXPENSE",
  "date": "2024-04-02"
}
Response: { created expense object with id }
```

#### 4. Update Expense
```
PUT /api/expenses/{id}
Request Body: { updated expense object }
Response: { updated expense object }
```

#### 5. Delete Expense
```
DELETE /api/expenses/{id}
Response: {
  "message": "Expense deleted successfully",
  "id": "1"
}
```

### Filtering & Summary

#### 6. Get Expenses by Category
```
GET /api/expenses/category/{category}
Example: GET /api/expenses/category/Food
Response: [ list of expenses in that category ]
```

#### 7. Get Monthly Summary
```
GET /api/expenses/summary/monthly
Response: {
  "totalIncome": 70000.00,
  "totalExpense": 4800.00,
  "balance": 65200.00
}
```

#### 8. Get Total Balance
```
GET /api/expenses/balance
Response: {
  "balance": 65200.00
}
```

## Expense Categories
Common categories include:
- **Income**: Salary, Freelance, Investment, Bonus
- **Expenses**: Food, Transport, Entertainment, Utilities, Shopping, Healthcare, Education

## Data Validation
The API validates:
- Title: Non-empty string (max 100 characters)
- Amount: Positive number (max 10 digits, 2 decimals)
- Category: Non-empty string (max 50 characters)
- Type: Must be "INCOME" or "EXPENSE"
- Date: Valid date format (YYYY-MM-DD)

## Error Handling
The API returns standardized error responses:

### 404 Not Found
```json
{
  "timestamp": "2024-04-02T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Expense not found with ID: 999"
}
```

### 400 Bad Request
```json
{
  "timestamp": "2024-04-02T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Amount must be greater than 0"
}
```

### 500 Internal Server Error
```json
{
  "timestamp": "2024-04-02T10:30:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "An unexpected error occurred. Please try again later."
}
```

## Features

### 1. CRUD Operations
- Create, read, update, and delete expenses
- Automatic timestamp tracking

### 2. Java Streams for Data Processing
- Efficient filtering by category and type
- Stream-based aggregation for summaries
- Functional programming approach for data manipulation

### 3. Monthly Summaries
- Calculate total income and expenses for current month
- Automatic balance calculation
- Date range filtering

### 4. Exception Handling
- Global exception handler for consistent error responses
- Custom exceptions for specific scenarios
- Input validation with meaningful error messages

### 5. Logging
- Request/response logging
- Business logic logging with appropriate log levels
- Helpful debug information

## Dependencies
- **spring-boot-starter-web**: REST API support
- **spring-boot-starter-data-jpa**: Database ORM
- **spring-boot-starter-validation**: Input validation
- **mysql-connector-j**: MySQL JDBC Driver
- **lombok**: Reduce boilerplate code
- **spring-boot-devtools**: Development tools

## Testing the API

### Using cURL
```bash
# Create expense
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Lunch",
    "amount": 500,
    "category": "Food",
    "type": "EXPENSE",
    "date": "2024-04-02"
  }'

# Get all expenses
curl http://localhost:8080/api/expenses

# Get monthly summary
curl http://localhost:8080/api/expenses/summary/monthly
```

### Using Postman
1. Open Postman
2. Create requests for each endpoint
3. Test with different payloads
4. Verify responses

## Troubleshooting

### Database Connection Issues
- Verify MySQL is running
- Check credentials in application.properties
- Ensure database and table exist

### Port Already in Use
Change server port in application.properties:
```properties
server.port=8081
```

### Build Failures
Run clean build:
```bash
mvn clean install -DskipTests
```

## Clean Code Principles
This project follows:
- **Single Responsibility**: Each class has one reason to change
- **DRY (Don't Repeat Yourself)**: Reusable utility methods
- **SOLID Principles**: Clean architecture with layers
- **Meaningful Names**: Clear class, method, and variable names
- **Comments & Documentation**: Comprehensive JavaDoc and inline comments
- **Error Handling**: Explicit exception handling

## Future Enhancements
- User authentication & authorization
- Recurring expenses
- Budget limits & alerts
- Data export (PDF, CSV)
- Advanced reporting & analytics
- Multi-user support
- Mobile app integration

## Contact & Support
For issues or questions, please refer to the project documentation or contact the development team.

---

**Created**: April 2024
**Version**: 1.0.0
