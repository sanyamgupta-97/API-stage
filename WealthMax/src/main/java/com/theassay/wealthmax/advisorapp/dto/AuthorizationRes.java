package com.theassay.wealthmax.advisorapp.dto;

import java.util.List;



import lombok.Data;

@Data
public class AuthorizationRes {

	public String status;
	public Long id;
	public String advisorId;
	public String isAdvisor;
	public String role;
	public String overseasBusiness;
	public String overseasClient;
	public String complianceComments;
	
	public List<AuthorisationRolesRes> authorisationRoles;

	
	
}
