package org.example;

import org.example.controller.StudentController;
import org.example.customAnnotations.CustomRepository;
import org.example.customAnnotations.CustomService;
import org.example.dao.Student;
import org.example.service.StudentServiceLifeCycle;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.context.support.GenericApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

/**
 * Hello world!
 *
 */
@ComponentScan(basePackageClasses = {App.class},
        includeFilters = @ComponentScan.Filter(
                type = FilterType.ANNOTATION,
                classes = CustomService.class
        ),
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ANNOTATION,
                classes = Student.class
        )
)
public class App {
    public static void main( String[] args ){
        System.out.println( "Hello World!" );

        var context = new AnnotationConfigApplicationContext("org.example");// scan from this class package
//        context.refresh();
//        StudentController studentController = (StudentController) context.getBean(StudentController.class);
//        System.out.println(studentController.getName());
        context.getBean(StudentServiceLifeCycle.class);
        context.close();
    }
}
