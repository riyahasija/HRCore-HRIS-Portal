package com.workSync.workSync.controllers;

import com.workSync.workSync.models.Employee;
import com.workSync.workSync.repositories.EmployeeRepository;
import com.workSync.workSync.services.AccessService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/team")
public class TeamController {

    private final EmployeeRepository employeeRepository;
    private final AccessService accessService;

    public TeamController(EmployeeRepository employeeRepository, AccessService accessService) {
        this.employeeRepository = employeeRepository;
        this.accessService = accessService;
    }

    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public List<Employee> myTeam(@AuthenticationPrincipal UserDetails user) {
        Integer managerId = accessService.current(user).getEmployeeId();
        return employeeRepository.getAllEmployees().stream()
                .filter(e -> managerId.equals(e.getManagerId()))
                .toList();
    }
}
