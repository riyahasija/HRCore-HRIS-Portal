
package com.workSync.workSync.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EmployeeRegistrationDTO {

    private String username;
    private String password;
    private String email;
    private String phone;

    private Integer departmentId;
    private Integer managerId;
    private String fullName;
    private String designation;
    private LocalDate joiningDate;
}
