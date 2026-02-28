package com.fabiha.sms.service;
import com.fabiha.sms.model.Student;
import com.fabiha.sms.model.StudentStatus;
import com.fabiha.sms.repository.interfaces.StudentRepository;

import java.util.List;

public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public boolean addStudent(Student student){
        if (studentRepository.findById(student.getStdId()) != null){
            return false;
        }
        for (Student s : studentRepository.findAll() ){
            if (s.getRollNo() == student.getRollNo()){
                return false;
            }
        }
        studentRepository.save(student);
        return true;
    }

    public boolean updateStudent(Student updatedStudent){
        Student existingStudent = studentRepository.findById(updatedStudent.getStdId());
        if (existingStudent == null){
            return false;
        }
        if (existingStudent.getStatus() == StudentStatus.GRADUATED){
            return false;
        }
        if (updatedStudent.getSemester() < 1 || updatedStudent.getSemester() > 8){
            return false;
        }
        studentRepository.update(updatedStudent);
        return true;
    }

    public boolean deletedById(int studentId){
        Student existingStudent = studentRepository.findById(studentId);
        if (existingStudent == null){
            return false;
        }
        studentRepository.deletedById(studentId);
        return true;
    }

    public Student getStudentById(int studentId){return studentRepository .findById(studentId); }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public boolean changeStudentStatus(int studentId, StudentStatus newStatus){
        Student student = studentRepository .findById(studentId);
        if (student == null){
            return false;
        }
        if (student.getStatus() == StudentStatus.GRADUATED){
            return false;
        }
        student.setStatus(newStatus);
        studentRepository.update(student);
        return true;
    }
}
