# Student Management System 

A professional, role based console application built with Java and H2 Database for efficient student and academic management.

## Project Overview

The Student Management System is designed to streamline the academic process by connecting Students, Instructors, and Courses through a central **Enrollment** hub. The system follows a clean multi-tier architecture (UI -> Service -> Repository -> Database) to ensure scalability and maintainability.

## Project Flow & Architecture

1.  **Central Hub (Enrollment)**: The entire project revolves around the `Enrollment` entity. Every attendance record and assessment mark is linked to a specific `EnrollmentID`.
2.  **Logic Flow**:
    *   **Admin** sets up the infrastructure (Students, Instructors, Courses).
    *   **Admin** creates a **Course Offering** (binding a Course to an Instructor for a specific semester).
    *   **Students** enroll in these Offerings.
    *   **Instructors** manage their assigned Offerings by marking attendance and grading students.
3.  **Data Integrity**: Dropping a course or marking it completed updates the Enrollment status but preserves the data, ensuring a professional academic record.

## Tech Stack

*   **Language**: Java (JDK 17+)
*   **Database**: H2 (Embedded File-based)
*   **Build Tool**: Gradle
*   **Architecture**: Service Oriented with Repository Pattern.

---

## Roles & Detailed Features

The system provides three distinct roles, each with a specific menu and set of features.

### 1. Admin Panel
The Admin has full control over the system's data and infrastructure.

**Menu Options:**
1.  **Manage Students**:
    *   View all registered students.
    *   Search student by ID.
    *   Add new students (with Roll No validation).
    *   Update student details/status.
    *   Delete student records.
    *   **View Academic Record**: See a student's complete history across all enrollments.
    *   **Enroll Student**: Manually enroll a student into a course offering.
2.  **Manage Instructors**:
    *   Add/Update/Delete instructor profiles.
    *   Assign status (Active/InActive).
3.  **Manage Courses**:
    *   Create new courses.
    *   **Create Course Offering**: Assign an instructor to a course for a specific semester/year and set maximum capacity.

### 2. Instructor Panel
Instructors manage the students enrolled in the courses assigned to them by the Admin.

**Menu Options:**
1.  **View all students**: See a list of all students enrolled in their assigned course offerings.
2.  **View student by id**: Search for a specific student's basic details.
3.  **Assigning marks**: Post marks for Quizzes, Assignments, Mids, and Finals for a specific enrollment.
4.  **Mark Attendance**: Daily attendance marking for enrolled students.
5.  **View assigned marks**: Comprehensive table view of all student marks and automatically generated grades.
6.  **View attendance summary**: See attendance percentages for all students in a course.
7.  **Mark Course as Completed**: Finalize a course offering once the semester is over.

### 3. Student Portal
Students use this portal to manage their own academic journey.

**Menu Options:**
1.  **View Profile**: See personal details, current semester, and academic year.
2.  **Enrolled Courses & Grades**: A table view showing:
    *   **Rec. ID** (Enrollment ID): Used for operations like dropping a course.
    *   **Off. ID**: The specific course offering ID.
    *   Course Title, Status (Enrolled/Completed/Dropped).
    *   Calculated Total Marks, Grade, and Attendance Percentage.
3.  **Enroll in a Course**: Browse all available course offerings and self enroll (Limited to 5 active courses).
4.  **Drop a Course**: Safely drop an active enrollment using the **Rec. ID**.

---

##  How to Setup & Run

1.  **Clone the Repository**:
    ```bash
    git clone https://gitlab.com/interns-at-centegy/studentmanagementsystem_fabiharizvi.git
    ```
2.  **Database Tracking**:
    - The database is file-based (`smsdb.mv.db`). The system will automatically initialize it on the first run using `DatabaseInitializer.java`.
3.  **Execution**:
    - Run via Gradle: `./gradlew run`
    - Or run `StudentManagementSystem.java` directly from your IDE.

---
