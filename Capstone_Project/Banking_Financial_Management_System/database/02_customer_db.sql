USE customer_db;
CREATE TABLE IF NOT EXISTS customers (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 user_id BIGINT NOT NULL UNIQUE,
 full_name VARCHAR(120) NOT NULL,
 phone VARCHAR(20),
 address VARCHAR(255),
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS beneficiaries (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 customer_user_id BIGINT NOT NULL,
 beneficiary_name VARCHAR(120) NOT NULL,
 account_number VARCHAR(30) NOT NULL,
 bank_name VARCHAR(120),
 ifsc_code VARCHAR(20),
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 INDEX idx_beneficiary_owner(customer_user_id)
);
