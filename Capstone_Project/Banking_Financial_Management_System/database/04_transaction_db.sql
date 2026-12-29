USE transaction_db;
CREATE TABLE IF NOT EXISTS transactions (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 reference_code VARCHAR(80) NOT NULL UNIQUE,
 account_id BIGINT NOT NULL,
 user_id BIGINT NOT NULL,
 transaction_type VARCHAR(30) NOT NULL,
 amount DECIMAL(19,2) NOT NULL,
 status VARCHAR(20) NOT NULL DEFAULT 'SUCCESS',
 description VARCHAR(255),
 created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
 INDEX idx_tx_user(user_id), INDEX idx_tx_account(account_id)
);
