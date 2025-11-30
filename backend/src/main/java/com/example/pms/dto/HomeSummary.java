package com.example.pms.dto;

import lombok.Data;

@Data
public class HomeSummary {
    private PersonalInfo personalInfo;
    private long employeeCount;
    private long departmentCount;
    private long pendingLeaves;
    private long runningPayrolls;
    private long cityCount;
    private long roleCount;
    private long menuCount;
}
