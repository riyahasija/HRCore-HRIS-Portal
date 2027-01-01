package com.workSync.workSync.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/assets")
@PreAuthorize("hasRole('HR')")
public class AssetController {

    private final JdbcTemplate jdbc;

    public AssetController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // body: {"name": "Laptop 12", "type": "Laptop", "serialNo": "SN123"}
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Map<String, String> body) {
        jdbc.update("INSERT INTO assets (asset_name, asset_type, serial_no) VALUES (?, ?, ?)",
                body.get("name"), body.get("type"), body.get("serialNo"));
        return message("Asset created");
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return jdbc.queryForList("SELECT * FROM assets ORDER BY asset_id");
    }

    @PutMapping("/{id}/assign/{employeeId}")
    public ResponseEntity<?> assign(@PathVariable int id, @PathVariable int employeeId) {
        int rows = jdbc.update(
                "UPDATE assets SET assigned_to = ?, assigned_on = CURDATE() WHERE asset_id = ? AND assigned_to IS NULL",
                employeeId, id);
        return rows > 0 ? message("Assigned") : bad("Asset not found or already assigned");
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<?> giveBack(@PathVariable int id) {
        int rows = jdbc.update(
                "UPDATE assets SET assigned_to = NULL, assigned_on = NULL WHERE asset_id = ? AND assigned_to IS NOT NULL",
                id);
        return rows > 0 ? message("Returned") : bad("Asset is not assigned");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        int rows = jdbc.update("DELETE FROM assets WHERE asset_id = ? AND assigned_to IS NULL", id);
        return rows > 0 ? message("Deleted") : bad("Asset not found or still assigned");
    }

    private ResponseEntity<?> message(String text) {
        return ResponseEntity.ok(Map.of("message", text));
    }

    private ResponseEntity<?> bad(String text) {
        return ResponseEntity.badRequest().body(Map.of("message", text));
    }
}

