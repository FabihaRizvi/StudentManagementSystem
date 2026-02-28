package com.fabiha.sms.repository.memory;

import com.fabiha.sms.model.Student;
import com.fabiha.sms.repository.interfaces.StudentRepository;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImp implements StudentRepository {

    private List<Student> students = new ArrayList<>();

    @Override
    public void save(Student student) {
        students.add(student);
    }

    @Override
    public Student findById(int stdId) {
        for (Student student: students){
            if (student.getStdId() == stdId ){
                return student;
            }
        }
        return null;
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public void deletedById(int stdId) {
        Student student = findById(stdId);
        if (student != null){
            students.remove(student);
        }
    }

    @Override
    public void update(Student updatedStudent) {
        for (int i = 0; i < students.size(); i++){
            if (students.get(i).getStdId() == updatedStudent.getStdId()){
                students.set(i, updatedStudent);
                return;
            }
        }
    }
}
