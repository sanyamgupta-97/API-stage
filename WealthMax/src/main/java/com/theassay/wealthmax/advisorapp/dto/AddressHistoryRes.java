package com.theassay.wealthmax.advisorapp.dto;

import java.sql.Date;
import java.util.List;

import lombok.Data;

@Data
public class AddressHistoryRes {

	public String status;

	public Long id;

	public String advisorId;

	public String currAddress;

	public String postCode;

	public String residentialStatus;

	public Date stayStartDate;

	public List<AddressHistoryPreviousRes> previousResidentialAddresses;

	public String complianceComments;

	public String manualEnter;

}
