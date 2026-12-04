package org.example.dao;

import org.springframework.stereotype.Component;

@Component
public class Student {
    private int id;
    private String name;
    private int age;

    public Student() {
        System.out.println("inside Student POJO's default constructor");
    }

    public Student(int id, String name,int age) {
        this.id = id;
        this.age = age;
        this.name = name;
    }

    public String toString(){

        return "id: "+id + " name: "+name+" age: "+age;
    }
}
