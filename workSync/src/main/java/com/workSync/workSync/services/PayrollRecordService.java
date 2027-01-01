package com.workSync.workSync.services;

import com.workSync.workSync.dtos.PayrollCreationResult;
import com.workSync.workSync.repositories.LeaveRequestRepository;
import com.workSync.workSync.dtos.PayrollRequestDTO;
import com.workSync.workSync.models.Employee;
import com.workSync.workSync.models.PayrollRecord;
import com.workSync.workSync.models.SalaryStructure;
import com.workSync.workSync.repositories.ExpenseClaimRepository;
import com.workSync.workSync.repositories.PayrollRecordRepository;
import com.workSync.workSync.repositories.SalaryStructureRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.security.core.userdetails.UserDetails;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PayrollRecordService {

    private static final Logger logger = LoggerFactory.getLogger(PayrollRecordService.class);

    private final PayrollRecordRepository payrollRecordRepository;
    private final SalaryStructureRepository salaryStructureRepository;
    private final ExpenseClaimRepository expenseClaimRepository;
    private final AccessService accessService;
    private final LeaveRequestRepository leaveRequestRepository;

    public PayrollRecordService(PayrollRecordRepository payrollRecordRepository, SalaryStructureRepository salaryStructureRepository, ExpenseClaimRepository expenseClaimRepository, AccessService accessService, LeaveRequestRepository leaveRequestRepository) {
        this.payrollRecordRepository = payrollRecordRepository;
        this.salaryStructureRepository = salaryStructureRepository;
        this.expenseClaimRepository = expenseClaimRepository;
        this.accessService = accessService;
        this.leaveRequestRepository = leaveRequestRepository;
    }

    public PayrollRecord getById(int id) {
        PayrollRecord item = payrollRecordRepository.getById(id);
        if (item == null) {
            throw new IllegalArgumentException("PayrollRecord not found");
        }
        return item;
    }

    public List<PayrollRecord> getAll() { return payrollRecordRepository.getAll(); }

    public List<PayrollRecord> getMine(UserDetails user) {
        return payrollRecordRepository.getByEmployee(accessService.current(user).getEmployeeId());
    }

    public PayrollRecord getOne(int id, UserDetails user) {
        PayrollRecord item = getById(id);
        accessService.requireOwnerOrHr(user, item.getEmployeeId());
        return item;
    }

    // net = salary - LOP - deductions + approved claims not yet reimbursed
    @Transactional
    public PayrollCreationResult create(PayrollRequestDTO body, UserDetails processor) {
        accessService.requireEmployee(body.getEmployeeId());
        if (body.getMonth() == null || body.getMonth() < 1 || body.getMonth() > 12 || body.getYear() == null) {
            throw new IllegalArgumentException("Valid month and year are required");
        }
        java.time.LocalDate end =
                java.time.YearMonth.of(body.getYear(), body.getMonth()).atEndOfMonth();

        System.out.println("Payroll employee ID: " + body.getEmployeeId());
        System.out.println("Payroll month: " + body.getMonth());
        System.out.println("Payroll year: " + body.getYear());
        System.out.println("Payroll end date: " + end);

        SalaryStructure s =
                salaryStructureRepository.getEffective(body.getEmployeeId(), end);

        System.out.println("Salary structure found: " + (s != null));

        if (s != null) {
            System.out.println("Salary ID: " + s.getSalaryId());
        }

        if (s == null) {
            throw new IllegalArgumentException("No salary structure for this period");
        }
        BigDecimal gross = s.getBasic().add(s.getHra()).add(s.getAllowances());
        java.time.LocalDate start = end.withDayOfMonth(1);
        BigDecimal unpaid = leaveRequestRepository.unpaidDays(body.getEmployeeId(), start, end);
        BigDecimal lop = gross.multiply(unpaid)
                .divide(BigDecimal.valueOf(end.getDayOfMonth()), 2, java.math.RoundingMode.HALF_UP);
        BigDecimal deductions = deductions(body.getDeductions(), gross.subtract(lop));
        BigDecimal reimbursement = expenseClaimRepository.unpaidTotal(body.getEmployeeId(), end);
        BigDecimal net = gross.subtract(lop).subtract(deductions).add(reimbursement);
        int id = payrollRecordRepository.add(body.getEmployeeId(), body.getMonth(), body.getYear(), gross,
                deductions, net, null);
        payrollRecordRepository.setBreakup(id, lop, reimbursement);
        expenseClaimRepository.markReimbursed(id, body.getEmployeeId(), end);
        String warning = null;
        if (reimbursement.signum() > 0) {
            Employee actor = accessService.findCurrent(processor);
            if (actor == null) {
                warning = "Approved expenses were reimbursed, but the audit entry could not be attributed because this HR account has no employee profile.";
                logger.warn("Payroll {} reimbursed expenses without an employee-linked audit actor", id);
            } else {
                expenseClaimRepository.logReimbursed(id, actor.getEmployeeId());
            }
        }
        return new PayrollCreationResult(id, warning);
    }

    // only deductions can be edited
    @Transactional
    public void update(int id, PayrollRequestDTO body) {
        PayrollRecord p = getById(id);
        BigDecimal deductions = deductions(body.getDeductions(), p.getGrossPay().subtract(p.getLop()));
        BigDecimal net = p.getNetPay().add(p.getDeductions()).subtract(deductions);
        payrollRecordRepository.update(id, p.getEmployeeId(), p.getMonth(), p.getYear(), p.getGrossPay(),
                deductions, net, p.getPayslipPath());
    }

    @Transactional
    public void delete(int id) {
        getById(id);
        expenseClaimRepository.unmarkReimbursed(id);
        payrollRecordRepository.delete(id);
    }

    private BigDecimal deductions(BigDecimal value, BigDecimal gross) {
        BigDecimal d = value == null ? BigDecimal.ZERO : value;
        if (d.signum() < 0 || d.compareTo(gross) > 0) {
            throw new IllegalArgumentException("Invalid deductions");
        }
        return d;
    }
}
