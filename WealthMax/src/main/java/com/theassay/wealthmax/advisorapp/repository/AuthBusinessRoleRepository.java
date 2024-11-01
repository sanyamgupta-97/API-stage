package com.theassay.wealthmax.advisorapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.AuthBusinessRoleEntity;

public interface AuthBusinessRoleRepository extends JpaRepository<AuthBusinessRoleEntity, Long>{

	List<AuthBusinessRoleEntity> findByAdvisorIdAndAuthorisationId(String advisorId, Long id);

}
