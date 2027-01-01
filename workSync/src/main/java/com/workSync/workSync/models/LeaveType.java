package com.workSync.workSync.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeaveType {
    private int leaveTypeId;
    private String name;
    private int yearlyQuota;
    private boolean paid;
}
