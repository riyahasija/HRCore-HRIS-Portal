package com.workSync.workSync.repositories;

import com.workSync.workSync.models.Attendance;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class AttendanceRepository {

    private final JdbcTemplate jdbcTemplate;

    public AttendanceRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<Attendance> rowMapper = (rs, rowNum) -> {
        Attendance x = new Attendance();
        x.setAttendanceId(rs.getInt("attendance_id"));
        x.setEmployeeId(rs.getInt("employee_id"));
        x.setWorkDate(rs.getObject("work_date", LocalDate.class));
        x.setCheckIn(rs.getObject("check_in", LocalTime.class));
        x.setCheckOut(rs.getObject("check_out", LocalTime.class));
        return x;
    };

    public int add(Object... values) {
        return DbHelper.insert(jdbcTemplate,
                "INSERT INTO attendance (employee_id, work_date, check_in, check_out) VALUES (?, ?, ?, ?)", values);
    }

    public List<Attendance> getAll() {
        return jdbcTemplate.query("SELECT * FROM attendance ORDER BY attendance_id", rowMapper);
    }

    public Attendance getById(int id) {
        return jdbcTemplate.query("SELECT * FROM attendance WHERE attendance_id = ?", rowMapper, id)
                .stream().findFirst().orElse(null);
    }

    public void update(int id, Object... values) {
        Object[] args = java.util.Arrays.copyOf(values, values.length + 1);
        args[values.length] = id;
        jdbcTemplate.update("UPDATE attendance SET employee_id = ?, work_date = ?, check_in = ?, check_out = ? WHERE attendance_id = ?", args);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM attendance WHERE attendance_id = ?", id);
    }

    public List<Attendance> getByEmployee(int employeeId) {
        return jdbcTemplate.query("SELECT * FROM attendance WHERE employee_id = ? ORDER BY work_date DESC",
                rowMapper, employeeId);
    }

    public List<Attendance> getByManager(int managerId) {
        return jdbcTemplate.query("""
                SELECT t.* FROM attendance t
                INNER JOIN employees e ON e.employee_id = t.employee_id
                WHERE e.manager_id = ? ORDER BY t.work_date DESC
                """, rowMapper, managerId);
    }

    public Attendance getByDate(int employeeId, java.time.LocalDate date) {
        return jdbcTemplate.query("SELECT * FROM attendance WHERE employee_id = ? AND work_date = ?",
                rowMapper, employeeId, date).stream().findFirst().orElse(null);
    }
}
