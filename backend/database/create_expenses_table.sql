-- SQL Script to create Expense Tracker Database and Table
-- Database: hms (already exists based on connection properties)

-- Create the expenses table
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

-- Insert sample data (optional - for testing)
/*
INSERT INTO expenses (title, amount, category, type, date) VALUES
('Monthly Salary', 50000.00, 'Salary', 'INCOME', CURDATE() - INTERVAL 10 DAY),
('Office Lunch', 500.00, 'Food', 'EXPENSE', CURDATE() - INTERVAL 5 DAY),
('Gas', 1500.00, 'Transport', 'EXPENSE', CURDATE() - INTERVAL 3 DAY),
('Freelance Work', 20000.00, 'Freelance', 'INCOME', CURDATE() - INTERVAL 2 DAY),
('Movie Tickets', 800.00, 'Entertainment', 'EXPENSE', CURDATE() - INTERVAL 1 DAY),
('Electricity Bill', 2000.00, 'Utilities', 'EXPENSE', CURDATE()),
('Internet Bill', 1500.00, 'Utilities', 'EXPENSE', CURDATE());
*/
