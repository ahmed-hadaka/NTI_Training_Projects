package org.example.controller;

import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController {
//    public StudentController(StudentService studentService) {
//    }

    public String getName() {
        return name;
    }

    String name;

    private final StudentService studentService;


    @Autowired
    public StudentController(StudentService studentService, String name) {
        this.studentService = studentService;
        System.out.println("inside Student Controller");
        this.name = name;
    }

    public void listAllStudents(){
        studentService.getAllStudents();
    }
}
