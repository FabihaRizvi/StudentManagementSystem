package com.fabiha.sms.model;

import java.time.LocalDate;

public class Student {
    private int stdId;
    private int rollNo;
    private String fullName;
    private String email;
    private String contact;
    private Address address;
    private LocalDate dob;
    private String department;
    private int semester;
    private int academicYear;
    private LocalDate admissionDate;
    private StudentStatus status;

    public Student(int stdId, int rollNo, String fullName, String email, String contact, Address address, LocalDate dob, String department, int semester, int academicYear, LocalDate admissionDate, StudentStatus status) {
        this.stdId = stdId;
        this.rollNo = rollNo;
        this.fullName = fullName;
        this.email = email;
        this.contact = contact;
        this.address = address;
        this.dob = dob;
        this.department = department;
        this.semester = semester;
        this.academicYear = academicYear;
        this.admissionDate = admissionDate;
        this.status = status;
    }

    public int getStdId() {
        return stdId;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getContact() {
        return contact;
    }

    public Address getAddress() {
        return address;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public int getAcademicYear() {
        return academicYear;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setStdId(int stdId) {
        this.stdId = stdId;
    }

    public StudentStatus getStatus() {
        return status;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setAcademicYear(int academicYear) {
        this.academicYear = academicYear;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Students : " +
                "StudentId= " + stdId + " " +
                "Roll No.= " + rollNo + " " +
                "Full Name= " + fullName + " " +
                "Email= " + email + " " +
                "Contact= " + contact + " " +
                "Address= " + address + " " +
                "Date of Birth= " + dob + " " +
                "Department= " + department + " " +
                "Semester= " + semester + " " +
                "Academic year= " + academicYear + " " +
                "Admission date= " + admissionDate + " " +
                "Status= " + status + " ";
    }
}
