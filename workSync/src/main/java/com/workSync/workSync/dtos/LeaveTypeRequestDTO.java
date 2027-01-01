package com.workSync.workSync.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeaveTypeRequestDTO {
    private String name;
    private Integer yearlyQuota;
    private Boolean paid;
}
