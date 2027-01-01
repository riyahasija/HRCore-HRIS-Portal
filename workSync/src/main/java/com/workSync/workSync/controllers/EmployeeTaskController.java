package com.workSync.workSync.controllers;

import com.workSync.workSync.services.ChecklistService;
import com.workSync.workSync.dtos.TaskRequestDTO;
import com.workSync.workSync.services.EmployeeTaskService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
public class EmployeeTaskController {

    private final EmployeeTaskService employeeTaskService;

    private final ChecklistService checklistService;

    public EmployeeTaskController(EmployeeTaskService employeeTaskService, ChecklistService checklistService) {
        this.checklistService = checklistService;
        this.employeeTaskService = employeeTaskService;
    }

    @PostMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> create(@RequestBody TaskRequestDTO body) {
        try {
            int newId = employeeTaskService.create(body);
            return ResponseEntity.ok(Map.of("message", "Created successfully", "id", newId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.ok(employeeTaskService.getAll());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMine(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(employeeTaskService.getMine(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> getById(@PathVariable int id) {
        try {
            return ResponseEntity.ok(employeeTaskService.getById(id));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody TaskRequestDTO body) {
        try {
            employeeTaskService.update(id, body);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> updateStatus(@PathVariable int id, @RequestBody TaskRequestDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            employeeTaskService.updateStatus(id, body, user);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> delete(@PathVariable int id) {
        try {
            employeeTaskService.delete(id);
            return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }


    @PostMapping("/offboard/{employeeId}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> offboard(@PathVariable int employeeId) {
        try {
            checklistService.startOffboarding(employeeId);
            return ResponseEntity.ok(Map.of("message", "Offboarding started"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}
