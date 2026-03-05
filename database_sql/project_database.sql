-- Job Portal Database Setup
-- This file creates the complete database structure for the Job Portal Java Application
-- Compatible with XAMPP MySQL/MariaDB

-- Create Database
CREATE DATABASE IF NOT EXISTS project;
USE project;

-- Drop existing tables to ensure clean setup
DROP TABLE IF EXISTS forprofile;
DROP TABLE IF EXISTS recruter;
DROP TABLE IF EXISTS data;
DROP TABLE IF EXISTS recruterdata;

-- Table for Job Seeker Accounts
CREATE TABLE data (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    mail_id VARCHAR(100) NOT NULL UNIQUE,
    mobile_no VARCHAR(10) NOT NULL UNIQUE,
    pswd VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table for Recruiter Accounts
CREATE TABLE recruterdata (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    mail_id VARCHAR(100) NOT NULL UNIQUE,
    mobile_no VARCHAR(10) NOT NULL UNIQUE,
    pswd VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table for Job Postings
CREATE TABLE recruter (
    id INT AUTO_INCREMENT PRIMARY KEY,
    c_name VARCHAR(100) NOT NULL COMMENT 'Company Name',
    post VARCHAR(100) NOT NULL COMMENT 'Job Position',
    salary DECIMAL(10,2) NOT NULL,
    location VARCHAR(100) NOT NULL,
    posted_by VARCHAR(100) NOT NULL COMMENT 'Recruiter Name',
    posted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_post (post),
    INDEX idx_company (c_name),
    INDEX idx_location (location)
);

-- Table for Job Seeker Profiles with Resumes
CREATE TABLE forprofile (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    mail_id VARCHAR(100) NOT NULL UNIQUE,
    mobile_no VARCHAR(10) NOT NULL UNIQUE,
    resume LONGBLOB COMMENT 'Resume file stored as binary data',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert Sample Data for Testing

-- Sample Job Seekers
INSERT INTO data (name, mail_id, mobile_no, pswd) VALUES
('John Doe', 'john.doe@email.com', '9876543210', 'password123'),
('Jane Smith', 'jane.smith@email.com', '9876543211', 'password456'),
('Mike Johnson', 'mike.johnson@email.com', '9876543212', 'password789');

-- Sample Recruiters
INSERT INTO recruterdata (name, mail_id, mobile_no, pswd) VALUES
('Robert Wilson', 'robert.w@techcorp.com', '9876543213', 'recruiter123'),
('Sarah Brown', 'sarah.b@innovate.com', '9876543214', 'recruiter456'),
('David Lee', 'david.l@startup.com', '9876543215', 'recruiter789');

-- Sample Job Postings
INSERT INTO recruter (c_name, post, salary, location, posted_by) VALUES
('TechCorp Solutions', 'Java Developer', 75000.00, 'Bangalore', 'Robert Wilson'),
('Innovate Systems', 'Frontend Developer', 65000.00, 'Mumbai', 'Sarah Brown'),
('StartupHub', 'Full Stack Developer', 80000.00, 'Pune', 'David Lee'),
('TechCorp Solutions', 'Database Administrator', 70000.00, 'Bangalore', 'Robert Wilson'),
('Innovate Systems', 'UI/UX Designer', 55000.00, 'Delhi', 'Sarah Brown'),
('StartupHub', 'DevOps Engineer', 85000.00, 'Hyderabad', 'David Lee');

-- Sample Job Seeker Profiles (without actual resume files for demo)
INSERT INTO forprofile (name, mail_id, mobile_no) VALUES
('John Doe', 'john.doe@email.com', '9876543210'),
('Jane Smith', 'jane.smith@email.com', '9876543211'),
('Mike Johnson', 'mike.johnson@email.com', '9876543212');

-- Create Views for Better Data Management

-- View for Active Job Postings
CREATE VIEW active_jobs AS
SELECT 
    r.id,
    r.c_name AS company_name,
    r.post AS position,
    r.salary,
    r.location,
    r.posted_by,
    r.posted_at
FROM recruter r
ORDER BY r.posted_at DESC;

-- View for Job Seeker Profiles
CREATE VIEW job_seeker_profiles AS
SELECT 
    fp.id,
    fp.name,
    fp.mail_id,
    fp.mobile_no,
    fp.created_at,
    CASE WHEN fp.resume IS NOT NULL THEN 'Yes' ELSE 'No' END AS has_resume
FROM forprofile fp;

-- Create Stored Procedures for Common Operations

-- Procedure to Add New Job Posting
DELIMITER //
CREATE PROCEDURE add_job_posting(
    IN p_company VARCHAR(100),
    IN p_position VARCHAR(100),
    IN p_salary DECIMAL(10,2),
    IN p_location VARCHAR(100),
    IN p_posted_by VARCHAR(100)
)
BEGIN
    INSERT INTO recruter (c_name, post, salary, location, posted_by)
    VALUES (p_company, p_position, p_salary, p_location, p_posted_by);
    
    SELECT LAST_INSERT_ID() AS job_id;
END //
DELIMITER ;

-- Procedure to Get Jobs by Position
DELIMITER //
CREATE PROCEDURE get_jobs_by_position(IN p_position VARCHAR(100))
BEGIN
    SELECT 
        c_name AS company,
        post AS position,
        salary,
        location,
        posted_by,
        posted_at
    FROM recruter
    WHERE post LIKE CONCAT('%', p_position, '%')
    ORDER BY posted_at DESC;
END //
DELIMITER ;

-- Procedure to Get Jobs by Company
DELIMITER //
CREATE PROCEDURE get_jobs_by_company(IN p_company VARCHAR(100))
BEGIN
    SELECT 
        c_name AS company,
        post AS position,
        salary,
        location,
        posted_by,
        posted_at
    FROM recruter
    WHERE c_name LIKE CONCAT('%', p_company, '%')
    ORDER BY posted_at DESC;
END //
DELIMITER ;

-- Create Triggers for Data Integrity

-- Trigger to validate mobile number format
DELIMITER //
CREATE TRIGGER validate_job_seeker_mobile
BEFORE INSERT ON data
FOR EACH ROW
BEGIN
    IF NEW.mobile_no NOT REGEXP '^[0-9]{10}$' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Mobile number must be exactly 10 digits';
    END IF;
END //
DELIMITER ;

-- Trigger to validate recruiter mobile number format
DELIMITER //
CREATE TRIGGER validate_recruiter_mobile
BEFORE INSERT ON recruterdata
FOR EACH ROW
BEGIN
    IF NEW.mobile_no NOT REGEXP '^[0-9]{10}$' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Mobile number must be exactly 10 digits';
    END IF;
END //
DELIMITER ;

-- Trigger to validate email format
DELIMITER //
CREATE TRIGGER validate_email_format
BEFORE INSERT ON data
FOR EACH ROW
BEGIN
    IF NEW.mail_id NOT REGEXP '^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}$' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid email format';
    END IF;
END //
DELIMITER ;

-- Trigger to validate recruiter email format
DELIMITER //
CREATE TRIGGER validate_recruiter_email
BEFORE INSERT ON recruterdata
FOR EACH ROW
BEGIN
    IF NEW.mail_id NOT REGEXP '^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,4}$' THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT = 'Invalid email format';
    END IF;
END //
DELIMITER ;

-- Create Indexes for Performance Optimization
CREATE INDEX idx_job_seeker_email ON data(mail_id);
CREATE INDEX idx_job_seeker_mobile ON data(mobile_no);
CREATE INDEX idx_recruiter_email ON recruterdata(mail_id);
CREATE INDEX idx_recruiter_mobile ON recruterdata(mobile_no);
CREATE INDEX idx_profile_email ON forprofile(mail_id);
CREATE INDEX idx_profile_mobile ON forprofile(mobile_no);

-- Display Setup Completion Message
SELECT 'Job Portal Database Setup Completed Successfully!' AS status;
SELECT 'Tables Created: data, recruterdata, recruter, forprofile' AS tables;
SELECT 'Sample Data Inserted for Testing' AS sample_data;
SELECT 'Stored Procedures and Triggers Created' AS features;
