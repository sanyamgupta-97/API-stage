package com.theassay.wealthmax.advisorapp.dto;

import java.util.Date;

import lombok.Data;

@Data
public class ExamRes {

    private Long id;
    private String examTitle;
    private String examGroup;
    private String examStartingDate;
    private String examEndingDate;
    private int examNumberOfQuestions;
    private int examNumberOfQuestionsAdded;
    private int examDuration;
    private int cpdHours;
    private String examDescription;
    private String examInstructions;
    private String category;
    private String format;
    private String cpdActivity;
    private String examStatus;
    private int numberOfAttempts;
    
    
}
