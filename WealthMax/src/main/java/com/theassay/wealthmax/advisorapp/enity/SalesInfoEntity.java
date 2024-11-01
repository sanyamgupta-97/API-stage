package com.theassay.wealthmax.advisorapp.enity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "sales_info")
public class SalesInfoEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	private String advisorId;

	@Column(name = "mortgage_advisor")
	private String mortgageAdvisor;
		
	@Column(name = "residential_mortgages_12")
	public String residentialMortgages12;
	
	@Column(name = "residential_mortgages_24")
	public String residentialMortgages24;
	
	@Column(name = "buy_to_let_12")
	public String buyToLet12;
	
	@Column(name = "buy_to_let_24")
	public String buyToLet24;
	
	@Column(name = "equity_release_12")
	public String equityRelease12;
	
	@Column(name = "equity_release_24")
	public String equityRelease24;
	
	@Column(name = "commercial_business_12")
	public String commercialBusiness12;
	
	@Column(name = "commercial_business_24")
	public String commercialBusiness24;
	
	@Column(name = "bridging_12")
	public String bridging12;
	
	@Column(name = "bridging_24")
	public String bridging24;
	
	@Column(name = "second_charge_12")
	public String secondCharge12;
	
	@Column(name = "second_charge_24")
	public String secondCharge24;
	
	@Column(name = "private_medical_insurance_12")
	public String privateMedicalInsurance12;
	
	@Column(name = "private_medical_insurance_24")
	public String privateMedicalInsurance24;
	
	@Column(name = "mortgage_protection_12")
	public String mortgageProtection12;
	
	@Column(name = "mortgage_protection_24")
	public String mortgageProtection24;
	
	@Column(name = "income_protection_12")
	public String incomeProtection12;
	
	@Column(name = "income_protection_24")
	public String incomeProtection24;
	
	@Column(name = "business_protection_12")
	public String businessProtection12;
	
	@Column(name = "business_protection_24")
	public String businessProtection24;
	
	@Column(name = "home_insurance_12")
	public String homeInsurance12;
	
	@Column(name = "home_insurance_24")
	public String homeInsurance24;
	
	@Column(name = "payment_protection_insurance_12")
	public String paymentProtectionInsurance12;
	
	@Column(name = "payment_protection_insurance_24")
	public String paymentProtectionInsurance24;
	
	@Column(name = "total_turnover_12")
	public String totalTurnover12;
	
	@Column(name = "total_turnover_24")
	public String totalTurnover24;
	
	@Column(name = "persistency_12")
	public String persistency12;
	
	@Column(name = "persistency_24")
	public String persistency24;

	@Column(name = "compliance_comments" , columnDefinition = "TEXT")
	public String complianceComments;
	
}
