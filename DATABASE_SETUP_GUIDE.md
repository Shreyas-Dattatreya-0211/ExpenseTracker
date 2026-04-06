# Database Setup & Verification Guide

## 🔍 Step 1: Verify MySQL Server is Running

### On Windows:
```powershell
# Check if MySQL service is running
Get-Service -Name MySQL80 | Select-Object Status

# If not running, start it
Start-Service -Name MySQL80

# Verify it started
Get-Service -Name MySQL80
```

If MySQL service not found, you may have installed MySQL Community Server differently. Check Services.msc (services app) and look for MySQL service.

---

## 🔧 Step 2: Connect to MySQL & Verify Database

### Option A: Using Command Line
```bash
# Open Command Prompt/PowerShell and test connection
# Default MySQL is usually on localhost:3306
mysql -h 172.16.51.88 -u htctrnguser -p

# When prompted, enter password: 12345Welcome
# Then run: SHOW DATABASES;
```

### Option B: Using MySQL Workbench (Recommended)
1. **Open MySQL Workbench**
2. **Create New Connection** or use existing one:
   - **Connection Name**: HTC Expense Tracker  
   - **Hostname**: `172.16.51.88`
   - **Port**: `3306`
   - **Username**: `htctrnguser`
   - **Password**: `12345Welcome`
3. **Test Connection** button to verify

---

## 📊 Step 3: Create Database (if not exists)

Run this SQL command in MySQL Workbench or MySQL CLI:

```sql
-- Create database if it doesn't exist
CREATE DATABASE IF NOT EXISTS hms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Use the database
USE hms;

-- Verify it was created
SHOW DATABASES;
```

---

## 📋 Step 4: Create Tables Manually (If Auto-Creation Fails)

If Hibernate doesn't auto-create tables, run this SQL:

```sql
USE hms;

-- Create expenses table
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

-- Verify table was created
SHOW TABLES;
DESC expenses;
```

---

## 🚀 Step 5: Verify Backend Configuration

The backend is configured with these settings:

```properties
# Database Connection
Server IP: 172.16.51.88
Port: 3306
Database: hms
Username: htctrnguser
Password: 12345Welcome
Backend Port: 8080

# API Endpoint
Base URL: http://localhost:8080/api/expenses

# CORS Allowed Origins
- http://localhost:5173
- http://localhost:5174
- http://localhost:5175
- http://localhost:5176
```

---

## ⚙️ Step 6: Start Backend & Verify Connection

### Restart Backend:
```bash
cd "c:\Users\htcuser_1\Desktop\Expe Tracker\backend"
mvn clean spring-boot:run
```

### Expected Output:
```
Started ExpenseTrackerApplication in X seconds
...
DataSourceProperties.java ... Starting DataSource initialization
```

### Check Logs for:
- ✅ "HikariPool-1 - Starting"  (Database connection pool started)
- ✅ "Hibernate: drop table if exists expenses" (Table creation)
- ✅ "Hibernate: create table expenses" (Table created)
- ❌ If you see "Connection refused" → MySQL not running
- ❌ If you see "Access denied" → Wrong credentials

---

## 🧪 Step 7: Test Backend API

Once backend is running, test from browser or PowerShell:

```powershell
# Test backend health
Invoke-WebRequest -Uri "http://localhost:8080/api/expenses" `
  -Method GET `
  -Headers @{"Content-Type"="application/json"}

# Expected response: [] (empty array) or list of expenses
```

If you get connection refused: Backend is not running
If you get 500 error: Database connection failed

---

## 🌐 Step 8: Start Frontend & Verify

```bash
cd "c:\Users\htcuser_1\Desktop\Expe Tracker\frontend"
npm run dev
```

Frontend should start on one of these ports:
- `http://localhost:5173`
- `http://localhost:5174`
- `http://localhost:5175`
- `http://localhost:5176`

If you still get "Network Error", check browser console (F12) for exact error.

---

## 🔍 Troubleshooting Checklist

| Issue | Solution |
|-------|----------|
| "Network Error" in frontend | 1. Verify backend is running (should see terminal logs)<br>2. Check backend port is 8080<br>3. Check MySQL is running |
| "Failed to load expenses" | 1. Backend not responding<br>2. Database connection failed<br>3. Tables don't exist |
| MySQL "Access denied" | 1. Verify username: `htctrnguser`<br>2. Verify password: `12345Welcome`<br>3. Verify IP: `172.16.51.88` |
| MySQL "Connection refused" | 1. MySQL service not running<br>2. MySQL not on port 3306<br>3. Firewall blocking connection |
| CORS error in browser | 1. Verify frontend port is in CORS list<br>2. Backend needs restart after CORS changes |

---

## 📝 Database Contents

After adding some expenses through the UI, verify data in MySQL:

```sql
USE hms;
SELECT * FROM expenses;

-- Check count
SELECT COUNT(*) as total_expenses FROM expenses;

-- See structure
DESC expenses;
```

---

## 🎯 Summary of Your Setup

You are using:
- **Database**: MySQL (remote at `172.16.51.88`)
- **Database Name**: `hms`
- **User**: `htctrnguser`
- **Tables**: `expenses` (auto-created by Hibernate)
- **Backend**: Spring Boot on port 8080
- **Frontend**: React/Vite on port 5173+ (flexible)

All connections should work once MySQL is running and database/tables exist.
