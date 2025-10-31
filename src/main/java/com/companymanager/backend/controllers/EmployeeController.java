// المسار: src/main/java/com/companymanager/backend/controllers/EmployeeController.java

package com.companymanager.backend.controllers;

import com.companymanager.backend.models.Employee;
import com.companymanager.backend.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees") 
public class EmployeeController {

    
    @Autowired
    private EmployeeRepository employeeRepository;

    
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        
        if (employee.getDepartmentId() == null) {
            employee.setDepartmentId(1); 
        }
        return employeeRepository.save(employee);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id) {
        Optional<Employee> employee = employeeRepository.findById(id);

        if (employee.isPresent()) {
            return ResponseEntity.ok(employee.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id, @RequestBody Employee employeeDetails) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);

        if (optionalEmployee.isPresent()) {
            Employee existingEmployee = optionalEmployee.get();
            
           
            existingEmployee.setName(employeeDetails.getName());
            existingEmployee.setPosition(employeeDetails.getPosition());
            existingEmployee.setSalary(employeeDetails.getSalary());
            existingEmployee.setDepartmentId(employeeDetails.getDepartmentId());
            
         
            Employee updatedEmployee = employeeRepository.save(existingEmployee);
            return ResponseEntity.ok(updatedEmployee);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Integer id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}