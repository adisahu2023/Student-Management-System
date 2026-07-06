package com.StudentManagementSystem.SMS.service;


import com.StudentManagementSystem.SMS.model.Student;
import com.StudentManagementSystem.SMS.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@Service
public class Studentservice {
    @Autowired
    StudentRepository repo;

    public List<Student> getStudents(){
        return repo.findAll();
    }

    public Student addStudent(Student student){
        return repo.save(student);

    }

    public Student getStudentById(int id){
        return repo.findById(id).get();
    }

    public Student updateStudent(Student student){
        return repo.save(student);
    }
    public void deletestudent(int id){
        repo.deleteById(id);
    }


}
