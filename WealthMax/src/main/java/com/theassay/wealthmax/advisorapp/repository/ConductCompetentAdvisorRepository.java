package com.theassay.wealthmax.advisorapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.ConductCompetentAdviserEntity;

public interface ConductCompetentAdvisorRepository extends JpaRepository<ConductCompetentAdviserEntity, Long>{

	List<ConductCompetentAdviserEntity> findByConductIdAndAdvisorId(Long id, String advisorId);

}
