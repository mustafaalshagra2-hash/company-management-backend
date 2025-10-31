// المسار: src/main/java/com/companymanager/backend/dto/DepartmentInvoiceTotalDTO.java

package com.companymanager.backend.dto;

public class DepartmentInvoiceTotalDTO {

    private String departmentName;
    private Double totalAmount;

    public DepartmentInvoiceTotalDTO(String departmentName, Double totalAmount) {
        this.departmentName = departmentName;
        this.totalAmount = totalAmount;
    }

    
    public String getDepartmentName() {
        return departmentName;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }
}