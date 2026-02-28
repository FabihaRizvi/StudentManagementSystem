package com.fabiha.sms.service;

import com.fabiha.sms.model.CourseOffering;
import com.fabiha.sms.repository.interfaces.CourseOfferingRepository;
import com.fabiha.sms.repository.interfaces.InstructorRepository;

import java.util.List;
import java.util.stream.Collectors;

public class CourseOfferingService {
    private final CourseOfferingRepository offeringRepository;
    private final InstructorRepository instructorRepository;

    public CourseOfferingService(CourseOfferingRepository offeringRepository,
            InstructorRepository instructorRepository) {
        this.offeringRepository = offeringRepository;
        this.instructorRepository = instructorRepository;
    }

    public void createOffering(CourseOffering offering) {
        if (offering.getInstructor() == null) {
            throw new RuntimeException("Instructor information is missing.");
        }
        if (instructorRepository.findById(offering.getInstructor().getInstructorId()) == null) {
            throw new RuntimeException(
                    "Instructor with ID " + offering.getInstructor().getInstructorId() + " not found.");
        }
        offeringRepository.save(offering);
    }

    public CourseOffering getOfferingId(int id) {
        return offeringRepository.findById(id);
    }

    public List<CourseOffering> getInstructorCourses(int instructorId) {
        return offeringRepository.findAll()
                .stream()
                .filter(courseOffering -> instructorId != 0
                        && courseOffering.getInstructor().getInstructorId() == instructorId)
                .collect(Collectors.toList());
    }

    public List<CourseOffering> getAllOfferings() {
        return offeringRepository.findAll();
    }
}
