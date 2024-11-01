package com.theassay.wealthmax.advisorapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.FinancialPropertyEntity;

public interface FinancialPropertyRepository extends JpaRepository<FinancialPropertyEntity, Long>{

	List<FinancialPropertyEntity> findByFinancialIdAndAdvisorId(Long id, String advisorId);

	FinancialPropertyEntity findByFinancialIdAndIdAndAdvisorId(Long financialId, Long propertyId, String advisorId);

}
