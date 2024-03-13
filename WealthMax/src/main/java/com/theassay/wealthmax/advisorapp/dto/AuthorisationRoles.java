package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class AuthorisationRoles {

	public Long id;
	public String advisorId;
	public Long authorisationId;
	public String role;
	public String value;
	
}
