package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.DeclarationEntity;

public interface DeclarationRepository extends JpaRepository<DeclarationEntity, Long>{

	DeclarationEntity findByAdvisorId(String advisorId);

}
