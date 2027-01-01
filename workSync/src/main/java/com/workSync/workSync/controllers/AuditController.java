package com.workSync.workSync.controllers;

import com.workSync.workSync.services.AuditService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/audit")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    // entityType: LEAVE, EXPENSE, TASK
    @GetMapping("/{entityType}/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> history(@PathVariable String entityType, @PathVariable int id) {
        return ResponseEntity.ok(auditService.history(entityType.toUpperCase(), id));
    }
}
