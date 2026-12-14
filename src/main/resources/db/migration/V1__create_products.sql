CREATE TABLE products (
 id BIGSERIAL PRIMARY KEY,
 sku VARCHAR(255) NOT NULL UNIQUE,
 name VARCHAR(255) NOT NULL,
 price NUMERIC(12,2) NOT NULL CHECK (price >= 0),
 stock_count INTEGER NOT NULL CHECK (stock_count >= 0)
);
INSERT INTO products(sku,name,price,stock_count) VALUES
 ('KB-100','Keyboard',49.99,10),('MS-200','Mouse',19.50,5);
