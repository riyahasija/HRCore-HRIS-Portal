package com.workSync.workSync.services;

import com.workSync.workSync.repositories.EmployeeRepository;
import com.workSync.workSync.dtos.TaskRequestDTO;
import com.workSync.workSync.models.EmployeeTask;
import com.workSync.workSync.repositories.EmployeeTaskRepository;
import java.util.List;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeTaskService {

    private final EmployeeTaskRepository employeeTaskRepository;
    private final AccessService accessService;
    private final AuditService auditService;
    private final EmployeeRepository employeeRepository;

    public EmployeeTaskService(EmployeeTaskRepository employeeTaskRepository, AccessService accessService, AuditService auditService, EmployeeRepository employeeRepository) {
        this.employeeTaskRepository = employeeTaskRepository;
        this.accessService = accessService;
        this.auditService = auditService;
        this.employeeRepository = employeeRepository;
    }

    public EmployeeTask getById(int id) {
        EmployeeTask item = employeeTaskRepository.getById(id);
        if (item == null) {
            throw new IllegalArgumentException("EmployeeTask not found");
        }
        return item;
    }

    public List<EmployeeTask> getAll() { return employeeTaskRepository.getAll(); }

    public List<EmployeeTask> getMine(UserDetails user) {
        return employeeTaskRepository.getByEmployee(accessService.current(user).getEmployeeId());
    }

    public int create(TaskRequestDTO body) {
        accessService.requireEmployee(body.getEmployeeId());
        validate(body);
        return employeeTaskRepository.add(body.getEmployeeId(), body.getTaskType(), body.getTaskName(), "PENDING");
    }

    @Transactional
    public void update(int id, TaskRequestDTO body) {
        EmployeeTask t = getById(id);
        validate(body);
        employeeTaskRepository.update(id, t.getEmployeeId(), body.getTaskType(), body.getTaskName(), t.getStatus());
    }

    @Transactional
    public void updateStatus(int id, TaskRequestDTO body, UserDetails user) {
        EmployeeTask t = getById(id);
        String status = checkStatus(body.getStatus());
        if ("COMPLETED".equals(t.getStatus())) {
            throw new IllegalArgumentException("Task already completed");
        }
        if (employeeTaskRepository.countOpenBefore(t.getEmployeeId(), t.getTaskType(), t.getTaskId()) > 0) {
            throw new IllegalArgumentException("Complete the earlier steps first");
        }
        employeeTaskRepository.update(id, t.getEmployeeId(), t.getTaskType(), t.getTaskName(), status);
        auditService.log("TASK", id, status, accessService.current(user).getEmployeeId());

        // finishing the last offboarding step deactivates the account
        if ("OFFBOARDING".equals(t.getTaskType())
                && employeeTaskRepository.countOpen(t.getEmployeeId(), "OFFBOARDING") == 0) {
            employeeRepository.deactivateEmployee(t.getEmployeeId());
        }
    }

    public void delete(int id) {
        getById(id);
        employeeTaskRepository.delete(id);
    }

    private String checkStatus(String s) {
        if (!"PENDING".equals(s) && !"IN_PROGRESS".equals(s) && !"COMPLETED".equals(s)) {
            throw new IllegalArgumentException("Invalid status");
        }
        return s;
    }

    private void validate(TaskRequestDTO body) {
        if ((!"ONBOARDING".equals(body.getTaskType()) && !"OFFBOARDING".equals(body.getTaskType()))
                || body.getTaskName() == null || body.getTaskName().isBlank()) {
            throw new IllegalArgumentException("Valid task type and name are required");
        }
    }
}
