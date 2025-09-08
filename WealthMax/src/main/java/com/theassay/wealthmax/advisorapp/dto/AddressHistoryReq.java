package com.theassay.wealthmax.advisorapp.dto;

import java.sql.Date;
import java.util.List;

import lombok.Data;

import javax.persistence.Column;

@Data
public class AddressHistoryReq {

	public Long id;
	public String advisorId;
	public String currAddress;
	public String postCode;
	public String residentialStatus;
	public Date stayStartDate;
	public String complianceComments;
	public String manualEnter;
	
	public List<AddressHistoryPreviousReq> previousAddr;
	
}
