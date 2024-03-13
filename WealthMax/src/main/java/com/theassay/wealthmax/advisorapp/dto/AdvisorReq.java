package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

@Data
public class AdvisorReq implements Serializable {
    public Long id;
    private final String advisorId;
    private final String recruitingManager;
    private final String recruitingManagerId;
    private final String nameOfCandidate;
    private final String domeeting;
    private final String emailId;
    private final String phoneNo;
    private final double income;
    private final double incomeToEarn;
    private final String goals;
    private final String clients;
    private final String familyMembers;
    private final String referrals;
    private final String protectionAdviser;
    private final String role;
    private final String furtherAppointments;
    private final String achievements;
    private final String motivates;
    private final String workExample;
    private final String fairly;
    private final String wealthmaxProtection;
    private final String customerSatisfaction;
    private final String persuade;
    private final String rapport;
    private final String substantiate;
    private final String reasons;
    private final String referees;
    private final String recommend;
    private final String applicable;
    private final String pros;
    private final String cons;
    private final String notes;
    private final String aspiration;
    private final String financialServices;
    private final String technology;
    private final String trainings;
    private final String earn;
    private final String dressed;
    private final String arriveOnTime;
    private final String status;
    private final int completion;
    private final Date sentDate;
    private final Date completedDate;
    private final Date submittedDate;
    private final String introducerName;
    private final String introducerId;
    private final String areaManagerName;
    private final String areaManagerId;
    private final String designation;
    private final String password;
    private final Date approvedDate;
    private final String comments;
    private final Date hrApprovedDate;
    private final Date hrRejectedDate;
    private final Date rejectedDate;
}
