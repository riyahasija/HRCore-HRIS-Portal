package com.workSync.workSync.models;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PayrollRecord {
    private int payrollId;
    private int employeeId;
    private int month;
    private int year;
    private BigDecimal grossPay;
    private BigDecimal deductions;
    private BigDecimal lop;
    private BigDecimal reimbursement;
    private BigDecimal netPay;
    private String payslipPath;
}
