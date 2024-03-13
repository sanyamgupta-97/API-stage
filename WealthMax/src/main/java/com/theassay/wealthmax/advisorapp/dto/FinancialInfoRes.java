package com.theassay.wealthmax.advisorapp.dto;

import java.sql.Date;
import java.util.List;

import lombok.Data;

@Data
public class FinancialInfoRes {

	public String status;
	public Long id;
	public String advisorId;
	public String principleResidence;
	public String otherProperties;
	public String bankAccounts; 
	public String savings; 
	public String investments; 
	public String totalAssets;
	public String mortgage; 
	public String otherMortgages; 
	public String loans; 
	public String hirePurchase; 
	public String paymentArrangements; 
	public String industryDebt;
	public String totalLiabilities; 
	public String fullName; 
	public String emailId; 
	public String phoneNo;
	public String mortgageInPlace;
	public String protection;
	public String propertyValue; 
	public String outstandingValue; 
	public Date reMortgageDate; 
	public String mortgageLender;
	public String rateOfInterest;
	public String outstandingTerm; 
	public String monthlyPayment; 
	public String haveAwill; 
	public String lifeCoverAmount; 
	public String lifeCoverTerm; 
	public String criticalIllnessAmount; 
	public String criticalIllnessTerm; 
	public String incomeProtectionAmount;
	public String incomeProtectionTerm;
	public String relevantLifeAmount; 
	public String relevantLifeTerm; 
	public String healthInsuranceAmount; 
	public String healthInsuranceTerm;
	public String complianceComments;
	
	public List<FinancialPropertyRes> financialProperty;
	
}
