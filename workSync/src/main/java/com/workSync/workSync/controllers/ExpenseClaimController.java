package com.workSync.workSync.controllers;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.FileSystemResource;
import java.io.IOException;
import java.nio.file.Path;
import com.workSync.workSync.dtos.DecisionDTO;
import com.workSync.workSync.dtos.ExpenseClaimRequestDTO;
import com.workSync.workSync.services.ExpenseClaimService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/expense-claims")
public class ExpenseClaimController {

    private final ExpenseClaimService expenseClaimService;

    public ExpenseClaimController(ExpenseClaimService expenseClaimService) {
        this.expenseClaimService = expenseClaimService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ExpenseClaimRequestDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            int newId = expenseClaimService.create(body, user);
            return ResponseEntity.ok(Map.of("message", "Created successfully", "id", newId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.ok(expenseClaimService.getAll());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMine(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(expenseClaimService.getMine(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/team")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> getTeam(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(expenseClaimService.getTeam(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id, @AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(expenseClaimService.getOne(id, user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody ExpenseClaimRequestDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            expenseClaimService.update(id, body, user);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id, @AuthenticationPrincipal UserDetails user) {
        try {
            expenseClaimService.delete(id, user);
            return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}/manager-decision")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> managerDecision(@PathVariable int id, @RequestBody DecisionDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            expenseClaimService.managerDecision(id, body, user);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}/hr-decision")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> hrDecision(@PathVariable int id, @RequestBody DecisionDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            expenseClaimService.hrDecision(id, body, user);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }


    @PostMapping("/{id}/receipt")
    public ResponseEntity<?> uploadReceipt(@PathVariable int id, @RequestParam("file") MultipartFile file,
                                           @AuthenticationPrincipal UserDetails user) throws IOException {
        try {
            expenseClaimService.uploadReceipt(id, file, user);
            return ResponseEntity.ok(Map.of("message", "Receipt uploaded"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/{id}/receipt")
    public ResponseEntity<?> getReceipt(@PathVariable int id, @AuthenticationPrincipal UserDetails user) {
        try {
            Path path = expenseClaimService.getReceipt(id, user);
            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=\"" + path.getFileName() + "\"")
                    .body(new FileSystemResource(path));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}
