package com.theassay.wealthmax.advisorapp.dto;

import java.util.List;

import lombok.Data;

@Data
public class DirectorshipsReq {

	public List<DirectorshipsList> directorshipsList;
	public String complianceComments;
}
