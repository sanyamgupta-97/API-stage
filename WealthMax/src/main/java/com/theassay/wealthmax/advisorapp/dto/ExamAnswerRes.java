package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class ExamAnswerRes {

    private Long id;
	private String advisorId;
	private int examId;
	private int questionId;
	private String question;
	private String givenAnswer;
	private String correctAnswer;
	private int result;
   private String submittedDateTime;
   private String examtimeRemaining;
	
}
