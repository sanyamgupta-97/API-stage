package com.theassay.wealthmax.advisorapp.enity;

import lombok.*;

import javax.persistence.*;

@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "sub_category_master")
public class SubCategoryEntity {

    @Id
	@Column(name = "sub_category_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long subCategoryId;

	@Column(name = "category_id")
	private Long categoryId;

	@Column(name = "sub_category_name")
	private String subCategoryName;

	@Column(name = "status")
	private String status = "ACTIVE";

}
