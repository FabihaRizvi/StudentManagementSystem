package com.fabiha.sms.service;

import com.fabiha.sms.model.Instructor;
import com.fabiha.sms.repository.interfaces.InstructorRepository;
import java.util.List;

public class InstructorService {
    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public void addInstructor(Instructor instructor){
        validateInstructor(instructor);
        instructorRepository.save(instructor);
        System.out.println("Instructor added successfully");
    }

    public Instructor getInstructor(int id){
        if(id <= 0){
            throw new IllegalArgumentException("Invalid Instructor Id!");
        }
        Instructor instructor = instructorRepository.findById(id);
        if (instructor == null){
            throw new IllegalArgumentException("Instructor not found!");
        }
        return instructor;
    }

    public List<Instructor> getAllInstructors(){
        List<Instructor> list = instructorRepository.findAll();
        if(list.isEmpty()){
            System.out.println("No instructors found!");
        }
        return list;
    }

    public void updateInstructor(Instructor instructor){
        validateInstructor(instructor);
        Instructor existing = instructorRepository.findById(instructor.getInstructorId());
        if(existing == null){
            throw new IllegalArgumentException("Instructor not found!");
        }
        instructorRepository.update(instructor);
        System.out.println("Instructor updated successfully!");
    }

    public void deleteInstructor(int id){
        if (id <= 0){
            throw new IllegalArgumentException("Invalid Instructor Id!");
        }
        Instructor existing = instructorRepository.findById(id);
        if (existing == null){
            throw new IllegalArgumentException("Instructor not found!");
        }
        instructorRepository.delete(id);
        System.out.println("Instructor deleted successfully");
    }

    private void validateInstructor(Instructor instructor){
        if (instructor.getFullName() == null || instructor.getFullName().isBlank()){
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (instructor.getEmail() == null || !instructor.getEmail().contains("@")){
            throw new IllegalArgumentException("Invalid Email");
        }
        if (instructor.getDepartment() == null || instructor.getDepartment().isBlank()){
            throw new IllegalArgumentException("Department cannot be empty");
        }
        if (instructor.getStatus() == null || instructor.getStatus().isBlank()){
            throw new IllegalArgumentException("Status cannot be empty");
        }
    }
}
