package com.fabiha.sms.model;

public class Enrollment {
    private int enrollmentId;
    private int stdId;
    private int offeringId;
    private EnrollmentStatus status;

    public Enrollment(int enrollmentId, int stdId, int offeringId) {
        this.enrollmentId = enrollmentId;
        this.stdId = stdId;
        this.offeringId = offeringId;
        this.status = EnrollmentStatus.ENROLLED;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public int getStdId() {
        return stdId;
    }

    public int getOfferingId() {
        return offeringId;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "Enrollment Id =" + enrollmentId +
                ", Student Id =" + stdId +
                ", OfferingId =" + offeringId +
                ", Enrollment status =" + status +
                '}';
    }
}
