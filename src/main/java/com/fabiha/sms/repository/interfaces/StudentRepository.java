package com.fabiha.sms.repository.interfaces;

import com.fabiha.sms.model.Student;
import java.util.List;

public interface StudentRepository {
    void save(Student student);
    Student findById(int studentId);
    List<Student> findAll();
    void deletedById(int studentId);
    void update(Student student);
}
