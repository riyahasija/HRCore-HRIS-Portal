package com.workSync.workSync.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpenseClaim {
    private int claimId;
    private int employeeId;
    private String category;
    private BigDecimal amount;
    private LocalDate expenseDate;
    private String receiptPath;
    private String managerStatus;
    private String hrStatus;
    private Integer reimbursedPayrollId;

    public String getStatus() {
        if ("REJECTED".equals(managerStatus) || "REJECTED".equals(hrStatus)) return "REJECTED";
        if (reimbursedPayrollId != null) return "REIMBURSED";
        if ("APPROVED".equals(hrStatus)) return "APPROVED";
        return "SUBMITTED";
    }
}
