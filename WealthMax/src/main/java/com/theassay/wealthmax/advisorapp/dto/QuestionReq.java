package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class QuestionReq {
    
    private Long id;
	private Long examId;
	
	private String question;
	private String optionOne;
	private String optionTwo;
	private String optionThree;
	private String optionFour;
	private String correctAnswer;
}
