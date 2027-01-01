package com.workSync.workSync.repositories;

import com.workSync.workSync.models.PayrollRecord;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class PayrollRecordRepository {

    private final JdbcTemplate jdbcTemplate;

    public PayrollRecordRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<PayrollRecord> rowMapper = (rs, rowNum) -> {
        PayrollRecord x = new PayrollRecord();
        x.setPayrollId(rs.getInt("payroll_id"));
        x.setEmployeeId(rs.getInt("employee_id"));
        x.setMonth(rs.getInt("month"));
        x.setYear(rs.getInt("year"));
        x.setGrossPay(rs.getBigDecimal("gross_pay"));
        x.setDeductions(rs.getBigDecimal("deductions"));
        x.setNetPay(rs.getBigDecimal("net_pay"));
        x.setPayslipPath(rs.getString("payslip_path"));
        x.setLop(rs.getBigDecimal("lop"));
        x.setReimbursement(rs.getBigDecimal("reimbursement"));
        return x;
    };

    public int add(Object... values) {
        return DbHelper.insert(jdbcTemplate,
                "INSERT INTO payroll_records (employee_id, month, year, gross_pay, deductions, net_pay, payslip_path) VALUES (?, ?, ?, ?, ?, ?, ?)", values);
    }

    public List<PayrollRecord> getAll() {
        return jdbcTemplate.query("SELECT * FROM payroll_records ORDER BY payroll_id", rowMapper);
    }

    public PayrollRecord getById(int id) {
        return jdbcTemplate.query("SELECT * FROM payroll_records WHERE payroll_id = ?", rowMapper, id)
                .stream().findFirst().orElse(null);
    }

    public void update(int id, Object... values) {
        Object[] args = java.util.Arrays.copyOf(values, values.length + 1);
        args[values.length] = id;
        jdbcTemplate.update("UPDATE payroll_records SET employee_id = ?, month = ?, year = ?, gross_pay = ?, deductions = ?, net_pay = ?, payslip_path = ? WHERE payroll_id = ?", args);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM payroll_records WHERE payroll_id = ?", id);
    }

    public List<PayrollRecord> getByEmployee(int employeeId) {
        return jdbcTemplate.query("SELECT * FROM payroll_records WHERE employee_id = ? ORDER BY year DESC, month DESC",
                rowMapper, employeeId);
    }


    public void setBreakup(int id, java.math.BigDecimal lop, java.math.BigDecimal reimbursement) {
        jdbcTemplate.update("UPDATE payroll_records SET lop = ?, reimbursement = ? WHERE payroll_id = ?",
                lop, reimbursement, id);
    }
}
