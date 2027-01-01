package com.workSync.workSync.services;

import com.workSync.workSync.dtos.DecisionDTO;
import com.workSync.workSync.models.Employee;
import com.workSync.workSync.models.LeaveRequest;
import com.workSync.workSync.repositories.EmployeeRepository;
import com.workSync.workSync.repositories.LeaveRequestRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LeaveRequestServiceTest {

    @Test
    void assignedManagerCanDecideDespiteStaleEmployeeRole() {
        LeaveRequestRepository leaveRequestRepository = mock(LeaveRequestRepository.class);
        EmployeeRepository employeeRepository = mock(EmployeeRepository.class);
        AccessService accessService = mock(AccessService.class);
        AuditService auditService = mock(AuditService.class);
        LeaveRequestService service = new LeaveRequestService(
                leaveRequestRepository, employeeRepository, accessService, auditService);

        int requestId = 10;
        int reportId = 21;
        LeaveRequest request = new LeaveRequest();
        request.setRequestId(requestId);
        request.setEmployeeId(reportId);
        UserDetails caller = User.withUsername("manager")
                .password("encoded")
                .authorities("ROLE_EMPLOYEE")
                .build();
        DecisionDTO decision = new DecisionDTO();
        decision.setStatus("APPROVED");
        Employee manager = new Employee();
        manager.setEmployeeId(8);

        when(leaveRequestRepository.getById(requestId)).thenReturn(request);
        when(accessService.isManagerOf(caller, reportId)).thenReturn(true);
        when(leaveRequestRepository.managerDecision(requestId, "APPROVED"))
                .thenReturn(true);
        when(accessService.current(caller)).thenReturn(manager);

        service.managerDecision(requestId, decision, caller);

        verify(leaveRequestRepository).managerDecision(requestId, "APPROVED");
        verify(auditService).log("LEAVE", requestId, "MANAGER_APPROVED", 8);
    }

    @Test
    void nonManagerCannotDecideAnotherEmployeesRequest() {
        LeaveRequestRepository leaveRequestRepository = mock(LeaveRequestRepository.class);
        AccessService accessService = mock(AccessService.class);
        LeaveRequestService service = new LeaveRequestService(
                leaveRequestRepository, mock(EmployeeRepository.class), accessService,
                mock(AuditService.class));

        int requestId = 10;
        int reportId = 21;
        LeaveRequest request = new LeaveRequest();
        request.setEmployeeId(reportId);
        UserDetails caller = User.withUsername("employee")
                .password("encoded")
                .authorities("ROLE_EMPLOYEE")
                .build();
        DecisionDTO decision = new DecisionDTO();
        decision.setStatus("APPROVED");
        when(leaveRequestRepository.getById(requestId)).thenReturn(request);
        when(accessService.isManagerOf(caller, reportId)).thenReturn(false);

        assertThrows(AccessDeniedException.class,
                () -> service.managerDecision(requestId, decision, caller));

        verify(leaveRequestRepository, never()).managerDecision(requestId, "APPROVED");
    }
}
