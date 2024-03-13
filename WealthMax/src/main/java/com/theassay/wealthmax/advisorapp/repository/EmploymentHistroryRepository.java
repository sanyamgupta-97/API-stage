package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.EmploymentHistroryEntity;

public interface EmploymentHistroryRepository extends JpaRepository<EmploymentHistroryEntity, Long>{

	EmploymentHistroryEntity findByAdvisorId(String advisorId);

}
