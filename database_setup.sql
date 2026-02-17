CREATE DATABASE IF NOT EXISTS electricity_bill_db;
USE electricity_bill_db;

-- Customers
CREATE TABLE IF NOT EXISTS customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    phone VARCHAR(20),
    email VARCHAR(100)
);

-- Bills
CREATE TABLE IF NOT EXISTS bill (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT,
    units DOUBLE,
    amount DOUBLE,
    bill_date DATE,
    status VARCHAR(20) DEFAULT 'Unpaid',
    FOREIGN KEY (customer_id) REFERENCES customer(customer_id)
);

-- Payments
CREATE TABLE IF NOT EXISTS payment (
    payment_id VARCHAR(50) PRIMARY KEY,
    bill_id INT,
    payment_date DATETIME,
    amount DOUBLE,
    bank VARCHAR(50),
    status VARCHAR(20),
    FOREIGN KEY (bill_id) REFERENCES bill(bill_id)
);

-- Users (New Schema)
DROP TABLE IF EXISTS app_user; 
DROP TABLE IF EXISTS users; -- Ensure users table is recreated with new schema
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    customer_id INT,
    FOREIGN KEY (customer_id) REFERENCES customer(customer_id) ON DELETE CASCADE
);

-- Stored Procedure to Generate strictly 50 Customers
DROP PROCEDURE IF EXISTS GenerateCustomers;
DELIMITER $$
CREATE PROCEDURE GenerateCustomers()
BEGIN
    DECLARE i INT DEFAULT 1;
    DECLARE custName VARCHAR(50);
    DECLARE custUser VARCHAR(50);
    DECLARE custPass VARCHAR(50);
    DECLARE lastId INT;
    
    -- Clear current data
    SET FOREIGN_KEY_CHECKS = 0;
    TRUNCATE TABLE payment;
    TRUNCATE TABLE bill;
    DELETE FROM users;
    DELETE FROM customer;

    -- Manual Insertions for 50 Customers and Users
    INSERT INTO customer (name, address, phone, email) VALUES ('customer_1', 'address 1', '9876543201', 'user1@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user1', 'pass1', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_2', 'address 2', '9876543202', 'user2@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user2', 'pass2', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_3', 'address 3', '9876543203', 'user3@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user3', 'pass3', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_4', 'address 4', '9876543204', 'user4@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user4', 'pass4', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_5', 'address 5', '9876543205', 'user5@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user5', 'pass5', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_6', 'address 6', '9876543206', 'user6@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user6', 'pass6', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_7', 'address 7', '9876543207', 'user7@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user7', 'pass7', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_8', 'address 8', '9876543208', 'user8@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user8', 'pass8', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_9', 'address 9', '9876543209', 'user9@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user9', 'pass9', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_10', 'address 10', '9876543210', 'user10@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user10', 'pass10', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_11', 'address 11', '9876543211', 'user11@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user11', 'pass11', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_12', 'address 12', '9876543212', 'user12@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user12', 'pass12', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_13', 'address 13', '9876543213', 'user13@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user13', 'pass13', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_14', 'address 14', '9876543214', 'user14@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user14', 'pass14', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_15', 'address 15', '9876543215', 'user15@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user15', 'pass15', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_16', 'address 16', '9876543216', 'user16@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user16', 'pass16', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_17', 'address 17', '9876543217', 'user17@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user17', 'pass17', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_18', 'address 18', '9876543218', 'user18@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user18', 'pass18', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_19', 'address 19', '9876543219', 'user19@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user19', 'pass19', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_20', 'address 20', '9876543220', 'user20@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user20', 'pass20', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_21', 'address 21', '9876543221', 'user21@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user21', 'pass21', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_22', 'address 22', '9876543222', 'user22@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user22', 'pass22', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_23', 'address 23', '9876543223', 'user23@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user23', 'pass23', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_24', 'address 24', '9876543224', 'user24@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user24', 'pass24', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_25', 'address 25', '9876543225', 'user25@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user25', 'pass25', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_26', 'address 26', '9876543226', 'user26@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user26', 'pass26', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_27', 'address 27', '9876543227', 'user27@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user27', 'pass27', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_28', 'address 28', '9876543228', 'user28@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user28', 'pass28', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_29', 'address 29', '9876543229', 'user29@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user29', 'pass29', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_30', 'address 30', '9876543230', 'user30@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user30', 'pass30', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_31', 'address 31', '9876543231', 'user31@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user31', 'pass31', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_32', 'address 32', '9876543232', 'user32@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user32', 'pass32', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_33', 'address 33', '9876543233', 'user33@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user33', 'pass33', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_34', 'address 34', '9876543234', 'user34@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user34', 'pass34', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_35', 'address 35', '9876543235', 'user35@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user35', 'pass35', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_36', 'address 36', '9876543236', 'user36@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user36', 'pass36', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_37', 'address 37', '9876543237', 'user37@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user37', 'pass37', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_38', 'address 38', '9876543238', 'user38@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user38', 'pass38', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_39', 'address 39', '9876543239', 'user39@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user39', 'pass39', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_40', 'address 40', '9876543240', 'user40@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user40', 'pass40', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_41', 'address 41', '9876543241', 'user41@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user41', 'pass41', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_42', 'address 42', '9876543242', 'user42@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user42', 'pass42', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_43', 'address 43', '9876543243', 'user43@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user43', 'pass43', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_44', 'address 44', '9876543244', 'user44@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user44', 'pass44', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_45', 'address 45', '9876543245', 'user45@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user45', 'pass45', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_46', 'address 46', '9876543246', 'user46@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user46', 'pass46', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_47', 'address 47', '9876543247', 'user47@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user47', 'pass47', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_48', 'address 48', '9876543248', 'user48@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user48', 'pass48', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_49', 'address 49', '9876543249', 'user49@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user49', 'pass49', LAST_INSERT_ID());

    INSERT INTO customer (name, address, phone, email) VALUES ('customer_50', 'address 50', '9876543250', 'user50@example.com');
    INSERT INTO users (username, password, customer_id) VALUES ('user50', 'pass50', LAST_INSERT_ID());
END$$

-- Procedure to generate 13 months of bills for users 1-10
DROP PROCEDURE IF EXISTS GenerateMonthlyBills$$
CREATE PROCEDURE GenerateMonthlyBills()
BEGIN
    DECLARE u_idx INT DEFAULT 1;
    DECLARE m_idx INT DEFAULT 0;
    DECLARE current_cust_id INT;
    DECLARE v_units DOUBLE;
    DECLARE v_amount DOUBLE;
    DECLARE v_status VARCHAR(20);
    DECLARE v_date DATE;

    WHILE u_idx <= 10 DO
        -- Get customer_id for user1, user2, etc.
        SELECT customer_id INTO current_cust_id FROM users WHERE username = CONCAT('user', u_idx);
        
        SET m_idx = 0;
        WHILE m_idx < 13 DO
            -- Random units between 50 and 500
            SET v_units = FLOOR(50 + (RAND() * 450));
            
            -- Calculate Amount using Slab Logic
            SET v_amount = CASE
                WHEN v_units <= 100 THEN v_units * 3
                WHEN v_units <= 200 THEN (100 * 3) + (v_units - 100) * 4.5
                WHEN v_units <= 300 THEN (100 * 3) + (100 * 4.5) + (v_units - 200) * 6
                ELSE (100 * 3) + (100 * 4.5) + (100 * 6) + (v_units - 300) * 7.5
            END;
            
            -- Random Status
            SET v_status = IF(RAND() > 0.5, 'Paid', 'Unpaid');
            
            -- Date: Jan 2025 onwards
            SET v_date = DATE_ADD('2025-01-01', INTERVAL m_idx MONTH);
            
            INSERT INTO bill (customer_id, units, amount, bill_date, status)
            VALUES (current_cust_id, v_units, v_amount, v_date, v_status);
            
            SET m_idx = m_idx + 1;
        END WHILE;
        
        SET u_idx = u_idx + 1;
    END WHILE;
END$$

DELIMITER ;

-- Call procedures
CALL GenerateCustomers();
CALL GenerateMonthlyBills();
