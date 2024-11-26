package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class CpdRegisterReq {

    private Long id;
    private String advisorId;
    private String courseName;
    private String category;
    private String format;
    private String state;
    private String location;
    private String date;
    private int hours;
    private int minutes;
    private String cpdActivity;
    private String activity;
    // private String requirements;
    private String certificate1;
    private String certificate2;
    private String certificate3;
    private String certificate4;
    private String comments;
    private String nameOfTheCandidate;
    private String status;
    // private int registerCpdHours;
    // private double percentage;
    // private int numberOfCpdAttempts;
    // private int examId;
    
}
