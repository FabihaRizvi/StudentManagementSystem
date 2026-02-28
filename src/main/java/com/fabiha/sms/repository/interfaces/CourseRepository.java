package com.fabiha.sms.repository.interfaces;

import com.fabiha.sms.model.Course;
import java.util.List;

public interface CourseRepository {
    void save(Course course);
    Course findById(int id);
    List<Course> findAll();
    void update(Course course);
    void delete(int id);
}
