package com.theassay.wealthmax.advisorapp.dto;

import java.sql.Date;

import lombok.Data;

import javax.persistence.Column;

@Data
public class PreviousFirmReq {

	public Long id;
	public String advisorId;
	public String firmName;
	public String firmFcaNumber;
	public String fcaRegulated;
	public String referenceNow;
	public String positionHeld;
	public String employmentStatus;
	public String address;
	public String postcode  ;
	public Date periodOfEmploymentFrom;
	public Date periodOfEmploymentTo;
	public String employmentPrincipal;
	public String reasonForLeaving;
	public String provideDetails;
	public String contactFirm;
	public String referenceEmail;
	public String referencePhone;
	public String gapsEmploymentHistory;
	public String contactPerson;

}
