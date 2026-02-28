package com.fabiha.sms.repository.interfaces;

import com.fabiha.sms.model.Instructor;

import java.util.List;

public interface InstructorRepository {
    void save(Instructor instructor);
    Instructor findById(int id);
    List<Instructor> findAll();
    void update (Instructor instructor);
    void delete(int id);
}
