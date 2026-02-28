package com.fabiha.sms.config;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
        public static void initialize() {
                try (Connection conn = DatabaseConnection.getConnection();
                                Statement state = conn.createStatement()) {

                        state.execute("""
                                        CREATE TABLE IF NOT EXISTS students (
                                            id INT PRIMARY KEY AUTO_INCREMENT,
                                            roll_no INT UNIQUE,
                                            full_name VARCHAR(100),
                                            email VARCHAR(100),
                                            contact VARCHAR(100),
                                            address VARCHAR(255),
                                            dob DATE,
                                            department VARCHAR(100),
                                            semester INT,
                                            academic_year INT,
                                            admission_date DATE,
                                            status VARCHAR(20)
                                        );
                                        """);
                        state.execute("""
                                        CREATE TABLE IF NOT EXISTS instructor(
                                        id INT PRIMARY KEY AUTO_INCREMENT,
                                        full_name VARCHAR(100),
                                        email VARCHAR(100),
                                        contact VARCHAR(100),
                                        department VARCHAR(100),
                                        status VARCHAR(20)
                                        );
                                        """);
                        state.execute("""
                                        CREATE TABLE IF NOT EXISTS course(
                                        id int PRIMARY KEY AUTO_INCREMENT,
                                        course_code VARCHAR(20),
                                        course_title VARCHAR(100),
                                        credit_hours int
                                        );
                                        """);
                        state.execute("""
                                        CREATE TABLE IF NOT EXISTS course_offering(
                                        id int PRIMARY KEY AUTO_INCREMENT,
                                        course_id int NOT NULL,
                                        instructor_id INT,
                                        semester INT,
                                        academic_year INT,
                                        max_students INT,
                                        FOREIGN KEY (course_id) REFERENCES course(id),
                                        FOREIGN KEY (instructor_id) REFERENCES instructor(id)
                                        ON DELETE SET NULL
                                        );
                                        """);
                        state.execute("""
                                        CREATE TABLE IF NOT EXISTS enrollment(
                                        id int PRIMARY KEY AUTO_INCREMENT,
                                        student_id INT NOT NULL,
                                        offering_id INT NOT NULL,
                                        status VARCHAR(20),
                                        FOREIGN KEY (student_id) REFERENCES students(id),
                                        FOREIGN KEY (offering_id) REFERENCES course_offering(id)
                                        );
                                        """);
                        state.execute("""
                                        CREATE TABLE IF NOT EXISTS assessment(
                                        assessment_id INT PRIMARY KEY AUTO_INCREMENT,
                                        enrollment_id INT NOT NULL,
                                        quiz_marks DOUBLE,
                                        assignment_marks DOUBLE,
                                        mid_marks DOUBLE,
                                        final_marks DOUBLE,
                                        total_marks DOUBLE,
                                        grade VARCHAR(5),
                                        FOREIGN KEY (enrollment_id) REFERENCES enrollment(id)
                                        );
                                        """);
                        state.execute("""
                                        CREATE TABLE IF NOT EXISTS attendance(
                                        attendance_id INT PRIMARY KEY AUTO_INCREMENT,
                                        enrollment_id INT NOT NULL,
                                        date DATE,
                                        present BOOLEAN,
                                        FOREIGN KEY (enrollment_id) REFERENCES enrollment(id)
                                        );
                                        """);
                } catch (Exception e) {
                        e.printStackTrace();
                }
        }

}
