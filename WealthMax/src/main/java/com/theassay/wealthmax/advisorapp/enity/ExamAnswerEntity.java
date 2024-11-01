package com.theassay.wealthmax.advisorapp.enity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "exam_answers")
public class ExamAnswerEntity {
	

    @Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "advisor_id")
	private String advisorId;
	
	@Column(name = "exam_id")
	private int examId;

	@Column(name="question_id")
	private int questionId;

	// @Column(name="question")
	// private String question;

	@Column(name = "given_answer")
	private String givenAnswer;
	
	@Column(name = "correct_answer")
	private String correctAnswer;

	@Column(name = "submitted_date_time")
	private String submittedDateTime;
	
	@Column(name = "result")
	private int result = 0;

	@Column(name="exam_time_remaining")
	private String examtimeRemaining;
    
}
