package com.fabiha.sms.service;

import com.fabiha.sms.model.CourseOffering;
import com.fabiha.sms.model.Enrollment;
import com.fabiha.sms.model.EnrollmentStatus;
import com.fabiha.sms.model.Student;
import com.fabiha.sms.repository.interfaces.CourseOfferingRepository;
import com.fabiha.sms.repository.interfaces.EnrollmentRepository;
import com.fabiha.sms.repository.interfaces.InstructorRepository;
import com.fabiha.sms.repository.interfaces.StudentRepository;
import java.util.List;
import java.util.stream.Collectors;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final CourseOfferingRepository offeringRepository;
    private final StudentRepository studentRepository;
    private final InstructorRepository instructorRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
            CourseOfferingRepository offeringRepository,
            StudentRepository studentRepository,
            InstructorRepository instructorRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.offeringRepository = offeringRepository;
        this.studentRepository = studentRepository;
        this.instructorRepository = instructorRepository;
    }

    public void enrollStudent(Enrollment enrollment) {
        Student student = studentRepository.findById(enrollment.getStdId());
        if (student == null) {
            throw new RuntimeException("Student with ID " + enrollment.getStdId() + " not found.");
        }
        if (getActiveCourses(enrollment.getStdId()).size() >= 5) {
            throw new RuntimeException("Student is already enrolled in the maximum limit of 5 courses.");
        }
        boolean alreadyEnrolled = enrollmentRepository.findAll()
                .stream()
                .anyMatch(enrollment1 -> enrollment1.getStdId() == enrollment.getStdId()
                        && enrollment1.getOfferingId() == enrollment.getOfferingId()
                        && (enrollment1.getStatus() == EnrollmentStatus.ENROLLED
                                || enrollment1.getStatus() == EnrollmentStatus.COMPLETED));
        if (alreadyEnrolled) {
            throw new RuntimeException("Student is already enrolled in or has completed this course.");
        }
        CourseOffering offering = offeringRepository.findById((enrollment.getOfferingId()));
        if (offering == null) {
            throw new RuntimeException("Course Offering with ID " + enrollment.getOfferingId() + " not found.");
        }
        if (offering.getSemester() != student.getSemester()
                || offering.getYear() != student.getAcademicYear()) {
            throw new RuntimeException(
                    "Course offering semester/year does not match student's current academic state.");
        }
        if (offering.getInstructor() == null
                || instructorRepository.findById(offering.getInstructor().getInstructorId()) == null) {
            throw new RuntimeException("This course offering does not have a valid instructor assigned.");
        }
        long currentStudents = getStudentsInOffering(enrollment.getOfferingId()).size();
        if (currentStudents >= offering.getMaxStudents()) {
            throw new RuntimeException("This course offering is full (Max: " + offering.getMaxStudents() + ").");
        }
        enrollment.setStatus(EnrollmentStatus.ENROLLED);
        enrollmentRepository.save(enrollment);
    }

    public void completeCourse(int enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment == null) {
            throw new RuntimeException("Enrollment record not found!");
        }
        if (enrollment.getStatus() != EnrollmentStatus.ENROLLED) {
            throw new RuntimeException("Only active enrollments can be marked as completed.");
        }
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
        enrollmentRepository.update(enrollment);
    }

    public void dropCourse(int enrollmentId, int studentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment == null) {
            throw new RuntimeException("Enrollment record not found!");
        }
        if (enrollment.getStdId() != studentId) {
            throw new RuntimeException("You can only drop your own enrolled courses.");
        }
        if (enrollment.getStatus() != EnrollmentStatus.ENROLLED) {
            throw new RuntimeException("Only currently enrolled courses can be dropped.");
        }
        enrollment.setStatus(EnrollmentStatus.DROPPED);
        enrollmentRepository.update(enrollment);
    }

    public List<Enrollment> getEnrollmentByStudent(int studentId) {
        return enrollmentRepository.findAll()
                .stream()
                .filter(enrollment -> enrollment.getStdId() == studentId)
                .collect(Collectors.toList());
    }

    public List<Enrollment> getActiveCourses(int studentId) {
        return getEnrollmentByStudent(studentId)
                .stream()
                .filter(enrollment -> enrollment.getStatus() == EnrollmentStatus.ENROLLED)
                .collect(Collectors.toList());
    }

    public List<Enrollment> getStudentsInOffering(int offeringId) {
        return enrollmentRepository.findAll()
                .stream()
                .filter(enrollment -> enrollment.getOfferingId() == offeringId
                        && enrollment.getStatus() == EnrollmentStatus.ENROLLED)
                .collect(Collectors.toList());
    }

}
