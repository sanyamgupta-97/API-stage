package com.theassay.wealthmax.advisorapp.enity;

import java.sql.Date;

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
@Table(name = "financial_info")
public class FinancialInfoEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	private String advisorId;
	
	@Column(name = "principle_residence")
	private String principleResidence;
	
	@Column(name = "other_properties")
	private String otherProperties;
	
	@Column(name = "bank_accounts")
	private String bankAccounts;
	
	@Column(name = "savings")
	private String savings;
	
	@Column(name = "investments")
	private String investments;
	
	@Column(name = "total_assets")
	private String totalAssets;
	
	@Column(name = "mortgage")
	private String mortgage;
	
	@Column(name = "other_mortgages")
	private String otherMortgages;
	
	@Column(name = "loans")
	private String loans;
	
	@Column(name = "hire_purchase")
	private String hirePurchase;
	
	@Column(name = "payment_arrangements")
	private String paymentArrangements;
	
	@Column(name = "industry_debt")
	private String industryDebt;
	
	@Column(name = "total_liabilities")
	private String totalLiabilities;
	
	@Column(name = "full_name")
	private String fullName;
	
	@Column(name = "email_id")
	private String emailId;
	
	@Column(name = "phone_no")
	private String phoneNo;

	@Column(name = "mortgage_in_place")
	private String mortgageInPlace;

	@Column(name = "property_value")
	private String propertyValue;
	
	@Column(name = "outstanding_value")
	private String outstandingValue;
	
	@Column(name = "re_mortgage_date")
	private Date reMortgageDate;
	
	@Column(name = "mortgage_lender")
	private String mortgageLender;
	
	@Column(name = "rate_of_interest")
	private String rateOfInterest;
	
	@Column(name = "outstanding_term")
	private String outstandingTerm;
	
	@Column(name = "monthly_payment")
	private String monthlyPayment;
	
	@Column(name = "have_a_will")
	private String haveAWill;

	@Column(name = "protection")
	private String protection;

	@Column(name = "life_cover_amount")
	private String lifeCoverAmount;
	
	@Column(name = "life_cover_term")
	private String lifeCoverTerm;
	
	@Column(name = "critical_illness_amount")
	private String criticalIllnessAmount;
	
	@Column(name = "critical_illness_term")
	private String criticalIllnessTerm;
	
	@Column(name = "income_protection_amount")
	private String incomeProtectionAmount;
	
	@Column(name = "income_protection_term")
	private String incomeProtectionTerm;
	
	@Column(name = "relevant_life_amount")
	private String relevantLifeAmount;
	
	@Column(name = "relevant_life_term")
	private String relevantLifeTerm;
	
	@Column(name = "health_insurance_amount")
	private String healthInsuranceAmount;
	
	@Column(name = "health_insurance_term")
	private String healthInsuranceTerm;

	@Column(name = "compliance_comments")
	public String complianceComments;

}
