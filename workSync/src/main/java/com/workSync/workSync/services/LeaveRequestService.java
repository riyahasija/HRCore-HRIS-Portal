package com.workSync.workSync.services;

import com.workSync.workSync.dtos.DecisionDTO;
import com.workSync.workSync.dtos.LeaveRequestDTO;
import com.workSync.workSync.models.LeaveBalance;
import com.workSync.workSync.models.LeaveRequest;
import com.workSync.workSync.repositories.EmployeeRepository;
import com.workSync.workSync.repositories.LeaveRequestRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LeaveRequestService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;
    private final AccessService accessService;
    private final AuditService auditService;

    public LeaveRequestService(LeaveRequestRepository leaveRequestRepository, EmployeeRepository employeeRepository, AccessService accessService, AuditService auditService) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.employeeRepository = employeeRepository;
        this.accessService = accessService;
        this.auditService = auditService;
    }

    public LeaveRequest getById(int id) {
        LeaveRequest item = leaveRequestRepository.getById(id);
        if (item == null) {
            throw new IllegalArgumentException("LeaveRequest not found");
        }
        return item;
    }

    public List<LeaveRequest> getAll() { return leaveRequestRepository.getAll(); }

    public List<LeaveRequest> getMine(UserDetails user) {
        return leaveRequestRepository.getByEmployee(accessService.current(user).getEmployeeId());
    }

    public List<LeaveRequest> getTeam(UserDetails user) {
        List<LeaveRequest> team = leaveRequestRepository.getByManager(accessService.current(user).getEmployeeId());
        team.forEach(r -> r.setTeamConflict(!leaveRequestRepository.teamConflicts(r.getRequestId()).isEmpty()));
        return team;
    }

    public LeaveRequest getOne(int id, UserDetails user) {
        LeaveRequest item = getById(id);
        if (!accessService.isManagerOf(user, item.getEmployeeId())) {
            accessService.requireOwnerOrHr(user, item.getEmployeeId());
        }
        return item;
    }

    @Transactional
    public void managerDecision(int id, DecisionDTO body, UserDetails user) {
        LeaveRequest item = getById(id);
        if (!accessService.isManagerOf(user, item.getEmployeeId())) {
            throw new AccessDeniedException("Not your team member");
        }
        if (!leaveRequestRepository.managerDecision(id, decision(body))) {
            throw new IllegalArgumentException("Already decided");
        }
        auditService.log("LEAVE", id, "MANAGER_" + body.getStatus(), accessService.current(user).getEmployeeId());
    }

    @Transactional
    public void hrDecision(int id, DecisionDTO body, UserDetails user) {
        LeaveRequest item = getById(id);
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
        if (!leaveRequestRepository.hrDecision(id, status)) {
            throw new IllegalArgumentException("Already decided");
        }
        auditService.log("LEAVE", id, "HR_" + body.getStatus(), accessService.current(user).getEmployeeId());
    }

    private String decision(DecisionDTO body) {
        String status = body.getStatus();
        if (!"APPROVED".equals(status) && !"REJECTED".equals(status)) {
            throw new IllegalArgumentException("Status must be APPROVED or REJECTED");
        }
        return status;
    }

    private LeaveRequest editable(int id, UserDetails user) {
        LeaveRequest item = getById(id);
        accessService.requireOwner(user, item.getEmployeeId());
        if (!"PENDING".equals(item.getManagerStatus()) || !"PENDING".equals(item.getHrStatus())) {
            throw new IllegalArgumentException("Only pending items can be changed");
        }
        return item;
    }

    @Transactional
    public void delete(int id, UserDetails user) {
        editable(id, user);
        leaveRequestRepository.delete(id);
        auditService.log("LEAVE", id, "DELETED", accessService.current(user).getEmployeeId());
    }

    public List<LeaveBalance> getMyBalances(UserDetails user) {
        return leaveRequestRepository.getBalances(accessService.current(user).getEmployeeId(), java.time.LocalDate.now().getYear());
    }

    @Transactional
    public int create(LeaveRequestDTO body, UserDetails user) {
        int employeeId = accessService.current(user).getEmployeeId();
        BigDecimal days = validate(body, employeeId, 0);
        int newId = leaveRequestRepository.add(employeeId, body.getLeaveTypeId(), body.getStartDate(),
                body.getEndDate(), days, body.getReason());
        auditService.log("LEAVE", newId, "SUBMITTED", employeeId);
        return newId;
    }

    @Transactional
    public void update(int id, LeaveRequestDTO body, UserDetails user) {
        LeaveRequest item = editable(id, user);
        BigDecimal days = validate(body, item.getEmployeeId(), id);
        leaveRequestRepository.update(id, item.getEmployeeId(), body.getLeaveTypeId(), body.getStartDate(),
                body.getEndDate(), days, body.getReason());
        auditService.log("LEAVE", id, "EDITED", item.getEmployeeId());
    }

    private BigDecimal validate(LeaveRequestDTO body, int employeeId, int ignoreId) {
        if (body.getLeaveTypeId() == null || body.getStartDate() == null || body.getEndDate() == null
                || body.getEndDate().isBefore(body.getStartDate())) {
            throw new IllegalArgumentException("Leave type and a valid date range are required");
        }
        if (body.getStartDate().getYear() != body.getEndDate().getYear()) {
            throw new IllegalArgumentException("Apply separately for each year");
        }
        if (leaveRequestRepository.overlaps(employeeId, body.getStartDate(), body.getEndDate(), ignoreId)) {
            throw new IllegalArgumentException("Dates overlap another request");
        }
        BigDecimal days = BigDecimal.valueOf(
                java.time.temporal.ChronoUnit.DAYS.between(body.getStartDate(), body.getEndDate()) + 1);
        LeaveBalance balance = leaveRequestRepository.getBalances(employeeId, body.getStartDate().getYear()).stream()
                .filter(b -> b.getLeaveTypeId() == body.getLeaveTypeId())
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Leave type not found"));
        BigDecimal pending = leaveRequestRepository.pendingDays(
                employeeId, body.getLeaveTypeId(), body.getStartDate().getYear(), ignoreId);
        if (days.compareTo(balance.getRemaining().subtract(pending)) > 0) {
            throw new IllegalArgumentException("Not enough leave balance");
        }
        return days;
    }


    public List<LeaveRequest> getConflicts(int id, UserDetails user) {
        LeaveRequest item = getById(id);
        if (!accessService.isHr(user) && !accessService.isManagerOf(user, item.getEmployeeId())) {
            throw new AccessDeniedException("Not allowed");
        }
        return leaveRequestRepository.teamConflicts(id);
    }
}
