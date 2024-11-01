package com.theassay.wealthmax.advisorapp.enity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.sql.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "medical_info")
public class MedicalDetailsEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	private String advisorId;

	@Column(name = "medical_name")
	private String medicalName;
	
	@Column(name = "medical_address")
	private String medicalAddress;
	
	@Column(name = "medical_phone")
	private String medicalPhone;
	
	@Column(name = "medical_date_of_birth")
	private Date medicalDateOfBirth;
	
	@Column(name = "absence_from_work_days")
	private String absenceFromWorkDays;
	
	@Column(name = "absence_from_work_periods")
	private String absenceFromWorkPeriods;
	
	@Column(name = "wear_glasses")
	private String wearGlasses;
	
	@Column(name = "any_medication")
	private String anyMedication;
	
	@Column(name = "physical_mental_condition")
	private String physicalMentalCondition;
	
	@Column(name = "sufferred_injury")
	private String sufferredInjury;
	
	@Column(name = "disability")
	private String disability;
	
	@Column(name = "disability_further_details")
	private String disabilityFurtherDetails;
	
	@Column(name = "info_signature")
	private String infoSignature;
	
	@Column(name = "info_date")
	private Date infoDate;

	@Column(name = "compliance_comments" , columnDefinition = "TEXT")
	public String complianceComments;

}
