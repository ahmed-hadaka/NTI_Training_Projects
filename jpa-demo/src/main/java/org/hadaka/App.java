package org.hadaka;

import jakarta.persistence.*;
import org.hadaka.entity.Author;
import org.hadaka.entity.Book;

import java.util.List;

public class App {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("myPersistenceUnit");

        try (emf) {

            try (EntityManager em = emf.createEntityManager()) {

                //  Find books by author
                List<Book> books =
                        findBooksByAuthor(em, "Agatha Christie");

                books.forEach(System.out::println);

                // Find author with books using JOIN FETCH
                Author author =
                        findAuthorWithBooks(em, "Agatha Christie");

                author.getBooks().forEach(
                        book -> System.out.println(book.getTitle())
                );

                countBooksPerAuthor(em);
            }

            demonstrateLazyLoading(emf);
        }
    }

    //  JPQL query
    public static List<Book> findBooksByAuthor(
            EntityManager em, String authorName) {

        return em.createQuery(
                        "SELECT b FROM Book b WHERE b.author.name = :authorName",
                        Book.class)
                .setParameter("authorName", authorName)
                .getResultList();
    }

    //  JOIN FETCH
    public static Author findAuthorWithBooks(
            EntityManager em, String authorName) {

        return em.createQuery(
                        "SELECT a FROM Author a JOIN FETCH a.books WHERE a.name = :authorName",
                        Author.class)
                .setParameter("authorName", authorName)
                .getSingleResult();
    }

    //  LazyInitializationException
    public static void demonstrateLazyLoading(
            EntityManagerFactory emf) {

        Author author;

        EntityManager em = emf.createEntityManager();

        try {
            author = em.createQuery(
                            "SELECT a FROM Author a WHERE a.name = :authorName",
                            Author.class)
                    .setParameter("authorName", "Agatha Christie")
                    .getSingleResult();

        } finally {
            em.close();
        }

        try {
            author.getBooks().forEach(
                    book -> System.out.println(book.getTitle())
            );

        } catch (org.hibernate.LazyInitializationException e) {
            System.out.println("Expected error: " + e.getMessage());
        }
    }

    //  Aggregate query
    public static void countBooksPerAuthor(EntityManager em) {

        List<Object[]> results = em.createQuery(
                        "SELECT a.name, COUNT(b) " +
                                "FROM Author a JOIN a.books b " +
                                "GROUP BY a.name",
                        Object[].class)
                .getResultList();

        results.forEach(row ->
                System.out.println(row[0] + " : " + row[1])
        );
    }
}