package com.theassay.wealthmax.advisorapp.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class DeclarationRes {

	public String status;
	public Long id;
	public String advisorId;
	public String post;
	public String phone;
	public String sms;
	public String email; 
	public String signature;
	public String printName;
	public String position;
	public Date date;
	public String additionalNotes;
	public String signerName;
	public String ipAddress;
}
