package com.fabiha.sms.main;

import com.fabiha.sms.config.DatabaseInitializer;
import com.fabiha.sms.config.DatabaseConnection;
import com.fabiha.sms.repository.db.*;
import com.fabiha.sms.repository.interfaces.*;
import com.fabiha.sms.service.*;
import com.fabiha.sms.ui.ConsoleMenu;
import java.sql.Connection;
import java.sql.SQLException;
import org.h2.tools.Server;

public class StudentManagementSystem {
    public static void main(String[] args) {

        DatabaseInitializer.initialize();

        try {
            Server.createWebServer(
                    "-web",
                    "-webAllowOthers",
                    "-webPort", "8082").start();

            System.out.println("H2 Web Console started at: http://localhost:8082");

        } catch (Exception e) {
            e.printStackTrace();
        }

        Connection sharedConn = null;
        try {
            sharedConn = DatabaseConnection.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        StudentRepository studentRepository = new StudentRepositoryH2Impl(sharedConn);
        InstructorRepository instructorRepository = new InstructorRepositoryImpl(sharedConn);
        CourseRepository courseRepository = new CourseRepositoryImpl(sharedConn);
        CourseOfferingRepository offeringRepository = new CourseOfferingRepositoryImpl(sharedConn);
        EnrollmentRepository enrollmentRepository = new EnrollmentReopositoryImpl(sharedConn);
        AssessmentRepository assessmentRepository = new AssessmentRepositoryImpl(sharedConn);
        AttendanceRepository attendanceRepository = new AttendanceRepositoryImpl(sharedConn);

        StudentService studentService = new StudentService(studentRepository);
        InstructorService instructorService = new InstructorService(instructorRepository);
        CourseService courseService = new CourseService(courseRepository);
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepository, offeringRepository,
                studentRepository, instructorRepository);
        CourseOfferingService offeringService = new CourseOfferingService(offeringRepository, instructorRepository);
        AssessmentService assessmentService = new AssessmentService(assessmentRepository, enrollmentRepository);
        AttendanceService attendanceService = new AttendanceService(attendanceRepository, enrollmentRepository);

        ConsoleMenu menu = new ConsoleMenu(
                studentService,
                instructorService,
                courseService,
                assessmentService,
                enrollmentService,
                offeringService,
                attendanceService);

        menu.start();
    }
}
