package com.workSync.workSync.controllers;

import com.workSync.workSync.dtos.DecisionDTO;
import com.workSync.workSync.dtos.LeaveRequestDTO;
import com.workSync.workSync.services.LeaveRequestService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leave-requests")
public class LeaveRequestController {

    private final LeaveRequestService leaveRequestService;

    public LeaveRequestController(LeaveRequestService leaveRequestService) {
        this.leaveRequestService = leaveRequestService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody LeaveRequestDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            int newId = leaveRequestService.create(body, user);
            return ResponseEntity.ok(Map.of("message", "Created successfully", "id", newId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.ok(leaveRequestService.getAll());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMine(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(leaveRequestService.getMine(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/team")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> getTeam(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(leaveRequestService.getTeam(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/balance/me")
    public ResponseEntity<?> getMyBalances(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(leaveRequestService.getMyBalances(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id, @AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(leaveRequestService.getOne(id, user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody LeaveRequestDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            leaveRequestService.update(id, body, user);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id, @AuthenticationPrincipal UserDetails user) {
        try {
            leaveRequestService.delete(id, user);
            return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}/manager-decision")
    public ResponseEntity<?> managerDecision(@PathVariable int id, @RequestBody DecisionDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            leaveRequestService.managerDecision(id, body, user);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}/hr-decision")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> hrDecision(@PathVariable int id, @RequestBody DecisionDTO body, @AuthenticationPrincipal UserDetails user) {
        try {
            leaveRequestService.hrDecision(id, body, user);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }


    @GetMapping("/{id}/conflicts")
    public ResponseEntity<?> getConflicts(@PathVariable int id, @AuthenticationPrincipal UserDetails user) {
        return ResponseEntity.ok(leaveRequestService.getConflicts(id, user));
    }
}
