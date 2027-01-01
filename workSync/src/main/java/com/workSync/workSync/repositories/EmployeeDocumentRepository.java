package com.workSync.workSync.repositories;

import com.workSync.workSync.models.EmployeeDocument;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDocumentRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeDocumentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<EmployeeDocument> rowMapper = (rs, rowNum) -> {
        EmployeeDocument x = new EmployeeDocument();
        x.setDocumentId(rs.getInt("document_id"));
        x.setEmployeeId(rs.getInt("employee_id"));
        x.setDocType(rs.getString("doc_type"));
        x.setFilePath(rs.getString("file_path"));
        return x;
    };

    public int add(Object... values) {
        return DbHelper.insert(jdbcTemplate,
                "INSERT INTO employee_documents (employee_id, doc_type, file_path) VALUES (?, ?, ?)", values);
    }

    public List<EmployeeDocument> getAll() {
        return jdbcTemplate.query("SELECT * FROM employee_documents ORDER BY document_id", rowMapper);
    }

    public EmployeeDocument getById(int id) {
        return jdbcTemplate.query("SELECT * FROM employee_documents WHERE document_id = ?", rowMapper, id)
                .stream().findFirst().orElse(null);
    }

    public void update(int id, Object... values) {
        Object[] args = java.util.Arrays.copyOf(values, values.length + 1);
        args[values.length] = id;
        jdbcTemplate.update("UPDATE employee_documents SET employee_id = ?, doc_type = ?, file_path = ? WHERE document_id = ?", args);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM employee_documents WHERE document_id = ?", id);
    }

    public List<EmployeeDocument> getByEmployee(int employeeId) {
        return jdbcTemplate.query("SELECT * FROM employee_documents WHERE employee_id = ? ORDER BY document_id DESC",
                rowMapper, employeeId);
    }
}
