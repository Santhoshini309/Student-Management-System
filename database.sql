CREATE DATABASE IF NOT EXISTS students;
USE students;
CREATE TABLE IF NOT EXISTS student_details (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    email VARCHAR(80),
    password VARCHAR(50),
    number BIGINT,
    role VARCHAR(20)
);
