package com.theassay.wealthmax.advisorapp.enity;

import java.sql.Date;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Table(name = "cpd_register")
public class CpdRegisterEntity {
    
    @Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "advisor_id")
	private String advisorId;

                                    //My CPD Screen
    @Column(name = "course_Name")
    private String courseName;

                                     //My CPD Screen
    @Column(name = "category")
    private String category;

                                     //My CPD Screen
    @Column(name = "format")
    private String format;

    @Column(name = "state")
    private String state;

    @Column(name = "location")
    private String location;

                                     //My CPD Screen
    @Column(name = "date")
    private String date;

    @Column(name = "minutes")
    private int minutes;

    @Column(name = "hours")
    private int hours;

    @Column(name = "cpd_Activity")
    private String cpdActivity;

                                 //My CPD Screen
    @Column(name = "activity")
    private String activity;

    // @Column(name = "requirements")
    // private String requirements;

                                     //My CPD Screen
    @Lob
    @Column(name="Certificate_One")
    private String certificate1;

                                     //My CPD Screen
    @Lob
    @Column(name="Certificate_Two")
    private String certificate2;

                                     //My CPD Screen
    @Lob
    @Column(name="Certificate_Three")
    private String certificate3;

                                     //My CPD Screen
    @Lob
    @Column(name="Certificate_Four")
    private String certificate4;


    @Column(name = "cpd_Comments")
    private String comments;

    @Column(name="name_of_candidate")
    private String nameOfTheCandidate;

    @Column(name="created_date")
    private Timestamp createdDate;

    @Column(name = "cpd_status")
    private String cpdStatus;

                                 //My CPD Screen
    // @Column(name = "register_cpd_hours")
    // private int registerCpdHours;

    // @Column(name="percentage")
    // private double percentage;

    
    
    // @Column(name = "number_of_cpd_attempts")
    // private int numberOfCpdAttempts = 0;

    // @Column(name = "exam_id")
	// private int examId=0;

}
