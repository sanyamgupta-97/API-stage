package com.theassay.wealthmax.advisorapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.PreviousFirmEntity;

public interface PreviousFirmRepository extends JpaRepository<PreviousFirmEntity, Long>{

	List<PreviousFirmEntity> findByAdvisorId(String advisorId);

}
