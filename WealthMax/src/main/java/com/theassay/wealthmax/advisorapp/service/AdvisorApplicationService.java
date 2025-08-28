package com.theassay.wealthmax.advisorapp.service;

import java.util.List;

import com.sendgrid.Response;
import com.theassay.wealthmax.advisorapp.dto.AddressHistoryReq;
import com.theassay.wealthmax.advisorapp.dto.AddressHistoryRes;
import com.theassay.wealthmax.advisorapp.dto.AdvisorList;
import com.theassay.wealthmax.advisorapp.dto.AdvisorReq;
import com.theassay.wealthmax.advisorapp.dto.AuthorisationReq;
import com.theassay.wealthmax.advisorapp.dto.AuthorizationRes;
import com.theassay.wealthmax.advisorapp.dto.ConductReq;
import com.theassay.wealthmax.advisorapp.dto.ConductRes;
import com.theassay.wealthmax.advisorapp.dto.CpdRegisterReq;
import com.theassay.wealthmax.advisorapp.dto.DeclarationReq;
import com.theassay.wealthmax.advisorapp.dto.DeclarationRes;
import com.theassay.wealthmax.advisorapp.dto.DirectorshipsReq;
import com.theassay.wealthmax.advisorapp.dto.DirectorshipsRes;
import com.theassay.wealthmax.advisorapp.dto.DocumentsReq;
import com.theassay.wealthmax.advisorapp.dto.DocumentsRes;
import com.theassay.wealthmax.advisorapp.dto.EmailReqList;
import com.theassay.wealthmax.advisorapp.dto.EmailRequest;
import com.theassay.wealthmax.advisorapp.dto.EmployeeDocumentsReq;
import com.theassay.wealthmax.advisorapp.dto.EmploymentHistoryRes;
import com.theassay.wealthmax.advisorapp.dto.EmploymentHistroryReq;
import com.theassay.wealthmax.advisorapp.dto.ExamAcceptInstructionsReq;
import com.theassay.wealthmax.advisorapp.dto.ExamAnswerReq;
import com.theassay.wealthmax.advisorapp.dto.ExamMaterialReq;
import com.theassay.wealthmax.advisorapp.dto.ExamReq;
import com.theassay.wealthmax.advisorapp.dto.ExamSummaryReq;
import com.theassay.wealthmax.advisorapp.dto.FinancialInfoReq;
import com.theassay.wealthmax.advisorapp.dto.FinancialInfoRes;
import com.theassay.wealthmax.advisorapp.dto.MedicalDetailsReq;
import com.theassay.wealthmax.advisorapp.dto.MedicalDetailsRes;
import com.theassay.wealthmax.advisorapp.dto.NotificationReq;
import com.theassay.wealthmax.advisorapp.dto.NotificationTemplateReq;
import com.theassay.wealthmax.advisorapp.dto.NotificationTemplateRes;
import com.theassay.wealthmax.advisorapp.dto.PersonalDetailsReq;
import com.theassay.wealthmax.advisorapp.dto.PersonalDetailsRes;
import com.theassay.wealthmax.advisorapp.dto.PersonalInformationReq;
import com.theassay.wealthmax.advisorapp.dto.PersonalInformationRes;
import com.theassay.wealthmax.advisorapp.dto.QualificationRes;
import com.theassay.wealthmax.advisorapp.dto.QualificationsReq;
import com.theassay.wealthmax.advisorapp.dto.QuestionReq;
import com.theassay.wealthmax.advisorapp.dto.SalesInfoReq;
import com.theassay.wealthmax.advisorapp.dto.SalesInfoRes;
import com.theassay.wealthmax.advisorapp.enity.AdvisorEntity;
import com.theassay.wealthmax.advisorapp.enity.CategoryEntity;
import com.theassay.wealthmax.advisorapp.enity.CpdRegisterEntity;
import com.theassay.wealthmax.advisorapp.enity.DocumentsEntity;
import com.theassay.wealthmax.advisorapp.enity.EmployeeDocumentEntity;
import com.theassay.wealthmax.advisorapp.enity.ExamAcceptInstructionsEntity;
import com.theassay.wealthmax.advisorapp.enity.ExamAnswerEntity;
import com.theassay.wealthmax.advisorapp.enity.ExamEntity;
import com.theassay.wealthmax.advisorapp.enity.ExamMaterialEntity;
import com.theassay.wealthmax.advisorapp.enity.ExamSummaryEntity;
import com.theassay.wealthmax.advisorapp.enity.ExmAtemptsEntity;
import com.theassay.wealthmax.advisorapp.enity.LibraryDocumentEntity;
import com.theassay.wealthmax.advisorapp.enity.NotificationEntity;
import com.theassay.wealthmax.advisorapp.enity.QuestionEntity;
import com.theassay.wealthmax.advisorapp.enity.SubCategoryEntity;
import com.theassay.wealthmax.advisorapp.enity.TopicEntity;
import com.theassay.wealthmax.common.CommonObject;
import com.theassay.wealthmax.common.CommonResponse;


public interface AdvisorApplicationService {

	CommonResponse personalInformation(PersonalInformationReq request);

	CommonResponse addressHistory(AddressHistoryReq request);

	CommonResponse addDocuments(DocumentsReq request);

	PersonalInformationRes getPersonalInformation(String id);

	AddressHistoryRes getAddressHistory(String advisorId);

	CommonResponse addAuthorization(AuthorisationReq request);

	CommonResponse addConduct(ConductReq request);

	CommonResponse addDirectorships(DirectorshipsReq request);

	CommonResponse addEmploymentHistory(EmploymentHistroryReq request);

	CommonResponse addQualifications(QualificationsReq request);

	CommonResponse addSalesInfo(SalesInfoReq request);

	CommonResponse addFinancialInfo(FinancialInfoReq request);

	CommonResponse addPersonalDetails(PersonalDetailsReq request);

	CommonResponse addMedicalDetails(MedicalDetailsReq request);

	CommonResponse addDeclaration(DeclarationReq request);

	AuthorizationRes getAuthorization(String advisorId);

	ConductRes getConduct(String advisorId);

	List<DirectorshipsRes> getDirectorships(String advisorId);

	EmploymentHistoryRes getEmploymentHistory(String advisorId);

	QualificationRes getQualification(String advisorId);

	SalesInfoRes getSalesinfo(String advisorId);

	FinancialInfoRes getFinancialinfo(String advisorId);

	PersonalDetailsRes getPersonalDetails(String advisorId);

	MedicalDetailsRes getMedicalDetails(String advisorId);

	DeclarationRes getDeclaration(String advisorId);

	abstract CommonResponse addComplianceComments(String pageId, String advisorId, String advisorName,
			String complianceComments);

	CommonResponse updateAdvisorStatus(String advisorId, String advisorStatus, String role, String comments);

	DocumentsRes getDocuments(String advisorId);

	List<AdvisorList> getAdvisorListBasedOnStatus(String advisorStatus);

	List<AdvisorEntity> getAdvisorsByStatus(String status);

	CommonResponse removeFinancialInfoProperty(Long financialId, Long propertyId, String advisorId);

	CommonResponse addAdvisor(AdvisorReq advisor);

	// AdvisorRes getAdvisor(String advisorId)

	int getApprovalCount(String id);

	List<NotificationTemplateRes> getNotificationTemplates();

	NotificationTemplateRes getNotificationDetails(String id);

	CommonResponse addNotificationTemplate(NotificationTemplateReq request);

	// Employee Documents

	CommonResponse addEmployeeDocument(EmployeeDocumentsReq request);

	List<EmployeeDocumentEntity> getEmployeeDocuments();

	CommonResponse deleteEmployeeDocuments(Long id);

	// void editEmployeeDocuments(EmployeeDocumentsRes employeeDocumentsRes,Long
	// id);

	List<EmployeeDocumentEntity> getEmployeeDocumentById(String advisorId);

	EmployeeDocumentEntity getEmployeeDocumentByType(String documentType, String advisorId);

	// Exam Master

	ExamEntity addExam(ExamReq request);

	List<ExamEntity> getExam();

	CommonResponse deleteExam(Long id);

	ExamEntity getExamById(Long id);

	// question master

	CommonResponse addQuestion(QuestionReq request);

	List<QuestionEntity> getExamQuestion();

	List<QuestionEntity> getExamQuestions(Long examId,int examNumberOfQuestions);

	List<QuestionEntity> getRandomExamQuestions(Long examId);

	CommonResponse deleteExamQuestion(Long id);

	public void updateQuestion(QuestionEntity questionEntity, Long id);

	QuestionEntity getQuestionById(Long examId);

	// ExamAnswer

	List<ExamAnswerEntity> getAllExamAnswers();

	CommonResponse addExamAnswer(ExamAnswerReq request);

	ExamAnswerEntity getExamAnswerById(Long id);

	CommonResponse deleteExamAnswer(Long id);

	List<ExamAnswerEntity> getTestPreview(int examId, String advisorId);

	List<ExamAnswerEntity> findTestResult(int examId, String advisorId);

	// pdf

	// public void export(String id) throws IOException;

	// notificaitons

	public CommonResponse addNotification(NotificationReq request);

	public List<NotificationEntity> getNotifications(String userId);

	public CommonResponse markAsRead(String id);

	public CommonResponse deleteNotification(String id);

	//
	// public void saveFile(MultipartFile[] files, String JSON_DATA);
	// public void updateFile(MultipartFile[] files, String JSON_DATA);
	// public void deleteFile(String JSON_DATA);
	// public FileResponse getFile(String JSON_DATA);

	// Interview form

	// public CommonResponse interviewExport(HttpServletResponse response,String
	// advisorId) throws IOException;

	public List<CommonObject> getEmployeeList();

	public List<CommonObject> getEmployeeRoles();

	// Exam Accept Instructions

	ExamAcceptInstructionsEntity getExamAcceptInstructionsById(Long id);

	List<ExamAcceptInstructionsEntity> getAllExamAcceptInstructions();

	CommonResponse deleteExamAcceptInstructionsById(Long id);

	CommonResponse addExamInstruction(ExamAcceptInstructionsReq request);

	List<ExamSummaryEntity> getAllEmployeeExams();

	List<ExamSummaryEntity> getAllAdvisorExams(String advisorId);

	// send grid
	public Response sendemail(EmailRequest emailrequest);

	// Get Reporting
	List<AdvisorEntity> getReporting(String id,String recruitingManagerId);

	// Get Introducer
	List<AdvisorEntity> getIntroducer(String advisorId,String recruitingManagerId);

	public Response sendemailList(EmailReqList emailReqList);

	// Document Library functions

	List<CategoryEntity> getCategories();

	CategoryEntity addCategory(CategoryEntity entity);

	List<SubCategoryEntity> getSubCategories(Long categoryId);

	SubCategoryEntity addSubCategory(SubCategoryEntity entity);

	List<TopicEntity> getTopics(Long subCategoryId);

	TopicEntity addTopic(TopicEntity entity);

	LibraryDocumentEntity addLibraryDocument(LibraryDocumentEntity entity);

	String getLibraryDocuments();

	//Cpd Register

	CommonResponse addCpdRegister(CpdRegisterReq request);

	List<CpdRegisterEntity> getAllCpdRegistrations(Integer page, Integer size);

	List<CpdRegisterEntity> getCpdByadvisorId(String advisorId);

	CommonResponse deleteByCpdId(Long id);


	//Exam Helping Material 
	CommonResponse addExamHelpingMaterial(ExamMaterialReq request);

	List<ExamMaterialEntity> getAllMaterials();

	CommonResponse deleteExamMaterialById(Long id);

	List<ExamMaterialEntity>  getExamMaterialById(Long examId,int examMaterialType);

	//Get InterviewForm 

	AdvisorEntity getByAdvisorId(String advisorId);

	List<AdvisorEntity> getAllAdvisors();

    // String getPasswordToEmail(String emailid);

	void sendPasswordToMail(String emailid);

	//New Test Preview

	List<ExamAnswerEntity> getNewTestPreview(int examId, String advisorId,int examNumberOfQuestions);

	// Get Introducer
	List<AdvisorEntity> getDirectorIntroducer();

	List<AdvisorEntity> getReportingAsmEsm();

	List<AdvisorEntity> getAllByInitiated(String status, String emailId);

	// public EmployeeDocumentEntity certificateGeneratoe(String advisorId,Long id) throws IOException;
	

	public void sendCpdNotificationToMail(List advntity,String name,int examduration,String designation);

	public CommonResponse deleteLibraryDocumentById(Long documentId);

	public List<LibraryDocumentEntity> getBySubCategoryId(Long subCategoryId);

	public List<LibraryDocumentEntity> getByCategoryId(Long categoryId);

	public List<LibraryDocumentEntity> getByTopicId(Long topicId);

	public List<LibraryDocumentEntity> getAllLibraryDocument();

	public CommonResponse deleteByCategoryId(Long categoryId);

	public CommonResponse deleteBySubCategoryId(Long subCategoryId);

	public CommonResponse deleteByTopicId(Long topicId);

	public CommonResponse deleteByUseId(Long id);

	public CommonResponse deleteAllNotifications(String userId);


	List<AdvisorEntity> getAllByInitiatedByEmial(String emailId);

	ExamSummaryEntity getCpdByExamId(String advisorId,int examId);

	CpdRegisterEntity getCpdAdvisorById(Long id);


	List<ExmAtemptsEntity> getAllCpdAtemptsCount(String advisorId);

	List<AdvisorEntity>  getAllStatusToDir();

	ExamMaterialEntity getCpdMaterial(Long id);

	List<LibraryDocumentEntity> getVideoBySubCategoryId(Long subCategoryId,int materialType);

	List<LibraryDocumentEntity> getVideoByCategoryId(Long categoryId,int materialType);

	List<LibraryDocumentEntity> getVideoByTopicId(Long topicId,int materialType);

	EmployeeDocumentEntity getEmpDocumentById(Long id);


	DocumentsEntity getDocumentById(Long id);

	LibraryDocumentEntity getLibraryDocumentById(Long documentId);

	List<ExmAtemptsEntity> getAllCpdAtemptsCountByGroup(String advisorId);


	List<CpdRegisterEntity> getingAllCpdRegister(Integer  pageNumber,Integer  pageSize);


	List<CpdRegisterEntity> getSearchList(String nameOfTheCandidate,Integer  pageNumber,Integer  pageSize);


	List<CpdRegisterEntity> getTeamCpdSummary(String advisorId,String emailId);


	List<NotificationEntity> sendNotification(List emailId,String name,String designation);

	CommonResponse addExamSummary(ExamSummaryReq request);

	List<ExamSummaryEntity> getTeamSummary(String advisorId,String emailId);

	ExamSummaryEntity getFinancialAdvisorById(Long id);


	List<ExamSummaryEntity> getLatestRecord(String advisorId);

	int getExamHoursSum(String advisorId);

	List<CpdRegisterEntity> getLatestCPdRegister(String advisorId);

	int getRegisterHoursSum(String advisorId);


	int getStatusCount(String emailId,String status);

	List<AdvisorEntity> getAdvisorByStatus(String emailId,String status);


	ExamSummaryEntity updatePercentage(int percentage,String advisorId,int examId);

	
	AdvisorEntity updateDesignation(String advisorId,String designation);

	AdvisorEntity updatePassword(String advisorId,String password);
	List<ExamSummaryEntity> getExamUsers(int examId);
	
	 List<ExamSummaryEntity> updateExamAttempts(String advisorId,int examId, int resets);

	CpdRegisterEntity updateCpdStatus(Long cpdId, String status);

}
