package com.workSync.workSync.services;

import com.workSync.workSync.models.Employee;
import com.workSync.workSync.repositories.EmployeeRepository;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class AccessService {

    private final EmployeeRepository employeeRepository;

    public AccessService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee current(UserDetails user) {
        Employee employee = findCurrent(user);
        if (employee == null) {
            throw new IllegalArgumentException("No employee profile found for this account");
        }
        return employee;
    }

    public Employee findCurrent(UserDetails user) {
        return employeeRepository.getEmployeeByUsername(user.getUsername());
    }

    public boolean isHr(UserDetails user) {
        return user.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_HR"));
    }

    public boolean isManagerOf(UserDetails user, int employeeId) {
        Employee target = employeeRepository.getEmployeeById(employeeId);
        return target != null && target.getManagerId() != null
                && target.getManagerId() == current(user).getEmployeeId();
    }

    public void requireOwner(UserDetails user, int employeeId) {
        if (current(user).getEmployeeId() != employeeId) {
            throw new AccessDeniedException("Not allowed");
        }
    }

    public void requireOwnerOrHr(UserDetails user, int employeeId) {
        if (!isHr(user)) {
            requireOwner(user, employeeId);
        }
    }

    public void requireEmployee(Integer employeeId) {
        if (employeeId == null || employeeRepository.getEmployeeById(employeeId) == null) {
            throw new IllegalArgumentException("Employee not found");
        }
    }
}
