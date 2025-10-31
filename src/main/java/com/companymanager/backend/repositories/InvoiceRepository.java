package com.companymanager.backend.repositories;

import com.companymanager.backend.dto.DepartmentInvoiceTotalDTO;
import com.companymanager.backend.models.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {

	@Query("SELECT new com.companymanager.backend.dto.DepartmentInvoiceTotalDTO(d.name, SUM(i.amount)) " +
			"FROM Invoice i, com.companymanager.backend.models.Department d " +
			"WHERE d.id = i.departmentId " +
			"GROUP BY d.name")
	List<DepartmentInvoiceTotalDTO> findInvoiceTotalsByDepartment();

}
