-- 1. Crear schema
CREATE SCHEMA IF NOT EXISTS account_db;

-- 2. Secuencia (Panache)
CREATE SEQUENCE IF NOT EXISTS account_db.accounts_seq
    START WITH 1
    INCREMENT BY 1;

-- 3. Tabla customers
CREATE TABLE account_db.accounts (
    id BIGINT NOT NULL DEFAULT nextval('account_db.accounts_seq'),
    account_number VARCHAR(30) NOT NULL UNIQUE,
    customer_id BIGINT NOT NULL,
    balance NUMERIC(15,2) NOT NULL CHECK (balance >= 0),
    type VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT pk_accounts PRIMARY KEY (id)
);

CREATE INDEX idx_accounts_customer
    ON account_db.accounts(customer_id);

CREATE INDEX idx_accounts_status
    ON account_db.accounts(status);

INSERT INTO account_db.accounts (account_number, customer_id, balance, type, status)
VALUES
('ACC-1001', 1, 5000.00, 'SAVINGS', 'ACTIVE'),
('ACC-1002', 5, 1500.50, 'CURRENT', 'ACTIVE'),
('ACC-2001', 10, 200.00, 'SAVINGS', 'ACTIVE'),
('ACC-3001', 3, 3000.00, 'CURRENT', 'BLOCKED'),
('ACC-4001', 4, 0.00, 'SAVINGS', 'ACTIVE');
