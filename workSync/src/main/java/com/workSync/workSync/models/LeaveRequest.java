package com.workSync.workSync.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeaveRequest {
    private int requestId;
    private int employeeId;
    private int leaveTypeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalDays;
    private String reason;
    private String managerStatus;
    private String hrStatus;
    private boolean teamConflict;

    public String getStatus() {
        if ("REJECTED".equals(managerStatus) || "REJECTED".equals(hrStatus)) return "REJECTED";
        if ("APPROVED".equals(hrStatus)) return "HR_APPROVED";
        return "APPROVED".equals(managerStatus) ? "MANAGER_APPROVED" : "PENDING";
    }
}
