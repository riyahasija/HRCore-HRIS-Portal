package com.workSync.workSync.repositories;

import com.workSync.workSync.models.Employee;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<Employee> employeeRowMapper = (rs, rowNum) -> {
        Employee employee = new com.workSync.workSync.models.Employee();

        employee.setEmployeeId(rs.getInt("employee_id"));
        employee.setUserId(rs.getInt("user_id"));
        employee.setDepartmentId(
                rs.getObject("department_id", Integer.class)
        );
        employee.setManagerId(
                rs.getObject("manager_id", Integer.class)
        );
        employee.setFullName(rs.getString("full_name"));
        employee.setDesignation(rs.getString("designation"));

        if (rs.getDate("joining_date") != null) {
            employee.setJoiningDate(
                    rs.getDate("joining_date").toLocalDate()
            );
        }

        return employee;
    };

    public boolean userExists(int userId) {
        String sql = "SELECT COUNT(*) FROM users WHERE user_id = ? AND active_yn = 1";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, userId);
        return count != null && count > 0;
    }

    public boolean employeeExists(int userId) {
        String sql = "SELECT COUNT(*) FROM employees WHERE user_id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, userId);
        return count != null && count > 0;
    }

    public boolean departmentExists(int departmentId) {
        String sql = "SELECT COUNT(*) FROM departments WHERE department_id = ?";
        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, departmentId
        );
        return count != null && count > 0;
    }

    public boolean managerExists(int managerId) {
        String sql = "SELECT COUNT(*) FROM employees WHERE employee_id = ?";
        Integer count = jdbcTemplate.queryForObject(
                sql, Integer.class, managerId
        );
        return count != null && count > 0;
    }

    public void addEmployee(Employee employee) {

        String sql = """
                INSERT INTO employees
                (user_id, department_id, manager_id, full_name,
                 designation, joining_date)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                employee.getUserId(),
                employee.getDepartmentId(),
                employee.getManagerId(),
                employee.getFullName(),
                employee.getDesignation(),
                employee.getJoiningDate()
        );
    }

    public List<Employee> getAllEmployees() {

        String sql = """
                SELECT employee_id, user_id, department_id, manager_id,
                       full_name, designation, joining_date
                FROM employees
                ORDER BY employee_id
                """;

        return jdbcTemplate.query(sql, employeeRowMapper);
    }

    public Employee getEmployeeById(int employeeId) {

        String sql = """
                SELECT employee_id, user_id, department_id, manager_id,
                       full_name, designation, joining_date
                FROM employees
                WHERE employee_id = ?
                """;

        try {
            return jdbcTemplate.queryForObject(
                    sql, employeeRowMapper, employeeId
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public Employee getEmployeeByUsername(String username) {

        String sql = """
                SELECT e.employee_id, e.user_id, e.department_id,
                       e.manager_id, e.full_name, e.designation,
                       e.joining_date
                FROM employees e
                INNER JOIN users u ON e.user_id = u.user_id
                WHERE u.user_name = ? AND u.active_yn = 1
                """;

        try {
            return jdbcTemplate.queryForObject(
                    sql, employeeRowMapper, username
            );
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public boolean updateEmployee(Employee employee) {

        String sql = """
                UPDATE employees
                SET department_id = ?,
                    manager_id = ?,
                    full_name = ?,
                    designation = ?,
                    joining_date = ?
                WHERE employee_id = ?
                """;

        return jdbcTemplate.update(
                sql,
                employee.getDepartmentId(),
                employee.getManagerId(),
                employee.getFullName(),
                employee.getDesignation(),
                employee.getJoiningDate(),
                employee.getEmployeeId()
        ) > 0;
    }

    public int addEmployeeAndReturnId(Employee employee) {

        String sql = """
            INSERT INTO employees
            (user_id, department_id, manager_id, full_name,
             designation, joining_date)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setInt(1, employee.getUserId());
            ps.setObject(2, employee.getDepartmentId());
            ps.setObject(3, employee.getManagerId());
            ps.setString(4, employee.getFullName());
            ps.setString(5, employee.getDesignation());
            ps.setObject(6, employee.getJoiningDate());

            return ps;
        }, keyHolder);

        if (keyHolder.getKey() == null) {
            throw new IllegalStateException("Could not create employee profile");
        }

        return keyHolder.getKey().intValue();
    }

    public boolean deactivateEmployee(int employeeId) {

        String sql = """
            UPDATE users u
            INNER JOIN employees e ON u.user_id = e.user_id
            SET u.active_yn = 0
            WHERE e.employee_id = ? AND u.active_yn = 1
            """;

        return jdbcTemplate.update(sql, employeeId) > 0;
    }
}
