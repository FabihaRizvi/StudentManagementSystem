package com.fabiha.sms.service;

import com.fabiha.sms.model.Assessment;
import com.fabiha.sms.model.Enrollment;
import com.fabiha.sms.repository.interfaces.AssessmentRepository;
import com.fabiha.sms.repository.interfaces.EnrollmentRepository;

public class AssessmentService {
    private final AssessmentRepository assessmentRepository;
    private final EnrollmentRepository enrollmentRepository;

    public AssessmentService(AssessmentRepository assessmentRepository,
                             EnrollmentRepository enrollmentRepository){
        this.assessmentRepository = assessmentRepository;
        this.enrollmentRepository= enrollmentRepository;
    }

    public boolean addAssessment(Assessment assessment){
        Enrollment enrollment = enrollmentRepository.findById(assessment.getEnrollmentId());
        if(enrollment == null){
            return false;
        }
        Assessment exist = assessmentRepository.findByEnrollmentId(assessment.getEnrollmentId());
        if (exist != null){
            System.out.println("Assessment already done! Updating marks.....");
            assessmentRepository.update(assessment);
            return true;
        }
        assessmentRepository.save(assessment);
        return true;
    }

    public Assessment getAssessment(int enrollmentId){
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment == null){
            System.out.println("Enrollment not found!");
            return null;
        }
        Assessment assessment = assessmentRepository.findByEnrollmentId(enrollmentId);
        if (assessment == null){
            System.out.println("No assessment found!");
            return null;
        }
        return assessment;
    }
}
