package com.theassay.wealthmax.advisorapp.dto;

import java.util.Date;

import lombok.Data;

@Data
public class ExamAcceptInstructionsReq {

    private Long id;
	private int examId;
    private Date examAcceptInstructions;
    
}
