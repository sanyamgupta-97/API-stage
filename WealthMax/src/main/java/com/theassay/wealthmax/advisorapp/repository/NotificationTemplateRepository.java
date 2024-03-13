package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.dto.AdvisorRes;
import com.theassay.wealthmax.advisorapp.enity.AdvisorEntity;
import com.theassay.wealthmax.advisorapp.enity.NotificationTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationTemplateRepository extends JpaRepository<NotificationTemplateEntity, Long>{

	List<NotificationTemplateEntity> findAll();
	NotificationTemplateEntity findByNotificationId(String id);
}
