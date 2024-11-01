package com.theassay.wealthmax.advisorapp.enity;

import lombok.*;

import javax.persistence.*;

@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "topic_master")
public class TopicEntity {

    @Id
	@Column(name = "topic_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long topicId;

	@Column(name = "category_id")
	private Long categoryId;

	@Column(name = "sub_category_id")
	private Long subCategoryId;

	@Column(name = "topic_name")
	private String topicName;

	@Column(name = "status")
	private String status = "ACTIVE";

}
