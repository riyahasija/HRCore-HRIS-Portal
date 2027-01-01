package com.workSync.workSync.controllers;

import com.workSync.workSync.dtos.PayrollCreationResult;
import com.workSync.workSync.dtos.PayrollRequestDTO;
import com.workSync.workSync.services.PayrollRecordService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payroll")
public class PayrollRecordController {

    private final PayrollRecordService payrollRecordService;

    public PayrollRecordController(PayrollRecordService payrollRecordService) {
        this.payrollRecordService = payrollRecordService;
    }

    @PostMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> create(@RequestBody PayrollRequestDTO body,
                                    @AuthenticationPrincipal UserDetails user) {
        try {
            PayrollCreationResult result = payrollRecordService.create(body, user);
            if (result.warning() != null) {
                return ResponseEntity.ok(Map.of(
                        "message", "Created successfully",
                        "id", result.id(),
                        "warning", result.warning()));
            }
            return ResponseEntity.ok(Map.of("message", "Created successfully", "id", result.id()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.ok(payrollRecordService.getAll());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMine(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(payrollRecordService.getMine(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id, @AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(payrollRecordService.getOne(id, user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody PayrollRequestDTO body) {
        try {
            payrollRecordService.update(id, body);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> delete(@PathVariable int id) {
        try {
            payrollRecordService.delete(id);
            return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}
