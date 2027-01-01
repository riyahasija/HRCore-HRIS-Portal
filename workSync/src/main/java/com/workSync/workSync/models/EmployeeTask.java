package com.workSync.workSync.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeTask {
    private int taskId;
    private int employeeId;
    private String taskType;
    private String taskName;
    private String status;
}
