package com.workSync.workSync.services;

import com.workSync.workSync.dtos.EmployeeRegistrationDTO;
import com.workSync.workSync.dtos.EmployeeRequestDTO;
import com.workSync.workSync.models.Employee;
import com.workSync.workSync.repositories.AuthRepository;
import com.workSync.workSync.repositories.EmployeeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;
    private final ChecklistService checklistService;

    public EmployeeService(
            EmployeeRepository employeeRepository,
            AuthRepository authRepository,
            PasswordEncoder passwordEncoder,
            ChecklistService checklistService
    ) {
        this.employeeRepository = employeeRepository;
        this.authRepository = authRepository;
        this.passwordEncoder = passwordEncoder;
        this.checklistService = checklistService;
    }

    @Transactional
    public int registerEmployee(EmployeeRegistrationDTO body) {

        if (body.getUsername() == null || body.getUsername().isBlank()
                || body.getEmail() == null || body.getEmail().isBlank()
                || body.getPassword() == null || body.getPassword().isBlank()) {
            throw new IllegalArgumentException(
                    "Username, email and password are required"
            );
        }

        validateEmployeeDetails(
                body.getFullName(), body.getJoiningDate(),
                body.getDepartmentId(), body.getManagerId()
        );

        if (authRepository.usernameOrEmailExists(
                body.getUsername(), body.getEmail())) {
            throw new IllegalArgumentException(
                    "Username or email already exists"
            );
        }

        if (body.getDepartmentId() != null &&
                !employeeRepository.departmentExists(body.getDepartmentId())) {
            throw new IllegalArgumentException("Department does not exist");
        }

        if (body.getManagerId() != null &&
                !employeeRepository.managerExists(body.getManagerId())) {
            throw new IllegalArgumentException("Manager does not exist");
        }

        // 1. Create login account with EMPLOYEE role
        String encodedPassword = passwordEncoder.encode(body.getPassword());

        int userId = authRepository.createEmployeeUser(
                body.getUsername(),
                encodedPassword,
                body.getEmail(),
                body.getPhone()
        );

        // 2. Create employee profile linked to that user
        Employee employee = new Employee();
        employee.setUserId(userId);
        employee.setDepartmentId(body.getDepartmentId());
        employee.setManagerId(body.getManagerId());
        employee.setFullName(body.getFullName());
        employee.setDesignation(body.getDesignation());
        employee.setJoiningDate(body.getJoiningDate());

        int employeeId = employeeRepository.addEmployeeAndReturnId(employee);
        if (body.getManagerId() != null) {
            authRepository.promoteToManager(body.getManagerId());
        }
        checklistService.startOnboarding(employeeId);
        return employeeId;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.getAllEmployees();
    }

    public Employee getEmployeeById(int employeeId) {
        Employee employee =
                employeeRepository.getEmployeeById(employeeId);

        if (employee == null) {
            throw new IllegalArgumentException("Employee not found");
        }

        return employee;
    }

    public Employee getMyEmployeeDetails(String username) {
        Employee employee =
                employeeRepository.getEmployeeByUsername(username);

        if (employee == null) {
            throw new IllegalArgumentException(
                    "No employee profile found for this account"
            );
        }

        return employee;
    }

    @Transactional
    public void updateEmployee(int employeeId, EmployeeRequestDTO body) {

        Employee existing = getEmployeeById(employeeId);

        validateEmployeeDetails(
                body.getFullName(),
                body.getJoiningDate(),
                body.getDepartmentId(),
                body.getManagerId()
        );

        if (body.getDepartmentId() != null &&
                !employeeRepository.departmentExists(body.getDepartmentId())) {
            throw new IllegalArgumentException("Department does not exist");
        }

        if (body.getManagerId() != null) {

            if (body.getManagerId() == employeeId) {
                throw new IllegalArgumentException(
                        "An employee cannot be their own manager"
                );
            }

            if (!employeeRepository.managerExists(body.getManagerId())) {
                throw new IllegalArgumentException("Manager does not exist");
            }
        }

        existing.setDepartmentId(body.getDepartmentId());
        existing.setManagerId(body.getManagerId());
        existing.setFullName(body.getFullName());
        existing.setDesignation(body.getDesignation());
        existing.setJoiningDate(body.getJoiningDate());

        boolean updated = employeeRepository.updateEmployee(existing);

        if (!updated) {
            throw new IllegalArgumentException("Employee update failed");
        }

        if (body.getManagerId() != null) {
            authRepository.promoteToManager(body.getManagerId());
        }
    }

    @Transactional
    public void deleteEmployee(int employeeId) {

        getEmployeeById(employeeId);

        boolean deactivated =
                employeeRepository.deactivateEmployee(employeeId);

        if (!deactivated) {
            throw new IllegalArgumentException(
                    "Employee could not be deactivated"
            );
        }
    }

    private void validateEmployeeDetails(
            String fullName,
            java.time.LocalDate joiningDate,
            Integer departmentId,
            Integer managerId
    ) {

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name is required");
        }

        if (joiningDate == null) {
            throw new IllegalArgumentException("Joining date is required");
        }
    }
}
