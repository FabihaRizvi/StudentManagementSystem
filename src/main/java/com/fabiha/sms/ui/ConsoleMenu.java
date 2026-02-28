package com.fabiha.sms.ui;

import com.fabiha.sms.model.*;
import com.fabiha.sms.service.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final StudentService studentService;
    private final InstructorService instructorService;
    private final Scanner scan = new Scanner(System.in);
    private final CourseService courseService;
    private final AssessmentService assessmentService;
    private final EnrollmentService enrollmentService;
    private final CourseOfferingService offeringService;
    private final AttendanceService attendanceService;

    public ConsoleMenu(StudentService studentService,
            InstructorService instructorService,
            CourseService courseService,
            AssessmentService assessmentService,
            EnrollmentService enrollmentService,
            CourseOfferingService offeringService,
            AttendanceService attendanceService) {
        this.studentService = studentService;
        this.instructorService = instructorService;
        this.courseService = courseService;
        this.assessmentService = assessmentService;
        this.enrollmentService = enrollmentService;
        this.offeringService = offeringService;
        this.attendanceService = attendanceService;
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("===== Student Management System =====");
            System.out.println("Select your Role:");
            System.out.println("1. Admin");
            System.out.println("2. Instructor");
            System.out.println("3. Student");
            System.out.println("4. Exit");

            int choice = scan.nextInt();

            if (choice == 4) {
                System.out.println("Application closed");
                System.exit(0);
            }
            Role role = Role.selection(choice);
            launchMenu(role);
        }
    }

    private void launchMenu(Role role) {
        switch (role) {
            case ADMIN -> {
                showAdminMenu();
                break;
            }
            case INSTRUCTOR -> {
                showInstructorMenu();
                break;
            }
            case STUDENT -> {
                showStudentPortal();
                break;
            }
        }
    }

    public void showAdminMenu() {
        boolean running = true;
        while (running) {
            System.out.println("===== ADMIN PANEL =====");
            System.out.println("1. Manage Students");
            System.out.println("2. Manage Instructors");
            System.out.println("3. Manage Courses");
            System.out.println("4. Back");

            int choice;
            try {
                choice = scan.nextInt();
                scan.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scan.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    showStudentManagement();
                    break;
                case 2:
                    showInstructorManagement();
                    break;
                case 3:
                    showCourseManagement();
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    private void showStudentManagement() {
        boolean adminRunning = true;
        while (adminRunning) {
            System.out.println("===== Admin Panel Student Management=====");
            System.out.println("1. View all students");
            System.out.println("2. View student by id");
            System.out.println("3. Add student");
            System.out.println("4. Update student");
            System.out.println("5. Delete student");
            System.out.println("6. View student enrollments & academic record");
            System.out.println("7. Enroll Student in Course");
            System.out.println("8. Back");

            int choice;
            try {
                choice = scan.nextInt();
                scan.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scan.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    studentService.getAllStudents().forEach(System.out::println);
                    break;
                case 2:
                    viewStudentById(Role.ADMIN);
                    break;
                case 3:
                    addStudent();
                    break;
                case 4:
                    update();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    viewAcademicRecordAdmin();
                    break;
                case 7:
                    enrollStudentAdmin();
                    break;
                case 8:
                    adminRunning = false;
                    break;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private void viewAcademicRecordAdmin() {
        System.out.print("Enter student Id: ");
        int id;
        try {
            id = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a numeric ID.");
            scan.nextLine();
            return;
        }

        Student s = studentService.getStudentById(id);
        if (s == null) {
            System.out.println("Student not found");
            return;
        }

        System.out.println("===== Academic Record for " + s.getFullName() + " =====");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentByStudent(id);
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
        } else {
            for (Enrollment e : enrollments) {
                CourseOffering offering = offeringService.getOfferingId(e.getOfferingId());
                if (offering == null)
                    continue;
                Assessment assessment = assessmentService.getAssessment(e.getEnrollmentId());
                double attPercent = attendanceService.calculateAttendancePercentage(e.getEnrollmentId());
                System.out.println("Course: " + offering.getCourse().getCourseTitle() + " ("
                        + offering.getCourse().getCourseCode() + ")");
                System.out.println("   Record ID: " + e.getEnrollmentId());
                System.out.println("   Status: " + e.getStatus());

                if (assessment != null) {
                    System.out.printf("   Marks: Quiz=%.1f, Assign=%.1f, Mid=%.1f, Final=%.1f | Total=%.1f\n",
                            assessment.getQuizMarks(), assessment.getAssignmentMarks(),
                            assessment.getMidMarks(), assessment.getFinalMarks(), assessment.getTotalMarks());
                    System.out.println("   Grade: " + assessment.getGrade());
                } else {
                    System.out.println("   Grade: Not Evaluated");
                }
                System.out.printf("   Attendance: %.2f%%\n", attPercent);
                System.out.println("-------------------------------------------");
            }
        }
    }

    private void showInstructorManagement() {
        boolean adminRunning = true;
        while (adminRunning) {
            System.out.println("===== Admin Panel Instructor Management =====");
            System.out.println("1. View all instructors");
            System.out.println("2. View instructor by id");
            System.out.println("3. Add instructor");
            System.out.println("4. Update instructor");
            System.out.println("5. Delete instructor");
            System.out.println("6. Back");

            int choice;
            try {
                choice = scan.nextInt();
                scan.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scan.nextLine();
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        instructorService.getAllInstructors().forEach(System.out::println);
                        break;
                    case 2:
                        System.out.print("Enter instructor id: ");
                        int id;
                        try {
                            id = scan.nextInt();
                            scan.nextLine();
                        } catch (Exception e) {
                            System.out.println("Invalid input!");
                            scan.nextLine();
                            break;
                        }
                        System.out.println(instructorService.getInstructor(id));
                        break;
                    case 3:
                        addInstructor();
                        break;
                    case 4:
                        updateInstructor();
                        break;
                    case 5:
                        System.out.print("Enter instructor's id to delete: ");
                        int id1;
                        try {
                            id1 = scan.nextInt();
                            scan.nextLine();
                        } catch (Exception e) {
                            System.out.println("Invalid input!");
                            scan.nextLine();
                            break;
                        }
                        instructorService.deleteInstructor(id1);
                        System.out.println("Instructor deleted successfully!");
                        break;
                    case 6:
                        adminRunning = false;
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (Exception e) {
                System.out.println("Error " + e.getMessage());
            }
        }
    }

    private void showCourseManagement() {
        boolean running = true;
        while (running) {
            System.out.println("===== Admin Panel Course Management=====");
            System.out.println("1. View all courses");
            System.out.println("2. Add courses");
            System.out.println("3. Update courses");
            System.out.println("4. Delete course");
            System.out.println("5. Create Course Offering (Assign Instructor to Course)");
            System.out.println("6. Back");

            int choice;
            try {
                choice = scan.nextInt();
                scan.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input!");
                scan.nextLine();
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        courseService.getAllCourses().forEach(System.out::println);
                        break;
                    case 2:
                        addCourse();
                        break;
                    case 3:
                        updateCourse();
                        break;
                    case 4:
                        System.out.print("Enter course id to delete: ");
                        int deletedId;
                        try {
                            deletedId = scan.nextInt();
                            scan.nextLine();
                        } catch (Exception e) {
                            System.out.println("Invalid input!");
                            scan.nextLine();
                            break;
                        }
                        try {
                            courseService.deleteCourse(deletedId);
                            System.out.println("Course deleted successfully!");
                        } catch (Exception e) {
                            if (e.getMessage().contains("ConstraintViolation")
                                    || e.getMessage().contains("Referential integrity")) {
                                System.out.println(
                                        "Cannot delete course: It is currently being offered in one or more semesters.");
                            } else {
                                System.out.println("Error deleting course: " + e.getMessage());
                            }
                        }
                        break;
                    case 5:
                        createCourseOffering();
                        break;
                    case 6:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addCourse() {
        System.out.println("Enter Course code: ");
        String courseCode = scan.nextLine();
        System.out.println("Enter Course Title: ");
        String courseTitle = scan.nextLine();
        System.out.print("Enter credit hours: ");
        int creditHours;
        try {
            creditHours = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid credit hours! Using 0.");
            scan.nextLine();
            creditHours = 0;
        }

        Course course = new Course(0, courseCode, courseTitle, creditHours);
        courseService.addCourse(course);
        System.out.println("Course added Successfully!");
    }

    private void updateCourse() {
        System.out.print("Enter course id: ");
        int id;
        try {
            id = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid ID form!");
            scan.nextLine();
            return;
        }

        Course exist = courseService.getCourseById(id);
        if (exist == null) {
            System.out.println("Course not found!");
            return;
        }

        System.out.println("Enter Course code: ");
        String courseCode = scan.nextLine();
        System.out.println("Enter Course Title: ");
        String courseTitle = scan.nextLine();
        System.out.print("Enter credit hours: ");
        int creditHours;
        try {
            creditHours = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            scan.nextLine();
            creditHours = exist.getCreditHours();
        }

        Course course = new Course(id, courseCode, courseTitle, creditHours);
        courseService.updateCourse(course);
        System.out.println("Course updated Successfully!");
    }

    private void addInstructor() {
        String name;
        while (true) {
            System.out.println("Enter full name: ");
            name = scan.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty!");
            } else if (name.matches(".*\\d.*")) {
                System.out.println("Name cannot contain numbers! Please enter a valid name.");
            } else {
                break;
            }
        }

        System.out.println("Enter email address: ");
        String email = scan.nextLine();

        System.out.println("Enter phone number: ");
        String contact = scan.nextLine();

        System.out.println("Enter department: ");
        String department = scan.nextLine();

        System.out.println("Enter status: ");
        String status = scan.nextLine();

        Instructor instructor = new Instructor(0, name, email, contact, department, status);
        instructorService.addInstructor(instructor);
    }

    private void updateInstructor() {
        System.out.println("Enter Id of an instructor: ");
        int id = scan.nextInt();
        scan.nextLine();

        Instructor instructor = instructorService.getInstructor(id);

        System.out.println("Enter department to change instructor's department: ");
        instructor.setDepartment(scan.nextLine());

        System.out.println("Enter status to change instructor's status: ");
        instructor.setStatus(scan.nextLine());

        instructorService.updateInstructor(instructor);
    }

    private void addStudent() {
        int roll_no;
        while (true) {
            System.out.print("Enter roll number: ");
            try {
                roll_no = scan.nextInt();
                scan.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Invalid roll number! Please enter a number.");
                scan.nextLine();
            }
        }

        String name;
        while (true) {
            System.out.print("Enter full name: ");
            name = scan.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty!");
            } else if (name.matches(".*\\d.*")) {
                System.out.println("Please enter a valid name.");
            } else {
                break;
            }
        }

        System.out.print("Enter email address: ");
        String email = scan.nextLine();
        System.out.print("Enter phone number: ");
        String contact = scan.nextLine();

        System.out.println("Enter your complete address:");
        System.out.print("   Enter street: ");
        String street = scan.nextLine();
        System.out.print("   Enter city: ");
        String city = scan.nextLine();
        System.out.print("   Enter country: ");
        String country = scan.nextLine();

        Address address = new Address(street, city, country);

        LocalDate dob = null;
        while (dob == null) {
            try {
                System.out.print("Enter student's date of birth (yyyy-mm-dd): ");
                String input = scan.nextLine();
                dob = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid format! Please use yyyy-mm-dd (e.g., 2002-10-07)");
            }
        }

        System.out.print("Enter department: ");
        String department = scan.nextLine();

        int semester;
        while (true) {
            System.out.print("Enter semester (number): ");
            try {
                semester = scan.nextInt();
                scan.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input!");
                scan.nextLine();
            }
        }

        int academic_year;
        while (true) {
            System.out.print("Enter Academic year (number): ");
            try {
                academic_year = scan.nextInt();
                scan.nextLine();
                break;
            } catch (Exception e) {
                System.out.println("Invalid input!");
                scan.nextLine();
            }
        }

        LocalDate admission_date = null;
        while (admission_date == null) {
            try {
                System.out.print("Enter admission date (yyyy-mm-dd): ");
                String input = scan.nextLine();
                admission_date = LocalDate.parse(input);
            } catch (Exception e) {
                System.out.println("Invalid format! Please use yyyy-mm-dd (e.g., 2025-07-17)");
            }
        }

        Student std = new Student(
                0,
                roll_no,
                name,
                email,
                contact,
                address,
                dob,
                department,
                semester,
                academic_year,
                admission_date,
                StudentStatus.ACTIVE);
        boolean added = studentService.addStudent(std);
        if (added)
            System.out.println("Student added successfully");
        else
            System.out.println("ID or Roll number already exists");
    }

    private void update() {
        System.out.print("Enter student Id to update: ");
        int id;
        try {
            id = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid ID!");
            scan.nextLine();
            return;
        }

        Student student = studentService.getStudentById(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        if (student.getStatus() == StudentStatus.GRADUATED) {
            System.out.println("Graduated student's information cannot be changed!");
            return;
        }

        System.out.print("Enter new department: ");
        student.setDepartment(scan.nextLine());

        System.out.print("Enter new semester: ");
        try {
            student.setSemester(scan.nextInt());
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            scan.nextLine();
        }

        System.out.print("Enter new Academic year: ");
        try {
            student.setAcademicYear(scan.nextInt());
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            scan.nextLine();
        }

        boolean changed = studentService.updateStudent(student);
        if (!changed) {
            System.out.println("Update failed!");
            return;
        } else {
            System.out.println("Basic info updated Successfully");
        }

        System.out.print("Do you want to change status also? (y/n): ");
        String choice = scan.nextLine();
        if (choice.equalsIgnoreCase("y")) {
            StudentStatus[] statuses = StudentStatus.values();
            for (int i = 0; i < statuses.length; i++) {
                System.out.println((i + 1) + "." + statuses[i]);
            }
            System.out.print("Select status: ");
            int statusChoice;
            try {
                statusChoice = scan.nextInt();
                scan.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid selection!");
                scan.nextLine();
                return;
            }
            if (statusChoice < 1 || statusChoice > statuses.length) {
                System.out.println("Invalid selection. Basic info was updated Successfully");
                return;
            }
            boolean updated = studentService.changeStudentStatus(id, statuses[statusChoice - 1]);
            if (updated) {
                System.out.println("Student status updated successfully");
            } else {
                System.out.println("Student status failed to update");
            }
        }
    }

    private void deleteStudent() {
        System.out.println("Enter student Id:");
        int id = scan.nextInt();
        boolean deleted = studentService.deletedById(id);
        if (deleted) {
            System.out.println("Student deleted successfully");
        } else {
            System.out.println("Student not found!");
        }
    }

    private void viewStudentById(Role userRole) {
        System.out.println("Enter student id: ");
        int studentId = scan.nextInt();
        scan.nextLine();
        Student student = studentService.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found");
            return;
        }
        if (userRole == Role.ADMIN) {
            System.out.println(student);
        } else {
            printStudentDetails(student);
        }
    }

    private void printStudentDetails(Student s) {
        System.out.println("===== Student Details =====");
        System.out.println("ID: " + s.getStdId());
        System.out.println("Roll No: " + s.getRollNo());
        System.out.println("Name: " + s.getFullName());
        System.out.println("Email: " + s.getEmail());
        System.out.println("Contact: " + s.getContact());
        System.out.println("Department: " + s.getDepartment());
        System.out.println("Semester: " + s.getSemester());
        System.out.println("Academic Year: " + s.getAcademicYear());
        System.out.println("Status: " + s.getStatus());
    }

    public void showStudentPortal() {
        System.out.println("===== Student Portal =====");
        System.out.print("Enter your Student Id: ");
        int id;
        try {
            id = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid ID!");
            scan.nextLine();
            return;
        }
        Student student = studentService.getStudentById(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\n===== YOUR PROFILE =====");
        printStudentDetails(student);

        System.out.println("\n===== ENROLLED COURSES & GRADES =====");
        List<Enrollment> enrollments = enrollmentService.getEnrollmentByStudent(id);
        if (enrollments.isEmpty()) {
            System.out.println("You are not enrolled in any courses.");
        } else {
            System.out.printf("%-10s %-10s %-25s %-12s %-8s %-12s %-10s\n",
                    "Rec. ID", "Off. ID", "Course Title", "Status", "Total", "Grade", "Attendance");
            System.out.println(
                    "--------------------------------------------------------------------------------------------------");
            for (Enrollment e : enrollments) {
                CourseOffering offering = offeringService.getOfferingId(e.getOfferingId());
                if (offering == null)
                    continue;
                Assessment assessment = assessmentService.getAssessment(e.getEnrollmentId());
                String grade = (assessment != null) ? assessment.getGrade() : "N/A";
                String total = (assessment != null) ? String.format("%.1f", assessment.getTotalMarks()) : "N/A";
                double attPercent = attendanceService.calculateAttendancePercentage(e.getEnrollmentId());
                System.out.printf("%-10d %-10d %-25s %-12s %-8s %-12s %.2f%%\n",
                        e.getEnrollmentId(),
                        e.getOfferingId(),
                        offering.getCourse().getCourseTitle(),
                        e.getStatus(),
                        total,
                        grade,
                        attPercent);
            }
        }

        System.out.println("\n1. Enroll in a Course");
        System.out.println("2. Drop a Course");
        System.out.println("3. Back");
        System.out.print("Select an option: ");
        int choice;
        try {
            choice = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            scan.nextLine();
            return;
        }

        switch (choice) {
            case 1:
                enrollStudentPortal(id);
                break;
            case 2:
                dropCoursePortal(id);
                break;
            case 3:
                return;
            default:
                System.out.println("Invalid option");
        }
    }

    public void showInstructorMenu() {
        System.out.println("===== Instructor Panel =====");
        System.out.print("Enter your instructor id: ");
        int id;
        try {
            id = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid ID!");
            scan.nextLine();
            return;
        }

        try {
            Instructor instructor = instructorService.getInstructor(id);
            if (instructor == null) {
                System.out.println("Instructor not found!");
                return;
            }
            System.out.println("Welcome, " + instructor.getFullName());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("===== Instructor Panel =====");
            System.out.println("1. View all students");
            System.out.println("2. View student by id");
            System.out.println("3. Assigning marks to students");
            System.out.println("4. Mark Attendance");
            System.out.println("5. View assigned marks");
            System.out.println("6. View attendance summary");
            System.out.println("7. Mark Course as Completed");
            System.out.println("8. Back");

            int choice;
            try {
                choice = scan.nextInt();
                scan.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input!");
                scan.nextLine();
                continue;
            }
            switch (choice) {
                case 1:
                    List<CourseOffering> instructorOfferings = offeringService.getInstructorCourses(id);
                    if (instructorOfferings.isEmpty()) {
                        System.out.println("You have no assigned courses.");
                    } else {
                        System.out.println("===== STUDENTS IN YOUR COURSES =====");
                        for (CourseOffering offering : instructorOfferings) {
                            System.out.println("\nCourse: " + offering.getCourse().getCourseTitle() + " (Offering ID: "
                                    + offering.getOfferingId() + ")");
                            List<Enrollment> enrollments = enrollmentService
                                    .getStudentsInOffering(offering.getOfferingId());
                            if (enrollments.isEmpty()) {
                                System.out.println("   No students enrolled.");
                            } else {
                                for (Enrollment e : enrollments) {
                                    Student s = studentService.getStudentById(e.getStdId());
                                    if (s != null) {
                                        double att = attendanceService
                                                .calculateAttendancePercentage(e.getEnrollmentId());
                                        System.out.printf(
                                                "   - Record ID: %-3d | Roll No: %-5d | Name: %-20s | Attendance: %.2f%%\n",
                                                e.getEnrollmentId(), s.getRollNo(), s.getFullName(), att);
                                    }
                                }

                            }
                        }
                    }
                    break;

                case 2:
                    viewStudentById(Role.INSTRUCTOR);
                    break;
                case 3:
                    List<CourseOffering> checkOfferingsMarks = offeringService.getInstructorCourses(id);
                    if (checkOfferingsMarks.isEmpty()) {
                        System.out.println("No courses are assigned to you, you cannot assign marks.");
                        break;
                    }
                    System.out.print("Enter enrollment id: ");
                    int enrollmentId;
                    double quiz, assignment, mid, finalMarks;
                    try {
                        enrollmentId = scan.nextInt();
                        System.out.print("Enter quiz marks: ");
                        quiz = scan.nextDouble();
                        System.out.print("Enter assignment marks: ");
                        assignment = scan.nextDouble();
                        System.out.print("Enter mid marks: ");
                        mid = scan.nextDouble();
                        System.out.print("Enter final marks: ");
                        finalMarks = scan.nextDouble();
                        scan.nextLine();
                    } catch (Exception e) {
                        System.out.println("Invalid marks input!");
                        scan.nextLine();
                        break;
                    }

                    Assessment assessment = new Assessment(0, enrollmentId, quiz, assignment, mid, finalMarks);
                    assessmentService.addAssessment(assessment);
                    System.out.println("Marks saved successfully");
                    break;

                case 4:
                    List<CourseOffering> checkOfferingsAtt = offeringService.getInstructorCourses(id);
                    if (checkOfferingsAtt.isEmpty()) {
                        System.out.println("No courses are assigned to you, you cannot mark attendance.");
                        break;
                    }
                    System.out.print("Enter enrollment id: ");
                    int enrollId;
                    try {
                        enrollId = scan.nextInt();
                        scan.nextLine();
                    } catch (Exception e) {
                        System.out.println("Invalid input!");
                        scan.nextLine();
                        break;
                    }
                    System.out.print("Is student present? (y/n): ");
                    String presentInput = scan.nextLine();
                    boolean present = presentInput.equalsIgnoreCase("y");
                    Attendance at = new Attendance(0, enrollId, LocalDate.now(), present);
                    try {
                        attendanceService.markAttendance(at);
                        System.out.println("Attendance marked successfully!");
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 5:
                    viewMarks(id);
                    break;
                case 6:
                    viewAttendance(id);
                    break;
                case 7:
                    completeCourseInstructor();
                    break;

                case 8:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    private void viewMarks(int instructorId) {
        List<CourseOffering> offerings = offeringService.getInstructorCourses(instructorId);
        if (offerings.isEmpty()) {
            System.out.println("No assigned courses.");
            return;
        }
        System.out.println("Select Offering ID to view marks:");
        offerings.forEach(
                o -> System.out.println("ID: " + o.getOfferingId() + " | Course: " + o.getCourse().getCourseTitle()));

        int offId;
        try {
            offId = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid ID!");
            scan.nextLine();
            return;
        }

        List<Enrollment> enrollments = enrollmentService.getStudentsInOffering(offId);
        if (enrollments.isEmpty()) {
            System.out.println("No students enrolled.");
            return;
        }
        System.out.printf("%-10s %-20s %-8s %-10s %-8s %-8s %-8s %-5s\n", "Roll No", "Name", "Quiz", "Assign.", "Mid",
                "Final", "Total", "Grade");
        System.out
                .println("------------------------------------------------------------------------------------------");
        for (Enrollment e : enrollments) {
            Student s = studentService.getStudentById(e.getStdId());
            Assessment a = assessmentService.getAssessment(e.getEnrollmentId());
            if (s != null && a != null) {
                System.out.printf("%-10d %-20s %-8.1f %-10.1f %-8.1f %-8.1f %-8.1f %-5s\n",
                        s.getRollNo(), s.getFullName(), a.getQuizMarks(), a.getAssignmentMarks(),
                        a.getMidMarks(), a.getFinalMarks(), a.getTotalMarks(), a.getGrade());
            } else if (s != null) {
                System.out.printf("%-10d %-20s %s\n", s.getRollNo(), s.getFullName(), "No marks assigned yet.");
            }
        }
    }

    private void viewAttendance(int instructorId) {
        List<CourseOffering> offerings = offeringService.getInstructorCourses(instructorId);
        if (offerings.isEmpty()) {
            System.out.println("No assigned courses.");
            return;
        }
        System.out.println("Select Offering ID to view attendance:");
        offerings.forEach(
                o -> System.out.println("ID: " + o.getOfferingId() + " | Course: " + o.getCourse().getCourseTitle()));

        int offId;
        try {
            offId = scan.nextInt();
            scan.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid ID!");
            scan.nextLine();
            return;
        }

        List<Enrollment> enrollments = enrollmentService.getStudentsInOffering(offId);
        if (enrollments.isEmpty()) {
            System.out.println("No students enrolled.");
            return;
        }
        System.out.println("===== Attendance Records =====");
        for (Enrollment e : enrollments) {
            Student s = studentService.getStudentById(e.getStdId());
            if (s != null) {
                double att = attendanceService.calculateAttendancePercentage(e.getEnrollmentId());
                System.out.printf("Roll No: %-10d | Name: %-20s | Attendance: %.2f%%\n", s.getRollNo(), s.getFullName(),
                        att);
            }
        }
    }

    private void enrollStudentPortal(int studentId) {
        System.out.println("\n===== Available Course Offerings =====");
        List<CourseOffering> offerings = offeringService.getAllOfferings();
        if (offerings.isEmpty()) {
            System.out.println("No offerings available at the moment.");
            return;
        }
        System.out.printf("%-10s %-25s %-15s %-12s\n", "Off. ID", "Course Title", "Instructor", "Sem/Year");
        for (CourseOffering o : offerings) {
            System.out.printf("%-10d %-25s %-15s %d/%d\n",
                    o.getOfferingId(),
                    o.getCourse().getCourseTitle(),
                    (o.getInstructor() != null ? o.getInstructor().getFullName() : "N/A"),
                    o.getSemester(), o.getYear());
        }

        System.out.print("\nEnter Course Offering ID you wish to enroll in: ");

        int offId = scan.nextInt();
        scan.nextLine();
        try {
            enrollmentService.enrollStudent(new Enrollment(0, studentId, offId));
            System.out.println("Successfully enrolled!");
        } catch (Exception e) {
            System.out.println("Enrollment failed: " + e.getMessage());
        }
    }

    private void dropCoursePortal(int studentId) {
        System.out.print("Enter the Record ID (Rec. ID) of the course to drop: ");
        int enrollId = scan.nextInt();
        scan.nextLine();
        try {
            enrollmentService.dropCourse(enrollId, studentId);
            System.out.println("Course dropped successfully.");
        } catch (Exception e) {
            System.out.println("Failed to drop course: " + e.getMessage());
        }
    }

    private void completeCourseInstructor() {
        System.out.print("Enter the Record ID (Enrollment ID) to mark as completed: ");
        int enrollId = scan.nextInt();
        scan.nextLine();
        try {
            enrollmentService.completeCourse(enrollId);
            System.out.println("Course marked as completed successfully.");
        } catch (Exception e) {
            System.out.println("Operation failed: " + e.getMessage());
        }
    }

    private void enrollStudentAdmin() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = scan.nextInt();
            System.out.print("Enter Course Offering ID: ");
            int offeringId = scan.nextInt();
            scan.nextLine();

            Enrollment enrollment = new Enrollment(0, studentId, offeringId);
            enrollmentService.enrollStudent(enrollment);
            System.out.println("Student enrolled successfully!");
        } catch (Exception e) {
            System.out.println("Enrollment Failed: " + e.getMessage());
        }
    }

    private void createCourseOffering() {
        try {
            System.out.print("Enter Course ID: ");
            int courseId = scan.nextInt();
            System.out.print("Enter Instructor ID: ");
            int instructorId = scan.nextInt();
            System.out.print("Enter Semester (1-8): ");
            int semester = scan.nextInt();
            System.out.print("Enter Academic Year: ");
            int year = scan.nextInt();
            System.out.print("Enter Max students capacity: ");
            int maxStudents = scan.nextInt();
            scan.nextLine();

            Course course = courseService.getCourseById(courseId);
            if (course == null) {
                System.out.println("Course not found!");
                return;
            }
            Instructor instructor = instructorService.getInstructor(instructorId);

            CourseOffering offering = new CourseOffering(0, course, semester, year, instructor, maxStudents);
            offeringService.createOffering(offering);
            System.out.println("Course Offering created and instructor assigned successfully!");
        } catch (Exception e) {
            System.out.println("Failed to create offering: " + e.getMessage());
        }
    }
}
