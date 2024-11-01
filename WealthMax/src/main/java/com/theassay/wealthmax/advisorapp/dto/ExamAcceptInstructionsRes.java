package com.theassay.wealthmax.advisorapp.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class ExamAcceptInstructionsRes {

    private Long id;
	private int examId;
    private Date examAcceptInstructions;
    
}
