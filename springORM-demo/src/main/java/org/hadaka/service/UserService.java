package org.hadaka.service;

import org.hadaka.dao.UserDao;
import org.hadaka.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    // isolation = default, propagation = required
    @Transactional
    public User createUser(String name, String email, int age) {
        User user = new User(name, email, age);
        userDao.save(user);
        return user;
    }

    // isolation = default, propagation = required
    @Transactional(readOnly = true)
    public User getUser(Long id) {
        return userDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
    }

    // isolation = repeatable read(same readed data within same transaction).
    // propagation = required
    @Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    // isolation = default, propagation = required
    @Transactional
    public User updateUser(Long id, String newName, String newEmail, int newAge) {
        User user = userDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));

        // Dirty checking here, hibernate will generate the SQL UPDATE when the transaction commited.
        user.setName(newName);
        user.setEmail(newEmail);
        user.setAge(newAge);

        return user;
    }

//    isolation = default, propagation = required
    @Transactional
    public void deleteUser(Long id) {
        User user = userDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + id));
        userDao.delete(user);
    }

    // Propagation = REQUIRES_NEW suspends the caller's transaction,
    // starts an independent transaction, and commits it separately.
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public User createUserInNewTransaction() {
        String uniqueEmail = "requires-new-" + UUID.randomUUID() + "@example.com";
        User user = new User("Independent transaction", uniqueEmail, 30);
        userDao.save(user);
        return user;
    }
}
