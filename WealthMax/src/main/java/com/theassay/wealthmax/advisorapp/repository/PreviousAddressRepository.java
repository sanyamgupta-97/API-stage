package com.theassay.wealthmax.advisorapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.PreviousAddressEntity;

public interface PreviousAddressRepository extends JpaRepository<PreviousAddressEntity, Long>{

	List<PreviousAddressEntity> findByAdvisorId(String advisorId);

}
