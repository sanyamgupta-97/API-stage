package com.theassay.wealthmax.advisorapp.enity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "documents")
public class DocumentsEntity {

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "advisor_id")
	private String advisorId;

	@Lob
	@Column(name = "id_proof", columnDefinition = "TEXT")
	private String idProof;

	@Lob
	@Column(name = "address_proof", columnDefinition = "TEXT")
	private String addressProof;

	@Lob
	@Column(name = "educational_qualifications", columnDefinition = "TEXT")
	private String educationalQualifications;

	@Lob
	@Column(name = "professional_certificate", columnDefinition = "TEXT")
	private String professionalCertificate;

	@Lob
	@Column(name = "bank_stmt1", columnDefinition = "TEXT")
	private String bankStmt1;

	@Lob
	@Column(name = "bank_stmt2", columnDefinition = "TEXT")
	private String bankStmt2;

	@Lob
	@Column(name = "bank_stmt3", columnDefinition = "TEXT")
	private String bankStmt3;

	@Lob
	@Column(name = "bank_stmt4", columnDefinition = "TEXT")
	private String bankStmt4;

	@Lob
	@Column(name = "bank_stmt5", columnDefinition = "TEXT")
	private String bankStmt5;

	@Lob
	@Column(name = "bank_stmt6", columnDefinition = "TEXT")
	private String bankStmt6;

	@Lob
	@Column(name = "tax_return", columnDefinition = "TEXT")
	private String taxReturn;

	@Lob
	@Column(name = "tax_return2", columnDefinition = "TEXT")
	private String taxReturn2;

	@Lob
	@Column(name = "tax_return3", columnDefinition = "TEXT")
	private String taxReturn3;

	@Lob
	@Column(name = "credit_report", columnDefinition = "TEXT")
	private String creditReport;

	@Column(name = "additional_document_heading1", columnDefinition = "TEXT")
	private String additionalDocumentHeading1;

	@Column(name = "additional_document_heading2", columnDefinition = "TEXT")
	private String additionalDocumentHeading2;

	@Column(name = "additional_document_heading3", columnDefinition = "TEXT")
	private String additionalDocumentHeading3;

	@Lob
	@Column(name = "additional_document1", columnDefinition = "TEXT")
	private String additionalDocument1;

	@Lob
	@Column(name = "additional_document2", columnDefinition = "TEXT")
	private String additionalDocument2;

	@Lob
	@Column(name = "additional_document3", columnDefinition = "TEXT")
	private String additionalDocument3;

	@Column(name = "id_proof_url")
	private String idProofUrl;

	@Column(name = "address_proof_url")
	private String addressProofUrl;

	@Column(name = "educational_qualifications_url")
	private String educationalQualificationsUrl;

	@Column(name = "professional_certificate_url")
	private String professionalCertificateUrl;

	@Column(name = "bank_stmt1_url")
	private String bankStmt1Url;

	@Column(name = "bank_stmt2_url")
	private String bankStmt2Url;

	@Column(name = "bank_stmt3_url")
	private String bankStmt3Url;

	@Column(name = "bank_stmt4_url")
	private String bankStmt4Url;

	@Column(name = "bank_stmt5_url")
	private String bankStmt5Url;

	@Column(name = "bank_stmt6_url")
	private String bankStmt6Url;

	@Column(name = "tax_return_url")
	private String taxReturnUrl;

	@Column(name = "tax_return_url2")
	private String taxReturn2Url;

	@Column(name = "tax_return_url3")
	private String taxReturn3Url;

	@Column(name = "credit_report_url")
	private String creditReportUrl;

	@Column(name = "additional_document1_url")
	private String additionalDocument1Url;

	@Column(name = "additional_document2_url")
	private String additionalDocument2Url;

	@Column(name = "additional_document3_url")
	private String additionalDocument3Url;

	@Column(name = "id_proof_status")
	private String idProofStatus;

	@Column(name = "address_proof_status")
	private String addressProofStatus;

	@Column(name = "educational_qualifications_status")
	private String educationalQualificationsStatus;

	@Column(name = "professional_certificate_status")
	private String professionalCertificateStatus;

	@Column(name = "bank_stmt1_status")
	private String bankStmt1Status;

	@Column(name = "bank_stmt2_status")
	private String bankStmt2Status;

	@Column(name = "bank_stmt3_status")
	private String bankStmt3Status;

	@Column(name = "bank_stmt4_status")
	private String bankStmt4Status;

	@Column(name = "bank_stmt5_status")
	private String bankStmt5Status;

	@Column(name = "bank_stmt6_status")
	private String bankStmt6Status;

	@Column(name = "tax_return_status")
	private String taxReturnStatus;

	@Column(name = "tax_return_status2")
	private String taxReturn2Status;
	
	@Column(name = "tax_return_status3")
	private String taxReturn3Status;

	@Column(name = "credit_report_status")
	private String creditReportStatus;

	@Column(name = "additional_document1_status")
	private String additionalDocument1Status;

	@Column(name = "additional_document2_status")
	private String additionalDocument2Status;

	@Column(name = "additional_document3_status")
	private String additionalDocument3Status;

	@Column(name = "id_proof_comments")
	private String idProofComments;

	@Column(name = "address_proof_comments")
	private String addressProofComments;

	@Column(name = "educational_qualifications_comments")
	private String educationalQualificationsComments;

	@Column(name = "professional_certificate_comments")
	private String professionalCertificateComments;

	@Column(name = "bank_stmt1_comments")
	private String bankStmt1Comments;

	@Column(name = "bank_stmt2_comments")
	private String bankStmt2Comments;

	@Column(name = "bank_stmt3_comments")
	private String bankStmt3Comments;

	@Column(name = "bank_stmt4_comments")
	private String bankStmt4Comments;

	@Column(name = "bank_stmt5_comments")
	private String bankStmt5Comments;

	@Column(name = "bank_stmt6_comments")
	private String bankStmt6Comments;

	@Column(name = "tax_return_comments")
	private String taxReturnComments;

	
	@Column(name = "tax_return_comments2")
	private String taxReturn2Comments;

	
	@Column(name = "tax_return_comments3")
	private String taxReturn3Comments;
	

	@Column(name = "credit_report_comments")
	private String creditReportComments;

	@Column(name = "additional_document1_comments")
	private String additionalDocument1Comments;

	@Column(name = "additional_document2_comments")
	private String additionalDocument2Comments;

	@Column(name = "additional_document3_comments")
	private String additionalDocument3Comments;

	@Column(name = "approved_count")
	private int approvedCount = 0;
}
