-- Create database
--CREATE DATABASE IF NOT EXISTS bookstore;
USE bookstore;

-- ========================
-- USERS TABLE
-- ========================
CREATE TABLE  users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('admin', 'customer') DEFAULT 'customer'
);

-- ========================
-- BOOKS TABLE
-- ========================
CREATE TABLE  books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    author VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL
);

-- ========================
-- ORDERS TABLE
-- ========================
CREATE TABLE  orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    book_id INT NOT NULL,
    quantity INT DEFAULT 1,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE
);

-- ========================
-- SAMPLE DATA
-- ========================
INSERT INTO users (username, password, role) VALUES
('admin', 'admin123', 'admin'),
('john', 'john123', 'customer'),
('emma', 'emma123', 'customer');

INSERT INTO books (title, author, price) VALUES
('Java Programming', 'James Gosling', 499.00),
('Effective Java', 'Joshua Bloch', 650.50),
('Clean Code', 'Robert C. Martin', 550.75),
('Head First Design Patterns', 'Eric Freeman', 700.25),
('Database Systems', 'Ramez Elmasri', 599.99);

INSERT INTO orders (user_id, book_id, quantity) VALUES
(2, 1, 1),
(3, 3, 2);