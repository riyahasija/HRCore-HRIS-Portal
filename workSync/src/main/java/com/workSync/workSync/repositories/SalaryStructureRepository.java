package com.workSync.workSync.repositories;

import com.workSync.workSync.models.SalaryStructure;
import java.time.LocalDate;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class SalaryStructureRepository {

    private final JdbcTemplate jdbcTemplate;

    public SalaryStructureRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<SalaryStructure> rowMapper = (rs, rowNum) -> {
        SalaryStructure x = new SalaryStructure();
        x.setSalaryId(rs.getInt("salary_id"));
        x.setEmployeeId(rs.getInt("employee_id"));
        x.setBasic(rs.getBigDecimal("basic"));
        x.setHra(rs.getBigDecimal("hra"));
        x.setAllowances(rs.getBigDecimal("allowances"));
        x.setEffectiveFrom(rs.getObject("effective_from", LocalDate.class));
        return x;
    };

    public int add(Object... values) {
        return DbHelper.insert(jdbcTemplate,
                "INSERT INTO salary_structures (employee_id, basic, hra, allowances, effective_from) VALUES (?, ?, ?, ?, ?)", values);
    }

    public List<SalaryStructure> getAll() {
        return jdbcTemplate.query("SELECT * FROM salary_structures ORDER BY salary_id", rowMapper);
    }

    public SalaryStructure getById(int id) {
        return jdbcTemplate.query("SELECT * FROM salary_structures WHERE salary_id = ?", rowMapper, id)
                .stream().findFirst().orElse(null);
    }

    public void update(int id, Object... values) {
        Object[] args = java.util.Arrays.copyOf(values, values.length + 1);
        args[values.length] = id;
        jdbcTemplate.update("UPDATE salary_structures SET employee_id = ?, basic = ?, hra = ?, allowances = ?, effective_from = ? WHERE salary_id = ?", args);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM salary_structures WHERE salary_id = ?", id);
    }

    public List<SalaryStructure> getByEmployee(int employeeId) {
        return jdbcTemplate.query("SELECT * FROM salary_structures WHERE employee_id = ? ORDER BY effective_from DESC",
                rowMapper, employeeId);
    }

    public SalaryStructure getEffective(int employeeId, LocalDate date) {
        return jdbcTemplate.query("""
                SELECT * FROM salary_structures
                WHERE employee_id = ? AND effective_from <= ?
                ORDER BY effective_from DESC, salary_id DESC LIMIT 1
                """, rowMapper, employeeId, date).stream().findFirst().orElse(null);
    }
}
