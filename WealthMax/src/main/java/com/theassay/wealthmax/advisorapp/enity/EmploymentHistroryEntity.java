package com.theassay.wealthmax.advisorapp.enity;

import java.util.Date;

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
@Table(name = "employment_history")
public class EmploymentHistroryEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "advisor_id")
	private String advisorId;

	@Column(name = "current_firm")
	private String currentFirm;

	@Column(name = "firm_fac_number")
	private String firmFacNumber;

	@Column(name = "position_held")
	private String positionHeld;

	@Column(name = "employment_status")
	private String employmentStatus;

	@Column(name = "address")
	private String address;

	@Column(name = "postcode")
	private String postcode;

	@Column(name = "period_employment_from")
	private Date periodEmploymentFrom;

	@Column(name = "period_employment_to")
	private Date periodEmploymentTo;

	@Column(name = "appointed_representative")
	private String appointedRepresentative;

	@Column(name = "principal_name")
	private String principalName;

	@Column(name = "principal_fca_number")
	private String principalFcaNumber;

	@Column(name = "fca_regulated")
	private String fcaRegulated;

	@Column(name = "principals_during_employment")
	private String principalsDuringEmployment;

	@Column(name = "reference_now")
	private String referenceNow;

	@Column(name = "reference_email")
	private String referenceEmail;

	@Column(name = "reference_phone")
	private String referencePhone;

	@Column(name = "contact_person")
	private String contactPerson;

	@Column(name = "current_employer")
	private String currentEmployer;

	@Column(name = "compliance_comments" , columnDefinition = "TEXT")
	public String complianceComments;


}
