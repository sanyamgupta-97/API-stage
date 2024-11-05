package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.MedicalDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicalDetailsRepository extends JpaRepository<MedicalDetailsEntity, Long>{

	MedicalDetailsEntity findByAdvisorId(String advisorId);
	
}
