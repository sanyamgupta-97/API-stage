package com.theassay.wealthmax.advisorapp.dto;

import java.util.List;

import lombok.Data;

@Data
public class ConductRes {

	   public String status;
	   public Long id;
	   public String advisorId;
	   public String traineeAdvisers;
	   public String traineeAdvisersFrom;
	   public String traineeAdvisersTo;
	   public String supervisingTraineeAdvisers;
	   public Long cpdActivity;
	   public String criminalConvictions;
	   public String bankruptcyProceedings;
	   public String panelRemoval;
	   public String saleOfArch;
	   public String fcaWarning;
	   public String regulatedBusiness;
	   public String regulatedActivity;
	   public String fitnessAndPropriety;
	   public String businessFirmIndividual;
	   public String firmOrIndividual;
	   public String financialServicesIndustry;
	   public String monthlyExpenses;
	   public String totalAssets;
	   public String propertyRepossessed;
	   public String countyCourtJudgement;
	   public String bankruptcyOrder;
	   public String paymentArrangement;
	   public String additionalInformation;
	   public String overdrafts;
	   public String criminalOffence;

		 public String criminalConvictionsDesc;
		 public String bankruptcyProceedingsDesc;
		 public String panelRemovalDesc;
		 public String saleOfArchDesc;
		 public String fcaWarningDesc;
		 public String regulatedBusinessDesc;
		 public String regulatedActivityDesc;
		 public String fitnessAndProprietyDesc;
		 public String businessFirmIndividualDesc;
		 public String firmOrIndividualDesc;
		 public String monthlyExpensesDesc;
		 public String totalAssetsDesc;
		 public String propertyRepossessedDesc;
		 public String countyCourtJudgementDesc;
		 public String bankruptcyOrderDesc;
		 public String paymentArrangementDesc;
		 public String additionalInformationDesc;
		 public String overdraftsDesc;
		 public String criminalOffenceDesc;

		 public List<ConductCompetentRes> conductCompetentRes;

		 public String complianceComments;

}
