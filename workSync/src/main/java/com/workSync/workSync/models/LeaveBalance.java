package com.workSync.workSync.models;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeaveBalance {
    private int leaveTypeId;
    private String name;
    private int yearlyQuota;
    private BigDecimal used;
    private BigDecimal remaining;
}
