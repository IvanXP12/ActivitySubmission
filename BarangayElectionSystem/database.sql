-- ============================================================
-- Barangay Election Management System (BEMS) Database Schema
-- MySQL 8.0
-- ============================================================

CREATE DATABASE IF NOT EXISTS barangay_election_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE barangay_election_db;

-- ============================================================
-- TABLE: users (Admin and Staff accounts)
-- ============================================================
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(64) NOT NULL COMMENT 'SHA-256 hashed',
    role ENUM('ADMIN', 'STAFF') NOT NULL DEFAULT 'STAFF',
    status ENUM('ACTIVE', 'INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- TABLE: voters
-- ============================================================
CREATE TABLE IF NOT EXISTS voters (
    id INT AUTO_INCREMENT PRIMARY KEY,
    voter_id VARCHAR(20) NOT NULL UNIQUE COMMENT 'Auto-generated e.g. V001',
    full_name VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL,
    contact_number VARCHAR(20) NOT NULL,
    date_of_birth DATE NOT NULL,
    email VARCHAR(100),
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(64) NOT NULL COMMENT 'SHA-256 hashed',
    status ENUM('PENDING', 'APPROVED', 'DENIED') NOT NULL DEFAULT 'PENDING',
    has_voted BOOLEAN NOT NULL DEFAULT FALSE,
    registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- TABLE: candidates
-- ============================================================
CREATE TABLE IF NOT EXISTS candidates (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    position ENUM('Punong Barangay', 'Kagawad', 'SK Chairperson') NOT NULL,
    partylist VARCHAR(100),
    photo_path VARCHAR(255) DEFAULT 'assets/uploads/candidates/default.png',
    status ENUM('ACTIVE', 'INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- TABLE: votes
-- ============================================================
CREATE TABLE IF NOT EXISTS votes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    voter_id INT NOT NULL,
    candidate_id INT NOT NULL,
    voted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (voter_id) REFERENCES voters(id) ON DELETE CASCADE,
    FOREIGN KEY (candidate_id) REFERENCES candidates(id) ON DELETE CASCADE,
    UNIQUE KEY unique_vote (voter_id, candidate_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- TABLE: election_settings
-- ============================================================
CREATE TABLE IF NOT EXISTS election_settings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    election_title VARCHAR(200) NOT NULL DEFAULT 'Barangay Election 2025',
    election_status ENUM('OPEN', 'CLOSED') NOT NULL DEFAULT 'CLOSED',
    opened_at TIMESTAMP NULL,
    closed_at TIMESTAMP NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- TABLE: audit_logs
-- ============================================================
CREATE TABLE IF NOT EXISTS audit_logs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    actor_name VARCHAR(100) NOT NULL,
    actor_role VARCHAR(50) NOT NULL,
    action VARCHAR(100) NOT NULL,
    details TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================================
-- DEFAULT DATA
-- ============================================================

-- Default admin user: admin / admin123 (SHA-256)
INSERT INTO users (full_name, username, password, role, status) VALUES
('System Administrator', 'admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'ADMIN', 'ACTIVE'),
('Election Staff', 'staff', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'STAFF', 'ACTIVE');

-- Default election settings
INSERT INTO election_settings (election_title, election_status) VALUES
('Barangay Election 2025', 'CLOSED');

-- Sample candidates
INSERT INTO candidates (full_name, position, partylist, photo_path, status) VALUES
('Juan Dela Cruz', 'Punong Barangay', 'Unity Party', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Maria Santos', 'Punong Barangay', 'Progress Alliance', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Pedro Reyes', 'Kagawad', 'Unity Party', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Ana Gomez', 'Kagawad', 'Progress Alliance', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Carlos Bautista', 'Kagawad', 'Unity Party', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Liza Fernandez', 'Kagawad', 'Progress Alliance', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Roberto Cruz', 'Kagawad', 'Unity Party', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Elena Ramos', 'Kagawad', 'Progress Alliance', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Jose Villanueva', 'Kagawad', 'Unity Party', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Katrina Lopez', 'Kagawad', 'Progress Alliance', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Miguel Torres', 'SK Chairperson', 'Youth Forward', 'assets/uploads/candidates/default.png', 'ACTIVE'),
('Sofia Mendoza', 'SK Chairperson', 'New Generation', 'assets/uploads/candidates/default.png', 'ACTIVE');
