package com.workSync.workSync.services;

import com.workSync.workSync.dtos.EmployeeRegistrationDTO;
import com.workSync.workSync.dtos.EmployeeRequestDTO;
import com.workSync.workSync.models.Employee;
import com.workSync.workSync.repositories.AuthRepository;
import com.workSync.workSync.repositories.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EmployeeServiceTest {

    @Test
    void promotesAssignedManagerWhenRegisteringEmployee() {
        EmployeeRepository employeeRepository = mock(EmployeeRepository.class);
        AuthRepository authRepository = mock(AuthRepository.class);
        PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
        ChecklistService checklistService = mock(ChecklistService.class);
        EmployeeService service = new EmployeeService(
                employeeRepository, authRepository, passwordEncoder, checklistService);

        EmployeeRegistrationDTO body = new EmployeeRegistrationDTO();
        body.setUsername("new.employee");
        body.setEmail("new.employee@example.com");
        body.setPassword("password");
        body.setDepartmentId(3);
        body.setManagerId(8);
        body.setFullName("New Employee");
        body.setJoiningDate(LocalDate.of(2026, 1, 1));

        when(authRepository.usernameOrEmailExists(body.getUsername(), body.getEmail()))
                .thenReturn(false);
        when(employeeRepository.departmentExists(3)).thenReturn(true);
        when(employeeRepository.managerExists(8)).thenReturn(true);
        when(passwordEncoder.encode(body.getPassword())).thenReturn("encoded");
        when(authRepository.createEmployeeUser(
                body.getUsername(), "encoded", body.getEmail(), body.getPhone()))
                .thenReturn(20);
        when(employeeRepository.addEmployeeAndReturnId(any(Employee.class)))
                .thenReturn(21);

        service.registerEmployee(body);

        verify(authRepository).promoteToManager(8);
    }

    @Test
    void promotesAssignedManagerWhenUpdatingEmployee() {
        EmployeeRepository employeeRepository = mock(EmployeeRepository.class);
        AuthRepository authRepository = mock(AuthRepository.class);
        EmployeeService service = new EmployeeService(
                employeeRepository, authRepository, mock(PasswordEncoder.class),
                mock(ChecklistService.class));

        Employee existing = new Employee();
        existing.setEmployeeId(4);
        when(employeeRepository.getEmployeeById(4)).thenReturn(existing);
        when(employeeRepository.departmentExists(3)).thenReturn(true);
        when(employeeRepository.managerExists(8)).thenReturn(true);
        when(employeeRepository.updateEmployee(any(Employee.class))).thenReturn(true);

        EmployeeRequestDTO body = new EmployeeRequestDTO();
        body.setDepartmentId(3);
        body.setManagerId(8);
        body.setFullName("Updated Employee");
        body.setJoiningDate(LocalDate.of(2026, 1, 1));

        service.updateEmployee(4, body);

        verify(authRepository).promoteToManager(8);
    }
}
