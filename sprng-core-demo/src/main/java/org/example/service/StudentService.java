package org.example.service;

import org.example.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
        System.out.println("inside Student Service");
    }

    public void getAllStudents(){
        studentRepository.getAllStudents().stream().forEach(s -> IO.println(s.toString()));
    }

}
