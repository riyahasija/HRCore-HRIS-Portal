package com.workSync.workSync.repositories;

import com.workSync.workSync.models.Department;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {

    private final JdbcTemplate jdbcTemplate;

    public DepartmentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<Department> rowMapper = (rs, rowNum) -> {
        Department x = new Department();
        x.setDepartmentId(rs.getInt("department_id"));
        x.setName(rs.getString("name"));
        return x;
    };

    public int add(Object... values) {
        return DbHelper.insert(jdbcTemplate,
                "INSERT INTO departments (name) VALUES (?)", values);
    }

    public List<Department> getAll() {
        return jdbcTemplate.query("SELECT * FROM departments ORDER BY department_id", rowMapper);
    }

    public Department getById(int id) {
        return jdbcTemplate.query("SELECT * FROM departments WHERE department_id = ?", rowMapper, id)
                .stream().findFirst().orElse(null);
    }

    public void update(int id, Object... values) {
        Object[] args = java.util.Arrays.copyOf(values, values.length + 1);
        args[values.length] = id;
        jdbcTemplate.update("UPDATE departments SET name = ? WHERE department_id = ?", args);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM departments WHERE department_id = ?", id);
    }
}
