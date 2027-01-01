package com.workSync.workSync.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EmployeeRequestDTO {
    private int userId;
    private Integer departmentId;
    private Integer managerId;
    private String fullName;
    private String designation;
    private LocalDate joiningDate;
}
