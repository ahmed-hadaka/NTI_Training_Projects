package org.example.repository;

import org.example.dao.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private List<Student> studentsDB = new ArrayList<>();

    public StudentRepository(){
        IO.println("1- prepare the needed dependency 'studentRepo' ");
//        initializeDB();
    };

    public void initializeDB(){

        Student student1 = new Student(1, "Ahmed", 24);
        Student student2 = new Student(2, "Aya", 25);
        Student student3 = new Student(3, "Mohamed", 20);

        studentsDB.addAll(List.of(student1,student2,student3));

    }

    public List<Student> getAllStudents(){
        return this.studentsDB;
    }
    // get specific student
    // remove specific student
    // so on...

}
