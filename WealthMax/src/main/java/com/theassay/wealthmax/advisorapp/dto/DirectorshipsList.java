package com.theassay.wealthmax.advisorapp.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class DirectorshipsList {

	public Long id;
	public String advisorId;
	public String firmName;
	public String natureOfBusiness;
	public String roleInBusiness;
	public Date dateFrom;
	public Date dateTo;
	public String shareholder;
	public String businessRelationship;
	
}
