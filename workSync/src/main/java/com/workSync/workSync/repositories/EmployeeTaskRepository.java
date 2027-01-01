package com.workSync.workSync.repositories;

import com.workSync.workSync.models.EmployeeTask;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeTaskRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeTaskRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<EmployeeTask> rowMapper = (rs, rowNum) -> {
        EmployeeTask x = new EmployeeTask();
        x.setTaskId(rs.getInt("task_id"));
        x.setEmployeeId(rs.getInt("employee_id"));
        x.setTaskType(rs.getString("task_type"));
        x.setTaskName(rs.getString("task_name"));
        x.setStatus(rs.getString("status"));
        return x;
    };

    public int add(Object... values) {
        return DbHelper.insert(jdbcTemplate,
                "INSERT INTO employee_tasks (employee_id, task_type, task_name, status) VALUES (?, ?, ?, ?)", values);
    }

    public List<EmployeeTask> getAll() {
        return jdbcTemplate.query("SELECT * FROM employee_tasks ORDER BY task_id", rowMapper);
    }

    public EmployeeTask getById(int id) {
        return jdbcTemplate.query("SELECT * FROM employee_tasks WHERE task_id = ?", rowMapper, id)
                .stream().findFirst().orElse(null);
    }

    public void update(int id, Object... values) {
        Object[] args = java.util.Arrays.copyOf(values, values.length + 1);
        args[values.length] = id;
        jdbcTemplate.update("UPDATE employee_tasks SET employee_id = ?, task_type = ?, task_name = ?, status = ? WHERE task_id = ?", args);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM employee_tasks WHERE task_id = ?", id);
    }

    public List<EmployeeTask> getByEmployee(int employeeId) {
        return jdbcTemplate.query("SELECT * FROM employee_tasks WHERE employee_id = ? ORDER BY task_type, task_id",
                rowMapper, employeeId);
    }


    public void addStep(int employeeId, String type, String name) {
        jdbcTemplate.update("INSERT INTO employee_tasks (employee_id, task_type, task_name) VALUES (?, ?, ?)",
                employeeId, type, name);
    }

    public int countByType(int employeeId, String type) {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM employee_tasks WHERE employee_id = ? AND task_type = ?",
                Integer.class, employeeId, type);
    }

    public int countOpenBefore(int employeeId, String type, int taskId) {
        return jdbcTemplate.queryForObject("""
                SELECT COUNT(*) FROM employee_tasks
                WHERE employee_id = ? AND task_type = ? AND task_id < ? AND status <> 'COMPLETED'
                """, Integer.class, employeeId, type, taskId);
    }

    public int countOpen(int employeeId, String type) {
        return countOpenBefore(employeeId, type, Integer.MAX_VALUE);
    }
}
