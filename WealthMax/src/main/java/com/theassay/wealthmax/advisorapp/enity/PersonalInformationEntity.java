package com.theassay.wealthmax.advisorapp.enity;

import java.sql.Date;
import java.sql.Timestamp;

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
@Table(name = "personal_information")
public class PersonalInformationEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	public String advisorId;
	
	@Column(name = "title")
	public String title;
	
	@Column(name = "full_name")
	public String fullName;
	
	@Column(name = "email_address")
	public String emailAddress;
	
	@Column(name = "ar_name")
	public String arName;
	
	@Column(name = "telephone")
	public Long telePhone;
	
	@Column(name = "mobile")
	public String mobile;
	
	@Column(name = "date_of_birth")
	public Date dateOfBirth;
	
	@Column(name = "ni_number")
	public String niNumber;
	
	@Column(name = "nationality")
	public String nationality;
	
	@Column(name = "previous_name")
	public String previousName;
	
	@Column(name = "date_of_name_change")
	public Date dateOfNameChange;
	
	@Column(name = "hear_about_us")
	public String hearAboutUs;
	
	@Column(name = "reason_for_change")
	public String reasonForChange;
	
	@Column(name = "individual_ref_num")
	public String individualRefNum;
	
	@Column(name = "bdm_referenceName")
	public String bdmReferenceName;
	
	@Column(name = "advisor_status")
	public String advisorStatus;
	
	@Column(name = "created_on")
	public Timestamp createdOn;
	
	@Column(name = "created_by")
	public String createdBy;
	
	@Column(name="last_updated_on")
	public Timestamp lastUpdatedOn;
	
	@Column(name = "last_updated_by")
	public String lastUpdatedBy;

	@Column(name = "job_title")
	public String jobTitle;

	@Column(name = "compliance_comments" , columnDefinition = "TEXT")
	public String complianceComments;
	
}
