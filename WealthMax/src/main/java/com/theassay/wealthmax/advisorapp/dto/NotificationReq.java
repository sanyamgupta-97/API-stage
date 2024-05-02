package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;


@Data
public class NotificationReq {

	private Long id;
	private String title;
	private String description;
	private String userId;
	private String createdOn;
	private String createdBy;
	private String type;
	private String status;
	
}
