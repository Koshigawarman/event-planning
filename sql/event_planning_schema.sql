CREATE DATABASE IF NOT EXISTS event_planning;

USE event_planning;

CREATE TABLE IF NOT EXISTS staff (
    staff_id INT AUTO_INCREMENT PRIMARY KEY,
    staffName VARCHAR(255) NOT NULL,
    staffRole VARCHAR(255) NOT NULL,
    staffEmail VARCHAR(255) NOT NULL,
    staffPhone VARCHAR(20) NOT NULL
);