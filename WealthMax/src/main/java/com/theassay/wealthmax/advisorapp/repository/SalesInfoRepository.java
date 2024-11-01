package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.SalesInfoEntity;

public interface SalesInfoRepository extends JpaRepository<SalesInfoEntity, Long>{

	SalesInfoEntity findByAdvisorId(String advisorId);

}
