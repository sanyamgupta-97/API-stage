package com.theassay.wealthmax.advisorapp.controller;

import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;
import com.theassay.wealthmax.advisorapp.service.AdvisorApplicationService;
import com.theassay.wealthmax.advisorapp.service.FileService;
import com.theassay.wealthmax.common.CommonObject;
import com.theassay.wealthmax.common.CommonResponse;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.*;
import java.util.Optional;
import java.util.Random;

import javax.servlet.http.HttpServletResponse;

@RestController
@CrossOrigin
@RequestMapping("/BE")
public class AdvisorApplicationController {

	@Autowired
	SendGrid sendGrid;

	// @Autowired
	// CommonResponse commonResponse;

	@Autowired
	AdvisorApplicationService advisorApplicationService;

	@Autowired
	FileService fileService;


	@GetMapping("/test")
	public String  addAdvisor() {
		return "hello world";
	}


	@PostMapping("/addAdvisor")
	public CommonResponse addAdvisor(@RequestBody AdvisorReq request) {
		CommonResponse response = advisorApplicationService.addAdvisor(request);
		return response;
	}

	@PostMapping("/personalInformation")
	public CommonResponse personalInformation(@RequestBody PersonalInformationReq request) {
		CommonResponse response = advisorApplicationService.personalInformation(request);
		return response;
	}

	@PostMapping("/updateAdvisorStatus/{advisorId}/{advisorStatus}/{role}/{comments}")
	public CommonResponse updateAdvisorStatus(@PathVariable String advisorId, @PathVariable String advisorStatus,
			@PathVariable String role, @PathVariable String comments) {
		CommonResponse response = advisorApplicationService.updateAdvisorStatus(advisorId, advisorStatus, role,
				comments);
		return response;
	}

	@PostMapping("/addressHistory")
	public CommonResponse addressHistory(@RequestBody AddressHistoryReq request) {
		CommonResponse response = advisorApplicationService.addressHistory(request);
		return response;
	}

	@PostMapping("/addAuthorization")
	public CommonResponse addAuthorization(@RequestBody AuthorisationReq request) {
		CommonResponse response = advisorApplicationService.addAuthorization(request);
		return response;
	}

	@PostMapping("/addConduct")
	public CommonResponse addConduct(@RequestBody ConductReq request) {
		CommonResponse response = advisorApplicationService.addConduct(request);
		return response;
	}

	@PostMapping("/addDirectorships")
	public CommonResponse addDirectorships(@RequestBody DirectorshipsReq request) {
		System.out.println("Director ==> " + request);
		CommonResponse response = advisorApplicationService.addDirectorships(request);
		return response;
	}

	@PostMapping("/addEmploymentHistory")
	public CommonResponse addEmploymentHistory(@RequestBody EmploymentHistroryReq request) {
		CommonResponse response = advisorApplicationService.addEmploymentHistory(request);
		return response;
	}

	@PostMapping("/addQualifications")
	public CommonResponse addQualifications(@RequestBody QualificationsReq request) {
		CommonResponse response = advisorApplicationService.addQualifications(request);
		return response;
	}

	@PostMapping("/addSalesInfo")
	public CommonResponse addSalesInfo(@RequestBody SalesInfoReq request) {
		CommonResponse response = advisorApplicationService.addSalesInfo(request);
		return response;
	}

	@PostMapping("/addFinancialInfo")
	public CommonResponse addFinancialInfo(@RequestBody FinancialInfoReq request) {
		CommonResponse response = advisorApplicationService.addFinancialInfo(request);
		return response;
	}

	@PostMapping("/addPersonalDetails")
	public CommonResponse addPersonalDetails(@RequestBody PersonalDetailsReq request) {
		CommonResponse response = advisorApplicationService.addPersonalDetails(request);
		return response;
	}

	@PostMapping("/addMedicalDetails")
	public CommonResponse addMedicalDetails(@RequestBody MedicalDetailsReq request) {
		CommonResponse response = advisorApplicationService.addMedicalDetails(request);
		return response;
	}

	@PostMapping("/addDeclaration")
	public CommonResponse addDeclaration(@RequestBody DeclarationReq request) {
		CommonResponse response = advisorApplicationService.addDeclaration(request);
		return response;
	}

	@PostMapping("/addDocuments")
	public CommonResponse addDocuments(@RequestBody DocumentsReq request) {
		CommonResponse response = advisorApplicationService.addDocuments(request);
		return response;
	}

	@GetMapping("/getPersonalInformation/{id}")
	public PersonalInformationRes getPersonalInformation(@PathVariable String id) {
		PersonalInformationRes response = advisorApplicationService.getPersonalInformation(id);
		System.out.println(response.getAr_name());
		return response;
	}

	@GetMapping("/getAddressHistory/{advisorId}")
	public AddressHistoryRes getAddressHistory(@PathVariable String advisorId) {
		AddressHistoryRes response = advisorApplicationService.getAddressHistory(advisorId);
		return response;
	}

	@GetMapping("/getAuthorization/{advisorId}")
	public AuthorizationRes getAuthorization(@PathVariable String advisorId) {
		AuthorizationRes response = advisorApplicationService.getAuthorization(advisorId);
		return response;
	}

	@GetMapping("/getConduct/{advisorId}")
	public ConductRes getConduct(@PathVariable String advisorId) {
		ConductRes response = advisorApplicationService.getConduct(advisorId);
		return response;
	}

	@GetMapping("/getDirectorships/{advisorId}")
	public List<DirectorshipsRes> getDirectorships(@PathVariable String advisorId) {
		List<DirectorshipsRes> response = advisorApplicationService.getDirectorships(advisorId);
		return response;
	}

	@GetMapping("/getEmploymentHistory/{advisorId}")
	public EmploymentHistoryRes getEmploymentHistory(@PathVariable String advisorId) {
		EmploymentHistoryRes response = advisorApplicationService.getEmploymentHistory(advisorId);
		return response;
	}

	@GetMapping("/getQualification/{advisorId}")
	public QualificationRes getQualification(@PathVariable String advisorId) {
		QualificationRes response = advisorApplicationService.getQualification(advisorId);
		return response;
	}

	@GetMapping("/getSalesinfo/{advisorId}")
	public SalesInfoRes getSalesinfo(@PathVariable String advisorId) {
		SalesInfoRes response = advisorApplicationService.getSalesinfo(advisorId);
		return response;
	}

	@GetMapping("/getFinancialinfo/{advisorId}")
	public FinancialInfoRes getFinancialinfo(@PathVariable String advisorId) {
		FinancialInfoRes response = advisorApplicationService.getFinancialinfo(advisorId);
		return response;
	}

	@GetMapping("/getPersonalDetails/{advisorId}")
	public PersonalDetailsRes getPersonalDetails(@PathVariable String advisorId) {
		PersonalDetailsRes response = advisorApplicationService.getPersonalDetails(advisorId);
		return response;
	}

	@GetMapping("/getMedicalDetails/{advisorId}")
	public MedicalDetailsRes getMedicalDetails(@PathVariable String advisorId) {
		MedicalDetailsRes response = advisorApplicationService.getMedicalDetails(advisorId);
		return response;
	}

	@GetMapping("/getDeclaration/{advisorId}")
	public DeclarationRes getDeclaration(@PathVariable String advisorId) {
		DeclarationRes response = advisorApplicationService.getDeclaration(advisorId);
		return response;
	}

	@GetMapping("/getDocuments/{advisorId}")
	public DocumentsRes getDocuments(@PathVariable String advisorId) {
		DocumentsRes response = advisorApplicationService.getDocuments(advisorId);
		return response;
	}

	@GetMapping("/getApprovalCount/{advisorId}")
	public int getApprovalCount(@PathVariable String advisorId) {
		int count = advisorApplicationService.getApprovalCount(advisorId);
		return count;
	}

	@PostMapping("/getAdvisorListBasedOnStatus/{status}")
	public List<AdvisorList> getAdvisorListBasedOnStatus(@PathVariable String status) {
		List<AdvisorList> response = advisorApplicationService.getAdvisorListBasedOnStatus(status);
		return response;
	}

	@GetMapping("/getAdvByStatusForDirAndOb/{status}")
	public List<AdvisorEntity> getAdvisorsByStatus(@PathVariable("status") String status) {
		List<AdvisorEntity> response = advisorApplicationService.getAdvisorsByStatus(status);
		return response;
	}

	@PostMapping("/removeFinancialInfoProperty/{financialId}/{propertyId}/{advisorId}")
	public CommonResponse removeFinancialInfoProperty(@PathVariable Long financialId, @PathVariable Long propertyId,
			@PathVariable String advisorId) {
		CommonResponse response = advisorApplicationService.removeFinancialInfoProperty(financialId, propertyId,
				advisorId);
		return response;
	}

	@PostMapping("/addComplianceComments")
	public CommonResponse addComplianceComments(@RequestBody HashMap request) {
		System.out.println("Comments are -->>>>>> " + request.get("complianceComments").toString());
		CommonResponse response = advisorApplicationService.addComplianceComments(request.get("pageId").toString(),
				request.get("advisorId").toString(), request.get("complianceName").toString(),
				request.get("complianceComments").toString());
		return response;
	}

	@GetMapping("/getNotificationTemplates")
	public List<NotificationTemplateRes> getNotificationTemplates() {
		List<NotificationTemplateRes> response = advisorApplicationService.getNotificationTemplates();
		return response;
	}

	@GetMapping("/getNotificationDetails/{id}")
	public NotificationTemplateRes getNotificationDetails(@PathVariable String id) {
		NotificationTemplateRes response = advisorApplicationService.getNotificationDetails(id);
		return response;
	}

	@PostMapping("/addNotificationTemplate")
	public CommonResponse addNotificationTemplate(@RequestBody NotificationTemplateReq request) {
		CommonResponse response = advisorApplicationService.addNotificationTemplate(request);
		return response;
	}

	// Employee Documents

	@GetMapping("/getEmployeeDocuments")
	public ResponseEntity<List<EmployeeDocumentEntity>> getEmployeeDocuments() {
		List<EmployeeDocumentEntity> list = this.advisorApplicationService.getEmployeeDocuments();
		if (list.size() == 0) {
			return new ResponseEntity("No content", HttpStatus.NO_CONTENT);
		} else {
			return ResponseEntity.of(Optional.of(list));
		}

	}

	@GetMapping("getEmployeeDocumentById/{id}")
	public List<EmployeeDocumentEntity> getEployeeDocumentById(@PathVariable("id") String advisorId) {
		List<EmployeeDocumentEntity> response = this.advisorApplicationService.getEmployeeDocumentById(advisorId);
		return response;
	}

	@GetMapping("getEmployeeDocumentByType/{type}/{id}")
	public EmployeeDocumentEntity getEployeeDocumentById(@PathVariable("type") String docType,
			@PathVariable("id") String advisorId) {
		EmployeeDocumentEntity response = this.advisorApplicationService.getEmployeeDocumentByType(docType, advisorId);
		return response;
	}

	@PostMapping("/addEmployeeDocuments")
	public CommonResponse postEmployeeDocumnet(
			@RequestBody EmployeeDocumentsReq request) {
		CommonResponse response = this.advisorApplicationService.addEmployeeDocument(request);
		return response;
	}

	@DeleteMapping("/deleteEmployeeDocuments/{id}")
	public CommonResponse deleteEmployeeDocument(@PathVariable("id") Long id) {
		CommonResponse response=this.advisorApplicationService.deleteEmployeeDocuments(id);
		return response;
		
	}

	//

	@GetMapping("/getexam")
	public ResponseEntity<List<ExamEntity>> getExams() {
		List<ExamEntity> list = this.advisorApplicationService.getExam();
		if (list.size() == 0) {
			return new ResponseEntity("No content", HttpStatus.NO_CONTENT);
		} else {
			return ResponseEntity.of(Optional.of(list));
		}
	}

	@GetMapping("/getexam/{id}")
	public ResponseEntity<ExamEntity> getExamById(@PathVariable("id") Long id) {
		ExamEntity idEntity = this.advisorApplicationService.getExamById(id);
		if (idEntity == null) {
			return new ResponseEntity("Not found", HttpStatus.NOT_FOUND);
		} else {
			return ResponseEntity.of(Optional.of(idEntity));
		}
	}

	@DeleteMapping("/deleteexam/{id}")
	public CommonResponse deleteExamById(@PathVariable("id") Long id) {
		CommonResponse response = this.advisorApplicationService.deleteExam(id);
		return response;
	}

	@PostMapping("/addexam")
	public ExamEntity postExam(@RequestBody ExamReq request) {
		ExamEntity response = this.advisorApplicationService.addExam(request);
		return response;
	}

	// Question Master

	@GetMapping("/getexamquestion")
	public ResponseEntity<List<QuestionEntity>> getAllExamQuestion() {
		List<QuestionEntity> list = this.advisorApplicationService.getExamQuestion();
		if (list.size() == 0) {
			return new ResponseEntity("No Content", HttpStatus.NO_CONTENT);
		} else {
			return ResponseEntity.of(Optional.of(list));
		}
	}

	@PutMapping("/updateQuestion/{id}")
	public ResponseEntity<QuestionEntity> upbook(@RequestBody QuestionEntity questionEntity,
			@PathVariable("id") Long id) {
		try {
			this.advisorApplicationService.updateQuestion(questionEntity, id);
			return ResponseEntity.ok().body(questionEntity);
		} catch (Exception e) {
			// TODO: handle exception
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@GetMapping("/getexamquestion/{examId}")
	public ResponseEntity<QuestionEntity> getExamQuestionById(@PathVariable("examId") Long examId) {
		QuestionEntity lisEntity = this.advisorApplicationService.getQuestionById(examId);
		if (lisEntity == null) {
			return new ResponseEntity("INTERNAL_SERVER_ERROR", HttpStatus.INTERNAL_SERVER_ERROR);
		} else {
			return ResponseEntity.of(Optional.of(lisEntity));

		}
	}

	@GetMapping("/getExamQuestions/{examId}/{examNumberOfQuestions}")
	public ResponseEntity<List<QuestionEntity>> getExamQuestions(@PathVariable("examId") Long examId,
			@PathVariable("examNumberOfQuestions") int examNumberOfQuestions) {
		List<QuestionEntity> list = this.advisorApplicationService.getExamQuestions(examId, examNumberOfQuestions);
		if (list.size() == 0) {
			return new ResponseEntity("No Content", HttpStatus.NO_CONTENT);
		} else {
			return ResponseEntity.of(Optional.of(list));
		}
	}

	@GetMapping("/getAllExamQuestions/{examId}")
	public ResponseEntity<List<QuestionEntity>> getRandomExamQuestions(@PathVariable("examId") Long examId) {
		List<QuestionEntity> list = this.advisorApplicationService.getRandomExamQuestions(examId);
		if (list.size() == 0) {
			return new ResponseEntity("No Content", HttpStatus.NO_CONTENT);
		} else {
			return ResponseEntity.of(Optional.of(list));
		}
	}
	


	@PostMapping("/addexamquestion")
	public CommonResponse addExamQuestion(@RequestBody QuestionReq request) {
		CommonResponse response = this.advisorApplicationService.addQuestion(request);
		return response;
	}

	// @DeleteMapping("/deleteexamquestion/{id}")
	// public ResponseEntity<Void> deleteExamQuestion(@PathVariable("id") int id){
	// try {
	// this.advisorApplicationService.deleteExamQuestion(id);
	// return new ResponseEntity("Deleted Sucessfully",HttpStatus.OK);
	// } catch (Exception e) {
	// // TODO: handle exception
	// return new
	// ResponseEntity("INTERNAL_SERVER_ERROR",HttpStatus.INTERNAL_SERVER_ERROR);
	// }
	//
	// }
	// Exam Answer

	@DeleteMapping("/deleteexamquestion/{id}")
	public CommonResponse deleteExamQuestion(@PathVariable("id") Long id) {
		CommonResponse response = this.advisorApplicationService.deleteExamQuestion(id);
		return response;
	}

	@GetMapping("/getexamanswer")
	public ResponseEntity<List<ExamAnswerEntity>> getExamAnswers() {
		List<ExamAnswerEntity> list = this.advisorApplicationService.getAllExamAnswers();
		if (list.size() == 0) {
			return new ResponseEntity("No Content", HttpStatus.NO_CONTENT);
		} else {
			return ResponseEntity.of(Optional.of(list));
		}
	}

	@GetMapping("/getexamanswer/{id}")
	public ResponseEntity<ExamAnswerEntity> getAnsById(@PathVariable("id") Long id) {
		ExamAnswerEntity listAnswerEntity = this.advisorApplicationService.getExamAnswerById(id);

		if (listAnswerEntity == null) {
			return new ResponseEntity("INTERNAL_SERVER_ERROR", HttpStatus.INTERNAL_SERVER_ERROR);
		} else {
			return ResponseEntity.of(Optional.of(listAnswerEntity));

		}

	}

	@DeleteMapping("/deleteexamanswer/{id}")
	public CommonResponse deleteAnswerById(@PathVariable("id") Long id) {

		CommonResponse response = this.advisorApplicationService.deleteExamAnswer(id);
		return response;

	}

	@PostMapping("/addexamanswer")
	public CommonResponse addAnswer(@RequestBody ExamAnswerReq request) {
		CommonResponse response = this.advisorApplicationService.addExamAnswer(request);
		return response;

	}

	@GetMapping("/getTestPreview/{examid}/{advisorId}")
	public List<ExamAnswerEntity> getTestPreviews(@PathVariable("examid") int examId,
			@PathVariable("advisorId") String advisorId) {
		List<ExamAnswerEntity> listsAnswerEntity = this.advisorApplicationService.getTestPreview(examId, advisorId);

		return listsAnswerEntity;
	}

	@GetMapping("/getTestResult/{examId}/{advisorId}")
	public List<ExamAnswerEntity> findTestResult(@PathVariable("examid") int examId,
			@PathVariable("advisorId") String advisorId) {
		List<ExamAnswerEntity> response = this.advisorApplicationService.findTestResult(examId, advisorId);
		return response;
	}

	// Personal Information pdf

	// @GetMapping("/pdf/generate/{id}")
	// public void generatePDF(HttpServletResponse response,@PathVariable("id")
	// String id) throws IOException {
	//
	// response.setContentType("application/pdf");
	// DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
	// String currentDateTime = dateFormatter.format(new Date());
	//
	// String headerKey = "Content-Disposition";
	// String headerValue = "attachment; filename=pdf_" + currentDateTime + ".pdf";
	// response.setHeader(headerKey, headerValue);
	//
	// this.advisorApplicationService.export(id);
	//
	// }

	// Notification methods

	@PostMapping("/addNotification")
	public CommonResponse addAnswer(@RequestBody NotificationReq request) {
		CommonResponse response = this.advisorApplicationService.addNotification(request);
		return response;
	}

	@PostMapping("/getNotifications/{emailId}")
	public List<NotificationEntity> getNotifications(@PathVariable("emailId") String emailId) {
		List<NotificationEntity> response = this.advisorApplicationService.getNotifications(emailId);
		return response;
	}

	@PostMapping("/markAsRead/{id}")
	public CommonResponse markAsRead(@PathVariable("id") String id) {
		CommonResponse response = this.advisorApplicationService.markAsRead(id);
		return response;
	}

	@PostMapping("/deleteNotification/{id}")
	public CommonResponse deleteNotification(@PathVariable("id") String id) {
		CommonResponse response = this.advisorApplicationService.deleteNotification(id);
		return response;
	}

	// File upload downloded

	// @PostMapping("/uploadFile")
	// public FileResponse uploadFile(@RequestPart("fileDetails") String
	// fileDetails, @RequestParam("file") MultipartFile file) {
	// FileDetails userJson = fileService.getJson(fileDetails, file);
	// fileService.saveFile(file,userJson);
	// FileResponse response = new FileResponse();
	// response.setMessage("File Uploaded Successfully");
	// return response;
	// }
	//
	// @GetMapping("/downloadFile/{fileName}")
	// public ResponseEntity<FileModel> downloadFile(@PathVariable String fileName)
	// {
	// FileModel model = fileService.getFile(fileName);
	// return ResponseEntity.ok().
	// body(model);
	// }
	//
	// @PostMapping("/updateFile")
	// public FileResponse updateFile(@RequestPart("fileDetails") String
	// fileDetails, @RequestParam("file") MultipartFile file) {
	// FileDetails userJson = fileService.getJson(fileDetails, file);
	// fileService.updateFile(file,userJson);
	// FileResponse response = new FileResponse();
	// response.setMessage("File Uploaded Successfully");
	// return response;
	// }
	//
	// @PostMapping("/deleteFile/{fileName}")
	// public FileResponse deleteFile(@PathVariable String fileName) {
	// fileService.deleteFile(fileName);
	// FileResponse response = new FileResponse();
	// response.setMessage("File Deleted Successfully");
	// return response;
	// }
	//
	// @GetMapping("/Allfiles")
	// public List<FileModel> getListFiles(Model model) {
	// List<FileModel> fileDetails = fileService.getListOfFiles();
	// return fileDetails;
	// }
	// interview pdf

	// @GetMapping("/interviewpdf/generate/{id}")
	// public CommonResponse generateInterviewPDF(HttpServletResponse
	// response,@PathVariable("id") String advisorId) throws IOException {
	//
	// response.setContentType("application/pdf");
	// DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
	// String currentDateTime = dateFormatter.format(new Date());
	//
	// String headerKey = "Content-Disposition";
	// String headerValue = "attachment; filename=pdf_" + currentDateTime + ".pdf";
	// response.setHeader(headerKey, headerValue);
	//
	// return this.advisorApplicationService.interviewExport(response, advisorId);
	//
	// }

	@GetMapping("/getEmployeeList")
	public List<CommonObject> getEmployeeList() {
		List<CommonObject> response = this.advisorApplicationService.getEmployeeList();
		return response;
	}

	@GetMapping("/getEmployeeRoles")
	public List<CommonObject> getEmployeeRoles() {
		List<CommonObject> response = this.advisorApplicationService.getEmployeeRoles();
		return response;
	}

	// Exam Accept Instructions

	@GetMapping("/getExamAcceptInstructions")
	public ResponseEntity<List<ExamAcceptInstructionsEntity>> getAllExamAcceptInstruction() {
		List<ExamAcceptInstructionsEntity> list = this.advisorApplicationService.getAllExamAcceptInstructions();
		if (list.size() == 0) {
			return new ResponseEntity("No Content", HttpStatus.NO_CONTENT);
		} else {
			return ResponseEntity.of(Optional.of(list));
		}
	}

	@DeleteMapping("/deleteExamAcceptInstruction/{id}")
	public ResponseEntity<CommonResponse> deleteExamAcceptInstructionsById(@PathVariable("id") Long id) {
		try {
			this.advisorApplicationService.deleteExamAcceptInstructionsById(id);
			return new ResponseEntity("Deleted Sucessfully", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity("INTERNAL_SERVER_ERROR", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/getExamAcceptInstruction/{id}")
	public ResponseEntity<ExamAcceptInstructionsEntity> getExamAcceptInstructionsId(@PathVariable("id") Long id) {
		ExamAcceptInstructionsEntity list = this.advisorApplicationService.getExamAcceptInstructionsById(id);

		if (list == null) {
			return new ResponseEntity("INTERNAL_SERVER_ERROR", HttpStatus.INTERNAL_SERVER_ERROR);
		} else {
			return ResponseEntity.of(Optional.of(list));

		}

	}

	@PostMapping("/addExamAcceptInstruction")
	public CommonResponse addExamInstructions(@RequestBody ExamAcceptInstructionsReq request) {
		CommonResponse response = this.advisorApplicationService.addExamInstruction(request);
		return response;
	}

	@GetMapping("/getAllEmployeeExams")
	public List<ExamSummaryEntity> getAllEmployeeExams() {
		List<ExamSummaryEntity> response = this.advisorApplicationService.getAllEmployeeExams();
		return response;
	}

	@GetMapping("/getAllAdvisorExams/{id}")
	public List<ExamSummaryEntity> getAllAdvisorExams(@PathVariable("id") String id) {
		List<ExamSummaryEntity> response = this.advisorApplicationService.getAllAdvisorExams(id);
		return response;
	}

	// sendgrid

	@PostMapping("/sendEmail")
	public ResponseEntity<String> sendemail(@RequestBody EmailRequest emailrequest) {

		Response response = advisorApplicationService.sendemail(emailrequest);

		if (response.getStatusCode() == 200 || response.getStatusCode() == 202)
			return new ResponseEntity<>("send successfully", HttpStatus.OK);
		return new ResponseEntity<>("failed to sent", HttpStatus.NOT_FOUND);

	}

	// SendOtpEmail

	public String getOtp() {

		int length = 6;

		System.out.println("Generating OTP using random ()");
		System.out.print("Your OTP is:");

		String numbers = "0123456789";

		Random rndm_method = new Random();
		char[] otp = new char[length];
		for (int i = 0; i < length; i++) {

			otp[i] = numbers.charAt(rndm_method.nextInt(numbers.length()));
		}

		return String.valueOf(otp);

		// char[] response=otpServiceGenerator.otp(length);
		// String otpString=String.valueOf(response);
		// return otpString;

	}

	public Response sendemail(EmailOtpRequest emailrequest) {

		Mail mail = new Mail(new Email("WealthMax<noreply@wealthmax.co.uk>"),
				emailrequest.getSubject(),
				new Email(emailrequest.getTo()),
				new Content("text/plain", emailrequest.getBody()));
		mail.setReplyTo(new Email("WealthMax<noreply@wealthmax.co.uk>"));
		Request request = new Request();

		Response response = null;

		try {

			request.setMethod(Method.POST);

			request.setEndpoint("mail/send");

			request.setBody(mail.build());

			response = this.sendGrid.api(request);

		} catch (IOException ex) {

			System.out.println(ex.getMessage());

		}

		return response;

	}

	@ApiOperation(value = "Sending WealthMax password verification code")
	@PostMapping("/sendOtpEmail")
	public CommonResponse sendOtpEmail(@RequestBody EmailOtpRequest emailrequest) {
		String otp = getOtp();
		String body = "Your verifiction code is: " + otp;

		emailrequest.setBody(body);
		Response response = sendemail(emailrequest);
		CommonResponse commonResponse = new CommonResponse();

		if (response.getStatusCode() == 200 || response.getStatusCode() == 202) {
			commonResponse.setStatus("SUCCESS");
			commonResponse.setMessage(otp);
		} else {
			commonResponse.setStatus("FAILED");
			commonResponse.setMessage("Unable to save");
		}
		return commonResponse;

	}
	// Get Reporting

	@GetMapping("/getReporting/{id}/{recruitingManagerId}")
	public List<AdvisorEntity> getReporting(@PathVariable String id, @PathVariable String recruitingManagerId) {
		System.out.println(" ------------------------------------------ ");
		System.out.println(id);
		System.out.println(" ------------------------------------------ ");
		List<AdvisorEntity> response = advisorApplicationService.getReporting(id, recruitingManagerId);
		return response;
	}

	// Get Introducer
	@GetMapping("/getIntroducer/{advisorId}/{recruitingManagerId}")
	public List<AdvisorEntity> getIntroducer(@PathVariable String advisorId, @PathVariable String recruitingManagerId) {
		System.out.println(" ------------------------------------------ ");
		System.out.println(advisorId);
		System.out.println(recruitingManagerId);
		System.out.println(" ------------------------------------------ ");
		List<AdvisorEntity> response = advisorApplicationService.getIntroducer(advisorId, recruitingManagerId);
		return response;

	}

	// Document Library related functions

	@GetMapping("/getCategories")
	public List<CategoryEntity> getCategories() {
		List<CategoryEntity> response = advisorApplicationService.getCategories();
		return response;
	}

	@PostMapping("/addCategory")
	public CategoryEntity addCategory(@RequestBody CategoryEntity entity) {
		CategoryEntity response = advisorApplicationService.addCategory(entity);
		return response;
	}

	@GetMapping("/getSubCategories/{categoryId}")
	public List<SubCategoryEntity> getSubCategories(@PathVariable Long categoryId) {
		List<SubCategoryEntity> response = advisorApplicationService.getSubCategories(categoryId);
		return response;
	}

	@PostMapping("/addSubCategory")
	public SubCategoryEntity addSubCategory(@RequestBody SubCategoryEntity entity) {
		SubCategoryEntity response = advisorApplicationService.addSubCategory(entity);
		return response;
	}

	@GetMapping("/getTopics/{subCategoryId}")
	public List<TopicEntity> getTopics(@PathVariable Long subCategoryId) {
		List<TopicEntity> response = advisorApplicationService.getTopics(subCategoryId);
		return response;
	}

	@PostMapping("/addTopic")
	public TopicEntity addTopic(@RequestBody TopicEntity entity) {
		TopicEntity response = advisorApplicationService.addTopic(entity);
		return response;
	}

	@PostMapping("/addLibraryDocument")
	public LibraryDocumentEntity addLibraryDocument(@RequestBody LibraryDocumentEntity entity) {
		LibraryDocumentEntity response = advisorApplicationService.addLibraryDocument(entity);
		return response;
	}

	@GetMapping("/getLibraryDocuments")
	public String getLibraryDocuments() {
		String response = advisorApplicationService.getLibraryDocuments();
		return response;
	}

	@PostMapping("/sendEmailList")
	public ResponseEntity<String> sendemail(@RequestBody EmailReqList emailReqList) {

		Response response = advisorApplicationService.sendemailList(emailReqList);

		if (response.getStatusCode() == 200 || response.getStatusCode() == 202)
			return new ResponseEntity<>("send successfully", HttpStatus.OK);
		return new ResponseEntity<>("failed to sent", HttpStatus.NOT_FOUND);

	}

	// Cpd Register

	@PostMapping("/addCpdRegister")
	public CommonResponse addCpdRegister(@RequestBody CpdRegisterReq request) {

		CommonResponse response = this.advisorApplicationService.addCpdRegister(request);
		return response;

	}

	@GetMapping("/getAllCpdRegistrations")
	public List<CpdRegisterEntity> getAllCpdRegister() {
		List<CpdRegisterEntity> response = this.advisorApplicationService.getAllCpdRegistrations();
		return response;
	}

	@GetMapping("/getCpdById/{advisorId}")
	public ResponseEntity<List<CpdRegisterEntity>> getCpdRegisterById(@PathVariable("advisorId") String advisorId) {

		List<CpdRegisterEntity> response = this.advisorApplicationService.getCpdByadvisorId(advisorId);
		if (response == null) {
			return new ResponseEntity("Not found", HttpStatus.NOT_FOUND);
		} else {
			return ResponseEntity.of(Optional.of(response));
		}

	}

	@DeleteMapping("/deleteCpdRegister/{id}")
	public ResponseEntity<CommonResponse> deleteCpdRegisterById(@PathVariable("id") Long id) {
		try {
			this.advisorApplicationService.deleteByCpdId(id);
			return new ResponseEntity("Deleted Sucessfully", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity("INTERNAL_SERVER_ERROR", HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	// Exam Helping Material

	@PostMapping("/addExamMaterial")
	public CommonResponse addExamHelpingMaterial(@RequestBody ExamMaterialReq request) {

		CommonResponse response = this.advisorApplicationService.addExamHelpingMaterial(request);
		return response;
	}

	@GetMapping("/getAllExamMaterial")
	public List<ExamMaterialEntity> getAllExamMaterials() {

		List<ExamMaterialEntity> response = this.advisorApplicationService.getAllMaterials();
		return response;

	}

	@DeleteMapping("/deleteExamMaterial/{id}")
	public ResponseEntity<CommonResponse> deleteExamMaterialById(@PathVariable("id") Long id) {
		try {
			this.advisorApplicationService.deleteExamMaterialById(id);
			return new ResponseEntity("Deleted Sucessfully", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity("INTERNAL_SERVER_ERROR", HttpStatus.INTERNAL_SERVER_ERROR);
		}

	}

	@GetMapping("/getExamMaterial/{examId}/{examMaterialType}")
	public ResponseEntity<List<ExamMaterialEntity>> getMaterialById(@PathVariable("examId") Long examId,
			@PathVariable("examMaterialType") int examMaterialType) {

		List<ExamMaterialEntity> response = this.advisorApplicationService.getExamMaterialById(examId,
				examMaterialType);
		if (response == null) {
			return new ResponseEntity("Not found", HttpStatus.NOT_FOUND);
		} else {
			return ResponseEntity.of(Optional.of(response));
		}
	}

	@GetMapping("/getAdvisorById/{advisorId}")
	public ResponseEntity<AdvisorEntity> getAdvisorById(@PathVariable("advisorId") String advisorId) {
		AdvisorEntity response = this.advisorApplicationService.getByAdvisorId(advisorId);
		if (response == null) {
			return new ResponseEntity("Not found", HttpStatus.NOT_FOUND);
		} else {
			return ResponseEntity.of(Optional.of(response));
		}

	}

	@GetMapping("getAllAdvisors")
	public List<AdvisorEntity> getAdvisors() {
		List<AdvisorEntity> response = this.advisorApplicationService.getAllAdvisors();
		return response;
	}

	// @PostMapping("/sendPasswordToEmail")
	// public CommonResponse sendOtpEmail11(@RequestBody EmailOtpRequest
	// emailrequest, String emailid) {
	// String password = this.advisorApplicationService.getPasswordToEmail(emailid);
	// String body = "Your Password is: " + password;

	// emailrequest.setSubject("Your Generated WealthMax Password");
	// emailrequest.setBody(body);
	// //emailrequest.setTo(emailid);
	// Response response = sendemail(emailrequest);
	// CommonResponse commonResponse = new CommonResponse();

	// if (response.getStatusCode() == 200 || response.getStatusCode() == 202) {
	// commonResponse.setStatus("SUCCESS");
	// commonResponse.setMessage(password);
	// } else {
	// commonResponse.setStatus("FAILED");
	// commonResponse.setMessage("Email Already exist");
	// }
	// return commonResponse;

	// }

	// @GetMapping("/getPasswordToEmail/{emailid}")
	// public ResponseEntity<String> getPassword(@PathVariable("emailid") String
	// emailid){

	// String response =this.advisorApplicationService.getPasswordToEmail(emailid);
	// if (response == null) {
	// return new ResponseEntity("Email does not exsist", HttpStatus.NOT_FOUND);
	// } else {
	// return ResponseEntity.of(Optional.of(response));
	// }
	// }
	// @PostMapping("/sendPasswordToEmail/{emailid}")
	// public CommonResponse sendPasswordToEmail(@RequestBody EmailOtpRequest
	// emailrequest,@PathVariable("emailid") String emailid) {
	// String getGeneratedpassword =
	// this.advisorApplicationService.getPasswordToEmail(emailid);
	// String body = "Your Generated Password is: " + getGeneratedpassword;

	// CommonResponse commonResponse = new CommonResponse();

	// emailrequest.setTo(emailid);
	// emailrequest.setSubject("Your Generated WealthMax Password ");
	// emailrequest.setBody(body);
	// System.out.println(emailrequest.getTo());
	// //Response response = sendemail(emailrequest);

	// if(getGeneratedpassword !=null){
	// Response response = sendemail(emailrequest);
	// commonResponse.setStatus("SUCCESS");
	// commonResponse.setMessage(getGeneratedpassword);

	// }else{
	// commonResponse.setStatus("FAILED");
	// commonResponse.setMessage("Unable to send");
	// }
	// // if(emailrequest.getTo().equals(emailid)){
	// // Response response = sendemail(emailrequest);
	// // commonResponse.setStatus("SUCCESS");
	// // commonResponse.setMessage(getGeneratedpassword);
	// // }else{
	// // commonResponse.setStatus("FAILED");
	// // commonResponse.setMessage("Unable to send");
	// // }

	// return commonResponse;

	// // if (response.getStatusCode() == 200 || response.getStatusCode() == 202) {
	// // commonResponse.setStatus("SUCCESS");
	// // commonResponse.setMessage(getGeneratedpassword);
	// // } else {
	// // commonResponse.setStatus("FAILED");
	// // commonResponse.setMessage("Unable to send");
	// // }
	// // return commonResponse;

	// }

	@GetMapping("/sendPasswordToEmail/{emailid}")
	public ResponseEntity<CommonResponse> gettingPasswordToEmail(@PathVariable("emailid") String emailid) {
		CommonResponse response = new CommonResponse();
		try {
			this.advisorApplicationService.sendPasswordToMail(emailid);
			return new ResponseEntity("Send Sucessfully", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity("EMAIL DOES NOT EXIST", HttpStatus.INTERNAL_SERVER_ERROR);
		}
		// if (response.getStatusCode() == 200 || response.getStatusCode() == 202)
		// return new ResponseEntity<>("send successfully", HttpStatus.OK);
		// return new ResponseEntity<>("failed to sent", HttpStatus.NOT_FOUND);
	}

	// New Test Preview

	@GetMapping("/getLatestTestPreview/{examid}/{advisorId}/{examNumberOfQuestions}")
	public List<ExamAnswerEntity> getNewTestPreviews(@PathVariable("examid") int examId,
			@PathVariable("advisorId") String advisorId,
			@PathVariable("examNumberOfQuestions") int examNumberOfQuestions) {
		List<ExamAnswerEntity> listsAnswerEntity = this.advisorApplicationService.getNewTestPreview(examId, advisorId,
				examNumberOfQuestions);

		return listsAnswerEntity;
	}

	// Get Director Introducer
	@GetMapping("/getDirectorIntroducer")
	public List<AdvisorEntity> getDirIntroducer() {
		System.out.println(" ------------------------------------------ ");

		System.out.println(" ------------------------------------------ ");
		List<AdvisorEntity> response = advisorApplicationService.getDirectorIntroducer();
		return response;

	}

	@GetMapping("/getDirectorReporting")
	public List<AdvisorEntity> getDirReportingEsamAsm() {
		List<AdvisorEntity> response = this.advisorApplicationService.getReportingAsmEsm();
		return response;

	}

	@GetMapping("/getAdvisorsByStatus/{status}/{emailId}")
	public List<AdvisorEntity> getInititedByStatus(@PathVariable("status") String status,
			@PathVariable("emailId") String emailId) {
		List<AdvisorEntity> response = advisorApplicationService.getAllByInitiated(status, emailId);
		return response;
	}

	// @GetMapping("/certificateGenerate/{advisorId}/{id}")
	// public EmployeeDocumentEntity generateCertificatePDF(@PathVariable("advisorId") String advisorId,
	// 		@PathVariable("id") Long id) throws IOException {

	// 	// response.setContentType("application/pdf");
	// 	DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd:hh:mm:ss");
	// 	String currentDateTime = dateFormatter.format(new Date());

	// 	String headerKey = "Content-Disposition";
	// 	String headerValue = "attachment; filename=pdf_" + currentDateTime + ".pdf";
	// 	// response.setHeader(headerKey, headerValue);

	// 	return this.advisorApplicationService.certificateGeneratoe(advisorId, id);

	// }

	@DeleteMapping("/deleteLibraryDocumentById/{documentId}")
	public CommonResponse deleteLibraryDocumentById(@PathVariable("documentId") Long documentId){

		CommonResponse response=this.advisorApplicationService.deleteLibraryDocumentById(documentId);
		return response;
	}
	
	@GetMapping("/getDocumentBySubCategoryId/{subcatgoryId}")
	public List<LibraryDocumentEntity> getBySubCategoryId(@PathVariable("subcatgoryId") Long subCategoryId){

		List<LibraryDocumentEntity> response=this.advisorApplicationService.getBySubCategoryId(subCategoryId);
		return response;

	}

	@GetMapping("/getDocumentByCategoryId/{categoryId}")
	public List<LibraryDocumentEntity> getDocumentByCategoryId(@PathVariable("categoryId") Long categoryId){
		List<LibraryDocumentEntity> response=this.advisorApplicationService.getByCategoryId(categoryId);
		return response;
	}

	@GetMapping("/getDocumentByTopicId/{topicId}")
	public List<LibraryDocumentEntity> getDocumentByTpoicId(@PathVariable("topicId") Long topicId){
		List<LibraryDocumentEntity> response=this.advisorApplicationService.getByTopicId(topicId);
		return response;
	}

	@GetMapping("/getAllLibraryDocuments")
	public List<LibraryDocumentEntity> gettingLibraryyDocument(){

		List<LibraryDocumentEntity> response=this.advisorApplicationService.getAllLibraryDocument();
		return response;
	}

	@DeleteMapping("/deleteCategoryById/{categoryId}")
	public CommonResponse deletingCategory(@PathVariable("categoryId") Long categoryId){
		CommonResponse respoonse=this.advisorApplicationService.deleteByCategoryId(categoryId);
		return respoonse;
	}

	@DeleteMapping("/deleteSubCategoryById/{subCategoryId}")
	public CommonResponse deletingSubCategory(@PathVariable("subCategoryId") Long subCategoryId){
		CommonResponse respoonse=this.advisorApplicationService.deleteBySubCategoryId(subCategoryId);;
		return respoonse;
	}

	@DeleteMapping("/deleteTopicById/{topicId}")
	public CommonResponse deletingTopic(@PathVariable("topicId") Long topicId){
		CommonResponse respoonse=this.advisorApplicationService.deleteByTopicId(topicId);
		return respoonse;
	}

	@DeleteMapping("/deleteNotificationById/{id}")
	public CommonResponse deletingNotificationById(@PathVariable("id") Long id){
		CommonResponse respoonse=this.advisorApplicationService.deleteByUseId(id);
		return respoonse;
	}

	@DeleteMapping("/deleteAllNotificationByUserId/{userId}")
	public CommonResponse deletingAllNotificationByUserId(@PathVariable("userId") String userId){
		CommonResponse respoonse=this.advisorApplicationService.deleteAllNotifications(userId);
		return respoonse;
	}

	@GetMapping("/getAllStatus/{emailId}")
	public List<AdvisorEntity> getInititedByStatus(@PathVariable("emailId") String emailId) {
		List<AdvisorEntity> response = advisorApplicationService.getAllByInitiatedByEmial( emailId);
		return response;
	}

	@GetMapping("/getCpdAtemptCount/{advisorId}/{examId}")
	public ExamSummaryEntity getCpdByExamId(@PathVariable("advisorId") String advisorId,@PathVariable("examId") int examId){
		ExamSummaryEntity response=this.advisorApplicationService.getCpdByExamId(advisorId,examId);
		return response;
	}

	@GetMapping("/getCpdByLongId/{id}")
	public CpdRegisterEntity getAdvisorById(@PathVariable("id") Long id){
		CpdRegisterEntity response=this.advisorApplicationService.getCpdAdvisorById(id);
		return response;
	}

	@GetMapping("/getExamsAndCpdCount/{advisorId}")
	public List<ExmAtemptsEntity> getAllExamAtempts(@PathVariable("advisorId") String advisorId){
		List<ExmAtemptsEntity> response=this.advisorApplicationService.getAllCpdAtemptsCount(advisorId);
		return response;
	}

	@GetMapping("getAllByStatusDir")
	public List<AdvisorEntity> getAllStatusDir(){
		List<AdvisorEntity> response=this.advisorApplicationService.getAllStatusToDir();
		return response;
	}

	@GetMapping("getCpdMaterial/{id}")
	public ExamMaterialEntity getCpdMaterial(@PathVariable("id") Long id){
		ExamMaterialEntity response=this.advisorApplicationService.getCpdMaterial(id);
		return response;
	}

	@GetMapping("/getDocumentBySubCategoryId/{subcatgoryId}/{materialType}")
	public List<LibraryDocumentEntity> getVideoBySubCategoryId(@PathVariable("subcatgoryId") Long subCategoryId,@PathVariable("materialType") int materialType){

		List<LibraryDocumentEntity> response=this.advisorApplicationService.getVideoBySubCategoryId(subCategoryId,materialType);
		return response;

	}

	@GetMapping("/getDocumentByCategoryId/{categoryId}/{materialType}")
	public List<LibraryDocumentEntity> getVideoDocumentByCategoryId(@PathVariable("categoryId") Long categoryId,@PathVariable("materialType") int materialType){
		List<LibraryDocumentEntity> response=this.advisorApplicationService.getVideoByCategoryId(categoryId,materialType);
		return response;
	}

	@GetMapping("/getDocumentByTopicId/{topicId}/{materialType}")
	public List<LibraryDocumentEntity> getVideoDocumentByTpoicId(@PathVariable("topicId") Long topicId,@PathVariable("materialType") int materialType){
		List<LibraryDocumentEntity> response=this.advisorApplicationService.getVideoByTopicId(topicId,materialType);
		return response;
	}
	
	@GetMapping("getEmpDocumentById/{id}")
	public EmployeeDocumentEntity getEployeeDocumentById(@PathVariable("id") Long id) {
		EmployeeDocumentEntity response = this.advisorApplicationService.getEmpDocumentById(id);
		return response;
	}

	@GetMapping("getDocumentById/{id}")
	public DocumentsEntity getDocumentById(@PathVariable("id") Long id){
		DocumentsEntity response=this.advisorApplicationService.getDocumentById(id);
		return response;
	}

	@GetMapping("getLibraryDocumentById/{documentId}")
	public LibraryDocumentEntity getingLibraryDocumentByID(@PathVariable("documentId")Long documentId){
		LibraryDocumentEntity response =this.advisorApplicationService.getLibraryDocumentById(documentId);
		return response;
	}

	@GetMapping("/getExamsAndCpdCountByGroup/{advisorId}")
	public List<ExmAtemptsEntity> getAllExamAtemptsByGroup(@PathVariable("advisorId") String advisorId){
		List<ExmAtemptsEntity> response=this.advisorApplicationService.getAllCpdAtemptsCountByGroup(advisorId);
		return response;
	}


	@GetMapping("/cpdRegisterPagination")
	public ResponseEntity<List<CpdRegisterEntity>> getAllPagination(@RequestParam(defaultValue = "0") Integer  pageNumber,@RequestParam(defaultValue = "10") Integer  pageSize){

		List<CpdRegisterEntity> response=this.advisorApplicationService.getingAllCpdRegister(pageNumber,pageSize);

		return new ResponseEntity<List<CpdRegisterEntity>>(response,HttpStatus.OK);
	}


	@GetMapping("/cpdRegisterSearch")
	public ResponseEntity<List<CpdRegisterEntity>>  getSearchCpdList(@Param("nameOfTheCandidate") String nameOfTheCandidate,@RequestParam(defaultValue = "0") Integer  pageNumber,@RequestParam(defaultValue = "10") Integer  pageSize){

		List<CpdRegisterEntity> response=this.advisorApplicationService.getSearchList(nameOfTheCandidate,pageNumber,pageSize);
		return new ResponseEntity<List<CpdRegisterEntity>>(response,HttpStatus.OK);
	}


	@GetMapping("getTeamCpdSummary/{advisorId}/{emailId}")
	public ResponseEntity<List<CpdRegisterEntity>> getCpdSummary(@PathVariable("advisorId") String advisorId,@PathVariable("emailId") String emailId){

		List<CpdRegisterEntity> response=this.advisorApplicationService.getTeamCpdSummary(advisorId,emailId);
		return new ResponseEntity<List<CpdRegisterEntity>>(response,HttpStatus.OK);


	}


	@PostMapping("sendNotifications")
	public ResponseEntity<List<NotificationEntity>> sendNotification(@RequestBody List email,@RequestBody String name,@RequestBody String designation){

		List<NotificationEntity> response=this.advisorApplicationService.sendNotification(email,name,designation);

		return new ResponseEntity<List<NotificationEntity>>(response,HttpStatus.OK);

	}

	@PostMapping("/addExamSumary")
	public CommonResponse addExamSummary(@RequestBody ExamSummaryReq request) {

		CommonResponse response = this.advisorApplicationService.addExamSummary(request);
		return response;

	}

	@GetMapping("getFinancialTeamSummary/{advisorId}/{emailId}")
	public ResponseEntity<List<ExamSummaryEntity>> getTeamFinancialSummary(@PathVariable("advisorId") String advisorId,@PathVariable("emailId") String emailId){

		List<ExamSummaryEntity> response=this.advisorApplicationService.getTeamSummary(advisorId,emailId);
		return new ResponseEntity<List<ExamSummaryEntity>>(response,HttpStatus.OK);


	}


	@GetMapping("/getFinancialByLongId/{id}")
	public ExamSummaryEntity getAdvisorId(@PathVariable("id") Long id){
		ExamSummaryEntity response=this.advisorApplicationService.getFinancialAdvisorById(id);
		return response;
	}


	@GetMapping("/getLatestExamRecords/{advisorId}")
	public ResponseEntity<List<ExamSummaryEntity>> getLAtestRecords(@PathVariable("advisorId") String advisorId){
		List<ExamSummaryEntity> response=this.advisorApplicationService.getLatestRecord(advisorId);
		return new ResponseEntity<List<ExamSummaryEntity>>(response,HttpStatus.OK);
	}

	@GetMapping("/getExamHoursCount/{advisorId}")
	public int getExamHOursCount(@PathVariable("advisorId") String advisorId){
		int response=this.advisorApplicationService.getExamHoursSum(advisorId);
		return response;

	} 
	
	@GetMapping("/getCpdLatestRecord/{advisorId}")
	public ResponseEntity<List<CpdRegisterEntity>> getCPdLAtestRecord(@PathVariable("advisorId") String advisorId){
		List<CpdRegisterEntity> response=this.advisorApplicationService.getLatestCPdRegister(advisorId);
		return new ResponseEntity<List<CpdRegisterEntity>>(response,HttpStatus.OK);
	}


	@GetMapping("/getRegisterHoursCount/{advisorId}")
	public int getRegisterHoursCount(@PathVariable("advisorId") String advisorId){
		int response=this.advisorApplicationService.getRegisterHoursSum(advisorId);
		return response;

	} 



	@GetMapping("/getStatusCount/{emailId}/{status}")
	public int getStatusCount(@PathVariable("emailId") String emailId,@PathVariable("status") String status){
		int response=this.advisorApplicationService.getStatusCount(emailId, status);
		return response;
	}
	

	@GetMapping("/getAdvisorByStatus/{emailId}/{status}")
	public ResponseEntity<List<AdvisorEntity>>  getAdvisorsByStatus(@PathVariable("emailId") String emailId,@PathVariable("status") String status){
		List<AdvisorEntity> response=this.advisorApplicationService.getAdvisorByStatus(emailId, status);
		return new ResponseEntity<List<AdvisorEntity>>(response,HttpStatus.OK);
	}


	@PutMapping("updatePercentage/{percentage}/{advisorId}/{examId}")
	public ResponseEntity<ExamSummaryEntity> updatePercentage(@PathVariable("percentage") int percentage,@PathVariable("advisorId") String advisorId,@PathVariable("examId") int examId){

		ExamSummaryEntity response=this.advisorApplicationService.updatePercentage(percentage, advisorId, examId);
		
		return new ResponseEntity<ExamSummaryEntity>(response,HttpStatus.OK);
	}


	@PutMapping("updateDesignation/{advisorId}/{designation}")
	public ResponseEntity<AdvisorEntity> updateDesignation(@PathVariable("advisorId") String advisorId,@PathVariable("designation") String designation){

		AdvisorEntity response=this.advisorApplicationService.updateDesignation(advisorId,designation);
		return new ResponseEntity<AdvisorEntity>(response,HttpStatus.OK);
	}

	@PutMapping("updatePassword/{advisorId}/{password}")
	public ResponseEntity<AdvisorEntity> updatePassword(@PathVariable("advisorId") String advisorId,@PathVariable("password") String password){

		AdvisorEntity response=this.advisorApplicationService.updatePassword(advisorId,password);
		return new ResponseEntity<AdvisorEntity>(response,HttpStatus.OK);
	}
	
	@SuppressWarnings("null")
	@GetMapping("/getExamUsers/{examId}")
	public ResponseEntity<List<ExamSummaryEntity>> getExamUsers(@PathVariable("examId") int examId) {
		System.out.println(examId);
		List<ExamSummaryEntity> list = this.advisorApplicationService.getExamUsers(examId);
		if (list.size() == 0) {
			return new ResponseEntity<List<ExamSummaryEntity>>(HttpStatus.NO_CONTENT);
		} else {
			return ResponseEntity.of(Optional.of(list));
		}
	}
	//reset exam attempts
	@PutMapping("updateExamAttempts/{advisorId}/{examId}")
	public ResponseEntity<List<ExamSummaryEntity>> updateExamAttempts(@PathVariable("advisorId") String advisorId,@PathVariable("examId") int examId){
		System.out.println("--- "+advisorId);
		System.out.println("--- "+examId);

		 List<ExamSummaryEntity> response=this.advisorApplicationService.updateExamAttempts(advisorId,examId);
		
			return new ResponseEntity<List<ExamSummaryEntity>>(response,HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteCpdById/{id}")
	public CommonResponse deleteCpdById(@PathVariable("id") Long id) {
		CommonResponse response=this.advisorApplicationService.deleteCpdById(id);
		return response;
		
	}
	// @PutMapping("/UpdateCpdStatusById/{id}{advisorId}{CpdStatus}{role}")
	// public CommonResponse UpdateCpdStatusById(@PathVariable("id") Long id,@PathVariable("advisorId") String advisorId,@PathVariable String role, @PathVariable String CpdStatus) {
	// 	CommonResponse response=this.advisorApplicationService.UpdateCpdStatusById(id,advisorId,role,CpdStatus);
	// 	return response;
		
	// }
}
