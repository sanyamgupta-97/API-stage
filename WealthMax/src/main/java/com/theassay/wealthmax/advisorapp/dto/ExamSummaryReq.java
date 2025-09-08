package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import java.util.Date;

import javax.persistence.Column;

@Data
public class ExamSummaryReq {
    private Long id;
    private String examTitle;
    // private String examGroup;
    private String advisorId;
    // private String examStartingDate;
    // private String examEndingDate;
    private String examStatus;
    // private String examResult;
    // private int totalUsers;
    // private int attemptedUsers;
    // private int totalQuestions;
    // private int totalCorrectAnswers;
    private int percentage;
    private int cpdHours;
    private String category;
    private String format;
    private int numberOfAttempts;
    //private String submittedDateTime;
    private int numberOfCpdAttempts;
    private int examId;
    private String nameOfTheCandidate;
    private String activity;
    private Date date;
}