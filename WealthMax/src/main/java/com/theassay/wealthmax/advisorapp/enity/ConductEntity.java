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
@Table(name = "conduct")
public class ConductEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "advisor_id")
	private String advisorId;

	@Column(name = "trainee_advisers")
	private String traineeAdvisers;

	@Column(name = "trainee_advisers_from")
	private String traineeAdvisersFrom;

	@Column(name = "trainee_advisers_to")
	private String traineeAdvisersTo;

	@Column(name = "supervising_trainee_advisers")
	private String supervisingTraineeAdvisers;

	@Column(name = "cpd_activity")
	private Long cpdActivity;

	@Column(name = "criminal_convictions")
	private String criminalConvictions;

	@Column(name = "bankruptcy_proceedings")
	private String bankruptcyProceedings;

	@Column(name = "panel_removal")
	private String panelRemoval;

	@Column(name = "sale_of_arch")
	private String saleOfArch;

	@Column(name = "fca_warning")
	private String fcaWarning;

	@Column(name = "regulated_business")
	private String regulatedBusiness;

	@Column(name = "regulated_activity")
	private String regulatedActivity;

	@Column(name = "fitness_and_propriety")
	private String fitnessAndPropriety;

	@Column(name = "business_firm_individual")
	private String businessFirmIndividual;

	@Column(name = "firm_or_individual")
	private String firmOrIndividual;

	@Column(name = "financial_services_industry")
	private String financialServicesIndustry;

	@Column(name = "monthly_expenses")
	private String monthlyExpenses;

	@Column(name = "total_assets")
	private String totalAssets;

	@Column(name = "property_repossessed")
	private String propertyRepossessed;

	@Column(name = "county_court_judgement")
	private String countyCourtJudgement;

	@Column(name = "bankruptcy_order")
	private String bankruptcyOrder;

	@Column(name = "payment_arrangement")
	private String paymentArrangement;

	@Column(name = "additional_information")
	private String additionalInformation;

	@Column(name = "overdrafts")
	private String overdrafts;

	@Column(name = "criminal_offence")
	private String criminalOffence;

  @Column(name = "criminal_convictions_desc")
  private String criminalConvictionsDesc;

  @Column(name = "bankruptcy_proceedings_desc")
  private String bankruptcyProceedingsDesc;
  @Column(name = "panel_removal_desc")
  private String panelRemovalDesc;
  @Column(name = "sale_of_arch_desc")
  private String saleOfArchDesc;
  @Column(name = "fca_warning_desc")
  private String fcaWarningDesc;
  @Column(name = "regulated_business_desc")
  private String regulatedBusinessDesc;
  @Column(name = "regulated_activity_desc")
  private String regulatedActivityDesc;
  @Column(name = "fitness_and_propriety_desc")
  private String fitnessAndProprietyDesc;
  @Column(name = "business_firm_individual_desc")
  private String businessFirmIndividualDesc;
  @Column(name = "firm_or_individual_desc")
  private String firmOrIndividualDesc;
  @Column(name = "monthly_expenses_desc")
  private String monthlyExpensesDesc;
  @Column(name = "total_assets_desc")
  private String totalAssetsDesc;
  @Column(name = "property_repossessed_desc")
  private String propertyRepossessedDesc;
  @Column(name = "county_court_judgement_desc")
  private String countyCourtJudgementDesc;
  @Column(name = "bankruptcy_order_desc")
  private String bankruptcyOrderDesc;
  @Column(name = "payment_arrangement_desc")
  private String paymentArrangementDesc;
  @Column(name = "additional_information_desc")
  private String additionalInformationDesc;
  @Column(name = "overdrafts_desc")
  private String overdraftsDesc;
  @Column(name = "criminal_offence_desc")
  private String criminalOffenceDesc;

  @Column(name = "compliance_comments" , columnDefinition = "TEXT")
  public String complianceComments;

}
