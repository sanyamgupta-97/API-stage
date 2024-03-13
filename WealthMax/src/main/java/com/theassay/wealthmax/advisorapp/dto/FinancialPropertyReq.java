package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class FinancialPropertyReq {

	public Long id;
	public String advisorId;
    public String propertyName; 
    private String propertyType;
    public String postcode;
    public String value;
    public String mortgage;
	
}
