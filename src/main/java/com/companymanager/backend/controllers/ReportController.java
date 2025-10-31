package com.companymanager.backend.controllers;

import com.companymanager.backend.dto.DepartmentInvoiceTotalDTO;
import com.companymanager.backend.dto.DepartmentEmployeeCountDTO;
import com.companymanager.backend.repositories.EmployeeRepository;
import com.companymanager.backend.repositories.InvoiceRepository; 
import com.companymanager.backend.models.InventoryItem;
import com.companymanager.backend.repositories.InventoryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private InventoryItemRepository inventoryItemRepository;
   
    @GetMapping("/invoice-totals-by-department")
    public List<DepartmentInvoiceTotalDTO> getInvoiceTotalsByDepartment() {
        return invoiceRepository.findInvoiceTotalsByDepartment();
    }

    @GetMapping("/employee-counts-by-department")
    public List<DepartmentEmployeeCountDTO> getEmployeeCountsByDepartment() {
        return employeeRepository.findEmployeeCountsByDepartment();
    }

    @GetMapping("/inventory-status")
    public List<InventoryItem> getInventoryStatusReport(
        @RequestParam(required = false, defaultValue = "name") String sortBy,
            @RequestParam(required = false, defaultValue = "ASC") String sortDirection) {
                Sort.Direction direction = Sort.Direction.fromString(sortDirection.toUpperCase());
                Sort sort = Sort.by(direction, sortBy);
                return inventoryItemRepository.findAll(sort);
            }

            
}
