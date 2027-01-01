package com.workSync.workSync.services;

import com.workSync.workSync.repositories.EmployeeTaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ChecklistService {

    private static final List<String> ONBOARDING =
            List.of("Document Verification", "Access Setup", "Asset Assigned", "Active");
    private static final List<String> OFFBOARDING =
            List.of("Asset Returned", "Access Revoked", "Documents Cleared", "Inactive");

    private final EmployeeTaskRepository employeeTaskRepository;

    public ChecklistService(EmployeeTaskRepository employeeTaskRepository) {
        this.employeeTaskRepository = employeeTaskRepository;
    }

    public void startOnboarding(int employeeId) {
        create(employeeId, "ONBOARDING", ONBOARDING);
    }

    @Transactional
    public void startOffboarding(int employeeId) {
        create(employeeId, "OFFBOARDING", OFFBOARDING);
    }

    private void create(int employeeId, String type, List<String> steps) {
        if (employeeTaskRepository.countByType(employeeId, type) > 0) {
            throw new IllegalArgumentException("Checklist already exists");
        }
        for (String step : steps) {
            employeeTaskRepository.addStep(employeeId, type, step);
        }
    }
}
