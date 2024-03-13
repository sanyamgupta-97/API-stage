package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.FinancialInfoEntity;

public interface FinancialInfoRepository extends JpaRepository<FinancialInfoEntity, Long>{

	FinancialInfoEntity findByAdvisorId(String advisorId);

}
