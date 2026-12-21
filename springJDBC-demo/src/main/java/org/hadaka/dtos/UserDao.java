package org.hadaka.dtos;

import org.hadaka.entities.User;
import org.hadaka.mapper.UserRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDao {
    private final JdbcTemplate jdbcTemplate;

    public UserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(User user) {
        return jdbcTemplate.update(
                "INSERT INTO users(name, email) VALUES (?, ?)",
                user.getName(), user.getEmail()
        );
    }

    public User find(Long id) {
        return jdbcTemplate.queryForObject(
                "select * from users where id = ?",
                new UserRowMapper(),
                id
        );
    }

    public int updateUserEmail(User user, String newEmail) {
        return jdbcTemplate.update(
                "UPDATE users set email = ? where id = ?",
                newEmail, user.getId()
        );
    }

    public List<User> findAll() {
        return jdbcTemplate.query(
                "SELECT id, name, email FROM users",
                (rs, rowNum) -> new User(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("email")
                )
        );
    }

    public int deleteById(long id) {
        return jdbcTemplate.update(
                "DELETE FROM users WHERE id = ?", id
        );
    }
}
