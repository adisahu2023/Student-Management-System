package com.StudentManagementSystem.SMS.cotroller;



import com.StudentManagementSystem.SMS.model.Student;
import com.StudentManagementSystem.SMS.service.Studentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class StudentController {


    @Autowired
    Studentservice service;

    @GetMapping("/home")
    public String home(){
        return "home";
    }

    @GetMapping("/students")
    public String getStudent(Model model) {
         model.addAttribute("student",service.getStudents() );
         return "students";

    }

    @GetMapping("/students/new")
    public String createStudent(Model model){
        Student student=new Student();
        model.addAttribute("student",student);
        return "create-student";
    }

    @PostMapping("/students")
    public String addStudent(@ModelAttribute("student") Student student){
        service.addStudent(student);
        return "redirect:/students";
    }
    @GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable int id, Model model) {

        Student student = service.getStudentById(id);

        model.addAttribute("student", student);

        return "edit-student";
    }

    @PostMapping("/students/{id}")
    public String updatestudent(@ModelAttribute("student")Student student){

        Student existingStudent=service.getStudentById(student.getStudentId());
        existingStudent.setStudentId(student.getStudentId());
        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setPassword(student.getPassword());


        service.updateStudent(existingStudent);
        return ("redirect:/students");
    }

    @GetMapping("/students/delete/{id}")
    public String deletestudent(@PathVariable int id){
        service.deletestudent(id);
        return "redirect:/students";
    }
}
