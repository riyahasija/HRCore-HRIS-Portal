package com.workSync.workSync.dtos;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PayrollRequestDTO {
    private Integer employeeId;
    private Integer month;
    private Integer year;
    private BigDecimal deductions;
}
