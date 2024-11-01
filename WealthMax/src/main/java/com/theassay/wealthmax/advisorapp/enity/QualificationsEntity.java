package com.theassay.wealthmax.advisorapp.enity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "qualifications")
public class QualificationsEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "advisor_id")
	private String advisorId;

	@Column(name = "cemap", nullable = true)
	private String cemap;

	@Column(name = "cemap_date_attained", nullable = true)
	private Date cemapDateAttained;

	@Column(name = "maq", nullable = true)
	private String maq;

	@Column(name = "maq_date_attained",nullable = true)
	private Date maqDateAttained;

	@Column(name = "cemap_bridge", nullable = true)
	private String cemapBridge;

	@Column(name = "cemap_bridge_date_attained", nullable = true)
	private Date cemapBridgeDateAttained;

	@Column(name = "fpc_cefa", nullable = true)
	private String fpcCefa;

	@Column(name = "fpc_cefa_date_attained", nullable = true)
	private Date fpcCefaDateAttained;

	@Column(name = "cfl_cf6", nullable = true)
	private String cflCf6;

	@Column(name = "cfl_cf6_date_attained", nullable = true)
	private Date cflCf6DateAttained;

	@Column(name = "other_row1_col1", nullable = true)
	private String otherRow1Col1;

	@Column(name = "other_row1_col2", nullable = true)
	private String otherRow1Col2;

	@Column(name = "other_row1_col3", nullable = true)
	private String otherRow1Col3;

	@Column(name = "other_row2_col1", nullable = true)
	private String otherRow2Col1;

	@Column(name = "other_row2_col2", nullable = true)
	private String otherRow2Col2;

	@Column(name = "other_row2_col3", nullable = true)
	private String otherRow2Col3;

	@Column(name = "other_row3_col1", nullable = true)
	private String otherRow3Col1;

	@Column(name = "other_row3_col2", nullable = true)
	private String otherRow3Col2;

	@Column(name = "other_row3_col3", nullable = true)
	private String otherRow3Col3;

	@Column(name = "edu_qualification")
	private String eduQual;

	@Column(name = "edu_date_attained")
	private Date eduQualDateAttained;

	@Column(name = "compliance_comments" , columnDefinition = "TEXT")
	public String complianceComments;

}
