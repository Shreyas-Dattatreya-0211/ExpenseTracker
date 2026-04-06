# 🚀 Expense Tracker - Complete Setup Guide

This guide provides step-by-step instructions to set up and run the complete Expense Tracker application.

## Table of Contents
1. [Prerequisites](#prerequisites)
2. [Database Setup](#database-setup)
3. [Backend Setup](#backend-setup)
4. [Frontend Setup](#frontend-setup)
5. [Running the Application](#running-the-application)
6. [Testing](#testing)
7. [Troubleshooting](#troubleshooting)

---

## Prerequisites

Before starting, ensure you have the following installed:

### For Backend
- **Java 17 or higher**
  ```bash
  java -version
  ```
- **Maven 3.6 or higher**
  ```bash
  mvn -version
  ```
- **MySQL Server**
  ```bash
  mysql --version
  ```

### For Frontend
- **Node.js 14 or higher**
  ```bash
  node --version
  ```
- **NPM 6 or higher**
  ```bash
  npm --version
  ```

### Download/Install Links
- Java JDK 17: https://www.oracle.com/java/technologies/downloads/#java17
- Maven: https://maven.apache.org/download.cgi
- MySQL: https://dev.mysql.com/downloads/mysql/
- Node.js: https://nodejs.org/ (includes NPM)

---

## Database Setup

### Step 1: Start MySQL Server

**Windows:**
```bash
net start MYSQL80  # or your MySQL version
```

**macOS:**
```bash
# If installed via Homebrew
brew services start mysql@8.0
```

**Linux:**
```bash
sudo systemctl start mysql
```

### Step 2: Connect to MySQL

```bash
mysql -u htctrnguser -p
# Enter password: 12345Welcome
```

Or if you have root access:
```bash
mysql -u root -p
# Enter your root password
```

### Step 3: Create Database (if not exists)

```sql
CREATE DATABASE IF NOT EXISTS hms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### Step 4: Create Expenses Table

Execute the SQL script from terminal:
```bash
mysql -u htctrnguser -p12345Welcome hms < backend/database/create_expenses_table.sql
```

Or manually in MySQL:
```sql
USE hms;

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

-- Verify table creation
DESCRIBE expenses;
```

### Step 5: Verify Database Setup

```sql
-- Check if database exists
SHOW DATABASES;

-- Check if table exists
USE hms;
SHOW TABLES;

-- Check table structure
DESCRIBE expenses;

-- Check sample data (should be empty)
SELECT * FROM expenses;
```

---

## Backend Setup

### Step 1: Navigate to Backend Directory

```bash
cd "Expe Tracker/backend"
```

Or on Windows:
```bash
cd "c:\Users\htcuser_1\Desktop\Expe Tracker\backend"
```

### Step 2: Verify Database Configuration

Open `src/main/resources/application.properties`:

```properties
# Should match your MySQL credentials
spring.datasource.url=jdbc:mysql://172.16.51.88:3306/hms
spring.datasource.username=htctrnguser
spring.datasource.password=12345Welcome
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Note:** If your MySQL is on localhost:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hms
```

### Step 3: Build the Project

```bash
mvn clean install
```

This will:
- Download dependencies
- Compile Java code
- Run tests (if any)
- Create JAR file

Expected output:
```
BUILD SUCCESS
```

### Step 4: Verify Build

```bash
ls -la target/
# Or on Windows: dir target
```

Look for: `expense-tracker-0.0.1-SNAPSHOT.jar`

### Step 5: Run Spring Boot Application

```bash
mvn spring-boot:run
```

Or directly run the JAR:
```bash
java -jar target/expense-tracker-0.0.1-SNAPSHOT.jar
```

### Expected Output:
```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_|\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::        (v3.2.4)

2024-04-02 10:30:00.000  INFO 1234 --- [  restartedMain] 
c.h.e.ExpenseTrackerApplication : Started ExpenseTrackerApplication in 5.123 seconds
```

Backend is running on: `http://localhost:8080`

### Step 6: Test Backend API

```bash
# Get all expenses (should return empty array)
curl http://localhost:8080/api/expenses

# Get monthly summary
curl http://localhost:8080/api/expenses/summary/monthly

# Get total balance
curl http://localhost:8080/api/expenses/balance
```

---

## Frontend Setup

### Step 1: Navigate to Frontend Directory

```bash
cd "Expe Tracker/frontend"
```

Or on Windows:
```bash
cd "c:\Users\htcuser_1\Desktop\Expe Tracker\frontend"
```

### Step 2: Install Dependencies

```bash
npm install
```

This will install:
- React 18.2.0
- Axios (for API calls)
- Vite (build tool)
- And other dependencies

Expected output:
```
added 234 packages in 45.234s
```

**Note:** This may take a few minutes depending on your internet speed.

### Step 3: Verify Installation

```bash
npm list axios
npm list react
npm list vite
```

### Step 4: Start Development Server

```bash
npm run dev
```

Expected output:
```

  VITE v5.0.8  ready in 245 ms

  ➜  Local:   http://localhost:5173/
  ➜  press h to show help
```

Frontend is running on: `http://localhost:5173`

Keep this terminal open while developing.

### Step 5: Open in Browser

Navigate to: `http://localhost:5173`

You should see the Expense Tracker application with:
- Add Expense form on the left
- Category filter
- Expense list on the right
- Summary cards showing monthly income/expense/balance

---

## Running the Application

### Complete Startup Process

#### Terminal 1: Start Backend
```bash
cd "Expe Tracker/backend"
mvn spring-boot:run
# Backend runs on http://localhost:8080
# Keep this terminal open
```

#### Terminal 2: Start Frontend
```bash
cd "Expe Tracker/frontend"
npm run dev
# Frontend runs on http://localhost:5173
# Keep this terminal open
```

#### Terminal 3: Access Application
Open browser and go to: `http://localhost:5173`

You should see:
- Expense Tracker header
- Add Expense form
- Category filter dropdown
- Empty expense list (initially)
- Summary cards showing 0 balance

---

## Testing

### Test 1: Add an Expense

1. Fill the form:
   - Title: "Office Lunch"
   - Amount: 500
   - Category: "Food"
   - Type: "Expense"
   - Date: Today

2. Click "Add Expense"

3. Expected: Expense appears in the list

### Test 2: View Summary

Check the summary cards:
- Total Income: Should show inserted value if INCOME type
- Total Expense: Should show expenses
- Monthly Balance: Income - Expense

### Test 3: Filter by Category

1. Select "Food" from category dropdown
2. Expected: Only Food category expenses shown

3. Select "All" to reset
4. Expected: All expenses shown

### Test 4: Delete Expense

1. Click Delete button on an expense
2. Confirm deletion
3. Expected: Expense removed from list

### Test 5: API Direct Call

```bash
# Add via API
curl -X POST http://localhost:8080/api/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Expense",
    "amount": 100,
    "category": "Food",
    "type": "EXPENSE",
    "date": "2024-04-02"
  }'

# Get all expenses
curl http://localhost:8080/api/expenses

# Filter by category
curl http://localhost:8080/api/expenses/category/Food
```

---

## Troubleshooting

### Backend Issues

#### Issue: MySQL Connection Error
```
Error: Access denied for user 'htctrnguser'@'localhost'
```

**Solution:**
1. Verify MySQL is running
2. Check credentials in application.properties
3. Test MySQL connection:
   ```bash
   mysql -u htctrnguser -p12345Welcome
   ```

#### Issue: Port 8080 Already in Use
```
Error: Port 8080 already in use
```

**Solution:**
1. Change port in `application.properties`:
   ```properties
   server.port=8081
   ```
2. Or kill the process using port 8080:
   ```bash
   # Windows
   netstat -ano | findstr :8080
   taskkill /PID <PID> /F
   
   # macOS/Linux
   lsof -ti :8080 | xargs kill -9
   ```

#### Issue: Maven Build Fails
```
Error: Apache Maven not found
```

**Solution:**
1. Install Maven from: https://maven.apache.org/
2. Add Maven to PATH
3. Verify: `mvn -version`

#### Issue: Java Version Mismatch
```
Error: Unsupported class version
```

**Solution:**
1. Check Java version: `java -version`
2. Should be Java 17+
3. Update JAVA_HOME environment variable

### Frontend Issues

#### Issue: CORS Error
```
Error: Access to XMLHttpRequest blocked by CORS policy
```

**Solution:**
- Backend should have CORS enabled (already included in code)
- Verify backend is running on port 8080
- Check browser console for exact error

#### Issue: Port 5173 Already in Use
```
Error: EADDRINUSE: address already in use :::5173
```

**Solution:**
1. Change port in `vite.config.js`:
   ```javascript
   server: {
     port: 3000,
   }
   ```
2. Or kill the process:
   ```bash
   # Windows
   netstat -ano | findstr :5173
   taskkill /PID <PID> /F
   
   # macOS/Linux
   lsof -ti :5173 | xargs kill -9
   ```

#### Issue: Dependencies Not Found
```
Error: npm ERR! 404
```

**Solution:**
```bash
npm cache clean --force
rm -rf node_modules package-lock.json
npm install
```

#### Issue: API Connection Failed
```
Error: Failed to connect to API
```

**Solution:**
1. Verify backend is running: `http://localhost:8080/api/expenses`
2. Check API URL in `src/services/ExpenseService.js`
3. Open browser DevTools (F12) → Network tab → check requests

### Common Database Issues

#### Issue: Table Not Found
```
Error: Table 'hms.expenses' doesn't exist
```

**Solution:**
```bash
# Run the SQL script again
mysql -u htctrnguser -p12345Welcome hms < backend/database/create_expenses_table.sql

# Or manually create it
mysql -u htctrnguser -p12345Welcome
# Enter password
use hms;
# (Copy and paste the CREATE TABLE SQL)
```

#### Issue: Incorrect User/Password
```
Error: Access denied for user 'htctrnguser'
```

**Solution:**
1. Verify your MySQL user exists
2. Test credentials:
   ```bash
   mysql -u htctrnguser -p12345Welcome
   ```
3. If user doesn't exist, create it:
   ```bash
   mysql -u root -p
   # Enter root password
   
   CREATE USER 'htctrnguser'@'localhost' IDENTIFIED BY '12345Welcome';
   GRANT ALL PRIVILEGES ON hms.* TO 'htctrnguser'@'localhost';
   FLUSH PRIVILEGES;
   ```

---

## Verification Checklist

- [ ] Java 17+ installed
- [ ] Maven 3.6+ installed
- [ ] MySQL Server running
- [ ] Database and table created
- [ ] Node.js 14+ installed
- [ ] NPM 6+ installed
- [ ] Backend builds successfully
- [ ] Backend runs on port 8080
- [ ] Frontend dependencies installed
- [ ] Frontend runs on port 5173
- [ ] Application loads in browser
- [ ] Can add an expense
- [ ] Can view expense list
- [ ] Can filter by category
- [ ] Can delete an expense
- [ ] Summary shows correct values

---

## Next Steps

Once setup is complete:

1. **Explore the Application**
   - Add multiple expenses
   - Try different categories
   - Test filtering
   - Monitor the balance

2. **Review Code**
   - Backend: `backend/src/main/java`
   - Frontend: `frontend/src`
   - Understand the architecture

3. **Customize**
   - Add more categories
   - Modify styling
   - Add new features

4. **Deploy (Optional)**
   - Build production:
     ```bash
     # Backend
     mvn clean package
     
     # Frontend
     npm run build
     ```
   - Deploy to cloud platform

---

## Getting Help

If you encounter issues:

1. **Check Documentation**
   - Read `backend/README.md`
   - Read `frontend/README.md`
   - Read main `README.md`

2. **Check Logs**
   - Backend: Console output
   - Frontend: Browser DevTools (F12)
   - Database: MySQL logs

3. **Verify Connections**
   - Backend ↔ Database
   - Frontend ↔ Backend
   - All services running

4. **Common Commands**
   ```bash
   # Check if port is in use
   netstat -an | grep :8080
   
   # Check Java version
   java -version
   
   # Check Maven
   mvn -version
   
   # Check Node
   node --version
   npm --version
   ```

---

## Support

For detailed help:
- See individual README.md files in backend/ and frontend/
- Review source code comments
- Check API endpoint documentation
- Review component documentation

---

**Setup Complete! 🎉**

Your Expense Tracker application is now ready to use.

Start by adding an expense and tracking your finances!
