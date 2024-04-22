package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

@Data
public class AdvisorReq implements Serializable {
    public Long id;
    private  String advisorId;
    private  String recruitingManager;
    private  String recruitingManagerId;
    private  String nameOfCandidate;
    private  String domeeting;
    private  String emailId;
    private  String phoneNo;
    private  double income;
    private  double incomeToEarn;
    private  String goals;
    private  String clients;
    private  String familyMembers;
    private  String referrals;
    private  String protectionAdviser;
    private  String role;
    private  String furtherAppointments;
    private  String achievements;
    private  String motivates;
    private  String workExample;
    private  String fairly;
    private  String wealthmaxProtection;
    private  String customerSatisfaction;
    private  String persuade;
    private  String rapport;
    private  String substantiate;
    private  String reasons;
    private  String referees;
    private  String recommend;
    private  String applicable;
    private  String pros;
    private  String cons;
    private  String notes;
    private  String aspiration;
    private  String financialServices;
    private  String technology;
    private  String trainings;
    private  String earn;
    private  String dressed;
    private  String arriveOnTime;
    private  String status;
    private  int completion;
    private  Date sentDate;
    private  Date completedDate;
    private  Date submittedDate;
    private  String introducerName;
    private  String introducerId;
    private  String areaManagerName;
    private  String areaManagerId;
    private  String designation;
    private  String password;
    private  Date approvedDate;
    private  String comments;
    private  Date hrApprovedDate;
    private  Date hrRejectedDate;
    private  Date rejectedDate;
}
