package com.fabiha.sms.repository.interfaces;

import com.fabiha.sms.model.Enrollment;
import java.util.List;

public interface EnrollmentRepository {
    void save (Enrollment enrollment);
    Enrollment findById(int id);
    List<Enrollment> findAll();
    void update(Enrollment enrollment);
}
