package com.theassay.wealthmax.advisorapp.enity;

import lombok.*;

import javax.persistence.*;

@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name = "library_document_master")
public class LibraryDocumentEntity {

    @Id
	@Column(name = "document_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long documentId;

	@Column(name = "category_id")
	private Long categoryId;

	@Column(name = "sub_category_id")
	private Long subCategoryId;

	@Column(name = "topic_id")
	private Long topicId;

	@Column(name = "title")
	private String title;

	@Column(name = "short_description")
	private String shortDescription;

	@Column(name = "key_words")
	private String keyWords;

	@Lob
	@Column(name = "document")
	private String document;

	@Column(name = "file_name")
	private String fileName;

	@Column(name = "material_type")
    private int materialType;

	@Column(name = "file_type")
	private  String fileType;

}
