package com.theassay.wealthmax.advisorapp.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class AddressHistoryPreviousRes {

	public Long id;
	public String advisorId;
	public String currAddress;
	public String postCode;
	public String residentialStatus;
	public Date stayStartDate;
	public Date stayEndDate;
	public String manualEnter;
}
