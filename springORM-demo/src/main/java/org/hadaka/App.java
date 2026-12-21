package org.hadaka;


import org.hadaka.config.AppConfig;
import org.hadaka.entity.User;
import org.hadaka.service.TransactionDemoService;
import org.hadaka.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.UUID;

public class App {

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            UserService userService = context.getBean(UserService.class);

            // CREATE
            String email = "ahmed@gmail.com";
//            User created = userService.createUser("Ahmed", email, 23);
//            System.out.println("Created: " + created);

            // READ ONE
//            System.out.println("Found by ID: " + userService.getUser(created.getId()));

            // READ ALL
//            System.out.println("All users: " + userService.getAllUsers());

            // UPDATE (Hibernate dirty checking)
//            User updated = userService.updateUser(
//                    2L, "Ahmed Hadaka", email, 24);
//            System.out.println("Updated: " + updated);

            // DELETE
//            userService.deleteUser(1L);
//            System.out.println("Deleted user with ID: " + 1L);

            // PROPAGATION demo, the outer will rollback, the inner will commit .
            TransactionDemoService demoService =
                    context.getBean(TransactionDemoService.class);
            try {
                demoService.rollbackOuterButKeepInner();
            } catch (IllegalStateException expected) {
                System.out.println("Outer transaction rolled back: " + expected.getMessage());
            }

            System.out.println("Users after propagation demo: " + userService.getAllUsers());
        }
    }
}

