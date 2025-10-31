package com.companymanager.backend.repositories;

import com.companymanager.backend.models.Employee;
import com.companymanager.backend.dto.DepartmentEmployeeCountDTO;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    @Query("SELECT new com.companymanager.backend.dto.DepartmentEmployeeCountDTO(d.name, COUNT(e)) " +
           "FROM Employee e JOIN Department d ON e.departmentId = d.id " +
           "GROUP BY d.name " +
           "ORDER BY d.name ASC")
    List<DepartmentEmployeeCountDTO> findEmployeeCountsByDepartment();

}