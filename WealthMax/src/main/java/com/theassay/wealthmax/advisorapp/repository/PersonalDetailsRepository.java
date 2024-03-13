package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.FinancialInfoEntity;
import com.theassay.wealthmax.advisorapp.enity.PersonalDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonalDetailsRepository extends JpaRepository<PersonalDetailsEntity, Long>{

	PersonalDetailsEntity findByAdvisorId(String advisorId);

}
