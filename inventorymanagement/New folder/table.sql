CREATE DATABASE inventorydb;
USE inventorydb;

CREATE TABLE inventory (
  id INT AUTO_INCREMENT PRIMARY KEY,
  product_name VARCHAR(100),
  sku VARCHAR(50),
  category VARCHAR(50),
  quantity INT,
  supplier VARCHAR(100),
  price DOUBLE,
  location VARCHAR(100)
);
