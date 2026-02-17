CREATE DATABASE IF NOT EXISTS electricity_bill_db;
USE electricity_bill_db;

DROP TABLE IF EXISTS payment;
DROP TABLE IF EXISTS bill;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS customer;

-- Customers
CREATE TABLE customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    phone VARCHAR(20),
    email VARCHAR(100)
);

-- Bills
CREATE TABLE bill (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT,
    units DOUBLE,
    amount DOUBLE,
    bill_date DATE,
    status VARCHAR(20) DEFAULT 'unpaid',
    FOREIGN KEY (customer_id) REFERENCES customer(customer_id) ON DELETE CASCADE
);

-- Payments
CREATE TABLE payment (
    payment_id VARCHAR(50) PRIMARY KEY,
    bill_id INT,
    payment_date DATETIME,
    amount DOUBLE,
    bank VARCHAR(50),
    status VARCHAR(20),
    FOREIGN KEY (bill_id) REFERENCES bill(bill_id) ON DELETE CASCADE
);

-- Users
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    customer_id INT,
    FOREIGN KEY (customer_id) REFERENCES customer(customer_id) ON DELETE CASCADE
);
