package com.workSync.workSync.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpenseClaimRequestDTO {
    private String category;
    private BigDecimal amount;
    private LocalDate expenseDate;
}
