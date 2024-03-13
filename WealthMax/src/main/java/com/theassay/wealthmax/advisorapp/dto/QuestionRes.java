package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class QuestionRes {

    private Long id;
	private int examId;
	
	private String question;
	private String optionOne;
	private String optionTwo;
	private String optionThree;
	private String optionFour;
	private String correctAnswer;
    
}
