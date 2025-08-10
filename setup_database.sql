-- Hotel Reservation System Database Setup Script
-- Run this script in MySQL to create the database and tables

-- Create database
CREATE DATABASE IF NOT EXISTS hotel_reservation;
USE hotel_reservation;

-- Create rooms table
CREATE TABLE IF NOT EXISTS rooms (
    room_id INT PRIMARY KEY AUTO_INCREMENT,
    room_type VARCHAR(50) NOT NULL,
    price_per_night DECIMAL(10,2) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE
);

-- Create customers table
CREATE TABLE IF NOT EXISTS customers (
    customer_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20) NOT NULL
);

-- Create reservations table
CREATE TABLE IF NOT EXISTS reservations (
    reservation_id INT PRIMARY KEY AUTO_INCREMENT,
    room_id INT,
    customer_id INT,
    check_in DATE NOT NULL,
    check_out DATE NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (room_id) REFERENCES rooms(room_id),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

-- Create payments table
CREATE TABLE IF NOT EXISTS payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    reservation_id INT,
    payment_method VARCHAR(50) NOT NULL,
    payment_date DATETIME NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING',
    FOREIGN KEY (reservation_id) REFERENCES reservations(reservation_id)
);

-- Insert sample data
INSERT IGNORE INTO rooms (room_id, room_type, price_per_night, is_available) VALUES 
(1, 'Deluxe', 3000.00, true),
(2, 'Standard', 2000.00, true),
(3, 'Suite', 5000.00, true),
(4, 'Economy', 1500.00, true);

INSERT IGNORE INTO customers (customer_id, name, email, phone) VALUES 
(1, 'Rahul', 'rahul@gmail.com', '9876543210');

-- Display created tables
SHOW TABLES;

-- Display sample data
SELECT 'Rooms:' as Table_Name;
SELECT * FROM rooms;

SELECT 'Customers:' as Table_Name;
SELECT * FROM customers;

SELECT 'Reservations:' as Table_Name;
SELECT * FROM reservations;

SELECT 'Payments:' as Table_Name;
SELECT * FROM payments; 