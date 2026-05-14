-- Sample SQL script to create database tables for Smart Parking Space Locator
-- Compatible with H2 database

-- Create parking_spots table
CREATE TABLE IF NOT EXISTS parking_spots (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    spot_number VARCHAR(10) NOT NULL UNIQUE,
    type VARCHAR(10) NOT NULL CHECK (type IN ('CAR', 'BIKE')),
    status VARCHAR(10) NOT NULL CHECK (status IN ('AVAILABLE', 'OCCUPIED'))
);

-- Create vehicles table
CREATE TABLE IF NOT EXISTS vehicles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    vehicle_number VARCHAR(20) NOT NULL UNIQUE,
    type VARCHAR(10) NOT NULL CHECK (type IN ('CAR', 'BIKE'))
);

-- Create tickets table
CREATE TABLE IF NOT EXISTS tickets (
    ticket_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    vehicle_number VARCHAR(20) NOT NULL,
    parking_spot_id BIGINT NOT NULL,
    entry_time TIMESTAMP NOT NULL,
    exit_time TIMESTAMP,
    FOREIGN KEY (parking_spot_id) REFERENCES parking_spots(id)
);

-- Create users table (for future login functionality)
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- Insert sample data
INSERT INTO parking_spots (spot_number, type, status) VALUES
('C1', 'CAR', 'AVAILABLE'),
('C2', 'CAR', 'AVAILABLE'),
('C3', 'CAR', 'AVAILABLE'),
('C4', 'CAR', 'AVAILABLE'),
('C5', 'CAR', 'AVAILABLE'),
('C6', 'CAR', 'AVAILABLE'),
('C7', 'CAR', 'AVAILABLE'),
('C8', 'CAR', 'AVAILABLE'),
('C9', 'CAR', 'AVAILABLE'),
('C10', 'CAR', 'AVAILABLE'),
('B1', 'BIKE', 'AVAILABLE'),
('B2', 'BIKE', 'AVAILABLE'),
('B3', 'BIKE', 'AVAILABLE'),
('B4', 'BIKE', 'AVAILABLE'),
('B5', 'BIKE', 'AVAILABLE');
