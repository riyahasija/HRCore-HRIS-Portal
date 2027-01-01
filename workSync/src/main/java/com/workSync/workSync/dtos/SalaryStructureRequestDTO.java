package com.workSync.workSync.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SalaryStructureRequestDTO {
    private Integer employeeId;
    private BigDecimal basic;
    private BigDecimal hra;
    private BigDecimal allowances;
    private LocalDate effectiveFrom;
}
