package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import java.sql.Date;
import java.util.List;

@Data
public class PersonalDetailsRes {

	public String status;
	public Long id;
	public String advisorId;
	public String name;
	public String jobTitle; 
	public Date startDate;
	public Date dateOfBirth; 
	public String homeAddress;
	public String homeTelephone; 
	public String mobile; 
	public String emailAddress; 
	public String bankName; 
	public String bankAddress; 
	public String sortCode; 
	public String accountNumber; 
	public String niNumber; 
	public String kinName; 
	public String relationship; 
	public String kinAddress; 
	public String kinTelephone; 
	public String kinMobile; 
	public String kinNiNumber; 
	public String kinSignature;
	public Date kinDate;
	public String complianceComments;
}
