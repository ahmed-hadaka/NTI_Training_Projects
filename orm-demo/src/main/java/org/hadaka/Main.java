package org.hadaka;

import org.hadaka.entity.Student;
import org.hibernate.Session;
//import org.hibernate.SessionFactory;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {

    public static void main(String[] args) {
        // 1. Build SessionFactory once from hibernate.cfg.xml
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();
//
        try (sessionFactory) {
            // CREATE
//            Student student = new Student(
//                   "Aya",24);
////
//            Transaction tx = null;
//            try (Session session = sessionFactory.openSession()) {
//                tx = session.beginTransaction();
//                session.persist(student);
////                session.save();
//                tx.commit();
//                System.out.println("Saved: " + student);
//            } catch (Exception e) {
//                if (tx != null && tx.getStatus().canRollback()) {
//                    tx.rollback();
//                }
//                throw e;
//            }

            // READ by ID
            try (Session session = sessionFactory.openSession()) {
                Transaction tx = session.beginTransaction();

//                Student found = session.get(Student.class,2);//execute select command
                Student found = new Student(3,"Mohammed", 21);
                System.out.println("Fetched by ID: " + found);
//                found.setName("Ahmed");
                session.merge(found);
                session.flush(); // execute insert if new one /update if existed and changed/ nothing if existed and not changed

                // trying to update
//                found.setName("Mohammed"); // stopping here, will not reflect to db.
//                session.persist(found);
//                session.merge(found);
//                session.flush();
//                tx.commit();
            }

//             UPDATE
//            try (Session session = sessionFactory.openSession()) {
//                tx = session.beginTransaction();
//                Student managed = session.find(Student.class, student.getId());
//                if (managed != null) {
//                    managed.setLastName("Mansour");
//                    session.merge(managed);
//                }
//                tx.commit();
//            }

            // DELETE
//            try (Session session = sessionFactory.openSession()) {
//                tx = session.beginTransaction();
//                Student toDelete = session.find(Student.class, student.getId());
//                if (toDelete != null) {
//                    session.remove(toDelete);
//                }
//                tx.commit();
//                System.out.println("Deleted student ID: " + student.getId());
//            }
        }
    }
}