CREATE TABLE users (
    user_id NUMBER PRIMARY KEY,
    full_name VARCHAR2(100) NOT NULL,
    email VARCHAR2(120) UNIQUE NOT NULL,
    monthly_budget NUMBER(12, 2) DEFAULT 0.00 NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO users (user_id, full_name, email, monthly_budget)
VALUES (1, 'Praveen', 'praveen@example.com', 5000);
COMMIT;
SELECT * FROM users;

CREATE TABLE categories (
    category_id NUMBER PRIMARY KEY,
    name VARCHAR2(60) UNIQUE NOT NULL
);

CREATE TABLE transactions (
    txn_id NUMBER PRIMARY KEY,
    user_id NUMBER NOT NULL,
    category_id NUMBER NOT NULL,
    amount NUMBER(12, 2) NOT NULL,
    txn_type VARCHAR2(10) NOT NULL,
    note VARCHAR2(255),
    txn_date DATE NOT NULL,
    CONSTRAINT fk_txn_user FOREIGN KEY (user_id) REFERENCES users(user_id),
    CONSTRAINT fk_txn_cat FOREIGN KEY (category_id) REFERENCES categories(category_id)
);    
