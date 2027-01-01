package com.workSync.workSync.services;

import com.workSync.workSync.dtos.PayrollCreationResult;
import com.workSync.workSync.dtos.PayrollRequestDTO;
import com.workSync.workSync.models.Employee;
import com.workSync.workSync.models.SalaryStructure;
import com.workSync.workSync.repositories.ExpenseClaimRepository;
import com.workSync.workSync.repositories.LeaveRequestRepository;
import com.workSync.workSync.repositories.PayrollRecordRepository;
import com.workSync.workSync.repositories.SalaryStructureRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PayrollRecordServiceTest {

    private static final int EMPLOYEE_ID = 12;
    private static final int PAYROLL_ID = 73;
    private static final LocalDate PERIOD_END = LocalDate.of(2026, 12, 31);

    @Test
    void createsPayrollAndWarnsWhenReimbursementCannotBeAttributedToHrEmployee() {
        Fixture fixture = new Fixture(new BigDecimal("100"));

        PayrollCreationResult result = fixture.service.create(request(), hrUser());

        assertEquals(PAYROLL_ID, result.id());
        assertNotNull(result.warning());
        verify(fixture.expenseClaims).markReimbursed(PAYROLL_ID, EMPLOYEE_ID, PERIOD_END);
        verify(fixture.expenseClaims, never()).logReimbursed(anyInt(), anyInt());
    }

    @Test
    void logsReimbursementWhenHrEmployeeProfileExists() {
        Fixture fixture = new Fixture(new BigDecimal("100"));
        Employee actor = new Employee();
        actor.setEmployeeId(94);
        when(fixture.accessService.findCurrent(any(UserDetails.class))).thenReturn(actor);

        PayrollCreationResult result = fixture.service.create(request(), hrUser());

        assertEquals(PAYROLL_ID, result.id());
        assertNull(result.warning());
        verify(fixture.expenseClaims).logReimbursed(PAYROLL_ID, 94);
    }

    private static PayrollRequestDTO request() {
        PayrollRequestDTO request = new PayrollRequestDTO();
        request.setEmployeeId(EMPLOYEE_ID);
        request.setMonth(12);
        request.setYear(2026);
        return request;
    }

    private static UserDetails hrUser() {
        return User.withUsername("hr.user").password("encoded").roles("HR").build();
    }

    private static final class Fixture {
        private final PayrollRecordRepository payrollRecords = mock(PayrollRecordRepository.class);
        private final SalaryStructureRepository salaryStructures = mock(SalaryStructureRepository.class);
        private final ExpenseClaimRepository expenseClaims = mock(ExpenseClaimRepository.class);
        private final AccessService accessService = mock(AccessService.class);
        private final LeaveRequestRepository leaveRequests = mock(LeaveRequestRepository.class);
        private final PayrollRecordService service = new PayrollRecordService(
                payrollRecords, salaryStructures, expenseClaims, accessService, leaveRequests);

        private Fixture(BigDecimal reimbursement) {
            SalaryStructure salary = new SalaryStructure();
            salary.setBasic(new BigDecimal("5000"));
            salary.setHra(BigDecimal.ZERO);
            salary.setAllowances(BigDecimal.ZERO);
            when(salaryStructures.getEffective(EMPLOYEE_ID, PERIOD_END)).thenReturn(salary);
            when(leaveRequests.unpaidDays(
                    EMPLOYEE_ID, LocalDate.of(2026, 12, 1), PERIOD_END)).thenReturn(BigDecimal.ZERO);
            when(expenseClaims.unpaidTotal(EMPLOYEE_ID, PERIOD_END)).thenReturn(reimbursement);
            when(payrollRecords.add(any(Object[].class))).thenReturn(PAYROLL_ID);
        }
    }
}
