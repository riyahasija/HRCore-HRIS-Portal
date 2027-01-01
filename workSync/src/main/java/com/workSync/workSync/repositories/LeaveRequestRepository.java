package com.workSync.workSync.repositories;

import com.workSync.workSync.models.LeaveBalance;
import com.workSync.workSync.models.LeaveRequest;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class LeaveRequestRepository {

    private final JdbcTemplate jdbcTemplate;

    public LeaveRequestRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<LeaveRequest> rowMapper = (rs, rowNum) -> {
        LeaveRequest x = new LeaveRequest();
        x.setRequestId(rs.getInt("request_id"));
        x.setEmployeeId(rs.getInt("employee_id"));
        x.setLeaveTypeId(rs.getInt("leave_type_id"));
        x.setStartDate(rs.getObject("start_date", LocalDate.class));
        x.setEndDate(rs.getObject("end_date", LocalDate.class));
        x.setTotalDays(rs.getBigDecimal("total_days"));
        x.setReason(rs.getString("reason"));
        x.setManagerStatus(rs.getString("manager_status"));
        x.setHrStatus(rs.getString("hr_status"));
        return x;
    };

    public int add(Object... values) {
        return DbHelper.insert(jdbcTemplate,
                "INSERT INTO leave_requests (employee_id, leave_type_id, start_date, end_date, total_days, reason) VALUES (?, ?, ?, ?, ?, ?)", values);
    }

    public List<LeaveRequest> getAll() {
        return jdbcTemplate.query("SELECT * FROM leave_requests ORDER BY request_id", rowMapper);
    }

    public LeaveRequest getById(int id) {
        return jdbcTemplate.query("SELECT * FROM leave_requests WHERE request_id = ?", rowMapper, id)
                .stream().findFirst().orElse(null);
    }

    public void update(int id, Object... values) {
        Object[] args = java.util.Arrays.copyOf(values, values.length + 1);
        args[values.length] = id;
        jdbcTemplate.update("UPDATE leave_requests SET employee_id = ?, leave_type_id = ?, start_date = ?, end_date = ?, total_days = ?, reason = ? WHERE request_id = ?", args);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM leave_requests WHERE request_id = ?", id);
    }

    public List<LeaveRequest> getByEmployee(int employeeId) {
        return jdbcTemplate.query("SELECT * FROM leave_requests WHERE employee_id = ? ORDER BY start_date DESC",
                rowMapper, employeeId);
    }

    public List<LeaveRequest> getByManager(int managerId) {
        return jdbcTemplate.query("""
                SELECT t.* FROM leave_requests t
                INNER JOIN employees e ON e.employee_id = t.employee_id
                WHERE e.manager_id = ? ORDER BY t.start_date DESC
                """, rowMapper, managerId);
    }

    public boolean managerDecision(int id, String status) {
        return jdbcTemplate.update("""
                UPDATE leave_requests SET manager_status = ?
                WHERE request_id = ? AND manager_status = 'PENDING' AND hr_status = 'PENDING'
                """, status, id) > 0;
    }

    public boolean hrDecision(int id, String status) {
        return jdbcTemplate.update("UPDATE leave_requests SET hr_status = ? WHERE request_id = ? AND hr_status = 'PENDING'",
                status, id) > 0;
    }

    public boolean overlaps(int employeeId, LocalDate start, LocalDate end, int ignoreId) {
        Integer count = jdbcTemplate.queryForObject("""
                SELECT COUNT(*) FROM leave_requests
                WHERE employee_id = ? AND request_id <> ? AND start_date <= ? AND end_date >= ?
                  AND manager_status <> 'REJECTED' AND hr_status <> 'REJECTED'
                """, Integer.class, employeeId, ignoreId, end, start);
        return count != null && count > 0;
    }

    public List<LeaveBalance> getBalances(int employeeId, int year) {
        return jdbcTemplate.query("""
                SELECT t.leave_type_id, t.name, t.yearly_quota, COALESCE(SUM(r.total_days), 0) AS used
                FROM leave_types t
                LEFT JOIN leave_requests r ON r.leave_type_id = t.leave_type_id
                    AND r.employee_id = ? AND r.hr_status = 'APPROVED' AND YEAR(r.start_date) = ?
                GROUP BY t.leave_type_id, t.name, t.yearly_quota
                """, (rs, rowNum) -> {
            LeaveBalance b = new LeaveBalance();
            b.setLeaveTypeId(rs.getInt("leave_type_id"));
            b.setName(rs.getString("name"));
            b.setYearlyQuota(rs.getInt("yearly_quota"));
            b.setUsed(rs.getBigDecimal("used"));
            b.setRemaining(java.math.BigDecimal.valueOf(b.getYearlyQuota()).subtract(b.getUsed()));
            return b;
        }, employeeId, year);
    }


    public BigDecimal pendingDays(int employeeId, int leaveTypeId, int year, int ignoreId) {
        return jdbcTemplate.queryForObject("""
                SELECT COALESCE(SUM(total_days), 0) FROM leave_requests
                WHERE employee_id = ? AND leave_type_id = ? AND YEAR(start_date) = ? AND request_id <> ?
                  AND hr_status = 'PENDING' AND manager_status <> 'REJECTED'
                """, BigDecimal.class, employeeId, leaveTypeId, year, ignoreId);
    }

    // teammates (same manager) with pending or approved leave on the same dates
    public List<LeaveRequest> teamConflicts(int requestId) {
        return jdbcTemplate.query("""
                SELECT o.* FROM leave_requests r
                INNER JOIN employees me ON me.employee_id = r.employee_id
                INNER JOIN employees mate ON mate.manager_id = me.manager_id AND mate.employee_id <> me.employee_id
                INNER JOIN leave_requests o ON o.employee_id = mate.employee_id
                    AND o.start_date <= r.end_date AND o.end_date >= r.start_date
                WHERE r.request_id = ? AND o.manager_status <> 'REJECTED' AND o.hr_status <> 'REJECTED'
                """, rowMapper, requestId);
    }

    // approved unpaid leave days that fall inside the given period
    public BigDecimal unpaidDays(int employeeId, LocalDate from, LocalDate to) {
        return jdbcTemplate.queryForObject("""
                SELECT COALESCE(SUM(DATEDIFF(LEAST(r.end_date, ?), GREATEST(r.start_date, ?)) + 1), 0)
                FROM leave_requests r
                INNER JOIN leave_types t ON t.leave_type_id = r.leave_type_id
                WHERE r.employee_id = ? AND t.is_paid = FALSE AND r.hr_status = 'APPROVED'
                  AND r.start_date <= ? AND r.end_date >= ?
                """, BigDecimal.class, to, from, employeeId, to, from);
    }
}
