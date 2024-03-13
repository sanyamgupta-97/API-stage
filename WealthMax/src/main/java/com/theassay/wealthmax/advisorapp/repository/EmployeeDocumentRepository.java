package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.EmployeeDocumentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface EmployeeDocumentRepository extends JpaRepository<EmployeeDocumentEntity,Long>{
	
	public EmployeeDocumentEntity getEmployeeDocumentByAdvisorId(String advisorId);
//	@Query(value = "select * from employee_documents where advisorId = ?1" , nativeQuery = true)
	public List<EmployeeDocumentEntity> findAllByAdvisorId(String advisorId);

	public EmployeeDocumentEntity findEmployeeDocumentById(Long id);


	void deleteEmployeeDocumentById(Long id);
}
