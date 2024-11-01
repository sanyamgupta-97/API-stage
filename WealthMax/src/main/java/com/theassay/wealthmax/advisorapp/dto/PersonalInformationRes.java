package com.theassay.wealthmax.advisorapp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface PersonalInformationRes {

	public Long getId(); 
	
	@JsonProperty("advisorId")
	public String getAdvisor_id(); 
	
	public String getTitle();
	
	@JsonProperty("fullName")
	public String getFull_name(); 
	
	@JsonProperty("emailAddress")
	public String getEmail_address();
	
	@JsonProperty("arName")
	public String getAr_name();
	
	@JsonProperty("telePhone")
	public String getTelephone(); 
	
	public String getMobile();
	
	@JsonProperty("dateOfBirth")
	public String getDate_of_birth();
	
	@JsonProperty("niNumber")
	public String getNi_number();
	
	public String getNationality();
	
	@JsonProperty("previousName")
	public String getPrevious_name();
	
	@JsonProperty("dateOfNameChange")
	public String getDate_of_name_change();
	
	@JsonProperty("hearAboutUs")
	public String getHear_about_us();
	
	@JsonProperty("reasonForChange")
	public String getReason_for_change();
	
	@JsonProperty("individualRefNum")
	public String getIndividual_ref_num();
	
	@JsonProperty("bdmReferenceName")
	public String getBdm_referencename();

	@JsonProperty("jobTitle")
	public String getJob_title();

	@JsonProperty("complianceComments")
	public String getCompliance_comments();
	
}
