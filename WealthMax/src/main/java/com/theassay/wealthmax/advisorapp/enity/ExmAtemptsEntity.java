package com.theassay.wealthmax.advisorapp.enity;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

import org.springframework.beans.factory.annotation.Required;

import java.util.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "exam_atempts_master")
public class ExmAtemptsEntity {
    
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "exam_title")
    private String examTitle;
    
    @Column(name = "exam_group")
    private String examGroup;
    
    @Column(name = "exam_starting_date")
    private String examStartingDate;
    
    @Column(name = "exam_ending_date")
    private String examEndingDate;
    
    @Column(name = "exam_number_of_questions")
    private int examNumberOfQuestions;

    @Column(name = "exam_number_of_questions_added")
    private int examNumberOfQuestionsAdded = 0;
    
    @Column(name = "exam_duration")
    private int examDuration;

    @Column(name = "cpd_hours")
    private int cpdHours;
    
    @Column(name = "exam_description")
    private String examDescription;
    
    @Column(name = "exam_status")
    private String examStatus;

    @Column(name = "category")
    private String category;

    @Column(name = "format")
    private String format;

    @Column(name = "number_of_attempts")
    private int numberOfAttempts;

    @Column(name="cpd_Activity")
    private String cpdActivity;
    
    @Lob
    @Column(name = "exam_instructions")
    private String examInstructions;

    @Column(name = "number_of_cpd_attempts")
    private int numberOfCpdAttempts = 0;
}
