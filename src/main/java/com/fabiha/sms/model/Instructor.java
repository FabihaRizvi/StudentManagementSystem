package com.fabiha.sms.model;

public class Instructor {
    private int instructorId;
    private String fullName;
    private String email;
    private String contact;
    private String department;
    private String status;

    public Instructor() {
    }

    public Instructor(int instructorId, String fullName, String email, String contact, String department, String status) {
        this.instructorId = instructorId;
        this.fullName = fullName;
        this.email = email;
        this.contact = contact;
        this.department = department;
        this.status = status;
    }

    public int getInstructorId() {
        return instructorId;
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

    public String getDepartment() {
        return department;
    }

    public String getStatus() {
        return status;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "Instructor Id =" + instructorId +
                ", Full Name ='" + fullName + '\'' +
                ", Email= '" + email + '\'' +
                ", Contact= '" + contact + '\'' +
                ", Department= '" + department + '\'' +
                ", Status= '" + status + '\'' +
                '}';
    }
}
