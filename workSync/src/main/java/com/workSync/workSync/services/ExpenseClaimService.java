package com.workSync.workSync.services;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import com.workSync.workSync.dtos.DecisionDTO;
import com.workSync.workSync.dtos.ExpenseClaimRequestDTO;
import com.workSync.workSync.models.ExpenseClaim;
import com.workSync.workSync.repositories.EmployeeRepository;
import com.workSync.workSync.repositories.ExpenseClaimRepository;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExpenseClaimService {

    private final ExpenseClaimRepository expenseClaimRepository;
    private final EmployeeRepository employeeRepository;
    private final AccessService accessService;
    private final AuditService auditService;

    public ExpenseClaimService(ExpenseClaimRepository expenseClaimRepository, EmployeeRepository employeeRepository, AccessService accessService, AuditService auditService) {
        this.expenseClaimRepository = expenseClaimRepository;
        this.employeeRepository = employeeRepository;
        this.accessService = accessService;
        this.auditService = auditService;
    }

    public ExpenseClaim getById(int id) {
        ExpenseClaim item = expenseClaimRepository.getById(id);
        if (item == null) {
            throw new IllegalArgumentException("ExpenseClaim not found");
        }
        return item;
    }

    public List<ExpenseClaim> getAll() { return expenseClaimRepository.getAll(); }

    public List<ExpenseClaim> getMine(UserDetails user) {
        return expenseClaimRepository.getByEmployee(accessService.current(user).getEmployeeId());
    }

    public List<ExpenseClaim> getTeam(UserDetails user) {
        return expenseClaimRepository.getByManager(accessService.current(user).getEmployeeId());
    }

    public ExpenseClaim getOne(int id, UserDetails user) {
        ExpenseClaim item = getById(id);
        if (!accessService.isManagerOf(user, item.getEmployeeId())) {
            accessService.requireOwnerOrHr(user, item.getEmployeeId());
        }
        return item;
    }

    @Transactional
    public void managerDecision(int id, DecisionDTO body, UserDetails user) {
        ExpenseClaim item = getById(id);
        if (!accessService.isManagerOf(user, item.getEmployeeId())) {
            throw new AccessDeniedException("Not your team member");
        }
        if (!expenseClaimRepository.managerDecision(id, decision(body))) {
            throw new IllegalArgumentException("Already decided");
        }
        auditService.log("EXPENSE", id, "MANAGER_" + body.getStatus(), accessService.current(user).getEmployeeId());
    }

    @Transactional
    public void hrDecision(int id, DecisionDTO body, UserDetails user) {
        ExpenseClaim item = getById(id);
        if (accessService.current(user).getEmployeeId() == item.getEmployeeId()) {
            throw new AccessDeniedException("You cannot decide your own request");
        }
        String status = decision(body);
        Integer managerId = employeeRepository.getEmployeeById(item.getEmployeeId()).getManagerId();
        if ("REJECTED".equals(item.getManagerStatus())) {
            throw new IllegalArgumentException("Manager has rejected this");
        }
        if (managerId != null && !"APPROVED".equals(item.getManagerStatus())) {
            throw new IllegalArgumentException("Waiting for manager approval");
        }
        if (!expenseClaimRepository.hrDecision(id, status)) {
            throw new IllegalArgumentException("Already decided");
        }
        auditService.log("EXPENSE", id, "HR_" + body.getStatus(), accessService.current(user).getEmployeeId());
    }

    private String decision(DecisionDTO body) {
        String status = body.getStatus();
        if (!"APPROVED".equals(status) && !"REJECTED".equals(status)) {
            throw new IllegalArgumentException("Status must be APPROVED or REJECTED");
        }
        return status;
    }

    private ExpenseClaim editable(int id, UserDetails user) {
        ExpenseClaim item = getById(id);
        accessService.requireOwner(user, item.getEmployeeId());
        if (!"PENDING".equals(item.getManagerStatus()) || !"PENDING".equals(item.getHrStatus())) {
            throw new IllegalArgumentException("Only pending items can be changed");
        }
        return item;
    }

    @Transactional
    public void delete(int id, UserDetails user) {
        editable(id, user);
        expenseClaimRepository.delete(id);
        auditService.log("EXPENSE", id, "DELETED", accessService.current(user).getEmployeeId());
    }

    public int create(ExpenseClaimRequestDTO body, UserDetails user) {
        validate(body);
        int employeeId = accessService.current(user).getEmployeeId();
        int newId = expenseClaimRepository.add(employeeId, body.getCategory(),
                body.getAmount(), body.getExpenseDate());
        auditService.log("EXPENSE", newId, "SUBMITTED", employeeId);
        return newId;
    }

    @Transactional
    public void update(int id, ExpenseClaimRequestDTO body, UserDetails user) {
        ExpenseClaim item = editable(id, user);
        validate(body);
        expenseClaimRepository.update(id, item.getEmployeeId(), body.getCategory(),
                body.getAmount(), body.getExpenseDate());
        auditService.log("EXPENSE", id, "EDITED", item.getEmployeeId());
    }

    private void validate(ExpenseClaimRequestDTO body) {
        if (body.getCategory() == null || body.getCategory().isBlank() || body.getExpenseDate() == null
                || body.getAmount() == null || body.getAmount().signum() <= 0) {
            throw new IllegalArgumentException("Category, date and a positive amount are required");
        }
    }


    public void uploadReceipt(int id, MultipartFile file, UserDetails user) throws IOException {
        editable(id, user);
        String name = file.getOriginalFilename() == null ? "" : file.getOriginalFilename().toLowerCase();
        String ext = name.substring(name.lastIndexOf('.') + 1);
        if (file.isEmpty() || !List.of("pdf", "jpg", "jpeg", "png").contains(ext)) {
            throw new IllegalArgumentException("Upload a PDF, JPG or PNG");
        }
        Path folder = Path.of("uploads", "receipts").toAbsolutePath();
        Files.createDirectories(folder);
        Path target = folder.resolve(UUID.randomUUID() + "." + ext);
        file.transferTo(target);
        expenseClaimRepository.setReceiptPath(id, target.toString());
    }

    public Path getReceipt(int id, UserDetails user) {
        ExpenseClaim item = getOne(id, user);
        if (item.getReceiptPath() == null) {
            throw new IllegalArgumentException("No receipt uploaded");
        }
        return Path.of(item.getReceiptPath());
    }
}
