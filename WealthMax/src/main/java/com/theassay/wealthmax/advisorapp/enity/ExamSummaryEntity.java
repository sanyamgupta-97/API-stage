package com.theassay.wealthmax.advisorapp.enity;

import lombok.*;

import java.util.Date;

import javax.persistence.*;



@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "exam_result_summary")
public class ExamSummaryEntity {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "exam_title")
    private String examTitle;
    

    @Column(name = "advisor_id")
    private String advisorId;
    
    
    @Column(name = "exam_status")
    private String examStatus;


    // @Column(name = "total_users")
    // private int totalUsers = 0;

    // @Column(name = "attempted_users")
    // private int attemptedUsers = 0;

    // @Column(name = "total_questions")
    // private int totalQuestions;

    // @Column(name = "total_correct_answers")
    // private int totalCorrectAnswers;

    @Column(name = "percentage")
    private int percentage;

    @Column(name = "cpd_houTrs")
    private int cpdHours;

    // @Column(name = "submitted_date_time")
	// private String submittedDateTime;

    @Column(name = "category")
    private String category;

    @Column(name = "format")
    private String format;

    @Column(name = "number_of_attempts")
    private int numberOfAttempts;


    @Column(name = "number_of_cpd_attempts")
    private int numberOfCpdAttempts = 0;

    @Column(name = "exam_id")
	private int examId=0;

    @Column(name="name_of_candidate")
    private String nameOfTheCandidate;

    @Column(name = "activity")
    private String activity;

    @Column(name = "date")
    private Date date;

}
