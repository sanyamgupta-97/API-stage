package com.theassay.wealthmax.advisorapp.dto;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class PersonalInformationReq {

	public Long id;
	public String advisorId;
	public String title;
	public String fullName;
	public String emailAddress;
	public String arName;
	public Long telePhone;
	public String mobile;
	public Date dateOfBirth;
	public String niNumber;
	public String nationality;
	public String previousName;
	public Date dateOfNameChange;
	public String hearAboutUs;
	public String reasonForChange;
	public String individualRefNum;
	public String bdmReferenceName;
	public String referredBy;
	public String jobTitle;
	public String complianceComments;
}
