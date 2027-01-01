package com.workSync.workSync.repositories;

import com.workSync.workSync.models.LeaveType;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class LeaveTypeRepository {

    private final JdbcTemplate jdbcTemplate;

    public LeaveTypeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    RowMapper<LeaveType> rowMapper = (rs, rowNum) -> {
        LeaveType x = new LeaveType();
        x.setLeaveTypeId(rs.getInt("leave_type_id"));
        x.setName(rs.getString("name"));
        x.setYearlyQuota(rs.getInt("yearly_quota"));
        x.setPaid(rs.getBoolean("is_paid"));
        return x;
    };

    public int add(Object... values) {
        return DbHelper.insert(jdbcTemplate,
                "INSERT INTO leave_types (name, yearly_quota, is_paid) VALUES (?, ?, ?)", values);
    }

    public List<LeaveType> getAll() {
        return jdbcTemplate.query("SELECT * FROM leave_types ORDER BY leave_type_id", rowMapper);
    }

    public LeaveType getById(int id) {
        return jdbcTemplate.query("SELECT * FROM leave_types WHERE leave_type_id = ?", rowMapper, id)
                .stream().findFirst().orElse(null);
    }

    public void update(int id, Object... values) {
        Object[] args = java.util.Arrays.copyOf(values, values.length + 1);
        args[values.length] = id;
        jdbcTemplate.update("UPDATE leave_types SET name = ?, yearly_quota = ?, is_paid = ? WHERE leave_type_id = ?", args);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM leave_types WHERE leave_type_id = ?", id);
    }
}
