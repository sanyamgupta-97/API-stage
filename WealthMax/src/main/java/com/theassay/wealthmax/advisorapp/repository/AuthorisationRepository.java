package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.AuthorisationEntity;

public interface AuthorisationRepository extends JpaRepository<AuthorisationEntity, Long>{

	AuthorisationEntity findByAdvisorId(String advisorId);

}
