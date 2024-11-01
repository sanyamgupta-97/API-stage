package com.theassay.wealthmax.advisorapp.enity;

import lombok.*;

import javax.persistence.*;
import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "advisor_master")
public class AdvisorEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	private String advisorId;

	@Column(name = "recruiting_manager")
	private String recruitingManager;

	@Column(name = "recruiting_manager_id")
	private String recruitingManagerId;

	@Column(name = "name_of_candidate")
	private String nameOfCandidate;

	@Column(name = "do_meeting")
	private String domeeting;

	@Column(name = "email_id")
	private String emailId;

	@Column(name = "phone_no")
	private String phoneNo;

	@Column(name = "income")
	private double income=0.0;

	@Column(name = "income_to_earn")
	private double incomeToEarn=0.0;

	@Column(name = "goals")
	private String goals;

	@Column(name = "clients")
	private String clients;

	@Column(name = "family_members")
	private String familyMembers;

	@Column(name = "referrals")
	private String referrals;

	@Column(name = "protection_adviser")
	private String protectionAdviser;

	@Column(name = "role")
	private String role;

	@Column(name = "further_appointments")
	private String furtherAppointments;

	@Column(name = "achievements")
	private String achievements;

	@Column(name = "motivates")
	private String motivates;

	@Column(name = "work_example")
	private String workExample;

	@Column(name = "fairly")
	private String fairly;

	@Column(name = "wealthmax_protection")
	private String wealthmaxProtection;

	@Column(name = "customer_satisfaction")
	private String customerSatisfaction;

	@Column(name = "persuade")
	private String persuade;

	@Column(name = "rapport")
	private String rapport;

	@Column(name = "substantiate")
	private String substantiate;

	@Column(name = "reasons")
	private String reasons;

	@Column(name = "referees")
	private String referees;

	@Column(name = "recommend")
	private String recommend;

	@Column(name = "applicable")
	private String applicable;

	@Column(name = "pros")
	private String pros;

	@Column(name = "cons")
	private String cons;

	@Column(name = "notes")
	private String notes;

	@Column(name = "aspiration")
	private String aspiration;

	@Column(name = "financial_services")
	private String financialServices;

	@Column(name = "technology")
	private String technology;

	@Column(name = "trainings")
	private String trainings;

	@Column(name = "earn")
	private String earn;

	@Column(name = "dressed")
	private String dressed;

	@Column(name = "arrive_on_time")
	private String arriveOnTime;

	@Column(name = "status")
	private String status;

	@Column(name = "completion")
	private int completion = 0;

	@Column(name = "sent_date")
	private Date sentDate;

	@Column(name= "completed_date")
	private Date completedDate;

	@Column(name= "submitted_date")
	private Date submittedDate;

	@Column(name= "introducer_name")
	private String introducerName;

	@Column(name= "introducer_id")
	private String introducerId;

	@Column(name= "area_manager_name")
	private String areaManagerName;

	@Column(name= "area_manager_id")
	private String areaManagerId;

	@Column(name= "designation")
	private String designation;

	@Column(name = "password")
	private String password;

	@Column(name = "comments")
	private String comments;

	@Column(name= "approved_date")
	private Date approvedDate;

	@Column(name= "hrApproved_date")
	private Date hrApprovedDate;

	@Column(name= "hrRejected_date")
	private Date hrRejectedDate;

	@Column(name= "rejected_date")
	private Date rejectedDate;

}
