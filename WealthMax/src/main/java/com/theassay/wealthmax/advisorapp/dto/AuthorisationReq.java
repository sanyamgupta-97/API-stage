package com.theassay.wealthmax.advisorapp.dto;

import java.util.List;

import lombok.Data;

@Data
public class AuthorisationReq {
    
	public Long id;
	public String advisorId;
	public String isAdvisor;
	public String role;
	public String overseasBusiness;
	public String overseasClient;
	public String complianceComments;
	
	public List<AuthorisationRoles> roles;
	
}
