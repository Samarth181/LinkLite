CREATE DATABASE IF NOT EXISTS linklite;
USE linklite;

-- One row per account. Passwords are stored only as BCrypt hashes.
CREATE TABLE IF NOT EXISTS users (
  id            BIGINT AUTO_INCREMENT PRIMARY KEY,
  username      VARCHAR(50)  NOT NULL UNIQUE,
  password_hash VARCHAR(100) NOT NULL,
  role          VARCHAR(10)  NOT NULL,
  created_at    TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT chk_users_role CHECK (role IN ('USER', 'ADMIN'))
);

-- One row per short link. The short code itself is the primary key.
CREATE TABLE IF NOT EXISTS links (
  code        VARCHAR(10)   PRIMARY KEY,
  long_url    VARCHAR(2048) NOT NULL,
  owner_id    BIGINT        NOT NULL,
  click_count INT           NOT NULL DEFAULT 0,
  created_at  TIMESTAMP     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  expires_at  TIMESTAMP     NULL DEFAULT NULL,
  -- Deleting a user also deletes their links.
  CONSTRAINT fk_links_owner FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE CASCADE,
  -- Speeds up "show me my links".
  INDEX idx_links_owner (owner_id)
);
