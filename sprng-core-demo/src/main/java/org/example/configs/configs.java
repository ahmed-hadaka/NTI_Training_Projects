package org.example.configs;

import org.example.customAnnotations.CustomRepository;
import org.example.repository.StudentRepository;
import org.example.service.StudentServiceLifeCycle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class configs {

//    @Bean
    // declaring some beans goes here... don't have one :)

    @Bean
    public StudentRepository studentRepository(){
        return new StudentRepository();
    }
    @Bean
    public String hamada(){
        return "hamda";
    }

    @Bean(initMethod = "customInit")
    public StudentServiceLifeCycle studentServiceLifeCycle(StudentRepository studentRepository){
        return new StudentServiceLifeCycle(studentRepository);
    }
}
