package com.fabiha.sms.model;

public class Course {
    private int courseId;
    private String courseCode;
    private String courseTitle;
    private int creditHours;

    public Course(int courseId, String courseCode, String courseTitle, int creditHours) {
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.creditHours = creditHours;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCreditHours() {
        return creditHours;
    }

    @Override
    public String toString() {
        return "Course{" +
                "Id=" + courseId +
                ", Course Code='" + courseCode + '\'' +
                ", Course Title='" + courseTitle + '\'' +
                ", Credit Hours=" + creditHours +
                '}';
    }
}
