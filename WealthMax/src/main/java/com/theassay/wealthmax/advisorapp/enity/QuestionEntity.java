package com.theassay.wealthmax.advisorapp.enity;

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
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "question_master")
public class QuestionEntity {

    @Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "exam_id")
	private Long examId;
	
	@Lob
	@Column(name = "question")
	private String question;
	
	@Lob
	@Column(name = "option_one")
	private String optionOne;
	
	@Lob
	@Column(name = "option_two")
	private String optionTwo;
	
	@Lob
	@Column(name = "option_three")
	private String optionThree;
	
	@Lob
	@Column(name = "option_four")
	private String optionFour;
	
	@Column(name = "correct_answer")
	private String correctAnswer;    
}
