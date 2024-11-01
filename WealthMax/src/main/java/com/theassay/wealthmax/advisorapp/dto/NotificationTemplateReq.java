package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class NotificationTemplateReq {
	public Long id;
	public String notificationId;
	public String notificationSubject;
	public String notificationContent;
	public String status;
	public String createdBy;
	public String createdDate;
	public String updatedBy;
	public String updatedDate;

}
