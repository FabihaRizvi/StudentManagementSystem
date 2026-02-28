package com.fabiha.sms.model;

public class Assessment {
    private int assessmentId;
    private int enrollmentId;
    private double quizMarks;
    private double assignmentMarks;
    private double midMarks;
    private double finalMarks;
    private double totalMarks;
    private String grade;

    public Assessment(int assessmentId, int enrollmentId, double quizMarks, double assignmentMarks,
                      double midMarks, double finalMarks) {
        this.assessmentId = assessmentId;
        this.enrollmentId = enrollmentId;
        this.quizMarks = quizMarks;
        this.assignmentMarks = assignmentMarks;
        this.midMarks = midMarks;
        this.finalMarks = finalMarks;

        calculateTotalAndGrade();
    }

    public int getAssessmentId() {
        return assessmentId;
    }

    public void setAssessmentId(int assessmentId) {
        this.assessmentId = assessmentId;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public double getQuizMarks() {
        return quizMarks;
    }

    public void setQuizMarks(double quizMarks) {
        this.quizMarks = quizMarks;
    }

    public double getAssignmentMarks() {
        return assignmentMarks;
    }

    public void setAssignmentMarks(double assignmentMarks) {
        this.assignmentMarks = assignmentMarks;
    }

    public double getMidMarks() {
        return midMarks;
    }

    public void setMidMarks(double midMarks) {
        this.midMarks = midMarks;
    }

    public double getFinalMarks() {
        return finalMarks;
    }

    public void setFinalMarks(double finalMarks) {
        this.finalMarks = finalMarks;
    }

    public double getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(double totalMarks) {
        this.totalMarks = totalMarks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    private void calculateTotalAndGrade(){
        this.totalMarks = quizMarks + assignmentMarks + midMarks + finalMarks;
        this.grade = calculateGrade(this.totalMarks);
    }

    private String calculateGrade(double total){
        if (total >= 85) return "A";
        else if (total >= 80) return "A-";
        else if (total >= 75) return "B+";
        else if (total >= 70) return "B";
        else if (total >= 65) return "B-";
        else if (total >= 60) return "C+";
        else if (total >= 55) return "C";
        else if (total >= 50) return "D";
        else return "F";
    }
}
