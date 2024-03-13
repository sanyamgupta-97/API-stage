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
@Table(name = "previous_firm")
public class PreviousFirmEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "advisor_id")
	public String advisorId;

	@Column(name = "emp_history_id")
	public Long empHistoryId;

	@Column(name = "fca_regulated")
	public String fcaRegulated;

	@Column(name = "reference_now")
	public String referenceNow;

	@Column(name = "firm_name")
	public String firmName;

	@Column(name = "firm_fca_number")
	public String firmFcaNumber;

	@Column(name = "position_held")
	public String positionHeld;

	@Column(name = "employment_status")
	public String employmentStatus;

	@Column(name = "address")
	public String address;

	@Column(name = "postcode")
	public String postcode;

	@Column(name = "period_of_employment_from")
	public Date periodOfEmploymentFrom;

	@Column(name = "period_of_employment_to")
	public Date periodOfEmploymentTo;

	@Column(name = "employment_principal")
	public String employmentPrincipal;

	@Column(name = "reason_for_leaving")
	public String reasonForLeaving;

	@Column(name = "provide_details")
	public String provideDetails;

	@Column(name = "contact_firm")
	public String contactFirm;

	@Column(name = "reference_email")
	public String referenceEmail;

	@Column(name = "reference_phone")
	public String referencePhone;

	@Column(name = "gaps_employment_history")
	public String gapsEmploymentHistory;

	@Column(name = "contact_person")
	public String contactPerson;

}
