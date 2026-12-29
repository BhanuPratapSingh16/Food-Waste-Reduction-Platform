CREATE TABLE customers(
    id UUID primary key,
    name VARCHAR(50),
    address TEXT,
    city VARCHAR(100),
    state VARCHAR(100),
    pincode VARCHAR(10)
);