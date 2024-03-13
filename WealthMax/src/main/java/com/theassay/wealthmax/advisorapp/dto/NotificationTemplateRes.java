package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Lob;
import java.sql.Date;
import java.util.List;

@Data
public class NotificationTemplateRes {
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
