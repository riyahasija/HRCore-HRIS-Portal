package com.workSync.workSync.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SalaryStructure {
    private int salaryId;
    private int employeeId;
    private BigDecimal basic;
    private BigDecimal hra;
    private BigDecimal allowances;
    private LocalDate effectiveFrom;
}
