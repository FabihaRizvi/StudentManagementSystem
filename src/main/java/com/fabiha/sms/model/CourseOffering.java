package com.fabiha.sms.model;

public class CourseOffering {
    private int offeringId;
    private Course course;
    private int semester;
    private int academicYear;
    private Instructor instructor;
    private int maxStudents;

    public CourseOffering(int offeringId, Course course, int semester, int academicYear, Instructor instructor,
            int maxStudents) {
        this.offeringId = offeringId;
        this.course = course;
        this.instructor = instructor;
        this.semester = semester;
        this.academicYear = academicYear;

        this.maxStudents = maxStudents;
    }

    public void setOfferingId(int offeringId) {
        this.offeringId = offeringId;
    }

    public int getOfferingId() {
        return offeringId;
    }

    public Course getCourse() {
        return course;
    }

    public int getSemester() {
        return semester;
    }

    public int getYear() {
        return academicYear;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    @Override
    public String toString() {
        return "CourseOffering{" +
                "Offering Id=" + offeringId +
                ", Course =" + course.getCourseTitle() +
                ", Semester='" + semester + '\'' +
                ", Academic Year=" + academicYear +
                ", Instructor =" + instructor.getFullName() +
                ", Max Students=" + maxStudents +
                '}';
    }
}
