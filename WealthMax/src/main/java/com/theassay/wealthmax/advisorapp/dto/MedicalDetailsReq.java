package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import java.sql.Date;
import java.util.List;

@Data
public class MedicalDetailsReq {

	public Long id;
	public String advisorId;
	public String medicalName;
	public String medicalAddress; 
	public String medicalPhone; 
	public Date medicalDateOfBirth; 
	public String absenceFromWorkDays;
	public String absenceFromWorkPeriods; 
	public String wearGlasses; 
	public String anyMedication;
	public String physicalMentalCondition; 
	public String sufferredInjury; 
	public String disability; 
	public String disabilityFurtherDetails; 
	public String infoSignature; 	
	public Date infoDate;
	public String mortgageInPlace;
	public String protection;
	public String complianceComments;
	
	public List<FinancialPropertyReq> financialProperty;
	
}
