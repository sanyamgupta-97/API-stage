package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface NotificationRepository extends JpaRepository<NotificationEntity, Long>{

	@Query(value ="select * from notification_master nm where user_id=?1 order by id desc ", nativeQuery = true)
	List<NotificationEntity> findAllByUserId(String userId);

	// @Query(value ="delete from notification_master  where user_id=?1  ", nativeQuery = true)
	// NotificationEntity deleteAllByUserId(String userId);

	List<NotificationEntity> deleteByUserId(String userId);
	NotificationEntity findAllById(Long id);

    default List<NotificationEntity> sendNotification(List<String> emailId, String name, String designation) {
    	List<NotificationEntity> notifications = new ArrayList<>();
    
    	emailId.forEach(email -> {
    		NotificationEntity notificationentity = new NotificationEntity();
    		notificationentity.setUserId(email);
    		notificationentity.setTitle(name + "'s Application is rejected by Director");
    		notificationentity.setDescription(
    				"Director rejected the appliction of  " + name + " for the " + designation + " role.");
    		Date createdDate = new Date();
    		notificationentity.setCreatedOn("" + createdDate);
    		notificationentity.setType("REJECTED");
    		save(notificationentity);
    
    		notifications.add(notificationentity);
    	});
    
    	return notifications;
    }
}
