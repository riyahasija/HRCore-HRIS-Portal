package com.workSync.workSync.controllers;

import com.workSync.workSync.dtos.AttendanceRequestDTO;
import com.workSync.workSync.services.AttendanceService;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/check-in")
    public ResponseEntity<?> checkIn(@AuthenticationPrincipal UserDetails user) {
        try {
            int newId = attendanceService.checkIn(user);
            return ResponseEntity.ok(Map.of("message", "Created successfully", "id", newId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/check-out")
    public ResponseEntity<?> checkOut(@AuthenticationPrincipal UserDetails user) {
        try {
            attendanceService.checkOut(user);
            return ResponseEntity.ok(Map.of("message", "Checked out"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> getAll() {
        try {
            return ResponseEntity.ok(attendanceService.getAll());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMine(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(attendanceService.getMine(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/team")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<?> getTeam(@AuthenticationPrincipal UserDetails user) {
        try {
            return ResponseEntity.ok(attendanceService.getTeam(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody AttendanceRequestDTO body) {
        try {
            attendanceService.update(id, body);
            return ResponseEntity.ok(Map.of("message", "Updated successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> delete(@PathVariable int id) {
        try {
            attendanceService.delete(id);
            return ResponseEntity.ok(Map.of("message", "Deleted successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}
