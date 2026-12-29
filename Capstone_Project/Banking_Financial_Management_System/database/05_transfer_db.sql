USE transfer_db;
CREATE TABLE IF NOT EXISTS fund_transfers (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 reference_code VARCHAR(80) NOT NULL UNIQUE,
 from_account_id BIGINT NOT NULL,
 to_account_number VARCHAR(30) NOT NULL,
 amount DECIMAL(19,2) NOT NULL,
 status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 INDEX idx_transfer_source(from_account_id)
);
