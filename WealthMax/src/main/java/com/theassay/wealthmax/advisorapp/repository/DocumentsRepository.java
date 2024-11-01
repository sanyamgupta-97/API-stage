package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.dto.PersonalInformationRes;
import com.theassay.wealthmax.advisorapp.enity.DocumentsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DocumentsRepository extends JpaRepository<DocumentsEntity, Long>{

	@Query(value = "select approved_count from documents where advisor_id = ?1", nativeQuery = true)
	int getApprovalCount(String id);

	DocumentsEntity findByAdvisorId(String advisorId);

	DocumentsEntity findDocumentById(Long id);
}
