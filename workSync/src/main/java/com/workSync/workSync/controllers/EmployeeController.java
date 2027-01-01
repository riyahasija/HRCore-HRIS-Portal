
package com.workSync.workSync.controllers;

import com.workSync.workSync.dtos.EmployeeRegistrationDTO;
import com.workSync.workSync.dtos.EmployeeRequestDTO;
import com.workSync.workSync.models.Employee;
import com.workSync.workSync.services.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE: Register user account + employee profile
    @PostMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> registerEmployee(
            @RequestBody EmployeeRegistrationDTO body) {

        try {
            int employeeId = employeeService.registerEmployee(body);

            return ResponseEntity.ok(
                    Map.of(
                            "message", "Employee registered successfully",
                            "employeeId", employeeId
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // READ: Get all employees
    @GetMapping
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // READ: Get currently logged-in employee's profile
    @GetMapping("/me")
    public ResponseEntity<?> getMyEmployeeDetails(
            @AuthenticationPrincipal UserDetails userDetails) {

        try {
            Employee employee =
                    employeeService.getMyEmployeeDetails(
                            userDetails.getUsername()
                    );

            return ResponseEntity.ok(employee);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // READ: Get employee by employee ID
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> getEmployeeById(
            @PathVariable int id) {

        try {
            return ResponseEntity.ok(
                    employeeService.getEmployeeById(id)
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // UPDATE: Update employee profile
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> updateEmployee(
            @PathVariable int id,
            @RequestBody EmployeeRequestDTO body) {

        try {
            employeeService.updateEmployee(id, body);

            return ResponseEntity.ok(
                    Map.of("message", "Employee updated successfully")
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // DELETE: Deactivate employee account
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<?> deleteEmployee(
            @PathVariable int id) {

        try {
            employeeService.deleteEmployee(id);

            return ResponseEntity.ok(
                    Map.of("message", "Employee deactivated successfully")
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }
}
