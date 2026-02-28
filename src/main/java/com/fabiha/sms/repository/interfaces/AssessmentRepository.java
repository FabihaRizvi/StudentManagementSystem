package com.fabiha.sms.repository.interfaces;

import com.fabiha.sms.model.Assessment;
import java.util.List;

public interface AssessmentRepository {
    void save(Assessment assessment);
    Assessment findByEnrollmentId(int enrollmentId);
    List<Assessment> findAll();
    void update(Assessment assessment);
}
