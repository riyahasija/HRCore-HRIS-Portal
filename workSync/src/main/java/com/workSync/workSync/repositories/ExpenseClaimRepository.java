package com.workSync.workSync.repositories;

import com.workSync.workSync.models.ExpenseClaim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ExpenseClaimRepository {

    private final JdbcTemplate jdbcTemplate;

    public ExpenseClaimRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<ExpenseClaim> rowMapper = (rs, rowNum) -> {
        ExpenseClaim x = new ExpenseClaim();
        x.setClaimId(rs.getInt("claim_id"));
        x.setEmployeeId(rs.getInt("employee_id"));
        x.setCategory(rs.getString("category"));
        x.setAmount(rs.getBigDecimal("amount"));
        x.setExpenseDate(rs.getObject("expense_date", LocalDate.class));
        x.setReceiptPath(rs.getString("receipt_path"));
        x.setManagerStatus(rs.getString("manager_status"));
        x.setHrStatus(rs.getString("hr_status"));
        x.setReimbursedPayrollId(rs.getObject("reimbursed_payroll_id", Integer.class));
        return x;
    };

    public int add(Object... values) {
        return DbHelper.insert(jdbcTemplate,
                "INSERT INTO expense_claims (employee_id, category, amount, expense_date) VALUES (?, ?, ?, ?)", values);
    }

    public List<ExpenseClaim> getAll() {
        return jdbcTemplate.query("SELECT * FROM expense_claims ORDER BY claim_id", rowMapper);
    }

    public ExpenseClaim getById(int id) {
        return jdbcTemplate.query("SELECT * FROM expense_claims WHERE claim_id = ?", rowMapper, id)
                .stream().findFirst().orElse(null);
    }

    public void update(int id, Object... values) {
        Object[] args = java.util.Arrays.copyOf(values, values.length + 1);
        args[values.length] = id;
        jdbcTemplate.update("UPDATE expense_claims SET employee_id = ?, category = ?, amount = ?, expense_date = ? WHERE claim_id = ?", args);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM expense_claims WHERE claim_id = ?", id);
    }

    public List<ExpenseClaim> getByEmployee(int employeeId) {
        return jdbcTemplate.query("SELECT * FROM expense_claims WHERE employee_id = ? ORDER BY expense_date DESC",
                rowMapper, employeeId);
    }

    public List<ExpenseClaim> getByManager(int managerId) {
        return jdbcTemplate.query("""
                SELECT t.* FROM expense_claims t
                INNER JOIN employees e ON e.employee_id = t.employee_id
                WHERE e.manager_id = ? ORDER BY t.expense_date DESC
                """, rowMapper, managerId);
    }

    public boolean managerDecision(int id, String status) {
        return jdbcTemplate.update("""
                UPDATE expense_claims SET manager_status = ?
                WHERE claim_id = ? AND manager_status = 'PENDING' AND hr_status = 'PENDING'
                """, status, id) > 0;
    }

    public boolean hrDecision(int id, String status) {
        return jdbcTemplate.update("UPDATE expense_claims SET hr_status = ? WHERE claim_id = ? AND hr_status = 'PENDING'",
                status, id) > 0;
    }

    public BigDecimal unpaidTotal(int employeeId, java.time.LocalDate upTo) {
        return jdbcTemplate.queryForObject("""
                SELECT COALESCE(SUM(amount), 0) FROM expense_claims
                WHERE employee_id = ? AND hr_status = 'APPROVED'
                  AND reimbursed_payroll_id IS NULL AND expense_date <= ?
                """, BigDecimal.class, employeeId, upTo);
    }

    public void markReimbursed(int payrollId, int employeeId, java.time.LocalDate upTo) {
        jdbcTemplate.update("""
                UPDATE expense_claims SET reimbursed_payroll_id = ?
                WHERE employee_id = ? AND hr_status = 'APPROVED'
                  AND reimbursed_payroll_id IS NULL AND expense_date <= ?
                """, payrollId, employeeId, upTo);
    }

    public void unmarkReimbursed(int payrollId) {
        jdbcTemplate.update("UPDATE expense_claims SET reimbursed_payroll_id = NULL WHERE reimbursed_payroll_id = ?",
                payrollId);
    }

    public void setReceiptPath(int claimId, String path) {
        jdbcTemplate.update("UPDATE expense_claims SET receipt_path = ? WHERE claim_id = ?", path, claimId);
    }


    public void logReimbursed(int payrollId, int performedBy) {
        jdbcTemplate.update("""
                INSERT INTO audit_logs (entity_type, entity_id, action, performed_by)
                SELECT 'EXPENSE', claim_id, 'REIMBURSED', ? FROM expense_claims WHERE reimbursed_payroll_id = ?
                """, performedBy, payrollId);
    }
}
