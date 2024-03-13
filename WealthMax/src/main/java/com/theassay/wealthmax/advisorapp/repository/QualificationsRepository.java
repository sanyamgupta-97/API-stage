package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.QualificationsEntity;

public interface QualificationsRepository extends JpaRepository<QualificationsEntity, Long>{

	QualificationsEntity findByAdvisorId(String advisorId);

}
