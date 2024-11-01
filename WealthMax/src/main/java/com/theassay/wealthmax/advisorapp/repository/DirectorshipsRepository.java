package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import com.theassay.wealthmax.advisorapp.enity.DirectorshipsEntity;

public interface DirectorshipsRepository extends JpaRepository<DirectorshipsEntity, Long>{

	List<DirectorshipsEntity> findByAdvisorId(String advisorId);

}
