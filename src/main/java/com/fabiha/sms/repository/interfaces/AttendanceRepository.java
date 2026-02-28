package com.fabiha.sms.repository.interfaces;

import com.fabiha.sms.model.Attendance;

import java.util.List;

public interface AttendanceRepository {
    void save(Attendance attendance);
    List<Attendance> findByEnrollmentId(int enrollmentId);
    List<Attendance> findAll();
    void update(Attendance attendance);
}
