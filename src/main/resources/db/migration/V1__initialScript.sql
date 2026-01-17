-- Create Customer Table
CREATE TABLE customer (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    email VARCHAR(100),
    phone_number VARCHAR(20)
);
-- Create user table
CREATE TABLE user (
    id INT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(50),
    password VARCHAR(200),
    role VARCHAR(20)
);

-- Admin Credentials - password: admin
insert into user(email, password, role) values('admin@gmail.com','$2a$12$LtkYwfXlRDyTenqdCSecmeirYYzvBb4XoQD6BgwLW01K1QJNkBEcG','admin');

-- Create Product Table
CREATE TABLE Product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    product_image VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    quantity INT NOT NULL
);

-- Create Product_Category Table
CREATE TABLE Product_Category (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    category_image VARCHAR(255) NOT NULL
);

-- Create Orders Table
CREATE TABLE `Orders` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(255) NOT NULL,
    customer_email VARCHAR(255) NOT NULL,
    total_amount DECIMAL(10, 2) NOT NULL
);

-- Create OrderItem Table
CREATE TABLE `OrderItem` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(255) NOT NULL,
    product_id BIGINT,
    quantity INT NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    order_id BIGINT,
    FOREIGN KEY (order_id) REFERENCES `Orders`(id) ON DELETE CASCADE
);

