package com.fabiha.sms.model;

public enum Role {
    ADMIN, INSTRUCTOR, STUDENT;

    public static Role selection(int select){
        switch(select){
            case 1: return ADMIN;
            case 2: return INSTRUCTOR;
            case 3: return STUDENT;
            default: throw new IllegalArgumentException("Invalid Role selection");
        }
    }
}
