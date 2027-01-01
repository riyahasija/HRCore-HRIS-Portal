
package com.workSync.workSync.repositories;

import com.workSync.workSync.dtos.UserRole;
import com.workSync.workSync.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;

@Repository
public class AuthRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    RowMapper<User> rowMapper = (rs, rowNum) -> {
        User user = new User();
        user.setId(rs.getInt("user_id"));
        user.setEmail(rs.getString("email"));
        user.setPhone(rs.getString("phone"));
        user.setUsername(rs.getString("user_name"));
        user.setPass(rs.getString("pass"));
        user.setUserRole(UserRole.valueOf(rs.getString("user_role")));
        return user;
    };

    public void Register(String username, String pass, String email,
                         String phone, UserRole userRole) {
        String query = "INSERT INTO users(user_name,pass,email,phone,user_role) VALUES(?,?,?,?,?)";
        jdbcTemplate.update(query, username, pass, email, phone, userRole.name());
    }

    public User findByUsername(String username) {
        String sql = "SELECT user_id,user_name,pass,email,phone,user_role " +
                "FROM users WHERE user_name=?";

        try {
            return jdbcTemplate.queryForObject(sql, rowMapper, username);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public User findByEmail(String email) {
        String sql = "SELECT user_id,user_name,pass,email,phone,user_role " +
                "FROM users WHERE email=?";

        try {
            return jdbcTemplate.queryForObject(sql, rowMapper, email);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public boolean usernameOrEmailExists(String username, String email) {
        String sql = """
            SELECT COUNT(*) FROM users
            WHERE user_name = ? OR email = ?
            """;

        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, username, email
        );

        return count != null && count > 0;
    }

    public int createEmployeeUser(
            String username,
            String encodedPassword,
            String email,
            String phone
    ) {
        String sql = """
            INSERT INTO users
            (user_name, pass, email, phone, user_role)
            VALUES (?, ?, ?, ?, 'EMPLOYEE')
            """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, username);
            ps.setString(2, encodedPassword);
            ps.setString(3, email);
            ps.setString(4, phone);

            return ps;
        }, keyHolder);

        if (keyHolder.getKey() == null) {
            throw new IllegalStateException("Could not create employee account");
        }

        return keyHolder.getKey().intValue();
    }

    public void promoteToManager(int employeeId) {
        String sql = """
            UPDATE users u
            INNER JOIN employees e ON e.user_id = u.user_id
            SET u.user_role = 'MANAGER'
            WHERE e.employee_id = ? AND u.user_role = 'EMPLOYEE'
            """;

        jdbcTemplate.update(sql, employeeId);
    }

    public void promoteToManagerIfAssigned(String username) {
        String sql = """
            UPDATE users u
            INNER JOIN employees manager ON manager.user_id = u.user_id
            SET u.user_role = 'MANAGER'
            WHERE u.user_name = ?
              AND u.user_role = 'EMPLOYEE'
              AND EXISTS (
                  SELECT 1
                  FROM employees report
                  WHERE report.manager_id = manager.employee_id
              )
            """;

        jdbcTemplate.update(sql, username);
    }
}
