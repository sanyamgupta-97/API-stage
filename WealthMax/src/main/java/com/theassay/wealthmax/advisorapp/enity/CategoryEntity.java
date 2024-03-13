package com.theassay.wealthmax.advisorapp.enity;

import lombok.*;

import javax.persistence.*;

@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "category_master")
public class CategoryEntity {

    @Id
	@Column(name = "category_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long categoryId;

	@Column(name = "category_name")
	private String categoryName;

	@Column(name = "status")
	private String status = "ACTIVE";

}
