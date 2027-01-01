package com.workSync.workSync.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class Employee {
    private int employeeId;
    private int userId;
    private Integer departmentId;
    private Integer managerId;
    private String fullName;
    private String designation;
    private LocalDate joiningDate;
}