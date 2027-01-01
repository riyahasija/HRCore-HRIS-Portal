package com.workSync.workSync.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentRequestDTO {
    private Integer employeeId;
    private String docType;
    private String filePath;
}
