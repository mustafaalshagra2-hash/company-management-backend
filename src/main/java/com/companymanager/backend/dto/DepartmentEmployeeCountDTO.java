package com.companymanager.backend.dto;

public class DepartmentEmployeeCountDTO {
    private String departmentName;
    private Long employeeCount;

    public DepartmentEmployeeCountDTO(String departmentName, Long employeeCount) {
        this.departmentName = departmentName;
        this.employeeCount = employeeCount;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public Long getEmployeeCount() {
        return employeeCount;
    }

}
