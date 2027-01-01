package com.workSync.workSync.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequestDTO {
    private Integer employeeId;
    private String taskType;
    private String taskName;
    private String status;
}
