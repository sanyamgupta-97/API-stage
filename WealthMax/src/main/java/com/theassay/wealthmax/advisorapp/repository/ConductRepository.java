package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.ConductEntity;

public interface ConductRepository extends JpaRepository<ConductEntity, Long>{

	ConductEntity findByAdvisorId(String advisorId);

}
