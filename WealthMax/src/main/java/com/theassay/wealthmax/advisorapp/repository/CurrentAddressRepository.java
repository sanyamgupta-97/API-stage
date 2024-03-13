package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.CurrentAddressEntity;

public interface CurrentAddressRepository extends JpaRepository<CurrentAddressEntity, Long>{

	CurrentAddressEntity findByAdvisorId(String advisorId);

}
