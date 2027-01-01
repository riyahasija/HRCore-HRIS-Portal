package com.workSync.workSync.services;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class AuditService {

    private final JdbcTemplate jdbcTemplate;

    public AuditService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void log(String entityType, int entityId, String action, int performedBy) {
        jdbcTemplate.update("INSERT INTO audit_logs (entity_type, entity_id, action, performed_by) VALUES (?, ?, ?, ?)",
                entityType, entityId, action, performedBy);
    }

    public List<Map<String, Object>> history(String entityType, int entityId) {
        return jdbcTemplate.queryForList("""
                SELECT a.action, e.full_name AS performedBy, a.performed_at AS performedAt
                FROM audit_logs a
                INNER JOIN employees e ON e.employee_id = a.performed_by
                WHERE a.entity_type = ? AND a.entity_id = ?
                ORDER BY a.audit_id
                """, entityType, entityId);
    }
}
