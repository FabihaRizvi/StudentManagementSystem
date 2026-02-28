package com.fabiha.sms.repository.interfaces;

import com.fabiha.sms.model.CourseOffering;

import java.util.List;

public interface CourseOfferingRepository {
    void save(CourseOffering offering);
    CourseOffering findById(int id);
    List<CourseOffering> findAll();
    void update(CourseOffering offering);
}
