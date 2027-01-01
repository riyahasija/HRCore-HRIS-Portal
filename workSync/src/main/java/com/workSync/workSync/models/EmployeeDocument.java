package com.workSync.workSync.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDocument {
    private int documentId;
    private int employeeId;
    private String docType;
    private String filePath;
}
