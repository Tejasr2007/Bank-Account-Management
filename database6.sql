CREATE DATABASE bank_db;

USE bank_db;

CREATE TABLE bank_accounts (
    account_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    account_type VARCHAR(30),
    balance DOUBLE
);

INSERT INTO bank_accounts VALUES
(101, 'Rahul', 'Savings', 25000),
(102, 'Priya', 'Current', 50000),
(103, 'Arun', 'Savings', 15000),
(104, 'Sneha', 'Savings', 30000),
(105, 'Kiran', 'Current', 40000);