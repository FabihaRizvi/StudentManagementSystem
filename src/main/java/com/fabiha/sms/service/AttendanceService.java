package com.fabiha.sms.service;

import com.fabiha.sms.model.Attendance;
import com.fabiha.sms.model.Enrollment;
import com.fabiha.sms.repository.interfaces.AttendanceRepository;
import com.fabiha.sms.repository.interfaces.EnrollmentRepository;

import java.time.LocalDate;
import java.util.List;

public class AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final EnrollmentRepository enrollmentRepository;

    public AttendanceService(AttendanceRepository attendanceRepository,
            EnrollmentRepository enrollmentRepository) {
        this.attendanceRepository = attendanceRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public boolean markAttendance(Attendance attendance) {
        Enrollment enrollment = enrollmentRepository.findById(attendance.getEnrollmentId());
        if (enrollment == null) {
            throw new IllegalArgumentException("Enrollment not found!");
        }
        List<Attendance> list = attendanceRepository.findByEnrollmentId(attendance.getEnrollmentId());
        LocalDate date = attendance.getDate();
        boolean alreadyMarked = list.stream().anyMatch(attendance1 -> attendance1.getDate().equals(date));
        if (alreadyMarked) {
            throw new IllegalArgumentException("Attendance already marked for this dat!");
        }
        attendanceRepository.save(attendance);
        return true;
    }

    public double calculateAttendancePercentage(int enrollmentId) {
        List<Attendance> list = attendanceRepository.findByEnrollmentId(enrollmentId);
        if (list.isEmpty())
            return 0.0;
        long presentCount = list.stream()
                .filter(Attendance::isPresent)
                .count();
        return (presentCount * 100.0) / list.size();
    }
}
