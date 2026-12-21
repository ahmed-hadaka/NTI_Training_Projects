package org.hadaka.dao;

import jakarta.persistence.EntityManager;

import jakarta.persistence.PersistenceContext;
import org.hadaka.entity.User;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public class UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    public UserDao(){}

    public void save(User user) {
        entityManager.persist(user);
    }

    public Optional<User> findById(Long id) {
        return Optional.ofNullable(
                entityManager.find(User.class, id)
        );
    }

    public List<User> findAll() {
        return entityManager
                .createQuery(
                        "SELECT u FROM User u ORDER BY u.id",
                        User.class
                )
                .getResultList();
    }

    public void delete(User user) {
        entityManager.remove(user);
    }
}