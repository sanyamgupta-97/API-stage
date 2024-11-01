package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class ExamAtemptsReq {
    
    private Long id;
    private String examTitle;
    private String examGroup;
    private String examStartingDate;
    private String examEndingDate;
    private int examNumberOfQuestions;
    private int examNumberOfQuestionsAdded = 0;
    private int examDuration;
    private int cpdHours;
    private String examDescription;
    private String examStatus;
    private String category;
    private String format;
    private int numberOfAttempts;
    private String cpdActivity;
    private String examInstructions;
    private int numberOfCpdAttempts = 0;
    
}
