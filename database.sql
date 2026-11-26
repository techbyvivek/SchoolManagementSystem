-- =========================================================
-- EDUSPHERE SCHOOL MANAGEMENT SYSTEM - DATABASE SCHEMA & DATA
-- MySQL 8.x / MariaDB
-- =========================================================

CREATE DATABASE IF NOT EXISTS edusphere;
USE edusphere;

-- 1. USERS & AUTH
DROP TABLE IF EXISTS users;
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    name VARCHAR(150),
    email VARCHAR(150),
    phone VARCHAR(20),
    related_id VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. CLASSES
DROP TABLE IF EXISTS classes;
CREATE TABLE classes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    class_name VARCHAR(50) NOT NULL UNIQUE,
    grade VARCHAR(20),
    section VARCHAR(10),
    class_teacher VARCHAR(100),
    room_number VARCHAR(50),
    capacity INT DEFAULT 40,
    student_count INT DEFAULT 0,
    status VARCHAR(20) DEFAULT 'active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO classes (class_name, grade, section, class_teacher, room_number, capacity, student_count) VALUES
('10-A', '10', 'A', 'Sample Teacher One', 'Room 101', 40, 2),
('10-B', '10', 'B', 'Sample Teacher Two', 'Room 102', 40, 0),
('9-A', '9', 'A', 'Sample Teacher Three', 'Room 201', 40, 0),
('9-B', '9', 'B', 'Sample Teacher Four', 'Room 202', 40, 0);

-- 3. TEACHERS
DROP TABLE IF EXISTS teachers;
CREATE TABLE teachers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    employee_id VARCHAR(50) UNIQUE,
    date_of_birth VARCHAR(20),
    gender VARCHAR(20),
    phone VARCHAR(20),
    email VARCHAR(150),
    joining_date VARCHAR(20),
    qualification VARCHAR(100),
    experience VARCHAR(50),
    department VARCHAR(100),
    subject VARCHAR(100),
    classes VARCHAR(500),
    status VARCHAR(30) DEFAULT 'active',
    salary DOUBLE DEFAULT 45000.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO teachers (first_name, last_name, employee_id, phone, email, department, subject, classes, status, salary) VALUES
('Sample', 'Teacher One', 'T001', '0000000000', 'teacher.one@example.com', 'Mathematics', 'Mathematics', '10-A, 10-B', 'active', 52000.0),
('Sample', 'Teacher Two', 'T002', '0000000000', 'teacher.two@example.com', 'Science', 'Physics', '10-A, 9-A', 'active', 48000.0);

-- 4. STUDENTS
DROP TABLE IF EXISTS students;
CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    admission_number VARCHAR(50) UNIQUE,
    roll_number VARCHAR(50),
    class_name VARCHAR(50),
    academic_year VARCHAR(30),
    gender VARCHAR(20),
    date_of_birth VARCHAR(20),
    blood_group VARCHAR(10),
    parent_name VARCHAR(150),
    relationship VARCHAR(50),
    parent_phone VARCHAR(20),
    parent_email VARCHAR(150),
    address VARCHAR(255),
    city VARCHAR(100),
    state VARCHAR(100),
    pincode VARCHAR(20),
    attendance VARCHAR(20) DEFAULT '100%',
    performance VARCHAR(50) DEFAULT 'Good',
    status VARCHAR(30) DEFAULT 'active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO students (first_name, last_name, admission_number, roll_number, class_name, academic_year, gender, date_of_birth, blood_group, parent_name, relationship, parent_phone, parent_email, address, city, state, pincode, attendance, performance, status) VALUES
('Sample', 'Student One', 'DEMO-001', '01', '10-A', '2026-2027', 'Unspecified', NULL, NULL, 'Sample Parent One', 'Parent', '0000000000', 'parent.one@example.com', 'Example Address One', 'Example City', 'Example State', '000000', '95%', 'A+', 'active'),
('Sample', 'Student Two', 'DEMO-002', '02', '10-A', '2026-2027', 'Unspecified', NULL, NULL, 'Sample Parent Two', 'Parent', '0000000000', 'parent.two@example.com', 'Example Address Two', 'Example City', 'Example State', '000000', '92%', 'A', 'active');

-- 5. SUBJECTS
DROP TABLE IF EXISTS subjects;
CREATE TABLE subjects (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    subject_name VARCHAR(100) NOT NULL,
    subject_code VARCHAR(50) UNIQUE,
    class_name VARCHAR(50),
    teacher_name VARCHAR(100),
    type VARCHAR(50) DEFAULT 'Theory',
    total_marks INT DEFAULT 100,
    passing_marks INT DEFAULT 33,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO subjects (subject_name, subject_code, class_name, teacher_name, type, total_marks, passing_marks) VALUES
('Mathematics', 'MATH101', '10-A', 'Sample Teacher One', 'Theory', 100, 33),
('Science', 'SCI101', '10-A', 'Sample Teacher Two', 'Theory & Practical', 100, 33),
('English', 'ENG101', '10-A', 'Sample Teacher Three', 'Theory', 100, 33);

-- 6. ATTENDANCE
DROP TABLE IF EXISTS attendance;
CREATE TABLE attendance (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    date VARCHAR(20) NOT NULL,
    class_name VARCHAR(50) NOT NULL,
    student_id BIGINT,
    student_name VARCHAR(150),
    roll_number VARCHAR(50),
    status VARCHAR(30) NOT NULL,
    remarks VARCHAR(255),
    marked_by VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 7. FEES
DROP TABLE IF EXISTS fees;
CREATE TABLE fees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT,
    student_name VARCHAR(150),
    admission_number VARCHAR(50),
    class_name VARCHAR(50),
    fee_type VARCHAR(100),
    total_amount DOUBLE,
    paid_amount DOUBLE DEFAULT 0.0,
    balance DOUBLE,
    due_date VARCHAR(20),
    status VARCHAR(30) DEFAULT 'Pending',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 8. FEE PAYMENTS
DROP TABLE IF EXISTS fee_payments;
CREATE TABLE fee_payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    receipt_number VARCHAR(100) UNIQUE NOT NULL,
    student_id BIGINT,
    student_name VARCHAR(150),
    class_name VARCHAR(50),
    fee_type VARCHAR(100),
    amount_paid DOUBLE,
    payment_mode VARCHAR(50),
    payment_date VARCHAR(20),
    status VARCHAR(30) DEFAULT 'Paid',
    transaction_id VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 9. HOMEWORK
DROP TABLE IF EXISTS homework;
CREATE TABLE homework (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    subject VARCHAR(100),
    class_name VARCHAR(50),
    teacher_name VARCHAR(100),
    assigned_date VARCHAR(20),
    due_date VARCHAR(20),
    status VARCHAR(30) DEFAULT 'Active',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 10. EXAM RESULTS
DROP TABLE IF EXISTS exam_results;
CREATE TABLE exam_results (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    exam_name VARCHAR(100) NOT NULL,
    student_id BIGINT,
    student_name VARCHAR(150),
    roll_number VARCHAR(50),
    class_name VARCHAR(50),
    academic_year VARCHAR(30),
    subject VARCHAR(100),
    marks_obtained DOUBLE,
    max_marks DOUBLE,
    percentage DOUBLE,
    grade VARCHAR(10),
    status VARCHAR(30) DEFAULT 'Passed',
    remarks VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 11. NOTICES
DROP TABLE IF EXISTS notices;
CREATE TABLE notices (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    category VARCHAR(50) DEFAULT 'General',
    target_audience VARCHAR(50) DEFAULT 'All',
    publish_date VARCHAR(20),
    expiry_date VARCHAR(20),
    posted_by VARCHAR(100) DEFAULT 'Admin',
    status VARCHAR(30) DEFAULT 'Published',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO notices (title, content, category, target_audience, publish_date, expiry_date, posted_by, status) VALUES
('Annual Sports Day 2026', 'Annual sports day will be held on December 15th. Sign up with your PE teacher.', 'Event', 'All', '2026-11-20', '2026-12-16', 'Principal', 'Published'),
('Mid-Term Examination Schedule', 'Exams begin next Monday. Check your subject syllabus and room allotment.', 'Academic', 'Students', '2026-11-18', '2026-12-05', 'Admin', 'Published');

-- 12. LIBRARY BOOKS
DROP TABLE IF EXISTS books;
CREATE TABLE books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(150),
    isbn VARCHAR(50) UNIQUE,
    category VARCHAR(100),
    edition VARCHAR(50),
    copies_total INT DEFAULT 5,
    copies_available INT DEFAULT 5,
    shelf_location VARCHAR(50),
    status VARCHAR(30) DEFAULT 'Available',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO books (title, author, isbn, category, edition, copies_total, copies_available, shelf_location, status) VALUES
('Concepts of Modern Physics', 'Arthur Beiser', '978-0070151550', 'Science', '6th', 10, 8, 'Shelf B-2', 'Available'),
('Higher Algebra', 'Hall & Knight', '978-8187421124', 'Mathematics', '4th', 8, 7, 'Shelf A-1', 'Available'),
('Introduction to Algorithms', 'CLRS', '978-0262033848', 'Computer Science', '3rd', 5, 4, 'Shelf C-4', 'Available');

-- 13. BOOK ISSUES & FINES
DROP TABLE IF EXISTS book_issues;
CREATE TABLE book_issues (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_id BIGINT,
    book_title VARCHAR(255),
    isbn VARCHAR(50),
    borrower_type VARCHAR(30),
    borrower_id VARCHAR(50),
    borrower_name VARCHAR(150),
    issue_date VARCHAR(20),
    due_date VARCHAR(20),
    return_date VARCHAR(20),
    status VARCHAR(30) DEFAULT 'Issued',
    fine_amount DOUBLE DEFAULT 0.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

DROP TABLE IF EXISTS book_fines;
CREATE TABLE book_fines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    issue_id BIGINT,
    borrower_id VARCHAR(50),
    borrower_name VARCHAR(150),
    amount DOUBLE,
    reason VARCHAR(255),
    status VARCHAR(30) DEFAULT 'Unpaid',
    paid_date VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 14. TIMETABLE
DROP TABLE IF EXISTS timetable;
CREATE TABLE timetable (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    class_name VARCHAR(50) NOT NULL,
    day_of_week VARCHAR(20) NOT NULL,
    period_number INT,
    start_time VARCHAR(20),
    end_time VARCHAR(20),
    subject VARCHAR(100),
    teacher_name VARCHAR(100),
    room_number VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 15. SALARIES
DROP TABLE IF EXISTS salaries;
CREATE TABLE salaries (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    teacher_id BIGINT,
    teacher_name VARCHAR(150),
    employee_id VARCHAR(50),
    month VARCHAR(20),
    year INT DEFAULT 2026,
    basic_salary DOUBLE,
    allowances DOUBLE DEFAULT 0.0,
    deductions DOUBLE DEFAULT 0.0,
    net_salary DOUBLE,
    payment_date VARCHAR(20),
    payment_mode VARCHAR(50) DEFAULT 'Bank Transfer',
    status VARCHAR(30) DEFAULT 'Paid',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 16. SCHOOL SETTINGS
DROP TABLE IF EXISTS school_settings;
CREATE TABLE school_settings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    school_name VARCHAR(255) DEFAULT 'EduSphere International School',
    school_code VARCHAR(50) DEFAULT 'EDS-2026',
    email VARCHAR(150) DEFAULT 'contact@example.com',
    phone VARCHAR(50) DEFAULT '0000000000',
    address VARCHAR(255) DEFAULT 'Example Address',
    city VARCHAR(100) DEFAULT 'Example City',
    state VARCHAR(100) DEFAULT 'Example State',
    pincode VARCHAR(20) DEFAULT '000000',
    website VARCHAR(150) DEFAULT 'https://example.com',
    academic_year VARCHAR(50) DEFAULT '2026-2027',
    currency VARCHAR(10) DEFAULT '₹',
    principal_name VARCHAR(100) DEFAULT 'Sample Principal',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO school_settings (school_name) VALUES ('EduSphere International School');
