
package com.companymanager.backend.controllers; 

import com.companymanager.backend.models.Department;
import com.companymanager.backend.repositories.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; 


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/departments") 
public class DepartmentController {

    
    @Autowired 
    private DepartmentRepository departmentRepository;

   
    @GetMapping
    public List<Department> getAllDepartments() {
       
        return departmentRepository.findAll(); 
    }

   
    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
       
        return departmentRepository.save(department);
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Integer id) {
       
        Optional<Department> department = departmentRepository.findById(id);

        if (department.isPresent()) {
            
            return ResponseEntity.ok(department.get());
        } else {
        
            return ResponseEntity.notFound().build();
        }
    }

    
   @PutMapping("/{id}") 
public ResponseEntity<Department> updateDepartment(@PathVariable Integer id, @RequestBody Department departmentDetails) {
    Optional<Department> optionalDepartment = departmentRepository.findById(id);

    if (optionalDepartment.isPresent()) {
        Department existingDepartment = optionalDepartment.get();

        existingDepartment.setName(departmentDetails.getName());
        existingDepartment.setDescription(departmentDetails.getDescription());
        existingDepartment.setManagerId(departmentDetails.getManagerId());
        
        Department updatedDepartment = departmentRepository.save(existingDepartment);
        return ResponseEntity.ok(updatedDepartment);
    } else {
        return ResponseEntity.notFound().build();
    }
}
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Integer id) {
        if (departmentRepository.existsById(id)) {
            departmentRepository.deleteById(id);
            
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}