package com.theassay.wealthmax.advisorapp.dto;

import java.util.Date;
import java.util.List;

import lombok.Data;

@Data
public class EmploymentHistoryRes {

       public String status;
	   public Long id;
	   public String advisorId;
	   public String currentFirm;
	   public String firmFacNumber;
	   public String positionHeld;
	   public String employmentStatus;
	   public String address;
	   public String postcode;
	   public Date periodEmploymentFrom;
	   public Date periodEmploymentTo;
	   public String appointedRepresentative;
	   public String principalName;
	   public String fcaRegulated;
	   public String principalFcaNumber;
	   public String principalsDuringEmployment;
	   public String referenceNow;
	   public String referenceEmail;
	   public String referencePhone;
	   public String contactPerson;
	   public String currentEmployer;
	   public String complianceComments;

	   public List<PreviousFirmRes> previousFirm;

}
