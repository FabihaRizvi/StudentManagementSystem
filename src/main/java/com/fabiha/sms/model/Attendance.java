package com.fabiha.sms.model;

import java.time.LocalDate;

public class Attendance {
    private int attendanceId;
    private int enrollmentId;
    private LocalDate date;
    private boolean present;

    public Attendance(int attendanceId, int enrollmentId, LocalDate date, boolean present) {
        this.attendanceId = attendanceId;
        this.enrollmentId = enrollmentId;
        this.date = date;
        this.present = present;
    }

    public Attendance() {

    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }
}
