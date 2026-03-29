-- Barangay Election Management System Database Schema
-- MySQL 8.0

DROP DATABASE IF EXISTS barangay_election;
CREATE DATABASE barangay_election CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE barangay_election;

-- Users table (Admin and Staff)
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role ENUM('admin', 'staff') NOT NULL DEFAULT 'staff',
    email VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Voters table
CREATE TABLE voters (
    voter_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL,
    contact_number VARCHAR(20) NOT NULL,
    date_of_birth DATE NOT NULL,
    email VARCHAR(100) NOT NULL,
    id_proof_path VARCHAR(255),
    status ENUM('pending', 'approved', 'denied') NOT NULL DEFAULT 'pending',
    has_voted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Candidates table
CREATE TABLE candidates (
    candidate_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    position ENUM('Punong Barangay', 'Kagawad', 'SK Chairperson') NOT NULL,
    partylist VARCHAR(100),
    agenda TEXT,
    photo_path VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Votes table
CREATE TABLE votes (
    vote_id INT AUTO_INCREMENT PRIMARY KEY,
    voter_id INT NOT NULL,
    candidate_id INT NOT NULL,
    position VARCHAR(50) NOT NULL,
    voted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (voter_id) REFERENCES voters(voter_id) ON DELETE CASCADE,
    FOREIGN KEY (candidate_id) REFERENCES candidates(candidate_id) ON DELETE CASCADE,
    UNIQUE KEY unique_voter_candidate (voter_id, candidate_id)
);

-- Election settings table
CREATE TABLE election_settings (
    setting_id INT AUTO_INCREMENT PRIMARY KEY,
    setting_key VARCHAR(50) UNIQUE NOT NULL,
    setting_value VARCHAR(255) NOT NULL,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Audit logs table
CREATE TABLE audit_logs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    user_type ENUM('admin', 'staff', 'voter') NOT NULL,
    username VARCHAR(50) NOT NULL,
    action VARCHAR(255) NOT NULL,
    details TEXT,
    ip_address VARCHAR(45),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert default admin user (password: admin123)
INSERT INTO users (username, password, full_name, role, email) VALUES
('admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'System Administrator', 'admin', 'admin@barangay.gov.ph');

-- Insert default election settings
INSERT INTO election_settings (setting_key, setting_value) VALUES
('voting_status', 'closed'),
('election_name', 'Barangay Election 2026');

-- Insert sample candidates
INSERT INTO candidates (name, position, partylist, agenda, photo_path) VALUES
('Juan Dela Cruz', 'Punong Barangay', 'Partido ng Bayan', 'Improve infrastructure and public services', NULL),
('Maria Santos', 'Punong Barangay', 'Independent', 'Focus on education and health programs', NULL),
('Pedro Reyes', 'Kagawad', 'Partido ng Bayan', 'Youth development programs', NULL),
('Ana Garcia', 'Kagawad', 'Independent', 'Women empowerment initiatives', NULL),
('Jose Mendoza', 'Kagawad', 'Partido ng Bayan', 'Environmental protection', NULL),
('Rosa Fernandez', 'Kagawad', 'Independent', 'Senior citizen welfare', NULL),
('Carlos Ramos', 'Kagawad', 'Partido ng Bayan', 'Livelihood programs', NULL),
('Linda Torres', 'Kagawad', 'Independent', 'Health and sanitation', NULL),
('Miguel Cruz', 'Kagawad', 'Partido ng Bayan', 'Peace and order', NULL),
('Sofia Villanueva', 'Kagawad', 'Independent', 'Community development', NULL),
('Mark Lopez', 'SK Chairperson', 'Youth Party', 'Sports and recreation facilities', NULL),
('Angel Bautista', 'SK Chairperson', 'Independent Youth', 'Educational scholarships for youth', NULL);

-- Create indexes for performance
CREATE INDEX idx_voters_status ON voters(status);
CREATE INDEX idx_voters_username ON voters(username);
CREATE INDEX idx_votes_voter ON votes(voter_id);
CREATE INDEX idx_votes_candidate ON votes(candidate_id);
CREATE INDEX idx_candidates_position ON candidates(position);
CREATE INDEX idx_audit_logs_user ON audit_logs(username);
CREATE INDEX idx_audit_logs_created ON audit_logs(created_at);
