package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class ConductCompetentReq {

	public Long id;
	public String advisorId;
	public String role;
	public String value;

}
