package com.workSync.workSync.controllers;

import com.workSync.workSync.dtos.DocumentRequestDTO;
import com.workSync.workSync.services.EmployeeDocumentService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/documents")
public class EmployeeDocumentController {

    private final EmployeeDocumentService employeeDocumentService;

    public EmployeeDocumentController(EmployeeDocumentService employeeDocumentService) {
        this.employeeDocumentService = employeeDocumentService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody DocumentRequestDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            int newId = employeeDocumentService.create(body, user);
            return ResponseEntity.ok(Map.of("message", "Created successfully", "id", newId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.ok(employeeDocumentService.getAll());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMine(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(employeeDocumentService.getMine(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id, @AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(employeeDocumentService.getOne(id, user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody DocumentRequestDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            employeeDocumentService.update(id, body, user);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id, @AuthenticationPrincipal UserDetails user) {
        try {
            employeeDocumentService.delete(id, user);
            return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}
