-- ============================================================
--  Online Food Order System - Database Setup
--  Run this file in MySQL before starting the application
-- ============================================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS food_order_db;

-- Step 2: Use it
USE food_order_db;

-- Step 3: Create menu table
CREATE TABLE IF NOT EXISTS menu (
    id        INT PRIMARY KEY,
    item_name VARCHAR(100) NOT NULL,
    price     DOUBLE NOT NULL
);

-- Step 4: Create orders table
CREATE TABLE IF NOT EXISTS orders (
    order_id    INT PRIMARY KEY AUTO_INCREMENT,
    item_name   VARCHAR(100),
    quantity    INT,
    total_price DOUBLE
);

-- Step 5: Insert sample menu items
INSERT INTO menu (id, item_name, price) VALUES
(1, 'Margherita Pizza',  199.00),
(2, 'Veggie Burger',      89.00),
(3, 'Pasta Arrabbiata',  149.00),
(4, 'French Fries',       59.00),
(5, 'Cold Coffee',        79.00),
(6, 'Paneer Wrap',       129.00);
