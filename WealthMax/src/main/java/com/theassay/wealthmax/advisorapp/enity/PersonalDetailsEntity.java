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
@Table(name = "personal_details")
public class PersonalDetailsEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	private String advisorId;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "job_title")
	private String jobTitle;
	
	@Column(name = "start_date")
	private Date startDate;
	
	@Column(name = "date_of_birth")
	private Date dateOfBirth;
	
	@Column(name = "home_address")
	private String homeAddress;
	
	@Column(name = "home_telephone")
	private String homeTelephone;
	
	@Column(name = "mobile")
	private String mobile;
	
	@Column(name = "email_address")
	private String emailAddress;
	
	@Column(name = "bank_name")
	private String bankName;
	
	@Column(name = "bank_address")
	private String bankAddress;
	
	@Column(name = "sort_code")
	private String sortCode;
	
	@Column(name = "account_number")
	private String accountNumber;
	
	@Column(name = "ni_number")
	private String niNumber;
	
	@Column(name = "kin_name")
	private String kinName;
	
	@Column(name = "relationship")
	private String relationship;
	
	@Column(name = "kin_address")
	private String kinAddress;
	
	@Column(name = "kin_telephone")
	private String kinTelephone;
	
	@Column(name = "kin_mobile")
	private String kinMobile;
	
	@Column(name = "kin_ni_number")
	private String kinNiNumber;

	@Column(name = "compliance_comments" , columnDefinition = "TEXT")
	public String complianceComments;

}
