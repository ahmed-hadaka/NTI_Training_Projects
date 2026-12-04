package org.example.service;

import jakarta.annotation.PostConstruct;
import org.example.repository.StudentRepository;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class StudentServiceLifeCycle
        implements BeanNameAware, InitializingBean, DisposableBean {

    private final StudentRepository studentRepository;

    public StudentServiceLifeCycle(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        IO.println("2- call the candidate bean's constructor");
    }

    @Override
    public void setBeanName(String name) {
        IO.println("3- call aware related functionality if any. my name is: "+name);
    }

    @PostConstruct
    public void customPostConstruct(){
        IO.println("4- custom post construct runs here");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        IO.println("5- after property set 'after injecting the required dependency'");
    }

    public void customInit(){
        IO.println("6- init methods or custom one goes here");
    }

    @Override
    public void destroy() throws Exception {
        IO.println("7- distraction callbacks functions here");
    }


}
