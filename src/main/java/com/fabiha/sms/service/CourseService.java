package com.fabiha.sms.service;

import com.fabiha.sms.model.Course;
import com.fabiha.sms.repository.interfaces.CourseRepository;
import java.util.List;

public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository){
        this.courseRepository = courseRepository;
    }

    public boolean addCourse(Course course){
        List<Course> courses = courseRepository.findAll();
        boolean exist = courses.stream()
                        .anyMatch(course1 -> course1.getCourseCode()
                                .equalsIgnoreCase(course.getCourseCode()));
        if (exist){
            System.out.println("Course with this code already exists!");
            return false;
        }else {
            courseRepository.save(course);
        }
        return true;
    }

    public Course getCourseById(int id){
        return courseRepository.findById(id);
    }

    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }

    public boolean updateCourse(Course course){
        Course exist = courseRepository.findById(course.getCourseId());
        if (exist == null){
            System.out.println("Course not found");
            return false;
        }
        courseRepository.update(course);
        return true;
    }

    public boolean deleteCourse(int id){
        Course exist = courseRepository.findById(id);
        if (exist == null){
            System.out.println("Course not found");
            return false;
        }
        courseRepository.delete(id);
        return true;
    }
}
