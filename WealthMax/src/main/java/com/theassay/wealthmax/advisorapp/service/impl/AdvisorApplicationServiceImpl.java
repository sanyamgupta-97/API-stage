package com.theassay.wealthmax.advisorapp.service.impl;

import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.Rectangle;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfGState;
import com.lowagie.text.pdf.PdfLayer;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;

import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;
import com.theassay.wealthmax.advisorapp.mapper.*;
import com.theassay.wealthmax.advisorapp.mapper.AddressHistoryPreviousMapper;
import com.theassay.wealthmax.advisorapp.mapper.AdvisorMapper;
import com.theassay.wealthmax.advisorapp.mapper.AuthBusinessRoleMapper;
import com.theassay.wealthmax.advisorapp.mapper.AuthorisationMapper;
import com.theassay.wealthmax.advisorapp.mapper.CategoryMapper;
import com.theassay.wealthmax.advisorapp.mapper.ConductCompetentMapper;
import com.theassay.wealthmax.advisorapp.mapper.ConductMapper;
import com.theassay.wealthmax.advisorapp.mapper.CpdRegisterMapper;
import com.theassay.wealthmax.advisorapp.mapper.CurrentAdressMapper;
import com.theassay.wealthmax.advisorapp.mapper.DeclarationMapper;
import com.theassay.wealthmax.advisorapp.mapper.DirectorshipsMapper;
import com.theassay.wealthmax.advisorapp.mapper.DocumentsMapper;
import com.theassay.wealthmax.advisorapp.mapper.EmployeeDocumentsMapper;
import com.theassay.wealthmax.advisorapp.mapper.EmploymentHistoryMapper;
import com.theassay.wealthmax.advisorapp.mapper.ExamAcceptInstructionsMapper;
import com.theassay.wealthmax.advisorapp.mapper.ExamAnswerMapper;
import com.theassay.wealthmax.advisorapp.mapper.ExamMapper;
import com.theassay.wealthmax.advisorapp.mapper.ExamMaterialMapper;
import com.theassay.wealthmax.advisorapp.mapper.ExamSummaryMapper;
import com.theassay.wealthmax.advisorapp.mapper.PersonalInformationMapper;
import com.theassay.wealthmax.advisorapp.mapper.PreviousFirmMapper;
import com.theassay.wealthmax.advisorapp.mapper.QuestionMapper;
import com.theassay.wealthmax.advisorapp.repository.*;
import com.theassay.wealthmax.advisorapp.service.AdvisorApplicationService;
import com.theassay.wealthmax.common.CommonObject;
import com.theassay.wealthmax.common.CommonResponse;
import lombok.extern.slf4j.Slf4j;
// import org.modelmapper.ModelMapper;
// import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletResponse;

import java.util.*;
import java.time.LocalDate;
@Slf4j
@Transactional
@Service
public class AdvisorApplicationServiceImpl implements AdvisorApplicationService {

	@Autowired
	AdvisorMapper advisorMapper;

	@Autowired
	PersonalInformationMapper personalInformationMapper;

	@Autowired
	AuthorisationMapper authorisationMapper;

	@Autowired
	AuthBusinessRoleMapper authBusinessRoleMapper;

	@Autowired
	CategoryMapper categoryMapper;

	@Autowired

	ExamMapper examMapper;

	@Autowired
	CpdRegisterMapper cpdRegisterMapper;

	@Autowired
	QuestionMapper questionMapper;

	@Autowired

	ConductMapper conductMapper;

	@Autowired

	ConductCompetentMapper conductCompetentMapper;

	@Autowired

	CurrentAdressMapper currentAdressMapper;

	@Autowired
	ExamAnswerMapper examAnswerMapper;

	@Autowired

	AddressHistoryPreviousMapper addressHistoryPreviousMapper;

	@Autowired

	DeclarationMapper declarationMapper;

	@Autowired
	DirectorshipsMapper directorshipsMapper;

	@Autowired
	DocumentsMapper documentsMapper;

	@Autowired

	EmployeeDocumentsMapper employeeDocumentsMapper;

	@Autowired

	EmploymentHistoryMapper employmentHistoryMapper;

	@Autowired
	PreviousFirmMapper previousFirmMapper;

	@Autowired

	ExamAcceptInstructionsMapper examAcceptInstructionsMapper;

	@Autowired
	ExamMaterialMapper examMaterialMapper;

	@Autowired

	ExamSummaryMapper examSummaryMapper;

	@Autowired

	FinancialInfoMapper financialInfoMapper;

	@Autowired

	FinancialPropertyMapper financialProperty;

	@Autowired
	QualificationMapper qualificationMapper;

	@Autowired

	PersonalDetailsMapper personalDetailsMapper;

	@Autowired
	MedicalDetailsMapper medicalDetailsMapper;

	@Autowired

	SalesInfoMapper salesInfoMapper;

	@Autowired

	NotificationTemplateMapper notificationTemplateMapper;

	@Autowired
	SendGrid sendGrid;

	@Autowired
	AdvisorRepository advisorRepository;

	@Autowired
	EmployeeDocumentRepository employeeDocumentRepository;

	@Autowired
	ExamRepository examRepository;

	@Autowired
	ExamAnswerRepository examAnswerRepository;

	@Autowired
	QuestionRepository questionRepository;

	@Autowired
	PersonalInformationRepository personalInformationRepository;

	@Autowired
	CurrentAddressRepository currentAddressRepository;

	@Autowired
	PreviousAddressRepository previousAddressRepository;

	@Autowired
	AuthorisationRepository authorisationRepository;

	@Autowired
	AuthBusinessRoleRepository authBusinessRoleRepository;

	@Autowired
	ConductRepository conductRepository;

	@Autowired
	ConductCompetentAdvisorRepository conductCompetentAdvisorRepository;

	@Autowired
	DirectorshipsRepository directorshipsRepository;

	@Autowired
	EmploymentHistroryRepository employmentHistroryRepository;

	@Autowired
	QualificationsRepository qualificationsRepository;

	@Autowired
	SalesInfoRepository salesInfoRepository;

	@Autowired
	FinancialInfoRepository financialInfoRepository;

	@Autowired
	PersonalDetailsRepository personalDetailsRepository;

	@Autowired
	MedicalDetailsRepository medicalDetailsRepository;

	@Autowired
	FinancialPropertyRepository financialPropertyRepository;

	@Autowired
	DeclarationRepository declarationRepository;

	@Autowired
	PreviousFirmRepository previousFirmRepository;

	@Autowired
	DocumentsRepository documentsRepository;

	@Autowired
	NotificationTemplateRepository notificationTemplateRepository;

	@Autowired
	NotificationRepository notificationRepository;

	@Autowired
	FileRepo fileRepository;

	@Autowired
	ExamAcceptInstructionsRepository examAcceptInstructionsRepository;

	@Autowired
	ExamSummaryRepository examSummaryRepository;

	@Autowired
	CategoryRepository categoryRepository;

	@Autowired
	SubCategoryRepository subCategoryRepository;

	@Autowired
	TopicRepository topicRepository;

	@Autowired
	LibraryDocumentRepository libraryDocumentRepository;

	@Autowired
	CpdRegisterRepository cpdRegisterRepository;

	@Autowired
	ExamMaterialRepository examMaterialRepository;

	@Autowired
	ExamAtemptsRepository examAtemptsRepository;

	// @Autowired
	// public ModelMapper modelMapper;

	@Value("${wealthmax.appUrl}")
	private String appUrl;

	@Value("${wealthmax.directorEmail}")
	private String directorEmail;

	@Value("${wealthmax.complianceEmail}")
	private String complianceEmail;

	@Override
	public CommonResponse addAdvisor(AdvisorReq request) {
		CommonResponse response = new CommonResponse();
		AdvisorEntity entity = advisorMapper.dtoToEntity(request);

		// List<AdvisorEntity> storeEmail=advisorRepository.findAll();

		if (request.getId() != null) {
			entity.setId(request.getId());
		}

		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setRecruitingManager(request.getRecruitingManager());
		// entity.setRecruitingManagerId(request.getRecruitingManagerId());
		// entity.setNameOfCandidate(request.getNameOfCandidate());
		// entity.setDomeeting(request.getDomeeting());
		// entity.setEmailId(request.getEmailId());
		// entity.setPhoneNo(request.getPhoneNo());
		// entity.setIncome(request.getIncome());
		// entity.setIncomeToEarn(request.getIncomeToEarn());
		// entity.setGoals(request.getGoals());
		// entity.setClients(request.getClients());
		// entity.setFamilyMembers(request.getFamilyMembers());
		// entity.setReferrals(request.getReferrals());
		// entity.setProtectionAdviser(request.getProtectionAdviser());
		// entity.setRole(request.getRole());
		// entity.setFurtherAppointments(request.getFurtherAppointments());
		// entity.setAchievements(request.getAchievements());
		// entity.setMotivates(request.getMotivates());
		// entity.setWorkExample(request.getWorkExample());
		// entity.setFairly(request.getFairly());
		// entity.setWealthmaxProtection(request.getWealthmaxProtection());
		// entity.setCustomerSatisfaction(request.getCustomerSatisfaction());
		// entity.setPersuade(request.getPersuade());
		// entity.setRapport(request.getRapport());
		// entity.setSubstantiate(request.getSubstantiate());
		// entity.setReasons(request.getReasons());
		// entity.setReferees(request.getReferees());
		// entity.setRecommend(request.getRecommend());
		// entity.setApplicable(request.getApplicable());
		// entity.setPros(request.getPros());
		// entity.setCons(request.getCons());
		// entity.setNotes(request.getNotes());
		// entity.setAspiration(request.getAspiration());
		// entity.setFinancialServices(request.getFinancialServices());
		// entity.setTechnology(request.getTechnology());
		// entity.setTrainings(request.getTrainings());
		// entity.setEarn(request.getEarn());
		// entity.setDressed(request.getDressed());
		// entity.setArriveOnTime(request.getArriveOnTime());
		// entity.setStatus(request.getStatus());
		// entity.setCompletion(request.getCompletion());
		// entity.setSentDate(new Date());
		// entity.setCompletedDate(request.getCompletedDate());
		// entity.setSubmittedDate(request.getSubmittedDate());
		// entity.setIntroducerId(request.getIntroducerId());
		// entity.setIntroducerName(request.getIntroducerName());
		// entity.setAreaManagerId(request.getAreaManagerId());
		// entity.setAreaManagerName(request.getAreaManagerName());
		// entity.setDesignation(request.getDesignation());
		// entity.setPassword(request.getPassword());

		// if(storeEmail.equals(entity.getEmailId())){
		// response.setStatus("EMAIL ALREADY EXIST");
		// response.setMessage("Unable to save. Please try with different email");
		// }else{
		// advisorRepository.save(entity);
		// }
		advisorRepository.save(entity);

		if (entity != null) {
			// PersonalInformationEntity personalEntity = new PersonalInformationEntity();
			PersonalInformationEntity personalEntity = personalInformationMapper.dtoToPersonalInfoEntity(request);

			// personalEntity.setAdvisorId(request.getAdvisorId());
			// personalEntity.setFullName(request.getNameOfCandidate());
			// personalEntity.setArName(request.getRecruitingManager());
			// personalEntity.setBdmReferenceName(request.getIntroducerName());
			// personalEntity.setEmailAddress(request.getEmailId());
			// personalEntity.setTelePhone(Long.parseLong(request.getPhoneNo()));
			// personalEntity.setAdvisorStatus("INITIATED");
			// personalEntity.setJobTitle(request.getDesignation());
			// personalEntity.setComplianceComments(request.getComments());
		}
		// personalInformationRepository.save(personalEntity);
		// if (personalEntity != null) {
		// // sendAdvisorMail(request.getEmailId(), request.getNameOfCandidate(),
		// // request.getPassword(),
		// // request.getAdvisorId());
		// // response.setStatus("SUCCESS");
		// // response.setMessage("Saved Successfully");
		// // } else {
		// // response.setStatus("FAILED");
		// // response.setMessage("Unable to save. Please try later");
		// // }
		// } else {
		// response.setStatus("FAILED");
		// response.setMessage("Unable to save. Please try later");
		// }
		if (entity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse personalInformation(PersonalInformationReq request) {
		CommonResponse response = new CommonResponse();
		// PersonalInformationEntity entity = new PersonalInformationEntity();
		PersonalInformationEntity entity = personalInformationMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setTitle(request.getTitle());
		// entity.setFullName(request.getFullName());
		// entity.setEmailAddress(request.getEmailAddress());
		// entity.setArName(request.getArName());
		// entity.setTelePhone(request.getTelePhone());
		// entity.setMobile(request.getMobile());
		// entity.setDateOfBirth(request.getDateOfBirth());
		// entity.setNiNumber(request.getNiNumber());
		// entity.setNationality(request.getNationality());
		// entity.setPreviousName(request.getPreviousName());
		// entity.setDateOfNameChange(request.getDateOfNameChange());
		// entity.setHearAboutUs(request.getHearAboutUs());
		// entity.setReasonForChange(request.getReasonForChange());
		// entity.setIndividualRefNum(request.getIndividualRefNum());
		// entity.setBdmReferenceName(request.getBdmReferenceName());
		// entity.setAdvisorStatus("INPROGRESS");
		// entity.setCreatedOn(new Timestamp(System.currentTimeMillis()));
		// entity.setCreatedBy(request.getReferredBy());
		// entity.setLastUpdatedOn(new Timestamp(System.currentTimeMillis()));
		// entity.setLastUpdatedBy(request.getAdvisorId());
		// entity.setJobTitle(request.getJobTitle());
		// entity.setComplianceComments(request.getComplianceComments());

		entity = personalInformationRepository.save(entity);
		if (entity != null) {
			AdvisorEntity advEntity = advisorRepository.findByAdvisorId(request.getAdvisorId());
			advEntity.setStatus("INPROGRESS");
			advEntity = advisorRepository.save(advEntity);
			updateProgress(request.getAdvisorId(), 8);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addComplianceComments(String pageId, String advisorId, String advisorName,
			String complianceComments) {
		CommonResponse response = new CommonResponse();
		boolean valid = false;
		String PATTERN = "dd-MMM-yyyy HH:MM:SS";
		SimpleDateFormat dateFormat = new SimpleDateFormat();
		dateFormat.applyPattern(PATTERN);
		String date1 = dateFormat.format(Calendar.getInstance().getTime());
		String comments = "";
		complianceComments = advisorName + " - [ " + date1 + " ] : " + complianceComments;
		if ("personal-information".equals(pageId)) {
			PersonalInformationEntity perEntity = personalInformationRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = personalInformationRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}
		if ("address-history".equals(pageId)) {
			CurrentAddressEntity perEntity = currentAddressRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = currentAddressRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}
		if ("authorization".equals(pageId)) {
			AuthorisationEntity perEntity = authorisationRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = authorisationRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}
		if ("conduct".equals(pageId)) {
			ConductEntity perEntity = conductRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = conductRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}

		}
		if ("directorships".equals(pageId)) {
			List<DirectorshipsEntity> perEntity = directorshipsRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				for (int i = 0; i < perEntity.size(); i++) {
					if (perEntity.get(i).getComplianceComments() != null) {
						comments = perEntity.get(i).getComplianceComments() + "<br>";
					}
					perEntity.get(i).setComplianceComments(comments + complianceComments);
				}
				perEntity = directorshipsRepository.saveAll(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}
		if ("employment-history".equals(pageId)) {
			EmploymentHistroryEntity perEntity = employmentHistroryRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = employmentHistroryRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}
		if ("qualifications".equals(pageId)) {
			QualificationsEntity perEntity = qualificationsRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = qualificationsRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}
		if ("sales-info".equals(pageId)) {
			SalesInfoEntity perEntity = salesInfoRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = salesInfoRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}
		if ("financial-info".equals(pageId)) {
			FinancialInfoEntity perEntity = financialInfoRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = financialInfoRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}
		if ("personal-details".equals(pageId)) {
			PersonalDetailsEntity perEntity = personalDetailsRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = personalDetailsRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}
		if ("medical-details".equals(pageId)) {
			MedicalDetailsEntity perEntity = medicalDetailsRepository.findByAdvisorId(advisorId);
			if (perEntity != null) {
				if (perEntity.getComplianceComments() != null) {
					comments = perEntity.getComplianceComments() + "<br>";
				}
				perEntity.setComplianceComments(comments + complianceComments);
				perEntity = medicalDetailsRepository.save(perEntity);
				if (perEntity != null) {
					valid = true;
				} else {
					valid = false;
				}
			} else {
				valid = false;
			}
		}

		if (valid) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public CommonResponse updateAdvisorStatus(String advisorId, String advisorStatus, String role, String comments) {
		CommonResponse response = new CommonResponse();
		PersonalInformationEntity perEntity = personalInformationRepository.findByAdvisorId(advisorId);
		AdvisorEntity advEntity = advisorRepository.findByAdvisorId(advisorId);
		List distList = new ArrayList<>();
		if (perEntity != null) {
			perEntity.setAdvisorStatus(advisorStatus);
			PersonalInformationEntity entity = new PersonalInformationEntity();
			entity = personalInformationRepository.save(entity);
			advEntity.setStatus(advisorStatus);
			Date date = new Date();
			// advEntity.setApprovedDate(date);
			advEntity = advisorRepository.save(advEntity);
			if (advEntity != null) {
				// if("REJECTED".equals(advisorStatus)){
				// sendRejectMail(advEntity.getEmailId() , advEntity.getNameOfCandidate());
				// }
				// TODO: Rejected by Compliance
				// send mail to candidate and manager (line 449) including rejection comments
				if ("REJECTED".equals(advisorStatus) && "Onboarding".equals(role)) {

					NotificationEntity notificationentity = new NotificationEntity();
					notificationentity.setUserId(advEntity.getRecruitingManagerId());
					notificationentity
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is rejected by Onboarding ");
					notificationentity.setDescription("Onboarding rejected the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					notificationentity.setStatus("REJECTED");
					Date createdDate = new Date();
					notificationentity.setCreatedOn("" + createdDate);
					notificationentity.setType("REJECTED");
					notificationRepository.save(notificationentity);

					NotificationEntity notificationentityManagerId = new NotificationEntity();
					notificationentityManagerId.setUserId(complianceEmail);
					notificationentityManagerId
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is rejected by Onboarding");
					notificationentityManagerId.setDescription("Onboarding rejected the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					notificationentityManagerId.setCreatedOn("" + createdDate);
					notificationentityManagerId.setType("REJECTED");
					notificationRepository.save(notificationentityManagerId);

					NotificationEntity notificationentityManagerId1 = new NotificationEntity();
					notificationentityManagerId1.setUserId(directorEmail);
					notificationentityManagerId1
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is rejected by Onboarding");
					notificationentityManagerId1.setDescription("Onboarding rejected the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					notificationentityManagerId1.setCreatedOn("" + createdDate);
					notificationentityManagerId1.setType("REJECTED");
					notificationRepository.save(notificationentityManagerId1);

					advEntity.setHrRejectedDate(date);
					distList.add(0, advEntity.getEmailId());
					distList.add(1, advEntity.getRecruitingManagerId());
					distList.add(2, directorEmail);
					sendRejectMail(distList, advEntity.getNameOfCandidate(), comments,
							advEntity.getRecruitingManager());
				}
				// TODO: Rejected by Director
				// send mail to compliance and manager including rejection comments

				if ("REJECTED".equals(advisorStatus) && "Director".equals(role)) {
					NotificationEntity notificationentity = new NotificationEntity();
					notificationentity.setUserId(complianceEmail);
					notificationentity
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is rejected by Director");
					notificationentity.setDescription("Director rejected the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					Date createdDate = new Date();
					notificationentity.setCreatedOn("" + createdDate);
					notificationentity.setType("REJECTED");
					notificationRepository.save(notificationentity);

					NotificationEntity notificationentityManagerId = new NotificationEntity();
					notificationentityManagerId.setUserId(directorEmail);
					notificationentityManagerId
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is rejected by Director");
					notificationentityManagerId.setDescription("Director rejected the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					notificationentityManagerId.setCreatedOn("" + createdDate);
					notificationentityManagerId.setType("REJECTED");
					notificationRepository.save(notificationentityManagerId);

					NotificationEntity notificationentityManagerId1 = new NotificationEntity();
					notificationentityManagerId1.setUserId(advEntity.getRecruitingManagerId());
					notificationentityManagerId1
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is rejected by Director");
					notificationentityManagerId1.setDescription("Director rejected the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					notificationentityManagerId1.setCreatedOn("" + createdDate);
					notificationentityManagerId1.setType("REJECTED");
					notificationRepository.save(notificationentityManagerId1);

					advEntity.setRejectedDate(date);
					distList.add(0, complianceEmail);
					distList.add(1, advEntity.getRecruitingManagerId());
					distList.add(2, advEntity.getEmailId());
					distList.add(3, directorEmail);

					// distList.add(2,"info@theassay.co.uk");
					sendOtherMails("DIRECTOR_REJECTION_MAIL", distList, advEntity.getNameOfCandidate(), comments);
				}

				// TODO: Approved by Compliance
				// send mail to director and manager
				// TODO: Approved by Director
				// send mail to compliance and manager
				if ("APPROVED".equals(advisorStatus) && "Director".equals(role)) {
					NotificationEntity notificationentity = new NotificationEntity();
					notificationentity.setUserId(complianceEmail);
					notificationentity
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is approved by Director");
					notificationentity.setDescription("Director approved the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					Date createdDate = new Date();
					notificationentity.setCreatedOn("" + createdDate);
					notificationentity.setType("APPROVED");
					notificationRepository.save(notificationentity);

					NotificationEntity notificationentityManagerId = new NotificationEntity();
					notificationentityManagerId.setUserId(advEntity.getRecruitingManagerId());
					notificationentityManagerId
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is approved by Director");
					notificationentityManagerId.setDescription("Director approved the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					notificationentityManagerId.setCreatedOn("" + createdDate);
					notificationentityManagerId.setType("APPROVED");
					notificationRepository.save(notificationentityManagerId);

					NotificationEntity notificationentityManagerId1 = new NotificationEntity();
					notificationentityManagerId1.setUserId(directorEmail);
					notificationentityManagerId1
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is approved by Director");
					notificationentityManagerId1.setDescription("Director approved the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					notificationentityManagerId1.setCreatedOn("" + createdDate);
					notificationentityManagerId1.setType("APPROVED");
					notificationRepository.save(notificationentityManagerId1);

					advEntity.setApprovedDate(date);
					distList.add(0, complianceEmail);
					distList.add(1, advEntity.getRecruitingManagerId());
					distList.add(2, directorEmail);
					distList.add(3, advEntity.getEmailId());

					sendOtherMails("DIRECTOR_APPROVAL_MAIL", distList, advEntity.getNameOfCandidate(), comments);
				}
				if ("DIRECTORREVIEW".equals(advisorStatus) && "Onboarding".equals(role)) {

					NotificationEntity notificationentity = new NotificationEntity();
					notificationentity.setUserId(directorEmail);
					notificationentity
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is approved by Onboarding");
					notificationentity.setDescription("Onboarding approved the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					Date createdDate = new Date();
					notificationentity.setCreatedOn("" + createdDate);
					notificationentity.setType("APPROVED");
					notificationRepository.save(notificationentity);

					NotificationEntity notificationentityManagerId = new NotificationEntity();
					notificationentityManagerId.setUserId(advEntity.getRecruitingManagerId());
					notificationentityManagerId
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is approved by Onboarding");
					notificationentityManagerId.setDescription("Onboarding approved the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					notificationentityManagerId.setCreatedOn("" + createdDate);
					notificationentityManagerId.setType("APPROVED");
					notificationRepository.save(notificationentityManagerId);

					NotificationEntity notificationentityManagerId1 = new NotificationEntity();
					notificationentityManagerId1.setUserId(complianceEmail);
					notificationentityManagerId1
							.setTitle(advEntity.getNameOfCandidate() + "'s Application is approved by Onboarding");
					notificationentityManagerId1.setDescription("Onboarding approved the appliction of  "
							+ advEntity.getNameOfCandidate() + " for the " + advEntity.getDesignation() + " role.");
					notificationentityManagerId1.setCreatedOn("" + createdDate);
					notificationentityManagerId1.setType("APPROVED");
					notificationRepository.save(notificationentityManagerId1);

					advEntity.setHrApprovedDate(date);
					distList.add(0, directorEmail);
					distList.add(1, advEntity.getRecruitingManagerId());
					distList.add(2, advEntity.getEmailId());
					sendOtherMails("COMPLIANCE_APPROVED_APPLICATION", distList, advEntity.getNameOfCandidate(),
							comments);
				}

				if ("INITIATED".equals(advisorStatus)) {

					// Director Review
					distList.add(0, complianceEmail);
					distList.add(1, advEntity.getRecruitingManagerId());
					distList.add(2, directorEmail);

					// distList.add(2,"info@theassay.co.uk");
					sendInitiateMails("NEW_APPLICATION_INITIATED", distList, advEntity.getNameOfCandidate(),
							advEntity.getRole());
				}

				// if ("APPROVED".equals(advisorStatus)) {
				// 	if ("director".equals(role))
				// 		distList.add(0, complianceEmail);
				// 	distList.add(1, advEntity.getRecruitingManagerId());
				// 	if ("Onboarding".equals(role))
				// 		distList.add(0, directorEmail);
				// 	distList.add(1, advEntity.getRecruitingManagerId());
				// 	// distList.add(2,"info@theassay.co.uk");
				// 	sendOtherMails("APPROVAL_MAIL", distList, advEntity.getNameOfCandidate(),
				// 			comments);
				// }

				// TODO: Rejected by Director - Hello
				// send mail to compliance and manager including rejection comments
				// TODO: Rejected by Compliance
				// send mail to candidate and manager (line 449) including rejection comments
				// TODO: Approved by Compliance
				// send mail to director and manager
				// TODO: Approved by Director
				// send mail to compliance and manager
				//
				// What do we need here?
				// Role who is approving / rejecting - get from approve action in UI
				// Manager ID -- Capture at interview form
				// Store all IDs & Mail IDs with application -- Recruiting managers mail ID
				// pending
				// Interview form -- Discard aspirants from the list of managers and introducers
				// -- Not important

				response.setStatus("SUCCESS");
				response.setMessage("Saved Successfully");
			} else {
				response.setStatus("FAILED");
				response.setMessage("Unable to save");
			}
		} else {
			response.setStatus("FAILED");
			response.setMessage("No Advisor found.");
		}
		return response;
	}

	public void sendInitiateMails(String action, List recipients, String name, String role) {

		try {
			EmailReqList emailReqList = new EmailReqList();

			// MimeMessage message = new MimeMessage(session);
			// message.setFrom(new InternetAddress(from));
			for (int i = 0; i < recipients.size(); i++) {
				if (i == 0)
					emailReqList.setToList(recipients);
				// emailReq.setTo(recipients.get(i).toString());
				// message.addRecipient(Message.RecipientType.TO, new
				// InternetAddress(recipients.get(i).toString()));
				else {
					// emailReq.setCc(recipients.get(i).toString());
					emailReqList.setToList(recipients);
					// message.addRecipient(Message.RecipientType.CC, new
					// InternetAddress(recipients.get(i).toString()));
				}
			}
			NotificationTemplateEntity entity = notificationTemplateRepository.findByNotificationId(action);
			// message.setSubject(entity.getNotificationSubject());
			emailReqList.setSubject(entity.getNotificationSubject() + "  " + name);
			// emailReq.setSubject(entity.getNotificationSubject());
			String mailContent = entity.getNotificationContent();
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", name);
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;", role);
			// message.setContent(mailContent.toString(), "text/html; charset=utf-8");
			// emailReq.setBody(mailContent.toString());
			emailReqList.setBody(mailContent.toString());
			System.out.println("Going to Send");
			// sendemail(emailReq);
			sendemailList(emailReqList);
			// Transport.send(message);
			System.out.println("Mail successfully sent");
		} catch (Exception mex) {
			mex.printStackTrace();
		}
	}

	public void sendOtherMails(String action, List recipients, String name, String comments) {

		try {
			EmailReqList emailReqList = new EmailReqList();

			// MimeMessage message = new MimeMessage(session);
			// message.setFrom(new InternetAddress(from));
			for (int i = 0; i < recipients.size(); i++) {
				if (i == 0)
					emailReqList.setToList(recipients);
				// emailReq.setTo(recipients.get(i).toString());
				// message.addRecipient(Message.RecipientType.TO, new
				// InternetAddress(recipients.get(i).toString()));
				else {
					// emailReq.setCc(recipients.get(i).toString());
					emailReqList.setToList(recipients);
					// message.addRecipient(Message.RecipientType.CC, new
					// InternetAddress(recipients.get(i).toString()));
				}
			}
			NotificationTemplateEntity entity = notificationTemplateRepository.findByNotificationId(action);
			// message.setSubject(entity.getNotificationSubject());
			emailReqList.setSubject(entity.getNotificationSubject() + "  " + name);
			// emailReq.setSubject(entity.getNotificationSubject());
			String mailContent = entity.getNotificationContent();
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", name);
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;", comments);
			// message.setContent(mailContent.toString(), "text/html; charset=utf-8");
			// emailReq.setBody(mailContent.toString());
			emailReqList.setBody(mailContent.toString());
			System.out.println("Going to Send");
			// sendemail(emailReq);
			sendemailList(emailReqList);
			// Transport.send(message);
			System.out.println("Mail successfully sent");
		} catch (Exception mex) {
			mex.printStackTrace();
		}
	}

	@Override
	public CommonResponse addressHistory(AddressHistoryReq request) {
		CommonResponse response = new CommonResponse();
		// CurrentAddressEntity currEntity = new CurrentAddressEntity();
		CurrentAddressEntity currEntity = currentAdressMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			currEntity.setId(request.getId());
		}
		// currEntity.setAdvisorId(request.getAdvisorId());
		// currEntity.setCurrAddress(request.getCurrAddress());
		// currEntity.setPostCode(request.getPostCode());
		// currEntity.setResidentialStatus(request.getResidentialStatus());
		// currEntity.setStayStartDate(request.getStayStartDate());
		currEntity.setCreatedOn(new Timestamp(System.currentTimeMillis()));
		// currEntity.setCreatedBy(request.getAdvisorId());
		currEntity.setLastUpdatedOn(new Timestamp(System.currentTimeMillis()));
		// currEntity.setLastUpdatedBy(request.getAdvisorId());
		// currEntity.setManualEnter(request.getManualEnter());
		// currEntity.setComplianceComments(request.getComplianceComments());

		currEntity = currentAddressRepository.save(currEntity);
		if (currEntity != null) {
			if (request.previousAddr.size() > 0) {
				List<PreviousAddressEntity> prevEntity = new ArrayList<>();
				for (int i = 0; i < request.previousAddr.size(); i++) {

					// PreviousAddressEntity entity= new PreviousAddressEntity();
					AddressHistoryPreviousReq previousReq = request.previousAddr.get(i);
					PreviousAddressEntity entity = addressHistoryPreviousMapper
							.addressHistoryReqToPreviousAddressEntity(previousReq);
					// To edit and save
					if (request.previousAddr.get(i).getId() != null) {
						entity.setId(request.previousAddr.get(i).getId());
					}
					// entity.setAdvisorId(request.previousAddr.get(i).getAdvisorId());
					// entity.setCurrAddress(request.previousAddr.get(i).getCurrAddress());
					// entity.setPostCode(request.previousAddr.get(i).getPostCode());
					// entity.setResidentialStatus(request.previousAddr.get(i).getResidentialStatus());
					// entity.setStayStartDate(request.previousAddr.get(i).getStayStartDate());
					// entity.setStayEndDate(request.previousAddr.get(i).getStayEndDate());
					entity.setCreatedOn(new Timestamp(System.currentTimeMillis()));
					// entity.setCreatedBy(request.previousAddr.get(i).getAdvisorId());
					entity.setLastUpdatedOn(new Timestamp(System.currentTimeMillis()));
					// entity.setLastUpdatedBy(request.previousAddr.get(i).getAdvisorId());
					// entity.setManualEnter(request.previousAddr.get(i).getManualEnter());
					prevEntity.add(entity);
				}

				prevEntity = previousAddressRepository.saveAll(prevEntity);
				if (prevEntity != null) {
					updateProgress(request.getAdvisorId(), 16);
					response.setStatus("SUCCESS");
					response.setMessage("Saved Successfully");
				} else {
					response.setStatus("FAILED");
					response.setMessage("Unable to save. Please try later");
				}

			} else {
				updateProgress(request.getAdvisorId(), 16);
				response.setStatus("SUCCESS");
				response.setMessage("Saved Successfully");
			}

		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addAuthorization(AuthorisationReq request) {
		CommonResponse response = new CommonResponse();
		// AuthorisationEntity authEntity = new AuthorisationEntity();
		AuthorisationEntity authEntity = authorisationMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			authEntity.setId(request.getId());
		}
		// authEntity.setAdvisorId(request.getAdvisorId());
		// authEntity.setIsAdvisor(request.getIsAdvisor());
		// authEntity.setRole(request.getRole());
		// authEntity.setOverseasBusiness(request.getOverseasBusiness());
		// authEntity.setOverseasClient(request.getOverseasClient());
		// authEntity.setComplianceComments(request.getComplianceComments());

		authEntity = authorisationRepository.save(authEntity);
		// System.err.println(authEntity);
		if (authEntity != null) {
			List<AuthBusinessRoleEntity> roleList = new ArrayList<>();
			for (int i = 0; i < request.roles.size(); i++) {
				// AuthBusinessRoleEntity roleEntity = new AuthBusinessRoleEntity();
				AuthBusinessRoleEntity roleEntity = authBusinessRoleMapper.dtoToEntity(request.roles.get(i));
				// To edit and save
				if (request.roles.get(i).getId() != null) {
					roleEntity.setId(request.roles.get(i).getId());
				}
				// roleEntity.setAdvisorId(request.roles.get(i).getAdvisorId());
				roleEntity.setAuthorisationId(authEntity.getId());
				// roleEntity.setRole(request.roles.get(i).getRole());
				// roleEntity.setValue(request.roles.get(i).getValue());

				roleList.add(roleEntity);
			}

			roleList = authBusinessRoleRepository.saveAll(roleList);
			if (roleList != null) {
				updateProgress(request.getAdvisorId(), 24);
				response.setStatus("SUCCESS");
				response.setMessage("Saved Successfully");
			} else {
				response.setStatus("FAILED");
				response.setMessage("Unable to save. Please try later");
			}

		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addConduct(ConductReq request) {
		CommonResponse response = new CommonResponse();
		// ConductEntity conductEntity = new ConductEntity();
		ConductEntity conductEntity = conductMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			conductEntity.setId(request.getId());
		}
		// conductEntity.setAdvisorId(request.getAdvisorId());
		// conductEntity.setTraineeAdvisers(request.getTraineeAdvisers());
		// conductEntity.setTraineeAdvisersFrom(request.getTraineeAdvisersFrom());
		// conductEntity.setTraineeAdvisersTo(request.getTraineeAdvisersTo());
		// conductEntity.setSupervisingTraineeAdvisers(request.getSupervisingTraineeAdvisers());
		// conductEntity.setCpdActivity(request.getCpdActivity());
		// conductEntity.setCriminalConvictions(request.getCriminalConvictions());
		// conductEntity.setBankruptcyProceedings(request.getBankruptcyProceedings());
		// conductEntity.setPanelRemoval(request.getPanelRemoval());
		// conductEntity.setSaleOfArch(request.getSaleOfArch());
		// conductEntity.setFcaWarning(request.getFcaWarning());
		// conductEntity.setRegulatedBusiness(request.getRegulatedBusiness());
		// conductEntity.setRegulatedActivity(request.getRegulatedActivity());
		// conductEntity.setFitnessAndPropriety(request.getFitnessAndPropriety());
		// conductEntity.setBusinessFirmIndividual(request.getBusinessFirmIndividual());
		// conductEntity.setFirmOrIndividual(request.getFirmOrIndividual());
		// conductEntity.setFinancialServicesIndustry(request.getFinancialServicesIndustry());
		// conductEntity.setMonthlyExpenses(request.getMonthlyExpenses());
		// conductEntity.setTotalAssets(request.getTotalAssets());
		// conductEntity.setPropertyRepossessed(request.getPropertyRepossessed());
		// conductEntity.setCountyCourtJudgement(request.getCountyCourtJudgement());
		// conductEntity.setBankruptcyOrder(request.getBankruptcyOrder());
		// conductEntity.setPaymentArrangement(request.getPaymentArrangement());
		// conductEntity.setAdditionalInformation(request.getAdditionalInformation());
		// conductEntity.setOverdrafts(request.getOverdrafts());
		// conductEntity.setCriminalOffence(request.getCriminalOffence());

		// conductEntity.setCriminalConvictionsDesc(request.getCriminalConvictionsDesc());
		// conductEntity.setBankruptcyProceedingsDesc(request.getBankruptcyProceedingsDesc());
		// conductEntity.setPanelRemovalDesc(request.getPanelRemovalDesc());
		// conductEntity.setSaleOfArchDesc(request.getSaleOfArchDesc());
		// conductEntity.setFcaWarningDesc(request.getFcaWarningDesc());
		// conductEntity.setRegulatedBusinessDesc(request.getRegulatedBusinessDesc());
		// conductEntity.setRegulatedActivityDesc(request.getRegulatedActivityDesc());
		// conductEntity.setFitnessAndProprietyDesc(request.getFitnessAndProprietyDesc());
		// conductEntity.setBusinessFirmIndividualDesc(request.getBusinessFirmIndividualDesc());
		// conductEntity.setFirmOrIndividualDesc(request.getFirmOrIndividualDesc());
		// conductEntity.setMonthlyExpensesDesc(request.getMonthlyExpensesDesc());
		// conductEntity.setTotalAssetsDesc(request.getTotalAssetsDesc());
		// conductEntity.setPropertyRepossessedDesc(request.getPropertyRepossessedDesc());
		// conductEntity.setCountyCourtJudgementDesc(request.getCountyCourtJudgementDesc());
		// conductEntity.setBankruptcyOrderDesc(request.getBankruptcyOrderDesc());
		// conductEntity.setPaymentArrangementDesc(request.getPaymentArrangementDesc());
		// conductEntity.setAdditionalInformationDesc(request.getAdditionalInformationDesc());
		// conductEntity.setOverdraftsDesc(request.getOverdraftsDesc());
		// conductEntity.setCriminalOffenceDesc(request.getCriminalOffenceDesc());
		// conductEntity.setComplianceComments(request.getComplianceComments());

		conductEntity = conductRepository.save(conductEntity);
		if (conductEntity != null) {
			List<ConductCompetentAdviserEntity> ccaList = new ArrayList<>();

			for (int i = 0; i < request.conductCompetentAdviser.size(); i++) {

				// ConductCompetentAdviserEntity ccaEntity = new ConductCompetentAdviserEntity();
				ConductCompetentAdviserEntity ccaEntity= conductCompetentMapper.dtoToEntity(request.conductCompetentAdviser.get(i));

				// To edit and save
				if (request.conductCompetentAdviser.get(i).getId() != null) {
					ccaEntity.setId(request.conductCompetentAdviser.get(i).getId());
				}
				ccaEntity.setConductId(conductEntity.getId());
				// ccaEntity.setAdvisorId(request.conductCompetentAdviser.get(i).getAdvisorId());
				// ccaEntity.setRole(request.conductCompetentAdviser.get(i).getRole());
				// ccaEntity.setValue(request.conductCompetentAdviser.get(i).getValue());

				ccaList.add(ccaEntity);

			}

			ccaList = conductCompetentAdvisorRepository.saveAll(ccaList);
			if (ccaList != null) {
				updateProgress(request.getAdvisorId(), 32);
				response.setStatus("SUCCESS");
				response.setMessage("Saved Successfully");
			} else {
				response.setStatus("FAILED");
				response.setMessage("Unable to save. Please try later");
			}

		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addDirectorships(DirectorshipsReq request) {
		CommonResponse response = new CommonResponse();
		List<DirectorshipsEntity> list = new ArrayList<>();
		String advisorId = request.directorshipsList.get(0).getAdvisorId();

		for (int i = 0; i < request.directorshipsList.size(); i++) {
			// DirectorshipsEntity entity = new DirectorshipsEntity();
			DirectorshipsEntity entity = directorshipsMapper.dtoToEntity(request.directorshipsList.get(i));
			// To edit and save
			if (request.directorshipsList.get(i).getId() != null) {
				entity.setId(request.directorshipsList.get(i).getId());
			}
			// entity.setAdvisorId(request.directorshipsList.get(i).getAdvisorId());
			// entity.setFirmName(request.directorshipsList.get(i).getFirmName());
			// entity.setNatureOfBusiness(request.directorshipsList.get(i).getNatureOfBusiness());
			// entity.setRoleInBusiness(request.directorshipsList.get(i).getRoleInBusiness());
			// entity.setDateFrom(request.directorshipsList.get(i).getDateFrom());
			// entity.setDateTo(request.directorshipsList.get(i).getDateTo());
			// entity.setShareholder(request.directorshipsList.get(i).getShareholder());
			// entity.setBusinessRelationship(request.directorshipsList.get(i).getBusinessRelationship());
			entity.setComplianceComments(request.getComplianceComments());

			list.add(entity);
		}

		list = directorshipsRepository.saveAll(list);
		if (list != null) {
			updateProgress(advisorId, 40);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addEmploymentHistory(EmploymentHistroryReq request) {
		CommonResponse response = new CommonResponse();
		// EmploymentHistroryEntity entity = new EmploymentHistroryEntity();
		EmploymentHistroryEntity entity = employmentHistoryMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setCurrentFirm(request.getCurrentFirm());
		// entity.setFirmFacNumber(request.getFirmFacNumber());
		// entity.setPositionHeld(request.getPositionHeld());
		// entity.setEmploymentStatus(request.getEmploymentStatus());
		// entity.setAddress(request.getAddress());
		// entity.setPostcode(request.getPostcode());
		// entity.setPeriodEmploymentFrom(request.getPeriodEmploymentFrom());
		// entity.setPeriodEmploymentTo(request.getPeriodEmploymentTo());
		// entity.setAppointedRepresentative(request.getAppointedRepresentative());
		// entity.setPrincipalName(request.getPrincipalName());
		// entity.setFcaRegulated(request.getFcaRegulated());
		// entity.setPrincipalFcaNumber(request.getPrincipalFcaNumber());
		// entity.setPrincipalsDuringEmployment(request.getPrincipalsDuringEmployment());
		// entity.setReferenceNow(request.getReferenceNow());
		// entity.setReferenceEmail(request.getReferenceEmail());
		// entity.setReferencePhone(request.getReferencePhone());
		// entity.setContactPerson(request.getContactPerson());
		// entity.setCurrentEmployer(request.getCurrentEmployer());
		// entity.setComplianceComments(request.getComplianceComments());

		entity = employmentHistroryRepository.save(entity);
		if (entity != null) {
			List<PreviousFirmEntity> entityList = new ArrayList<>();
			for (int i = 0; i < request.previousFirm.size(); i++) {
				// PreviousFirmEntity preEntity = new PreviousFirmEntity();
				PreviousFirmReq previousFirmReq = request.previousFirm.get(i);
				PreviousFirmEntity preEntity = previousFirmMapper.dtoToEntity(previousFirmReq);
				// To edit and save
				if (request.previousFirm.get(i).getId() != null) {
					preEntity.setId(request.previousFirm.get(i).getId());
				}
				// preEntity.setAdvisorId(request.previousFirm.get(i).getAdvisorId());
				// preEntity.setEmpHistoryId(entity.getId());
				// preEntity.setFirmName(request.previousFirm.get(i).getFirmName());
				// preEntity.setFirmFcaNumber(request.previousFirm.get(i).getFirmFcaNumber());
				// preEntity.setFcaRegulated(request.previousFirm.get(i).getFcaRegulated());
				// preEntity.setReferenceNow(request.previousFirm.get(i).getFcaRegulated());
				// preEntity.setPositionHeld(request.previousFirm.get(i).getPositionHeld());
				// preEntity.setEmploymentStatus(request.previousFirm.get(i).getEmploymentStatus());
				// preEntity.setAddress(request.previousFirm.get(i).getAddress());
				// preEntity.setPostcode(request.previousFirm.get(i).getPostcode());
				// preEntity.setPeriodOfEmploymentFrom(request.previousFirm.get(i).getPeriodOfEmploymentFrom());
				// preEntity.setPeriodOfEmploymentTo(request.previousFirm.get(i).getPeriodOfEmploymentTo());
				// preEntity.setEmploymentPrincipal(request.previousFirm.get(i).getEmploymentPrincipal());
				// preEntity.setReasonForLeaving(request.previousFirm.get(i).getReasonForLeaving());
				// preEntity.setProvideDetails(request.previousFirm.get(i).getProvideDetails());
				// preEntity.setContactFirm(request.previousFirm.get(i).getContactFirm());
				// preEntity.setReferenceEmail(request.previousFirm.get(i).getReferenceEmail());
				// preEntity.setReferencePhone(request.previousFirm.get(i).getReferencePhone());
				// preEntity.setGapsEmploymentHistory(request.previousFirm.get(i).getGapsEmploymentHistory());
				// preEntity.setContactPerson(request.previousFirm.get(i).getContactPerson());
				entityList.add(preEntity);
			}

			entityList = previousFirmRepository.saveAll(entityList);
			if (entityList != null) {
				updateProgress(request.getAdvisorId(), 45);
				response.setStatus("SUCCESS");
				response.setMessage("Saved Successfully");
			} else {
				response.setStatus("FAILED");
				response.setMessage("Unable to save. Please try later");
			}

		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addQualifications(QualificationsReq request) {
		CommonResponse response = new CommonResponse();
		// QualificationsEntity entity = new QualificationsEntity();
		QualificationsEntity entity = qualificationMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setCemap(request.getCemap());
		// entity.setCemapDateAttained(request.getCemapDateAttained());
		// entity.setMaq(request.getMaq());
		// entity.setMaqDateAttained(request.getMaqDateAttained());
		// entity.setCemapBridge(request.getCemapBridge());
		// entity.setCemapBridgeDateAttained(request.getCemapBridgeDateAttained());
		// entity.setFpcCefa(request.getFpcCefa());
		// entity.setFpcCefaDateAttained(request.getFpcCefaDateAttained());
		// entity.setCflCf6(request.getCflCf6());
		// entity.setCflCf6DateAttained(request.getCflCf6DateAttained());
		// entity.setOtherRow1Col1(request.getOtherRow1Col1());
		// entity.setOtherRow1Col2(request.getOtherRow1Col2());
		// entity.setOtherRow1Col3(request.getOtherRow1Col3());
		// entity.setOtherRow2Col1(request.getOtherRow2Col1());
		// entity.setOtherRow2Col2(request.getOtherRow2Col2());
		// entity.setOtherRow2Col3(request.getOtherRow2Col3());
		// entity.setOtherRow3Col1(request.getOtherRow3Col1());
		// entity.setOtherRow3Col2(request.getOtherRow3Col2());
		// entity.setOtherRow3Col3(request.getOtherRow3Col3());
		// entity.setEduQual(request.getEduQual());
		// entity.setEduQualDateAttained(request.getEduQualDateAttained());
		// entity.setComplianceComments(request.getComplianceComments());

		entity = qualificationsRepository.save(entity);
		if (entity != null) {
			updateProgress(request.getAdvisorId(), 52);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addSalesInfo(SalesInfoReq request) {
		CommonResponse response = new CommonResponse();
		// SalesInfoEntity entity = new SalesInfoEntity();
		SalesInfoEntity entity = salesInfoMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setMortgageAdvisor(request.getMortgageAdvisor());
		// entity.setResidentialMortgages12(request.getResidentialMortgages12());
		// entity.setResidentialMortgages24(request.getResidentialMortgages24());
		// entity.setBuyToLet12(request.getBuyToLet12());
		// entity.setBuyToLet24(request.getBuyToLet24());
		// entity.setEquityRelease12(request.getEquityRelease12());
		// entity.setEquityRelease24(request.getEquityRelease24());
		// entity.setCommercialBusiness12(request.getCommercialBusiness12());
		// entity.setCommercialBusiness24(request.getCommercialBusiness24());
		// entity.setBridging12(request.getBridging12());
		// entity.setBridging24(request.getBridging24());
		// entity.setSecondCharge12(request.getSecondCharge12());
		// entity.setSecondCharge24(request.getSecondCharge24());
		// entity.setPrivateMedicalInsurance12(request.getPrivateMedicalInsurance12());
		// entity.setPrivateMedicalInsurance24(request.getPrivateMedicalInsurance24());
		// entity.setMortgageProtection12(request.getMortgageProtection12());
		// entity.setMortgageProtection24(request.getMortgageProtection24());
		// entity.setIncomeProtection12(request.getIncomeProtection12());
		// entity.setIncomeProtection24(request.getIncomeProtection24());
		// entity.setBusinessProtection12(request.getBusinessProtection12());
		// entity.setBusinessProtection24(request.getBusinessProtection24());
		// entity.setHomeInsurance12(request.getHomeInsurance12());
		// entity.setHomeInsurance24(request.getHomeInsurance24());
		// entity.setPaymentProtectionInsurance12(request.getPaymentProtectionInsurance12());
		// entity.setPaymentProtectionInsurance24(request.getPaymentProtectionInsurance24());
		// entity.setTotalTurnover12(request.getTotalTurnover12());
		// entity.setTotalTurnover24(request.getTotalTurnover24());
		// entity.setPersistency12(request.getPersistency12());
		// entity.setPersistency24(request.getPersistency24());
		// entity.setComplianceComments(request.getComplianceComments());

		entity = salesInfoRepository.save(entity);

		if (entity != null) {
			updateProgress(request.getAdvisorId(), 60);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addFinancialInfo(FinancialInfoReq request) {
		CommonResponse response = new CommonResponse();
		// FinancialInfoEntity entity = new FinancialInfoEntity();
		FinancialInfoEntity entity = financialInfoMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setPrincipleResidence(request.getPrincipleResidence());
		// entity.setOtherProperties(request.getOtherProperties());
		// entity.setBankAccounts(request.getBankAccounts());
		// entity.setSavings(request.getSavings());
		// entity.setInvestments(request.getInvestments());
		// entity.setTotalAssets(request.getTotalAssets());
		// entity.setMortgage(request.getMortgage());
		// entity.setOtherMortgages(request.getOtherMortgages());
		// entity.setLoans(request.getLoans());
		// entity.setHirePurchase(request.getHirePurchase());
		// entity.setPaymentArrangements(request.getPaymentArrangements());
		// entity.setIndustryDebt(request.getIndustryDebt());
		// entity.setTotalLiabilities(request.getTotalLiabilities());
		// entity.setFullName(request.getFullName());
		// entity.setEmailId(request.getEmailId());
		// entity.setPhoneNo(request.getPhoneNo());
		// entity.setMortgageInPlace(request.getMortgageInPlace());
		// entity.setProtection(request.getProtection());
		// entity.setPropertyValue(request.getPropertyValue());
		// entity.setOutstandingValue(request.getOutstandingValue());
		// entity.setReMortgageDate(request.getReMortgageDate());
		// entity.setMortgageLender(request.getMortgageLender());
		// entity.setRateOfInterest(request.getRateOfInterest());
		// entity.setOutstandingTerm(request.getOutstandingTerm());
		// entity.setMonthlyPayment(request.getMonthlyPayment());
		// entity.setHaveAWill(request.getHaveAwill());
		// entity.setLifeCoverAmount(request.getLifeCoverAmount());
		// entity.setLifeCoverTerm(request.getLifeCoverTerm());
		// entity.setCriticalIllnessAmount(request.getCriticalIllnessAmount());
		// entity.setCriticalIllnessTerm(request.getCriticalIllnessTerm());
		// entity.setIncomeProtectionAmount(request.getIncomeProtectionAmount());
		// entity.setIncomeProtectionTerm(request.getIncomeProtectionTerm());
		// entity.setRelevantLifeAmount(request.getRelevantLifeAmount());
		// entity.setRelevantLifeTerm(request.getRelevantLifeTerm());
		// entity.setHealthInsuranceAmount(request.getHealthInsuranceAmount());
		// entity.setHealthInsuranceTerm(request.getHealthInsuranceTerm());
		// entity.setComplianceComments(request.getComplianceComments());
		entity = financialInfoRepository.save(entity);

		if (entity != null) {
			List<FinancialPropertyEntity> list = new ArrayList<>();
			if (request.financialProperty != null) {
				for (int i = 0; i < request.financialProperty.size(); i++) {
					// FinancialPropertyEntity proEntity = new FinancialPropertyEntity();
					FinancialPropertyReq financialPropertyReq = request.financialProperty.get(i);
					FinancialPropertyEntity proEntity = financialProperty.dtoToEntity(financialPropertyReq);
					// To edit and save
					if (request.financialProperty.get(i).getId() != null) {
						proEntity.setId(request.financialProperty.get(i).getId());
					}
					// proEntity.setAdvisorId(request.financialProperty.get(i).getAdvisorId());
					proEntity.setFinancialId(entity.getId());
					// proEntity.setPropertyName(request.financialProperty.get(i).getPropertyName());
					// proEntity.setPropertyType(request.financialProperty.get(i).getPropertyType());
					// proEntity.setPostcode(request.financialProperty.get(i).getPostcode());
					// proEntity.setValue(request.financialProperty.get(i).getValue());
					// proEntity.setMortgage(request.financialProperty.get(i).getMortgage());

					list.add(proEntity);

				}
			}

			list = financialPropertyRepository.saveAll(list);
			if (list != null) {
				updateProgress(request.getAdvisorId(), 68);
				response.setStatus("SUCCESS");
				response.setMessage("Saved Successfully");
			} else {
				response.setStatus("FAILED");
				response.setMessage("Unable to save. Please try later");
			}

		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public CommonResponse addPersonalDetails(PersonalDetailsReq request) {
		CommonResponse response = new CommonResponse();
		// PersonalDetailsEntity entity = new PersonalDetailsEntity();
		PersonalDetailsEntity entity = personalDetailsMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setName(request.getName());
		// entity.setJobTitle(request.getJobTitle());
		// entity.setStartDate(request.getStartDate());
		// entity.setDateOfBirth(request.getDateOfBirth());
		// entity.setHomeAddress(request.getHomeAddress());
		// entity.setHomeTelephone(request.getHomeTelephone());
		// entity.setMobile(request.getMobile());
		// entity.setEmailAddress(request.getEmailAddress());
		// entity.setBankName(request.getBankName());
		// entity.setBankAddress(request.getBankAddress());
		// entity.setSortCode(request.getSortCode());
		// entity.setAccountNumber(request.getAccountNumber());
		// entity.setNiNumber(request.getNiNumber());
		// entity.setKinName(request.getKinName());
		// entity.setRelationship(request.getRelationship());
		// entity.setKinAddress(request.getKinAddress());
		// entity.setKinTelephone(request.getKinTelephone());
		// entity.setKinMobile(request.getKinMobile());
		// entity.setKinNiNumber(request.getKinNiNumber());
		// entity.setComplianceComments(request.getComplianceComments());

		entity = personalDetailsRepository.save(entity);

		if (entity != null) {
			updateProgress(request.getAdvisorId(), 76);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addMedicalDetails(MedicalDetailsReq request) {
		CommonResponse response = new CommonResponse();
		// MedicalDetailsEntity entity = new MedicalDetailsEntity();
		MedicalDetailsEntity entity = medicalDetailsMapper.dtoToEntity(request);

		// To edit and save
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setMedicalName(request.getMedicalName());
		// entity.setMedicalAddress(request.getMedicalAddress());
		// entity.setMedicalPhone(request.getMedicalPhone());
		// entity.setMedicalDateOfBirth(request.getMedicalDateOfBirth());
		// entity.setAbsenceFromWorkDays(request.getAbsenceFromWorkDays());
		// entity.setAbsenceFromWorkPeriods(request.getAbsenceFromWorkPeriods());
		// entity.setWearGlasses(request.getWearGlasses());
		// entity.setAnyMedication(request.getAnyMedication());
		// entity.setPhysicalMentalCondition(request.getPhysicalMentalCondition());
		// entity.setSufferredInjury(request.getSufferredInjury());
		// entity.setDisability(request.getDisability());
		// entity.setDisabilityFurtherDetails(request.getDisabilityFurtherDetails());
		// entity.setInfoSignature(request.getInfoSignature());
		// entity.setInfoDate(request.getInfoDate());
		// entity.setComplianceComments(request.getComplianceComments());

		entity = medicalDetailsRepository.save(entity);

		if (entity != null) {
			updateProgress(request.getAdvisorId(), 84);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public CommonResponse addDeclaration(DeclarationReq request) {
		CommonResponse response = new CommonResponse();
		// DeclarationEntity entity = new DeclarationEntity();
		DeclarationEntity entity = declarationMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setPost(request.getPost());
		// entity.setPhone(request.getPhone());
		// entity.setSms(request.getSms());
		// entity.setEmail(request.getEmail());
		// entity.setSignature(request.getSignature());
		// entity.setPrintName(request.getPrintName());
		// entity.setPosition(request.getPosition());
		// entity.setDate(request.getDate());
		// entity.setAdditionalNotes(request.getAdditionalNotes());
		// entity.setSignerName(request.getSignerName());
		// entity.setIpAddress(request.getIpAddress());

		entity = declarationRepository.save(entity);
		if (entity != null) {
			updateProgress(request.getAdvisorId(), 100);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public CommonResponse addDocuments(DocumentsReq request) {
		CommonResponse response = new CommonResponse();
		// DocumentsEntity entity = new DocumentsEntity();
		DocumentsEntity entity = documentsMapper.dtoToEntity(request);
		// To edit and save
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setId(request.getId());
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setIdProof(request.getIdProof());
		// entity.setAddressProof(request.getAddressProof());
		// entity.setEducationalQualifications(request.getEducationalQualifications());
		// entity.setProfessionalCertificate(request.getProfessionalCertificate());
		// entity.setBankStmt1(request.getBankStmt1());
		// entity.setBankStmt2(request.getBankStmt2());
		// entity.setBankStmt3(request.getBankStmt3());
		// entity.setBankStmt4(request.getBankStmt4());
		// entity.setBankStmt5(request.getBankStmt5());
		// entity.setBankStmt6(request.getBankStmt6());
		// entity.setTaxReturn(request.getTaxReturn());
		// entity.setTaxReturn2(request.getTaxReturn2());
		// entity.setTaxReturn3(request.getTaxReturn3());
		// entity.setCreditReport(request.getCreditReport());
		// entity.setAdditionalDocument1(request.getAdditionalDocument1());
		// entity.setAdditionalDocument2(request.getAdditionalDocument2());
		// entity.setAdditionalDocument3(request.getAdditionalDocument3());
		// entity.setAdditionalDocumentHeading1(request.getAdditionalDocumentHeading1());
		// entity.setAdditionalDocumentHeading2(request.getAdditionalDocumentHeading2());
		// entity.setAdditionalDocumentHeading3(request.getAdditionalDocumentHeading3());

		// entity.setIdProofUrl(request.getIdProofUrl());
		// entity.setAddressProofUrl(request.getAddressProofUrl());
		// entity.setEducationalQualificationsUrl(request.getEducationalQualificationsUrl());
		// entity.setProfessionalCertificateUrl(request.getProfessionalCertificateUrl());
		// entity.setBankStmt1Url(request.getBankStmt1Url());
		// entity.setBankStmt2Url(request.getBankStmt2Url());
		// entity.setBankStmt3Url(request.getBankStmt3Url());
		// entity.setBankStmt4Url(request.getBankStmt4Url());
		// entity.setBankStmt5Url(request.getBankStmt5Url());
		// entity.setBankStmt6Url(request.getBankStmt6Url());
		// entity.setTaxReturnUrl(request.getTaxReturnUrl());
		// entity.setTaxReturn2Url(request.getTaxReturn2Url());
		// entity.setTaxReturn3Url(request.getTaxReturn3Url());
		// entity.setCreditReportUrl(request.getCreditReportUrl());
		// entity.setAdditionalDocument1Url(request.getAdditionalDocument1Url());
		// entity.setAdditionalDocument2Url(request.getAdditionalDocument2Url());
		// entity.setAdditionalDocument3Url(request.getAdditionalDocument3Url());

		// entity.setIdProofStatus(request.getIdProofStatus());
		// entity.setAddressProofStatus(request.getAddressProofStatus());
		// entity.setEducationalQualificationsStatus(request.getEducationalQualificationsStatus());
		// entity.setProfessionalCertificateStatus(request.getProfessionalCertificateStatus());
		// entity.setBankStmt1Status(request.getBankStmt1Status());
		// entity.setBankStmt2Status(request.getBankStmt2Status());
		// entity.setBankStmt3Status(request.getBankStmt3Status());
		// entity.setBankStmt4Status(request.getBankStmt4Status());
		// entity.setBankStmt5Status(request.getBankStmt5Status());
		// entity.setBankStmt6Status(request.getBankStmt6Status());
		// entity.setTaxReturnStatus(request.getTaxReturnStatus());
		// entity.setTaxReturn2Status(request.getTaxReturn2Status());
		// entity.setTaxReturn3Status(request.getTaxReturn3Status());
		// entity.setCreditReportStatus(request.getCreditReportStatus());
		// entity.setAdditionalDocument1Status(request.getAdditionalDocument1Status());
		// entity.setAdditionalDocument2Status(request.getAdditionalDocument2Status());
		// entity.setAdditionalDocument3Status(request.getAdditionalDocument3Status());

		// entity.setIdProofComments(request.getIdProofComments());
		// entity.setAddressProofComments(request.getAddressProofComments());
		// entity.setEducationalQualificationsComments(request.getEducationalQualificationsComments());
		// entity.setProfessionalCertificateComments(request.getProfessionalCertificateComments());
		// entity.setBankStmt1Comments(request.getBankStmt1Comments());
		// entity.setBankStmt2Comments(request.getBankStmt2Comments());
		// entity.setBankStmt3Comments(request.getBankStmt3Comments());
		// entity.setBankStmt4Comments(request.getBankStmt4Comments());
		// entity.setBankStmt5Comments(request.getBankStmt5Comments());
		// entity.setBankStmt6Comments(request.getBankStmt6Comments());
		// entity.setTaxReturnComments(request.getTaxReturnComments());
		// entity.setTaxReturn2Comments(request.getTaxReturn2Comments());
		// entity.setTaxReturn3Comments(request.getTaxReturn3Comments());
		// entity.setCreditReportComments(request.getCreditReportComments());
		// entity.setAdditionalDocument1Comments(request.getAdditionalDocument1Comments());
		// entity.setAdditionalDocument2Comments(request.getAdditionalDocument2Comments());
		// entity.setAdditionalDocument3Comments(request.getAdditionalDocument3Comments());

		entity.setApprovedCount(request.getApprovedCount());

		entity = documentsRepository.save(entity);

		if (entity != null) {
			updateProgress(request.getAdvisorId(), 92);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public PersonalInformationRes getPersonalInformation(String id) {
		System.out.println(id);
		PersonalInformationRes response = personalInformationRepository.getPersonalInformationById(id);
		return response;
	}

	@Override
	public int getApprovalCount(String id) {
		int count = documentsRepository.getApprovalCount(id);
		return count;
	}

	@Override
	public AddressHistoryRes getAddressHistory(String advisorId) {
		CurrentAddressEntity entity = currentAddressRepository.findByAdvisorId(advisorId);
		// AddressHistoryRes response = new AddressHistoryRes();
		AddressHistoryRes response = currentAdressMapper.entityToDto(entity);
		if (entity != null) {
			// response.setStatus("SUCCESS");
			// response.setId(entity.getId());
			// response.setAdvisorId(entity.getAdvisorId());
			// response.setCurrAddress(entity.getCurrAddress());
			// response.setPostCode(entity.getPostCode());
			// response.setResidentialStatus(entity.getResidentialStatus());
			// response.setStayStartDate(entity.getStayStartDate());
			// response.setComplianceComments(entity.getComplianceComments());
			// response.setManualEnter(entity.getManualEnter());

			List<PreviousAddressEntity> list = previousAddressRepository.findByAdvisorId(advisorId);
			List<AddressHistoryPreviousRes> prevAddrList = new ArrayList<>();
			if (list != null) {
				for (int i = 0; i < list.size(); i++) {
					// AddressHistoryPreviousRes res = new AddressHistoryPreviousRes();
					PreviousAddressEntity addressEntity = list.get(i);

					AddressHistoryPreviousRes res = addressHistoryPreviousMapper.entityToDto(addressEntity);
					// res.setId(list.get(i).getId());
					// res.setAdvisorId(list.get(i).getAdvisorId());
					// res.setCurrAddress(list.get(i).getCurrAddress());
					// res.setPostCode(list.get(i).getPostCode());
					// res.setResidentialStatus(list.get(i).getResidentialStatus());
					// res.setStayStartDate(list.get(i).getStayStartDate());
					// res.setStayEndDate(list.get(i).getStayEndDate());
					// res.setManualEnter(list.get(i).getManualEnter());
					prevAddrList.add(res);
				}
				response.setPreviousResidentialAddresses(prevAddrList);
			}

		} else {
			response.setStatus("FAILED");
		}

		return response;
	}

	@Override
	public AuthorizationRes getAuthorization(String advisorId) {
		// AuthorizationRes response = new AuthorizationRes();
		AuthorisationEntity entity = authorisationRepository.findByAdvisorId(advisorId);
		AuthorizationRes response = authorisationMapper.entityToDto(entity);
		if (entity != null) {
			// response.setStatus("SUCCESS");
			// response.setId(entity.getId());
			// response.setIsAdvisor(entity.getIsAdvisor());
			// response.setAdvisorId(entity.getAdvisorId());
			// response.setRole(entity.getRole());
			// response.setOverseasBusiness(entity.getOverseasBusiness());
			// response.setOverseasClient(entity.getOverseasClient());
			// response.setComplianceComments(entity.getComplianceComments());

			List<AuthBusinessRoleEntity> list = authBusinessRoleRepository.findByAdvisorIdAndAuthorisationId(advisorId,
					entity.getId());
			List<AuthorisationRolesRes> rolesList = new ArrayList<>();
			for (int i = 0; i < list.size(); i++) {
				// AuthorisationRolesRes res = new AuthorisationRolesRes();
				AuthBusinessRoleEntity roleEntity = list.get(i);
				AuthorisationRolesRes res = authBusinessRoleMapper.entityToDto(roleEntity);

				// res.setId(list.get(i).getId());
				// res.setAdvisorId(list.get(i).getAdvisorId());
				// res.setAuthorisationId(list.get(i).getAuthorisationId());
				// res.setRole(list.get(i).getRole());
				// res.setValue(list.get(i).getValue());

				rolesList.add(res);
			}

			response.setAuthorisationRoles(rolesList);
		} else {
			response.setStatus("FAILED");
		}

		return response;
	}

	@Override
	public ConductRes getConduct(String advisorId) {
		// ConductRes response = new ConductRes();
		ConductEntity entity = conductRepository.findByAdvisorId(advisorId);
		ConductRes response = conductMapper.entityToDto(entity);

		if (entity != null) {
			// response.setStatus("SUCCESS");
			// response.setId(entity.getId());
			// response.setAdvisorId(entity.getAdvisorId());
			// response.setTraineeAdvisers(entity.getTraineeAdvisers());
			// response.setTraineeAdvisersFrom(entity.getTraineeAdvisersFrom());
			// response.setTraineeAdvisersTo(entity.getTraineeAdvisersTo());
			// response.setSupervisingTraineeAdvisers(entity.getSupervisingTraineeAdvisers());
			// response.setCpdActivity(entity.getCpdActivity());
			// response.setCriminalConvictions(entity.getCriminalConvictions());
			// response.setBankruptcyProceedings(entity.getBankruptcyProceedings());
			// response.setPanelRemoval(entity.getPanelRemoval());
			// response.setSaleOfArch(entity.getSaleOfArch());
			// response.setFcaWarning(entity.getFcaWarning());
			// response.setRegulatedBusiness(entity.getRegulatedBusiness());
			// response.setRegulatedActivity(entity.getRegulatedActivity());
			// response.setFitnessAndPropriety(entity.getFitnessAndPropriety());
			// response.setBusinessFirmIndividual(entity.getBusinessFirmIndividual());
			// response.setFirmOrIndividual(entity.getFirmOrIndividual());
			// response.setFinancialServicesIndustry(entity.getFinancialServicesIndustry());
			// response.setMonthlyExpenses(entity.getMonthlyExpenses());
			// response.setTotalAssets(entity.getTotalAssets());
			// response.setPropertyRepossessed(entity.getPropertyRepossessed());
			// response.setCountyCourtJudgement(entity.getCountyCourtJudgement());
			// response.setBankruptcyOrder(entity.getBankruptcyOrder());
			// response.setPaymentArrangement(entity.getPaymentArrangement());
			// response.setAdditionalInformation(entity.getAdditionalInformation());
			// response.setOverdrafts(entity.getOverdrafts());
			// response.setCriminalOffence(entity.getCriminalOffence());

			// response.setCriminalConvictionsDesc(entity.getCriminalConvictionsDesc());
			// response.setBankruptcyProceedingsDesc(entity.getBankruptcyProceedingsDesc());
			// response.setPanelRemovalDesc(entity.getPanelRemovalDesc());
			// response.setSaleOfArchDesc(entity.getSaleOfArchDesc());
			// response.setFcaWarningDesc(entity.getFcaWarningDesc());
			// response.setRegulatedBusinessDesc(entity.getRegulatedBusinessDesc());
			// response.setRegulatedActivityDesc(entity.getRegulatedActivityDesc());
			// response.setFitnessAndProprietyDesc(entity.getFitnessAndProprietyDesc());
			// response.setBusinessFirmIndividualDesc(entity.getBusinessFirmIndividualDesc());
			// response.setFirmOrIndividualDesc(entity.getFirmOrIndividualDesc());
			// response.setMonthlyExpensesDesc(entity.getMonthlyExpensesDesc());
			// response.setTotalAssetsDesc(entity.getTotalAssetsDesc());
			// response.setPropertyRepossessedDesc(entity.getPropertyRepossessedDesc());
			// response.setCountyCourtJudgementDesc(entity.getCountyCourtJudgementDesc());
			// response.setBankruptcyOrderDesc(entity.getBankruptcyOrderDesc());
			// response.setPaymentArrangementDesc(entity.getPaymentArrangementDesc());
			// response.setAdditionalInformationDesc(entity.getAdditionalInformationDesc());
			// response.setOverdraftsDesc(entity.getOverdraftsDesc());
			// response.setCriminalOffenceDesc(entity.getCriminalOffenceDesc());
			// response.setComplianceComments(entity.getComplianceComments());

			List<ConductCompetentAdviserEntity> list = conductCompetentAdvisorRepository
					.findByConductIdAndAdvisorId(entity.getId(), advisorId);
			List<ConductCompetentRes> comList = new ArrayList<>();
			if (comList != null) {
				for (int i = 0; i < list.size(); i++) {
					// ConductCompetentRes res = new ConductCompetentRes();
					ConductCompetentAdviserEntity conductCompetentAdviEnity = list.get(i);
					ConductCompetentRes res = conductCompetentMapper.entityToDto(conductCompetentAdviEnity);

					// res.setId(list.get(i).getId());
					// res.setAdvisorId(list.get(i).getAdvisorId());
					// res.setConductId(list.get(i).getConductId());
					// res.setRole(list.get(i).getRole());
					// res.setValue(list.get(i).getValue());

					comList.add(res);
				}

				response.setConductCompetentRes(comList);
			} else {
				response.setStatus("FAILED");
			}

		} else {
			response.setStatus("FAILED");
		}

		return response;
	}

	@Override
	public List<DirectorshipsRes> getDirectorships(String advisorId) {
		List<DirectorshipsEntity> list = directorshipsRepository.findByAdvisorId(advisorId);
		List<DirectorshipsRes> response = new ArrayList<>();
		if (list != null) {
			for (int i = 0; i < list.size(); i++) {
				DirectorshipsEntity directorshipsEntity = list.get(i);
				// DirectorshipsRes res = new DirectorshipsRes();
				DirectorshipsRes res = directorshipsMapper.entityToDto(directorshipsEntity);
				// res.setId(list.get(i).getId());
				// res.setAdvisorId(list.get(i).getAdvisorId());
				// res.setFirmName(list.get(i).getFirmName());
				// res.setNatureOfBusiness(list.get(i).getNatureOfBusiness());
				// res.setRoleInBusiness(list.get(i).getRoleInBusiness());
				// res.setDateFrom(list.get(i).getDateFrom());
				// res.setDateTo(list.get(i).getDateTo());
				// res.setShareholder(list.get(i).getShareholder());
				// res.setBusinessRelationship(list.get(i).getBusinessRelationship());
				// res.setComplianceComments(list.get(i).getComplianceComments());
				response.add(res);
			}

		}

		return response;
	}

	@Override
	public EmploymentHistoryRes getEmploymentHistory(String advisorId) {
		EmploymentHistroryEntity entity = employmentHistroryRepository.findByAdvisorId(advisorId);
		// EmploymentHistoryRes response = new EmploymentHistoryRes();
		EmploymentHistoryRes response = employmentHistoryMapper.entityToDto(entity);
		if (entity != null) {
			// response.setStatus("SUCCESS");
			// response.setId(entity.getId());
			// response.setAdvisorId(entity.getAdvisorId());
			// response.setCurrentFirm(entity.getCurrentFirm());
			// response.setFirmFacNumber(entity.getFirmFacNumber());
			// response.setPositionHeld(entity.getPositionHeld());
			// response.setEmploymentStatus(entity.getEmploymentStatus());
			// response.setAddress(entity.getAddress());
			// response.setPostcode(entity.getPostcode());
			// response.setPeriodEmploymentFrom(entity.getPeriodEmploymentFrom());
			// response.setPeriodEmploymentTo(entity.getPeriodEmploymentTo());
			// response.setAppointedRepresentative(entity.getAppointedRepresentative());
			// response.setPrincipalName(entity.getPrincipalName());
			// response.setFcaRegulated(entity.getFcaRegulated());
			// response.setPrincipalFcaNumber(entity.getPrincipalFcaNumber());
			// response.setPrincipalsDuringEmployment(entity.getPrincipalsDuringEmployment());
			// response.setReferenceNow(entity.getReferenceNow());
			// response.setReferenceEmail(entity.getReferenceEmail());
			// response.setReferencePhone(entity.getReferencePhone());
			// response.setContactPerson(entity.getContactPerson());
			// response.setCurrentEmployer(entity.getCurrentEmployer());
			// response.setComplianceComments(entity.getComplianceComments());

			List<PreviousFirmEntity> list = previousFirmRepository.findByAdvisorId(advisorId);
			List<PreviousFirmRes> preRes = new ArrayList<>();
			if (list != null) {
				for (int i = 0; i < list.size(); i++) {
					// PreviousFirmRes res = new PreviousFirmRes();
					PreviousFirmEntity previousFirmEntity = list.get(i);
					PreviousFirmRes res = previousFirmMapper.entityToDto(previousFirmEntity);
					// res.setId(list.get(i).getId());
					// res.setAdvisorId(list.get(i).getAdvisorId());
					// res.setFirmName(list.get(i).getFirmName());
					// res.setFirmFcaNumber(list.get(i).getFirmFcaNumber());
					// res.setFcaRegulated(list.get(i).getFcaRegulated());
					// res.setReferenceNow(list.get(i).getReferenceNow());
					// res.setPositionHeld(list.get(i).getPositionHeld());
					// res.setEmploymentStatus(list.get(i).getEmploymentStatus());
					// res.setAddress(list.get(i).getAddress());
					// res.setPostcode(list.get(i).getPostcode());
					// res.setPeriodOfEmploymentFrom(list.get(i).getPeriodOfEmploymentFrom());
					// res.setPeriodOfEmploymentTo(list.get(i).getPeriodOfEmploymentTo());
					// res.setEmploymentPrincipal(list.get(i).getEmploymentPrincipal());
					// res.setReasonForLeaving(list.get(i).getReasonForLeaving());
					// res.setProvideDetails(list.get(i).getProvideDetails());
					// res.setContactFirm(list.get(i).getContactFirm());
					// res.setReferenceEmail(list.get(i).getReferenceEmail());
					// res.setReferencePhone(list.get(i).getReferencePhone());
					// res.setGapsEmploymentHistory(list.get(i).getGapsEmploymentHistory());
					// res.setContactPerson(list.get(i).getContactPerson());

					preRes.add(res);
				}
				response.setPreviousFirm(preRes);
			}
		} else {
			response.setStatus("FAILED");
		}

		return response;
	}

	@Override
	public QualificationRes getQualification(String advisorId) {
		QualificationsEntity entity = qualificationsRepository.findByAdvisorId(advisorId);
		// QualificationRes response = new QualificationRes();
		QualificationRes response = qualificationMapper.entityToDto(entity);
		if (entity != null) {
			// response.setStatus("SUCCESS");
			// response.setId(entity.getId());
			// response.setAdvisorId(entity.getAdvisorId());
			// response.setCemap(entity.getCemap());
			// response.setCemapDateAttained(entity.getCemapDateAttained());
			// response.setMaq(entity.getMaq());
			// response.setMaqDateAttained(entity.getMaqDateAttained());
			// response.setCemapBridge(entity.getCemapBridge());
			// response.setCemapBridgeDateAttained(entity.getCemapBridgeDateAttained());
			// response.setFpcCefa(entity.getFpcCefa());
			// response.setFpcCefaDateAttained(entity.getFpcCefaDateAttained());
			// response.setCflCf6(entity.getCflCf6());
			// response.setCflCf6DateAttained(entity.getCflCf6DateAttained());
			// response.setOtherRow1Col1(entity.getOtherRow1Col1());
			// response.setOtherRow1Col2(entity.getOtherRow1Col2());
			// response.setOtherRow1Col3(entity.getOtherRow1Col3());
			// response.setOtherRow2Col1(entity.getOtherRow2Col1());
			// response.setOtherRow2Col2(entity.getOtherRow2Col2());
			// response.setOtherRow2Col3(entity.getOtherRow2Col3());
			// response.setOtherRow3Col1(entity.getOtherRow3Col1());
			// response.setOtherRow3Col2(entity.getOtherRow3Col2());
			// response.setOtherRow3Col3(entity.getOtherRow3Col3());
			// response.setEduQual(entity.getEduQual());
			// response.setEduQualDateAttained(entity.getEduQualDateAttained());
			// response.setComplianceComments(entity.getComplianceComments());
		} else {
			response.setStatus("FAILED");
		}
		return response;
	}

	@Override
	public SalesInfoRes getSalesinfo(String advisorId) {
		SalesInfoEntity entity = salesInfoRepository.findByAdvisorId(advisorId);
		// SalesInfoRes response = new SalesInfoRes();
		SalesInfoRes response = salesInfoMapper.entityToDto(entity);
		if (entity != null) {
			// response.setStatus("SUCCESS");
			// response.setId(entity.getId());
			// response.setAdvisorId(entity.getAdvisorId());
			// response.setMortgageAdvisor(entity.getMortgageAdvisor());
			// response.setResidentialMortgages12(entity.getResidentialMortgages12());
			// response.setResidentialMortgages24(entity.getResidentialMortgages24());
			// response.setBuyToLet12(entity.getBuyToLet12());
			// response.setBuyToLet24(entity.getBuyToLet24());
			// response.setEquityRelease12(entity.getEquityRelease12());
			// response.setEquityRelease24(entity.getEquityRelease24());
			// response.setCommercialBusiness12(entity.getCommercialBusiness12());
			// response.setCommercialBusiness24(entity.getCommercialBusiness24());
			// response.setBridging12(entity.getBridging12());
			// response.setBridging24(entity.getBridging24());
			// response.setSecondCharge12(entity.getSecondCharge12());
			// response.setSecondCharge24(entity.getSecondCharge24());
			// response.setPrivateMedicalInsurance12(entity.getPrivateMedicalInsurance12());
			// response.setPrivateMedicalInsurance24(entity.getPrivateMedicalInsurance24());
			// response.setMortgageProtection12(entity.getMortgageProtection12());
			// response.setMortgageProtection24(entity.getMortgageProtection24());
			// response.setIncomeProtection12(entity.getIncomeProtection12());
			// response.setIncomeProtection24(entity.getIncomeProtection24());
			// response.setBusinessProtection12(entity.getBusinessProtection12());
			// response.setBusinessProtection24(entity.getBusinessProtection24());
			// response.setHomeInsurance12(entity.getHomeInsurance12());
			// response.setHomeInsurance24(entity.getHomeInsurance24());
			// response.setPaymentProtectionInsurance12(entity.getPaymentProtectionInsurance12());
			// response.setPaymentProtectionInsurance24(entity.getPaymentProtectionInsurance24());
			// response.setTotalTurnover12(entity.getTotalTurnover12());
			// response.setTotalTurnover24(entity.getTotalTurnover24());
			// response.setPersistency12(entity.getPersistency12());
			// response.setPersistency24(entity.getPersistency24());
			// response.setComplianceComments(entity.getComplianceComments());
		} else {
			response.setStatus("FAILED");
		}

		return response;
	}

	@Override
	public FinancialInfoRes getFinancialinfo(String advisorId) {
		FinancialInfoEntity entity = financialInfoRepository.findByAdvisorId(advisorId);
		// FinancialInfoRes resposne = new FinancialInfoRes();
		FinancialInfoRes resposne = financialInfoMapper.entityToDto(entity);

		if (entity != null) {
			// resposne.setStatus("SUCCESS");
			// resposne.setId(entity.getId());
			// resposne.setAdvisorId(entity.getAdvisorId());
			// resposne.setPrincipleResidence(entity.getPrincipleResidence());
			// resposne.setOtherProperties(entity.getOtherProperties());
			// resposne.setBankAccounts(entity.getBankAccounts());
			// resposne.setSavings(entity.getSavings());
			// resposne.setInvestments(entity.getInvestments());
			// resposne.setTotalAssets(entity.getTotalAssets());
			// resposne.setMortgage(entity.getMortgage());
			// resposne.setOtherMortgages(entity.getOtherMortgages());
			// resposne.setLoans(entity.getLoans());
			// resposne.setHirePurchase(entity.getHirePurchase());
			// resposne.setPaymentArrangements(entity.getPaymentArrangements());
			// resposne.setIndustryDebt(entity.getIndustryDebt());
			// resposne.setTotalLiabilities(entity.getTotalLiabilities());
			// resposne.setFullName(entity.getFullName());
			// resposne.setEmailId(entity.getEmailId());
			// resposne.setPhoneNo(entity.getPhoneNo());
			// resposne.setMortgageInPlace(entity.getMortgageInPlace());
			// resposne.setProtection(entity.getProtection());
			// resposne.setPropertyValue(entity.getPropertyValue());
			// resposne.setOutstandingValue(entity.getOutstandingValue());
			// resposne.setReMortgageDate(entity.getReMortgageDate());
			// resposne.setMortgageLender(entity.getMortgageLender());
			// resposne.setRateOfInterest(entity.getRateOfInterest());
			// resposne.setOutstandingTerm(entity.getOutstandingTerm());
			// resposne.setMonthlyPayment(entity.getMonthlyPayment());
			// resposne.setHaveAwill(entity.getHaveAWill());
			// resposne.setLifeCoverAmount(entity.getLifeCoverAmount());
			// resposne.setLifeCoverTerm(entity.getLifeCoverTerm());
			// resposne.setCriticalIllnessAmount(entity.getCriticalIllnessAmount());
			// resposne.setCriticalIllnessTerm(entity.getCriticalIllnessTerm());
			// resposne.setIncomeProtectionAmount(entity.getIncomeProtectionAmount());
			// resposne.setIncomeProtectionTerm(entity.getIncomeProtectionTerm());
			// resposne.setRelevantLifeAmount(entity.getRelevantLifeAmount());
			// resposne.setRelevantLifeTerm(entity.getRelevantLifeTerm());
			// resposne.setHealthInsuranceAmount(entity.getHealthInsuranceAmount());
			// resposne.setHealthInsuranceTerm(entity.getHealthInsuranceTerm());
			// resposne.setComplianceComments(entity.getComplianceComments());

			List<FinancialPropertyEntity> list = financialPropertyRepository
					.findByFinancialIdAndAdvisorId(entity.getId(), advisorId);
			List<FinancialPropertyRes> propertyList = new ArrayList<>();
			if (list != null) {
				for (int i = 0; i < list.size(); i++) {
					// FinancialPropertyRes res = new FinancialPropertyRes();
					FinancialPropertyEntity FinancialPropertyEntity = list.get(i);
					FinancialPropertyRes res = financialProperty.entityToDto(FinancialPropertyEntity);

					// res.setId(list.get(i).getId());
					// res.setAdvisorId(list.get(i).getAdvisorId());
					// res.setPropertyName(list.get(i).getPropertyName());
					// res.setPropertyType(list.get(i).getPropertyType());
					// res.setPostcode(list.get(i).getPostcode());
					// res.setValue(list.get(i).getValue());
					// res.setMortgage(list.get(i).getMortgage());

					propertyList.add(res);
				}

				resposne.setFinancialProperty(propertyList);
			}

		} else {
			resposne.setStatus("FAILED");
		}

		return resposne;
	}

	@Override
	public PersonalDetailsRes getPersonalDetails(String advisorId) {
		PersonalDetailsEntity entity = personalDetailsRepository.findByAdvisorId(advisorId);
		// PersonalDetailsRes resposne = new PersonalDetailsRes();
		PersonalDetailsRes resposne = personalDetailsMapper.entityToDto(entity);

		if (entity != null) {
			resposne.setStatus("SUCCESS");
			// resposne.setId(entity.getId());
			// resposne.setAdvisorId(entity.getAdvisorId());
			// resposne.setName(entity.getName());
			// resposne.setJobTitle(entity.getJobTitle());
			// resposne.setStartDate(entity.getStartDate());
			// resposne.setDateOfBirth(entity.getDateOfBirth());
			// resposne.setHomeAddress(entity.getHomeAddress());
			// resposne.setHomeTelephone(entity.getHomeTelephone());
			// resposne.setMobile(entity.getMobile());
			// resposne.setEmailAddress(entity.getEmailAddress());
			// resposne.setBankName(entity.getBankName());
			// resposne.setBankAddress(entity.getBankAddress());
			// resposne.setSortCode(entity.getSortCode());
			// resposne.setAccountNumber(entity.getAccountNumber());
			// resposne.setNiNumber(entity.getNiNumber());
			// resposne.setKinName(entity.getKinName());
			// resposne.setRelationship(entity.getRelationship());
			// resposne.setKinAddress(entity.getKinAddress());
			// resposne.setKinTelephone(entity.getKinTelephone());
			// resposne.setKinMobile(entity.getKinMobile());
			// resposne.setKinNiNumber(entity.getKinNiNumber());
			// resposne.setComplianceComments(entity.getComplianceComments());
		} else {
			resposne.setStatus("FAILED");
		}
		return resposne;
	}

	@Override
	public MedicalDetailsRes getMedicalDetails(String advisorId) {
		MedicalDetailsEntity entity = medicalDetailsRepository.findByAdvisorId(advisorId);
		// MedicalDetailsRes resposne = new MedicalDetailsRes();
		MedicalDetailsRes resposne = medicalDetailsMapper.entityToDto(entity);

		if (entity != null) {
			resposne.setStatus("SUCCESS");
			// resposne.setId(entity.getId());
			// resposne.setAdvisorId(entity.getAdvisorId());
			// resposne.setMedicalName(entity.getMedicalName());
			// resposne.setMedicalAddress(entity.getMedicalAddress());
			// resposne.setMedicalPhone(entity.getMedicalPhone());
			// resposne.setMedicalDateOfBirth(entity.getMedicalDateOfBirth());
			// resposne.setAbsenceFromWorkDays(entity.getAbsenceFromWorkDays());
			// resposne.setAbsenceFromWorkPeriods(entity.getAbsenceFromWorkPeriods());
			// resposne.setWearGlasses(entity.getWearGlasses());
			// resposne.setAnyMedication(entity.getAnyMedication());
			// resposne.setPhysicalMentalCondition(entity.getPhysicalMentalCondition());
			// resposne.setSufferredInjury(entity.getSufferredInjury());
			// resposne.setDisability(entity.getDisability());
			// resposne.setDisabilityFurtherDetails(entity.getDisabilityFurtherDetails());
			// resposne.setInfoSignature(entity.getInfoSignature());
			// resposne.setInfoDate(entity.getInfoDate());
			// resposne.setComplianceComments(entity.getComplianceComments());

		} else {
			resposne.setStatus("FAILED");
		}

		return resposne;
	}

	@Override
	public DeclarationRes getDeclaration(String advisorId) {
		DeclarationEntity entity = declarationRepository.findByAdvisorId(advisorId);
		// DeclarationRes response = new DeclarationRes();
		DeclarationRes response = declarationMapper.entityToDto(entity);
		if (entity != null) {
			// response.setStatus("SUCCESS");
			// response.setId(entity.getId());
			// response.setAdvisorId(entity.getAdvisorId());
			// response.setPost(entity.getPost());
			// response.setPhone(entity.getPhone());
			// response.setSms(entity.getSms());
			// response.setEmail(entity.getEmail());
			// response.setSignature(entity.getSignature());
			// response.setPrintName(entity.getPrintName());
			// response.setPosition(entity.getPosition());
			// response.setDate(entity.getDate());
			// response.setAdditionalNotes(entity.getAdditionalNotes());
			// response.setSignerName(entity.getSignerName());
			// response.setIpAddress(entity.getIpAddress());
		} else {
			response.setStatus("FAILED");
		}

		return response;
	}

	@Override
	public DocumentsRes getDocuments(String advisorId) {
		DocumentsEntity entity = documentsRepository.findByAdvisorId(advisorId);
		// DocumentsRes response = new DocumentsRes();
			DocumentsRes response = documentsMapper.entityToDto(entity);
		if (entity != null) {
			// response.setStatus("SUCCESS");
			// response.setId(entity.getId());
			// response.setAdvisorId(entity.getAdvisorId());
			// response.setIdProof(entity.getIdProof());
			// response.setAddressProof(entity.getAddressProof());
			// response.setEducationalQualifications(entity.getEducationalQualifications());
			// response.setProfessionalCertificate(entity.getProfessionalCertificate());
			// response.setBankStmt1(entity.getBankStmt1());
			// response.setBankStmt2(entity.getBankStmt2());
			// response.setBankStmt3(entity.getBankStmt3());
			// response.setBankStmt4(entity.getBankStmt4());
			// response.setBankStmt5(entity.getBankStmt5());
			// response.setBankStmt6(entity.getBankStmt6());
			// response.setTaxReturn(entity.getTaxReturn());
			// response.setTaxReturn2(entity.getTaxReturn2());
			// response.setTaxReturn3(entity.getTaxReturn3());
			// response.setCreditReport(entity.getCreditReport());
			// response.setAdditionalDocument1(entity.getAdditionalDocument1());
			// response.setAdditionalDocument2(entity.getAdditionalDocument2());
			// response.setAdditionalDocument3(entity.getAdditionalDocument3());
			// response.setAdditionalDocumentHeading1(entity.getAdditionalDocumentHeading1());
			// response.setAdditionalDocumentHeading2(entity.getAdditionalDocumentHeading2());
			// response.setAdditionalDocumentHeading3(entity.getAdditionalDocumentHeading3());

			// response.setIdProofUrl(entity.getIdProofUrl());
			// response.setAddressProofUrl(entity.getAddressProofUrl());
			// response.setEducationalQualificationsUrl(entity.getEducationalQualificationsUrl());
			// response.setProfessionalCertificateUrl(entity.getProfessionalCertificateUrl());
			// response.setBankStmt1Url(entity.getBankStmt1Url());
			// response.setBankStmt2Url(entity.getBankStmt2Url());
			// response.setBankStmt3Url(entity.getBankStmt3Url());
			// response.setBankStmt4Url(entity.getBankStmt4Url());
			// response.setBankStmt5Url(entity.getBankStmt5Url());
			// response.setBankStmt6Url(entity.getBankStmt6Url());
			// response.setTaxReturnUrl(entity.getTaxReturnUrl());
			// response.setTaxReturn2Url(entity.getTaxReturn2Url());
			// response.setTaxReturn3Url(entity.getTaxReturn3Url());
			// response.setCreditReportUrl(entity.getCreditReportUrl());
			// response.setAdditionalDocument1Url(entity.getAdditionalDocument1Url());
			// response.setAdditionalDocument2Url(entity.getAdditionalDocument2Url());
			// response.setAdditionalDocument3Url(entity.getAdditionalDocument3Url());

			// response.setIdProofStatus(entity.getIdProofStatus());
			// response.setAddressProofStatus(entity.getAddressProofStatus());
			// response.setEducationalQualificationsStatus(entity.getEducationalQualificationsStatus());
			// response.setProfessionalCertificateStatus(entity.getProfessionalCertificateStatus());
			// response.setBankStmt1Status(entity.getBankStmt1Status());
			// response.setBankStmt2Status(entity.getBankStmt2Status());
			// response.setBankStmt3Status(entity.getBankStmt3Status());
			// response.setBankStmt4Status(entity.getBankStmt4Status());
			// response.setBankStmt5Status(entity.getBankStmt5Status());
			// response.setBankStmt6Status(entity.getBankStmt6Status());
			// response.setTaxReturnStatus(entity.getTaxReturnStatus());
			// response.setTaxReturn2Status(entity.getTaxReturn2Status());
			// response.setTaxReturn3Status(entity.getTaxReturn3Status());
			// response.setCreditReportStatus(entity.getCreditReportStatus());
			// response.setAdditionalDocument1Status(entity.getAdditionalDocument1Status());
			// response.setAdditionalDocument2Status(entity.getAdditionalDocument2Status());
			// response.setAdditionalDocument3Status(entity.getAdditionalDocument3Status());

			// response.setIdProofComments(entity.getIdProofComments());
			// response.setAddressProofComments(entity.getAddressProofComments());
			// response.setEducationalQualificationsComments(entity.getEducationalQualificationsComments());
			// response.setProfessionalCertificateComments(entity.getProfessionalCertificateComments());
			// response.setBankStmt1Comments(entity.getBankStmt1Comments());
			// response.setBankStmt2Comments(entity.getBankStmt2Comments());
			// response.setBankStmt3Comments(entity.getBankStmt3Comments());
			// response.setBankStmt4Comments(entity.getBankStmt4Comments());
			// response.setBankStmt5Comments(entity.getBankStmt5Comments());
			// response.setBankStmt6Comments(entity.getBankStmt6Comments());
			// response.setTaxReturnComments(entity.getTaxReturnComments());
			// response.setTaxReturn2Comments(entity.getTaxReturn2Comments());
			// response.setTaxReturn3Comments(entity.getTaxReturn3Comments());
			// response.setCreditReportComments(entity.getCreditReportComments());
			// response.setAdditionalDocument1Comments(entity.getAdditionalDocument1Comments());
			// response.setAdditionalDocument2Comments(entity.getAdditionalDocument2Comments());
			// response.setAdditionalDocument3Comments(entity.getAdditionalDocument3Comments());
			// response.setApprovedCount(entity.getApprovedCount());

		} else {
			response.setStatus("FAILED");
		}

		return response;
	}

	@Override
	public List<AdvisorList> getAdvisorListBasedOnStatus(String advisorStatus) {
		List<AdvisorList> response = personalInformationRepository.findAllByAdvisorStatus(advisorStatus);
		return response;
	}

	@Override
	public List<AdvisorEntity> getAdvisorsByStatus(String status) {
		List<AdvisorEntity> response = null;
		if ("INITIATED".equals(status) || "INPROGRESS".equals(status) || "HRREVIEW".equals(status)
				|| "DIRECTORREVIEW".equals(status) || "REJECTED".equals(status) || "APPROVED".equals(status))
			response = advisorRepository.findAllByStatus(status);
		else
			response = advisorRepository.findAllByRecruitingManager(status);
		return response;
	}

	@Override
	public CommonResponse removeFinancialInfoProperty(Long financialId, Long propertyId, String advisorId) {
		CommonResponse response = new CommonResponse();
		FinancialPropertyEntity entity = financialPropertyRepository.findByFinancialIdAndIdAndAdvisorId(financialId,
				propertyId, advisorId);
		if (entity != null) {
			financialPropertyRepository.deleteById(entity.getId());
			response.setStatus("SUCCESS");
			response.setMessage("Row Deleted");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to find row.");
		}
		return response;
	}

	public void sendAdvisorMail(String recipient, String name, String password, String advisorId) {
		// String to,body,subject;
		// String from = "noreply@theassay.co.uk";
		// // String from = "noreply@wealthmax.co.uk";
		// String host = "smtp.office365.com";
		// Properties properties = System.getProperties();
		// properties.put("mail.smtp.host", "smtp.office365.com");
		// properties.put("mail.smtp.port", "587");
		// properties.put("mail.smtp.ssl.enable", "false");
		// properties.put("mail.smtp.starttls.enable", "true");
		// properties.put("mail.smtp.auth", "true");

		// Session session = Session.getInstance(properties, new
		// javax.mail.Authenticator() {
		// protected PasswordAuthentication getPasswordAuthentication() {
		// return new PasswordAuthentication("noreply@theassay.co.uk","Qob55390");
		// }

		// });
		// session.setDebug(true);

		try {
			EmailRequest emailReq = new EmailRequest();
			// MimeMessage message = new MimeMessage(session);
			// message.setFrom(new InternetAddress(from));
			// message.addRecipient(Message.RecipientType.TO, new
			// InternetAddress(recipient));
			AdvisorEntity advEntity = advisorRepository.findByAdvisorId(advisorId);
			NotificationTemplateEntity entity = notificationTemplateRepository.findByNotificationId("WELCOME_MAIL");
			// message.setSubject(entity.getNotificationSubject());
			emailReq.setSubject(entity.getNotificationSubject());
			emailReq.setTo(recipient);
			String mailContent = entity.getNotificationContent();
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", name);
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;", recipient);
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE3&gt;&gt;", password);
			// message.setContent(mailContent.toString(), "text/html; charset=utf-8");
			// String mailCon=mailContent.valueOf();
			NotificationEntity notificationentity = new NotificationEntity();
			notificationentity.setUserId(advEntity.getRecruitingManagerId());
			notificationentity.setTitle("Application initiated for " + name);
			notificationentity.setDescription(advEntity.getRecruitingManager() + " has initiated application of " + name
					+ " for the " + advEntity.getDesignation() + " role.");
			notificationentity.setCreatedBy(advEntity.getRecruitingManager());
			notificationentity.setType("INITIATED");
			Date createdDate = new Date();
			notificationentity.setCreatedOn("" + createdDate);
			notificationRepository.save(notificationentity);

			NotificationEntity notificationentity1 = new NotificationEntity();
			notificationentity1.setUserId(complianceEmail);
			notificationentity1.setTitle("Application initiated for " + name);
			notificationentity1
					.setDescription(advEntity.getRecruitingManager() + " has initiated application of " + name
							+ " for the " + advEntity.getDesignation() + " role.");
			notificationentity1.setCreatedBy(advEntity.getRecruitingManager());
			notificationentity1.setType("INITIATED");
			Date createdDate1 = new Date();
			notificationentity1.setCreatedOn("" + createdDate1);
			notificationRepository.save(notificationentity1);

			NotificationEntity notificationentity2 = new NotificationEntity();
			notificationentity2.setUserId(directorEmail);
			notificationentity2.setTitle("Application initiated for " + name);
			notificationentity2
					.setDescription(advEntity.getRecruitingManager() + " has initiated application of " + name
							+ " for the " + advEntity.getDesignation() + " role.");
			notificationentity2.setCreatedBy(advEntity.getRecruitingManager());
			notificationentity2.setType("INITIATED");
			Date createdDate2 = new Date();
			notificationentity2.setCreatedOn("" + createdDate2);
			notificationRepository.save(notificationentity2);
			// notificationentity.setStatus("NEW");

			// String mailCon=new String(mailContent);
			emailReq.setBody(mailContent.toString());
			sendemail(emailReq);
			System.out.println("Going to Send");
			// Transport.send(message);
			System.out.println("Mail successfully sent");
		} catch (Exception mex) {
			mex.printStackTrace();
		}
	}

	public void sendRejectMail(List recipientList, String name, String comments, String recrutingManagerName) {

		try {
			EmailReqList emailReqList = new EmailReqList();
			String userEmailId = (String) recipientList.get(0);
			String recrutingManagerId = (String) recipientList.get(1);
			String directorId = (String) recipientList.get(2);

			EmailRequest emailReq = new EmailRequest();

			for (int i = 0; i < recipientList.size(); i++) {

				if (i == 0) {
					// emailReqList.setToList(recipientList.get(i).toString());
					emailReq.setTo(userEmailId);

					NotificationTemplateEntity entity = notificationTemplateRepository
							.findByNotificationId("ADVISOR_APPLICATION_REJECTION");

					emailReq.setSubject(entity.getNotificationSubject());
					String mailContent = entity.getNotificationContent();
					mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", name);
					mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;", comments);
					emailReq.setBody(mailContent.toString());
					System.out.println("Sending Email one");

					sendemail(emailReq);
				}
				System.out.println("Entering loop");

				if (i == 1) {
					System.out.println("Inside Loop 2");
					emailReq.setTo(recrutingManagerId);

					NotificationTemplateEntity entity = notificationTemplateRepository
							.findByNotificationId("COMPLIANCE_REJECTED_APPLICATION");

					emailReq.setSubject(entity.getNotificationSubject() + "  " + name);
					String mailContent = entity.getNotificationContent();

					mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", recrutingManagerName);
					mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;", name);
					mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE3&gt;&gt;", comments);

					emailReq.setBody(mailContent.toString());
					System.out.println("Sending Email two");
					sendemail(emailReq);
				}

				if (i == 2) {
					System.out.println("Inside Loop 2");
					emailReq.setTo(directorId);

					NotificationTemplateEntity entity = notificationTemplateRepository
							.findByNotificationId("COMPLIANCE_REJECTED_APPLICATION_Director_EMAIL");

					emailReq.setSubject(entity.getNotificationSubject() + "  " + name);
					String mailContent = entity.getNotificationContent();

					mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;", name);
					mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE3&gt;&gt;", comments);

					emailReq.setBody(mailContent.toString());
					System.out.println("Sending Email two");
					sendemail(emailReq);
				}
			}

			// emailReqList.setToList(recipientList);

			// NotificationTemplateEntity entity = notificationTemplateRepository
			// .findByNotificationId("ADVISOR_APPLICATION_REJECTION");

			// emailReqList.setSubject(entity.getNotificationSubject());
			// String mailContent = entity.getNotificationContent();
			// mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", name);
			// mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;", comments);
			// emailReqList.setBody(mailContent.toString());
			// System.out.println("Going to Send");
			// sendemailList(emailReqList);
			// System.out.println("Mail successfully sent");

		} catch (Exception mex) {
			mex.printStackTrace();
		}
	}

	public void updateProgress(String advisorId, int percentage) {
		AdvisorEntity advEntity = advisorRepository.findByAdvisorId(advisorId);
		int current = advEntity.getCompletion();
		if (current < percentage) {
			advEntity.setCompletion(percentage);
			if (percentage == 92) {
				advEntity.setCompletedDate(new Date());
			}
			if (percentage == 100) {
				advEntity.setSubmittedDate(new Date());
			}
			advisorRepository.save(advEntity);
		}
	}

	public List<NotificationTemplateRes> getNotificationTemplates() {
		List<NotificationTemplateEntity> list = notificationTemplateRepository.findAll();
		System.out.println(list);
		System.out.println(list.size());
		List<NotificationTemplateRes> templates = new ArrayList<>();
		for (int i = 0; i < list.size(); i++) {
			// NotificationTemplateRes res = new NotificationTemplateRes();
			NotificationTemplateEntity entity = list.get(i);
			NotificationTemplateRes res = notificationTemplateMapper.entityToDto(entity);
			// res.setId(list.get(i).getId());
			// res.setNotificationId(list.get(i).getNotificationId());
			// res.setNotificationSubject(list.get(i).getNotificationSubject());
			// res.setNotificationContent(list.get(i).getNotificationContent());
			// res.setStatus(list.get(i).getStatus());
			// res.setCreatedBy(list.get(i).getCreatedBy());
			// res.setCreatedDate(list.get(i).getCreatedDate());
			// res.setUpdatedBy(list.get(i).getUpdatedBy());
			// res.setUpdatedDate(list.get(i).getUpdatedDate());
			templates.add(res);
		}
		return templates;
	}

	public NotificationTemplateRes getNotificationDetails(String id) {
		NotificationTemplateEntity entity = notificationTemplateRepository.findByNotificationId(id);
		NotificationTemplateRes response = new NotificationTemplateRes();
		response.setId(entity.getId());
		response.setNotificationId(entity.getNotificationId());
		response.setNotificationSubject(entity.getNotificationSubject());
		response.setNotificationContent(entity.getNotificationContent());
		response.setUpdatedDate(entity.getUpdatedDate());
		response.setUpdatedBy(entity.getUpdatedBy());
		response.setCreatedDate(entity.getCreatedDate());
		response.setCreatedBy(entity.getCreatedBy());
		response.setStatus(entity.getStatus());
		return response;
	}

	public CommonResponse addNotificationTemplate(NotificationTemplateReq request) {
		CommonResponse response = new CommonResponse();
		// NotificationTemplateEntity entity = new NotificationTemplateEntity();
		NotificationTemplateEntity entity = notificationTemplateMapper.dtoToEntity(request);
		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setNotificationId(request.getNotificationId());
		// entity.setNotificationSubject(request.getNotificationSubject());
		// entity.setNotificationContent(request.getNotificationContent());
		// entity.setStatus(request.getStatus());
		// entity.setCreatedBy(request.getCreatedBy());
		// entity.setCreatedDate(request.getCreatedDate());
		// entity.setUpdatedBy(request.getUpdatedBy());
		// entity.setUpdatedDate(request.getUpdatedDate());

		entity = notificationTemplateRepository.save(entity);

		if (entity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public CommonResponse addEmployeeDocument(EmployeeDocumentsReq request) {
		CommonResponse response = new CommonResponse();

		// EmployeeDocumentEntity entity =
		// employeeDocumentRepo.save(employeeDocumentsRes);

		// EmployeeDocumentEntity entity = new EmployeeDocumentEntity();
		EmployeeDocumentEntity entity = employeeDocumentsMapper.dtoToEntity(request);

		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setDocumentType(request.getDocumentType());
		// entity.setDocumentTitle(request.getDocumentTitle());
		// entity.setDocument(request.getDocument());

		employeeDocumentRepository.save(entity);

		if (entity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	public List<EmployeeDocumentEntity> getEmployeeDocumentById(String advisorId) {
		List<EmployeeDocumentEntity> employeeDocumentEntity = employeeDocumentRepository.findAllByAdvisorId(advisorId);
		System.out.println(employeeDocumentEntity);
		return employeeDocumentEntity;
	}

	public EmployeeDocumentEntity getEmployeeDocumentByType(String documentType, String advisorId) {
		List<EmployeeDocumentEntity> employeeDocumentEntity = employeeDocumentRepository.findAllByAdvisorId(advisorId);
		EmployeeDocumentEntity retDoc = null;
		for (int i = 0; i < employeeDocumentEntity.size(); i++) {
			if (documentType.equals(employeeDocumentEntity.get(i).getDocumentType()))
				retDoc = employeeDocumentEntity.get(i);
		}
		if (retDoc == null && documentType.equals("APPLICATION_FORM")) {
			try {
				retDoc = export(advisorId);
			} catch (Exception e) {
				e.printStackTrace();

			}
		}
		if (retDoc == null && documentType.equals("INTERVIEW_FORM")) {
			try {
				retDoc = interviewExport(advisorId);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return retDoc;
	}

	@Override
	public List<EmployeeDocumentEntity> getEmployeeDocuments() {
		List<EmployeeDocumentEntity> list = employeeDocumentRepository.findAll();
		// for(int i=0; i<list.size(); i++){
		// list.get(i).setDocument("");
		// }
		return list;
	}

	@Override
	public CommonResponse deleteEmployeeDocuments(Long id) {
		CommonResponse response = new CommonResponse();
		try {
			this.employeeDocumentRepository.deleteEmployeeDocumentById(id);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;

	}

	// Exam

	@Override
	public ExamEntity addExam(ExamReq request) {

		// ExamEntity entity = new ExamEntity();
		ExamEntity entity = examMapper.dtoToEntity(request);

		if (request.getId() != null) {
			entity.setId(request.getId());
		}

		// entity.setId(request.getId());
		// entity.setExamTitle(request.getExamTitle());
		// entity.setExamGroup(request.getExamGroup());
		// entity.setExamStartingDate(request.getExamStartingDate());
		// entity.setExamEndingDate(request.getExamEndingDate());
		// entity.setExamNumberOfQuestions(request.getExamNumberOfQuestions());
		// entity.setExamDuration(request.getExamDuration());
		// entity.setCategory(request.getCategory());
		// entity.setNumberOfAttempts(request.getNumberOfAttempts());
		// entity.setFormat(request.getFormat());
		// entity.setCpdActivity(request.getCpdActivity());
		// entity.setCpdHours(request.getCpdHours());
		// entity.setExamDescription(request.getExamDescription());
		// entity.setExamInstructions(request.getExamInstructions());

		// entity.setExamStatus(request.getExamStatus());
		examRepository.save(entity);
		CompletableFuture.runAsync(() -> {
			try {
				sendMailAndNotificationAfterExamCrudOperation(request);
			} catch (Exception e) {
				// For example:
				log.error("Failed to send mail and notification after exam CRUD operation: {}", e.getMessage());
			}
		});		
		return entity;
	
		}
	
		public void sendMailAndNotificationAfterExamCrudOperation( ExamReq request) {

		if (request.getExamGroup().equals("All")) {

			List<AdvisorEntity> advEntity = advisorRepository.getAllRecords();
			List distList = new ArrayList<>();

			if (request.getId() != null) {
				for (int i = 0; i < advEntity.size(); i++) {
					System.out.println("Entered into loop");
					NotificationEntity notificationentity = new NotificationEntity();
					notificationentity.setUserId(advEntity.get(i).getEmailId());
					notificationentity.setTitle("CPD is updated for " + advEntity.get(i).getDesignation() + "'s");
					notificationentity.setDescription("CPD : " + request.getExamTitle() + " has been updated for "
							+ advEntity.get(i).getDesignation() + "'s best wishes in taking your CPD");
					Date createdDate = new Date();
					notificationentity.setCreatedOn("" + createdDate);
					notificationentity.setType("INITIATED");

					notificationRepository.save(notificationentity);

					distList.add(advEntity.get(i).getEmailId());
				}
			} else {
				for (int i = 0; i < advEntity.size(); i++) {
					System.out.println("Entered into loop");
					NotificationEntity notificationentity = new NotificationEntity();
					notificationentity.setUserId(advEntity.get(i).getEmailId());
					notificationentity.setTitle("CPD is created for " + advEntity.get(i).getDesignation() + "'s");
					notificationentity.setDescription("New CPD : " + request.getExamTitle() + " has been added for "
							+ advEntity.get(i).getDesignation() + "'s best wishes in taking your CPD");
					Date createdDate = new Date();
					notificationentity.setCreatedOn("" + createdDate);
					notificationentity.setType("INITIATED");

					notificationRepository.save(notificationentity);

					distList.add(advEntity.get(i).getEmailId());
				}

			}

			sendCpdNotificationToMail(distList, request.getExamTitle(), request.getExamDuration(), "each and everyone");

		} else {
			List<AdvisorEntity> advEntity = advisorRepository.getRecordsAgainstDesignation(request.getExamGroup());
			List distList = new ArrayList<>();

			if (request.getId() != null) {
				for (int i = 0; i < advEntity.size(); i++) {
					System.out.println("Entered into loop");
					NotificationEntity notificationentity = new NotificationEntity();
					notificationentity.setUserId(advEntity.get(i).getEmailId());
					notificationentity.setTitle("CPD is updated for " + request.getExamGroup() + "'s role");
					notificationentity.setDescription("CPD : " + request.getExamTitle() + " is updated for "
							+ request.getExamGroup() + "'s role best wishes in taking your CPD");
					Date createdDate = new Date();
					notificationentity.setCreatedOn("" + createdDate);
					notificationentity.setType("INITIATED");

					notificationRepository.save(notificationentity);

					distList.add(advEntity.get(i).getEmailId());
				}
			} else {
				for (int i = 0; i < advEntity.size(); i++) {
					System.out.println("Entered into loop");
					NotificationEntity notificationentity = new NotificationEntity();
					notificationentity.setUserId(advEntity.get(i).getEmailId());
					notificationentity.setTitle("CPD is created for " + request.getExamGroup() + "'s role");
					notificationentity.setDescription("New CPD : " + request.getExamTitle() + " is created for "
							+ request.getExamGroup() + "'s role best wishes in taking your CPD");
					Date createdDate = new Date();
					notificationentity.setCreatedOn("" + createdDate);
					notificationentity.setType("INITIATED");

					notificationRepository.save(notificationentity);

					distList.add(advEntity.get(i).getEmailId());
				}

			}

			sendCpdNotificationToMail(distList, request.getExamTitle(), request.getExamDuration(),
					request.getExamGroup());
		}


	}

	@Override
	public List<ExamEntity> getExam() {
		List<ExamEntity> list = this.examRepository.findingAll();
		return list;
	}

	@Override
	public CommonResponse deleteExam(Long id) {
		// TODO Auto-generated method stub
		CommonResponse response = new CommonResponse();
		try {
			this.examRepository.deleteById(id);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public ExamEntity getExamById(Long id) {
		// TODO Auto-generated method stub
		ExamEntity exanEntity = null;
		try {
			exanEntity = examRepository.findAllById(Long.parseLong("" + id));
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return exanEntity;
	}

	// question master

	@Override
	public CommonResponse addQuestion(QuestionReq request) {
		// TODO Auto-generated method stub
		CommonResponse response = new CommonResponse();

		// QuestionEntity entity = new QuestionEntity();
		QuestionEntity entity = questionMapper.dtoToEntity(request);

		if (request.getId() != null) {
			entity.setId(request.getId());
		}

		// entity.setId(request.getId());
		// entity.setExamId(request.getExamId());
		// entity.setQuestion(request.getQuestion());
		// entity.setOptionOne(request.getOptionOne());
		// entity.setOptionTwo(request.getOptionTwo());
		// entity.setOptionThree(request.getOptionThree());
		// entity.setOptionFour(request.getOptionFour());
		// entity.setCorrectAnswer(request.getCorrectAnswer());

		questionRepository.save(entity);

		ExamEntity examEntity = examRepository.getExamByid(request.getExamId());
		System.out.println("------------------------------");
		System.out.println(request.getExamId());
		System.out.println(examEntity);
		System.out.println("------------------------------");
		int questionCount = examEntity.getExamNumberOfQuestionsAdded();
		examEntity.setExamNumberOfQuestionsAdded(questionCount + 1);
		examEntity = examRepository.save(examEntity);

		if (entity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public List<QuestionEntity> getExamQuestion() {
		List<QuestionEntity> list = this.questionRepository.findAll();

		return list;
	}

	@Override
	public List<QuestionEntity> getExamQuestions(Long examId, int examNumberOfQuestions) {

		List<QuestionEntity> list = this.questionRepository.findAllByExamId(examId, examNumberOfQuestions);
		return list;
	}

	@Override
	public List<QuestionEntity> getRandomExamQuestions(Long examId) {

		List<QuestionEntity> list = this.questionRepository.findAllRandomByExamId(examId);
		return list;
	}

	@Override
	public CommonResponse deleteExamQuestion(Long id) {
		CommonResponse response = new CommonResponse();
		try {
			this.questionRepository.deleteById(id);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public void updateQuestion(QuestionEntity questionEntity, Long id) {
		questionEntity.setId(id);
		this.questionRepository.save(questionEntity);
	}

	@Override
	public QuestionEntity getQuestionById(Long examId) {
		// TODO Auto-generated method stub
		QuestionEntity lisEntity = null;
		try {
			lisEntity = this.questionRepository.findAllExamById(examId);
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return lisEntity;
	}

	// Exam Answer

	@Override
	public List<ExamAnswerEntity> getAllExamAnswers() {
		List<ExamAnswerEntity> list = this.examAnswerRepository.findAll();
		return list;
	}

	@Override
	public CommonResponse addExamAnswer(ExamAnswerReq request) {

		CommonResponse response = new CommonResponse();
		// Date date=new Date();
		LocalDate date = LocalDate.now();

		// ExamAnswerEntity entity = new ExamAnswerEntity();
		ExamAnswerEntity entity = examAnswerMapper.dtoToEntity(request);
		// entity.setId(request.getId());

		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setExamId(request.getExamId());
		// entity.setQuestionId(request.getQuestionId());
		entity.setSubmittedDateTime("" + date);
		// // entity.setQuestion(request.getQuestion());
		// entity.setGivenAnswer(request.getGivenAnswer());

		// entity.setCorrectAnswer(request.getCorrectAnswer());
		// entity.setResult(request.getResult());
		// entity.setExamtimeRemaining(request.getExamtimeRemaining());

		examAnswerRepository.save(entity);

		if (entity.getGivenAnswer().equals(entity.getCorrectAnswer())) {

			response.setMessage("CORRECT ANSWER");
		} else {

			response.setMessage("WRONG ANSWER");
		}
		return response;

	}

	@Override
	public ExamAnswerEntity getExamAnswerById(Long id) {
		ExamAnswerEntity answerEntity = null;
		try {
			answerEntity = this.examAnswerRepository.getAnswerById(id);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return answerEntity;
	}

	@Override
	public CommonResponse deleteExamAnswer(Long id) {
		// TODO Auto-generated method stub
		CommonResponse response = new CommonResponse();
		try {
			this.examAnswerRepository.deleteById(id);
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;

	}

	@Override
	public List<ExamAnswerEntity> getTestPreview(int examId, String advisorId) {
		List<ExamAnswerEntity> listAnsweEntity = null;
		try {
			listAnsweEntity = this.examAnswerRepository.findTestPreview(examId, advisorId);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return listAnsweEntity;

	}

	@Override
	public List<ExamAnswerEntity> findTestResult(int examId, String advisorId) {
		List<ExamAnswerEntity> response = this.findTestResult(examId, advisorId);
		return response;
	}

	// Pdf
	public EmployeeDocumentEntity export(String id) throws IOException {
		// TODO Auto-generated method stub

		PersonalInformationEntity entity = personalInformationRepository.findByAdvisorId(id);

		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		Document document = new Document(PageSize.A4);
		// PdfWriter.getInstance(document, response.getOutputStream());
		PdfWriter.getInstance(document, byteArrayOutputStream);

		// opening the documnet
		document.open();

		// Font
		Font fontTitle = FontFactory.getFont(FontFactory.COURIER);
		fontTitle.setSize(16);

		Paragraph paragraph = new Paragraph("EMPLOYEE APPLICATION FORM", fontTitle);
		// paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
		paragraph.setAlignment(Paragraph.ALIGN_CENTER);

		Font fontParagraph = FontFactory.getFont(FontFactory.HELVETICA);
		fontParagraph.setSize(12);

		// Image
		Image img = Image.getInstance("https://wmdev.theassay.co.uk/assets/img/wealthmax.png");
		img.scaleAbsolute(100f, 24f);
		document.add(img);

		// watermark
		// Image image =
		// Image.getInstance(this.getClass().getResource("https://wmdev.theassay.co.uk/assets/img/wealthmax.png"));

		// set transparency
		// image.setTransparency(transparency);
		// image.setAbsolutePosition(absoluteX, absoluteY);

		document.add(paragraph);
		// Table
		float columwidth[] = { 300f, 300f };
		PdfPTable table = new PdfPTable(columwidth);
		table.setWidthPercentage(60f); // 109f
		table.setSpacingBefore(7);// 8
		table.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table.getDefaultCell().setBorder(0);

		// cell

		PdfPCell cell = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell.setPadding(5);
		cell.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);
		Font font = FontFactory.getFont(FontFactory.COURIER);
		font.setSize(10);
		font.setColor(Color.darkGray);

		Font font1 = FontFactory.getFont(FontFactory.COURIER);
		font1.setSize(10);
		font1.setColor(Color.gray);

		Font subHead = FontFactory.getFont(FontFactory.COURIER_BOLD);
		font1.setSize(12);
		font1.setColor(Color.black);

		cell.setPhrase(new Phrase("PERSONAL INFORMATION", subHead));
		table.addCell(cell);
		table.addCell(new Phrase());

		cell.setPhrase(new Phrase("Title", font));
		table.addCell(cell);
		table.addCell(new Phrase(entity.getTitle(), font1));

		cell.setPhrase(new Phrase("Full Name", font));
		table.addCell(cell);
		table.addCell(new Phrase(entity.getFullName(), font1));

		cell.setPhrase(new Phrase("Email Address", font));
		table.addCell(cell);
		table.addCell(new Phrase(entity.getEmailAddress(), font1));

		cell.setPhrase(new Phrase("AR Name / Manager Name", font));
		table.addCell(cell);
		table.addCell(new Phrase(entity.getArName(), font1));

		cell.setPhrase(new Phrase("Telephone", font));
		table.addCell(cell);
		table.addCell(new Phrase(String.valueOf(entity.getTelePhone()), font1));

		cell.setPhrase(new Phrase("Mobile", font));
		table.addCell(cell);
		table.addCell(new Phrase(entity.getMobile(), font1));

		cell.setPhrase(new Phrase("Date of Birth", font));
		table.addCell(cell);
		table.addCell(new Phrase(String.valueOf(entity.getDateOfBirth()), font1));

		cell.setPhrase(new Phrase("NI Number", font));
		table.addCell(cell);
		table.addCell(new Phrase(entity.getNiNumber(), font1));

		cell.setPhrase(new Phrase("Nationality", font));
		table.addCell(cell);
		table.addCell(new Phrase(entity.getNationality(), font1));

		cell.setPhrase(new Phrase("Previous Name(s)", font));
		table.addCell(cell);
		table.addCell(new Phrase(entity.getPreviousName(), font1));

		cell.setPhrase(new Phrase("Date of Name Change", font));
		table.addCell(cell);
		table.addCell(new Phrase(String.valueOf(entity.getDateOfNameChange()), font1));

		cell.setPhrase(new Phrase("Reason for Change of Name", font));
		table.addCell(cell);
		table.addCell(new Phrase(entity.getReasonForChange(), font1));

		// New table
		float columwidth1[] = { 400f, 300f };
		PdfPTable table1 = new PdfPTable(columwidth1);
		// table1.setWidthPercentage(80f); //109f
		table1.setSpacingBefore(7);// 8

		table1.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);

		table1.getDefaultCell().setBorder(0);

		//
		PdfPCell cell1 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell1.setPadding(5);

		cell1.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell1.setPhrase(new Phrase(
				"If you are (or have previously been) Financial Conduct Authority (FCA) authorised or approved, please provide your Individual Reference Number (IRN)",
				font));
		table1.addCell(cell1);
		table1.addCell(new Phrase(entity.getIndividualRefNum(), font1));

		cell1.setPhrase(new Phrase(
				"If you were introduced to us by a BDM or referred to us, please write the person’s name below who introduced you to us",
				font));
		table1.addCell(cell1);
		table1.addCell(new Phrase(entity.getBdmReferenceName(), font1));

		cell1.setPhrase(new Phrase("How did you hear about us", font));
		table1.addCell(cell1);
		table1.addCell(new Phrase(entity.getHearAboutUs(), font1));

		document.add(table);
		document.add(table1);

		// Adress info

		float columwidth2[] = { 400f, 300f };
		PdfPTable table2 = new PdfPTable(columwidth2);
		// table1.setWidthPercentage(80f); //109f
		table2.setSpacingBefore(7);// 8
		table2.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table2.getDefaultCell().setBorder(0);
		//
		PdfPCell cell2 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell2.setPadding(5);

		cell2.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell2.setPhrase(new Phrase("ADDRESS INFORMATION", subHead));
		table2.addCell(cell2);
		table2.addCell(new Phrase());

		CurrentAddressEntity currentAddressEntity = currentAddressRepository.findByAdvisorId(id);

		cell2.setPhrase(new Phrase("Postcode", font));
		table2.addCell(cell2);
		table2.addCell(new Phrase(currentAddressEntity.getPostCode(), font1));

		cell2.setPhrase(new Phrase("Current Address", font));
		table2.addCell(cell2);
		table2.addCell(new Phrase(currentAddressEntity.getCurrAddress(), font1));

		cell2.setPhrase(new Phrase("Date moved in", font));
		table2.addCell(cell2);
		table2.addCell(new Phrase(String.valueOf(currentAddressEntity.getStayStartDate()), font1));

		cell2.setPhrase(new Phrase("Residential Status", font));
		table2.addCell(cell2);
		table2.addCell(new Phrase(currentAddressEntity.getResidentialStatus(), font1));

		document.add(table2);

		// AuthorisationEntity Pdf

		float columwidth3[] = { 400f, 300f };
		PdfPTable table3 = new PdfPTable(columwidth3);
		// table1.setWidthPercentage(80f); //109f
		table3.setSpacingBefore(7);// 8
		table3.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table3.getDefaultCell().setBorder(0);
		//
		PdfPCell cell3 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell3.setPadding(5);

		cell3.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell3.setPhrase(new Phrase("AUTHORISATION", subHead));
		table3.addCell(cell3);
		table3.addCell(new Phrase());

		AuthorisationEntity authorisationEntity = authorisationRepository.findByAdvisorId(id);

		cell3.setPhrase(new Phrase("Are you applying to become an adviser", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(authorisationEntity.getIsAdvisor(), font1));

		cell3.setPhrase(new Phrase("What is your role in the business? Please tick all that apply", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(authorisationEntity.getRole(), font1));

		cell3.setPhrase(new Phrase("Will you be conducting any business overseas (outside the UK)", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(authorisationEntity.getOverseasBusiness(), font1));

		cell3.setPhrase(new Phrase("Do you have any clients that are based overseas", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(authorisationEntity.getOverseasClient(), font1));

		document.add(table3);

		// Conduct Pdf

		float columwidth4[] = { 400f, 300f };
		PdfPTable table4 = new PdfPTable(columwidth4);
		// table1.setWidthPercentage(80f); //109f
		table4.setSpacingBefore(7);// 8
		table4.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table4.getDefaultCell().setBorder(0);
		//
		PdfPCell cell4 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell4.setPadding(5);

		cell4.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell4.setPhrase(new Phrase("CONDUCT", subHead));
		table4.addCell(cell4);
		table4.addCell(new Phrase());

		ConductEntity conductEntity = conductRepository.findByAdvisorId(id);

		if (conductEntity.getTraineeAdvisers().equals("Y")) {
			cell4.setPhrase(new Phrase(
					"Are you currently registered as a trainee adviser? If so, for how long have you been a trainee",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getTraineeAdvisers(), font1));

			cell4.setPhrase(new Phrase("Are you currently registered as a trainee adviser From", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getTraineeAdvisersFrom(), font1));

			cell4.setPhrase(new Phrase("Are you currently registered as a trainee adviser To", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getTraineeAdvisersTo(), font1));
		} else {
			cell4.setPhrase(new Phrase(
					"Are you currently registered as a trainee adviser? If so, for how long have you been a trainee",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getTraineeAdvisers(), font1));
		}

		cell4.setPhrase(new Phrase("Are you currently supervising any trainee advisers", font));
		table4.addCell(cell4);
		table4.addCell(new Phrase(conductEntity.getSupervisingTraineeAdvisers(), font1));

		cell4.setPhrase(
				new Phrase("Within the last 12 months, how many hours of CPD activity have you undertaken", font));
		table4.addCell(cell4);
		table4.addCell(new Phrase(String.valueOf(conductEntity.getCpdActivity()), font1));

		if (conductEntity.getCriminalConvictions().equals("Y")) {
			cell4.setPhrase(new Phrase("Do you have any previous criminal convictions", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getCriminalConvictions() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));

		} else {
			cell4.setPhrase(new Phrase("Do you have any previous criminal convictions", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getCriminalConvictions(), font1));
		}
		if (conductEntity.getBankruptcyProceedings().equals("Y")) {
			cell4.setPhrase(new Phrase(
					"Have you ever been subject to any County Court Judgments, Bankruptcy proceedings or IVAs", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getBankruptcyProceedings() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));
		} else {
			cell4.setPhrase(new Phrase(
					"Have you ever been subject to any County Court Judgments, Bankruptcy proceedings or IVAs", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getBankruptcyProceedings(), font1));
		}
		if (conductEntity.getPanelRemoval().equals("Y")) {
			cell4.setPhrase(new Phrase(
					"Have you personally, or a company you have been involved with, ever been subject to any lender or provider warning or panel removal",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(
					conductEntity.getPanelRemoval() + "\r\n" + "Description :" + conductEntity.getComplianceComments(),
					font1));

		} else {
			cell4.setPhrase(new Phrase(
					"Have you personally, or a company you have been involved with, ever been subject to any lender or provider warning or panel removal",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getPanelRemoval(), font1));
		}
		if (conductEntity.getSaleOfArch().equals("Y")) {
			cell4.setPhrase(new Phrase(
					"Have you personally, or a company you have been involved with, ever been involved in the sale of Arch Cru/Key Data/UCIS",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(
					conductEntity.getSaleOfArch() + "\r\n" + "Description :" + conductEntity.getComplianceComments(),
					font1));

		} else {
			cell4.setPhrase(new Phrase(
					"Have you personally, or a company you have been involved with, ever been involved in the sale of Arch Cru/Key Data/UCIS",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getSaleOfArch(), font1));
		}
		if (conductEntity.getFcaWarning().equals("Y")) {
			cell4.setPhrase(new Phrase(
					"Have you personally, or a company you have been involved with, ever been subject to a warning from the FCA",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(
					conductEntity.getFcaWarning() + "\r\n" + "Description :" + conductEntity.getComplianceComments(),
					font1));
		} else {
			cell4.setPhrase(new Phrase(
					"Have you personally, or a company you have been involved with, ever been subject to a warning from the FCA",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getFcaWarning(), font1));
		}
		if (conductEntity.getRegulatedBusiness().equals("Y")) {
			cell4.setPhrase(new Phrase(
					"Have you personally been subject to any upheld complaints in the past 10 years relating to regulated business",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getRegulatedBusiness() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));

		} else {
			cell4.setPhrase(new Phrase(
					"Have you personally been subject to any upheld complaints in the past 10 years relating to regulated business",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getRegulatedBusiness(), font1));
		}
		if (conductEntity.getRegulatedActivity().equals("Y")) {
			cell4.setPhrase(new Phrase(
					"Do you, or a company you hold a position of influence in, currently hold or are you in the process of holding any debts related to regulated activity",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getRegulatedActivity() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));

		} else {
			cell4.setPhrase(new Phrase(
					"Do you, or a company you hold a position of influence in, currently hold or are you in the process of holding any debts related to regulated activity",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getRegulatedActivity(), font1));
		}
		if (conductEntity.getFitnessAndPropriety().equals("y")) {
			cell4.setPhrase(new Phrase(
					"Are there any other issues pertaining to your fitness and propriety that you have not already disclosed",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getFitnessAndPropriety() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));

		} else {
			cell4.setPhrase(new Phrase(
					"Are there any other issues pertaining to your fitness and propriety that you have not already disclosed",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getFitnessAndPropriety(), font1));
		}
		if (conductEntity.getBusinessFirmIndividual().equals("Y")) {
			cell4.setPhrase(
					new Phrase("Do you/have you ever received introduced business from a firm or individual", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getBusinessFirmIndividual() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));
		} else {
			cell4.setPhrase(
					new Phrase("Do you/have you ever received introduced business from a firm or individual", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getBusinessFirmIndividual(), font1));
		}
		if (conductEntity.getFirmOrIndividual().equals("Y")) {
			cell4.setPhrase(new Phrase("Do you introduce business to a firm or individual", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getFirmOrIndividual() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));

		} else {
			cell4.setPhrase(new Phrase("Do you introduce business to a firm or individual", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getFirmOrIndividual(), font1));
		}
		//
		cell4.setPhrase(new Phrase("Do you have experience in the financial services industry", font));
		table4.addCell(cell4);
		table4.addCell(new Phrase(conductEntity.getFinancialServicesIndustry(), font1));

		cell4.setPhrase(new Phrase("Does your monthly salary cover your monthly expenses", font));
		table4.addCell(cell4);
		table4.addCell(new Phrase(conductEntity.getMonthlyExpenses(), font1));

		cell4.setPhrase(new Phrase(
				"Are your total assets more than your total liabilities (ie. are you financially solvent)", font));
		table4.addCell(cell4);
		table4.addCell(new Phrase(conductEntity.getTotalAssets(), font1));

		if (conductEntity.getPropertyRepossessed().equals("Y")) {
			cell4.setPhrase(new Phrase(
					" Have you ever had a property repossessed, made the subject of a repossession order or voluntarily surrendered a mortgage (eg. handed the property keys back to the lender)",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getPropertyRepossessed() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));

		} else {
			cell4.setPhrase(new Phrase(
					" Have you ever had a property repossessed, made the subject of a repossession order or voluntarily surrendered a mortgage (eg. handed the property keys back to the lender)",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getPropertyRepossessed(), font1));
		}
		if (conductEntity.getCountyCourtJudgement().equals("Y")) {
			cell4.setPhrase(new Phrase(
					"County court Judgement (CCJ) for debt (If you have a satisfied CCJ please include the certificate of satisfaction)",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getCountyCourtJudgement() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));

		} else {
			cell4.setPhrase(new Phrase(
					"County court Judgement (CCJ) for debt (If you have a satisfied CCJ please include the certificate of satisfaction)",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getCountyCourtJudgement(), font1));
		}
		if (conductEntity.getBankruptcyOrder().equals("Y")) {
			cell4.setPhrase(new Phrase("Bankruptcy order", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getBankruptcyOrder() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));
		} else {
			cell4.setPhrase(new Phrase("Bankruptcy order", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getBankruptcyOrder(), font1));
		}
		if (conductEntity.getPaymentArrangement().equals("Y")) {
			cell4.setPhrase(new Phrase("IVA or made a payment arrangement for debt", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getPaymentArrangement() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));

		} else {
			cell4.setPhrase(new Phrase("IVA or made a payment arrangement for debt", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getPaymentArrangement(), font1));
		}
		if (conductEntity.getAdditionalInformation().equals("Y")) {
			cell4.setPhrase(new Phrase(
					"Are any of your liabilities in arrears or subject to an agreed repayment schedule? Have you missed any payments on your Credit cards, direct debits, bills, rent etc within the last 12 months",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getAdditionalInformation() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));
		} else {
			cell4.setPhrase(new Phrase(
					"Are any of your liabilities in arrears or subject to an agreed repayment schedule? Have you missed any payments on your Credit cards, direct debits, bills, rent etc within the last 12 months",
					font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getAdditionalInformation(), font1));
		}
		if (conductEntity.getOverdrafts().equals("Y")) {
			cell4.setPhrase(new Phrase("Are any of your overdrafts or credit cards outside the agreed limits", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(
					conductEntity.getOverdrafts() + "\r\n" + "Description :" + conductEntity.getComplianceComments(),
					font1));
		} else {
			cell4.setPhrase(new Phrase("Are any of your overdrafts or credit cards outside the agreed limits", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getOverdrafts(), font1));
		}
		if (conductEntity.getCriminalOffence().equals("Y")) {
			cell4.setPhrase(new Phrase("Have you EVER been convicted of any criminal offence (UK or abroad)", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getCriminalOffence() + "\r\n" + "Description :"
					+ conductEntity.getComplianceComments(), font1));

		} else {
			cell4.setPhrase(new Phrase("Have you EVER been convicted of any criminal offence (UK or abroad)", font));
			table4.addCell(cell4);
			table4.addCell(new Phrase(conductEntity.getCriminalOffence(), font1));
		}

		document.add(table4);
		// Directorship pdf

		float columwidth5[] = { 400f, 300f };
		PdfPTable table5 = new PdfPTable(columwidth5);
		// table1.setWidthPercentage(80f); //109f
		table5.setSpacingBefore(7);// 8
		table5.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table5.getDefaultCell().setBorder(0);
		//
		PdfPCell cell5 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell5.setPadding(5);

		cell5.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell5.setPhrase(new Phrase("DIRECTORSHIP", subHead));
		table5.addCell(cell5);
		table5.addCell(new Phrase());

		List<DirectorshipsEntity> directorshipsEntities = directorshipsRepository.findByAdvisorId(id);

		for (int i = 0; i < directorshipsEntities.size(); i++) {
			if (directorshipsEntities.get(i).getShareholder().equals("Y")) {
				cell5.setPhrase(new Phrase(
						"Are you or your spouse/partner a shareholder in any other Financial Services Company where your shareholding exceeds 10% of total Shares issued",
						font));
				table5.addCell(cell5);
				table5.addCell(new Phrase(directorshipsEntities.get(i).getShareholder(), font1));

				cell5.setPhrase(new Phrase("Firm Name", font));
				table5.addCell(cell5);
				table5.addCell(new Phrase(directorshipsEntities.get(i).getFirmName(), font1));

				cell5.setPhrase(new Phrase("Nature of business", font));
				table5.addCell(cell5);
				table5.addCell(new Phrase(directorshipsEntities.get(i).getNatureOfBusiness(), font1));

				cell5.setPhrase(new Phrase("Role in business", font));
				table5.addCell(cell5);
				table5.addCell(new Phrase(directorshipsEntities.get(i).getRoleInBusiness(), font1));

				cell5.setPhrase(new Phrase("shareholder in any other Financial Services Company From", font));
				table5.addCell(cell5);
				table5.addCell(new Phrase(String.valueOf(directorshipsEntities.get(i).getDateFrom()), font1));

				cell5.setPhrase(new Phrase("shareholder in any other Financial Services Company To", font));
				table5.addCell(cell5);
				table5.addCell(new Phrase(String.valueOf(directorshipsEntities.get(i).getDateTo()), font1));

			} else {
				cell5.setPhrase(new Phrase(
						"Are you or your spouse/partner a shareholder in any other Financial Services Company where your shareholding exceeds 10% of total Shares issued",
						font));
				table5.addCell(cell5);
				table5.addCell(new Phrase(directorshipsEntities.get(i).getShareholder(), font1));
			}

		}

		document.add(table5);

		// EMPLOYEEMNET History

		float columwidth6[] = { 400f, 300f };
		PdfPTable table6 = new PdfPTable(columwidth6);
		// table1.setWidthPercentage(80f); //109f
		table6.setSpacingBefore(7);// 8
		table6.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table6.getDefaultCell().setBorder(0);
		//
		PdfPCell cell6 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell6.setPadding(5);

		cell6.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell6.setPhrase(new Phrase("EMPLOYMENT HISTORY", subHead));
		table6.addCell(cell6);
		table6.addCell(new Phrase());

		EmploymentHistroryEntity employmentHistroryEntity = employmentHistroryRepository.findByAdvisorId(id);

		cell6.setPhrase(new Phrase("Employer Name", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getCurrentFirm(), font1));

		cell6.setPhrase(new Phrase("Period of employment From", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(String.valueOf(employmentHistroryEntity.getPeriodEmploymentFrom()), font1));

		cell6.setPhrase(new Phrase("Period of employment To", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(String.valueOf(employmentHistroryEntity.getPeriodEmploymentTo()), font1));

		cell6.setPhrase(new Phrase("Position Held", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getPositionHeld(), font1));
		if (employmentHistroryEntity.getFcaRegulated().equals("Y")) {
			cell6.setPhrase(new Phrase("Employer FCA Regulated", font));
			table6.addCell(cell6);
			table6.addCell(new Phrase(
					employmentHistroryEntity.getFcaRegulated() + "\r\n" + employmentHistroryEntity.getFirmFacNumber(),
					font1));
		} else {
			cell6.setPhrase(new Phrase("Employer FCA Regulated", font));
			table6.addCell(cell6);
			table6.addCell(new Phrase(employmentHistroryEntity.getFcaRegulated(), font1));
		}
		cell6.setPhrase(new Phrase("Is this firm currently an appointed representative", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getAppointedRepresentative(), font1));

		cell6.setPhrase(new Phrase("Employment Status", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getEmploymentStatus(), font1));

		cell6.setPhrase(new Phrase("Principal Name", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getPrincipalName(), font1));

		cell6.setPhrase(new Phrase(
				"Did the firm have any other principals during your employment? If so, please provide details below",
				font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getPrincipalsDuringEmployment(), font1));

		cell6.setPhrase(new Phrase("Postcode", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getPostcode(), font1));

		cell6.setPhrase(new Phrase("Address ", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getAddress(), font1));

		cell6.setPhrase(new Phrase("May we contact this firm and their principal for a reference now", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getReferenceNow(), font1));

		cell6.setPhrase(new Phrase("Reference Email", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getReferenceEmail(), font1));

		cell6.setPhrase(new Phrase("Reference Phone", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getReferencePhone(), font1));

		cell6.setPhrase(new Phrase("Contact Person", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(employmentHistroryEntity.getContactPerson(), font1));

		document.add(table6);

		// Previous Frim Pdf

		float columwidth7[] = { 400f, 300f };
		PdfPTable table7 = new PdfPTable(columwidth7);
		// table1.setWidthPercentage(80f); //109f
		table7.setSpacingBefore(7);// 8
		table7.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table7.getDefaultCell().setBorder(0);
		//
		PdfPCell cell7 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell7.setPadding(5);

		cell7.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell7.setPhrase(new Phrase("PREVIOUS FIRMS", subHead));
		table7.addCell(cell7);
		table7.addCell(new Phrase());

		List<PreviousFirmEntity> previousFirmEntities = previousFirmRepository.findByAdvisorId(id);

		for (int i = 0; i < previousFirmEntities.size(); i++) {

			cell7.setPhrase(new Phrase("Previous Firm Name", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getFirmName(), font1));

			cell7.setPhrase(new Phrase("Period of employment From", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(String.valueOf(previousFirmEntities.get(i).getPeriodOfEmploymentFrom()), font1));

			cell7.setPhrase(new Phrase("Period of employment To", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(String.valueOf(previousFirmEntities.get(i).getPeriodOfEmploymentTo()), font1));

			cell7.setPhrase(new Phrase("Position Held ", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getPositionHeld(), font1));

			if (previousFirmEntities.get(i).getFcaRegulated().equals("Y")) {

				cell7.setPhrase(new Phrase("Employer FCA Regulated", font));
				table7.addCell(cell7);
				table7.addCell(new Phrase(previousFirmEntities.get(i).getFcaRegulated(), font1));

				cell7.setPhrase(new Phrase("Firm FCA Number", font));
				table7.addCell(cell7);
				table7.addCell(new Phrase(previousFirmEntities.get(i).getFirmFcaNumber(), font1));
			} else {
				cell7.setPhrase(new Phrase("Employer FCA Regulated", font));
				table7.addCell(cell7);
				table7.addCell(new Phrase(previousFirmEntities.get(i).getFcaRegulated(), font1));
			}

			cell7.setPhrase(new Phrase("Employment Status", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getEmploymentStatus(), font1));

			cell7.setPhrase(new Phrase("Postcode", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getPostcode(), font1));

			cell7.setPhrase(new Phrase("Previous Frim Address", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getAddress(), font1));

			cell7.setPhrase(new Phrase(
					"Did the firm have any other principals during your employment? If so, please provide details below",
					font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getEmploymentPrincipal(), font1));

			cell7.setPhrase(new Phrase("Reason for leaving", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getReasonForLeaving(), font1));

			cell7.setPhrase(new Phrase("Please provide details", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getProvideDetails(), font1));

			cell7.setPhrase(new Phrase(
					"Please provide details of any gaps in your employment history, ensuring that all dates over the past 10 years are accounted for",
					font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getGapsEmploymentHistory(), font1));

			cell7.setPhrase(new Phrase("May we contact the firm and their principal for a reference now", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getReferenceNow(), font1));

			cell7.setPhrase(new Phrase("Reference Email", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getReferenceEmail(), font1));

			cell7.setPhrase(new Phrase("Reference Phone", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getReferencePhone(), font1));

			cell7.setPhrase(new Phrase("Contact Person", font));
			table7.addCell(cell7);
			table7.addCell(new Phrase(previousFirmEntities.get(i).getContactPerson(), font1));

		}

		document.add(table7);

		// Qualification pdf

		float columwidth8[] = { 400f, 300f };
		PdfPTable table8 = new PdfPTable(columwidth8);
		// table1.setWidthPercentage(80f); //109f
		table8.setSpacingBefore(7);// 8
		table8.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table8.getDefaultCell().setBorder(0);
		//
		PdfPCell cell8 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell8.setPadding(5);

		cell8.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell8.setPhrase(new Phrase("QUALIFICATIONS", subHead));
		table8.addCell(cell8);
		table8.addCell(new Phrase());

		QualificationsEntity qualificationsEntity = qualificationsRepository.findByAdvisorId(id);

		cell8.setPhrase(new Phrase("Educational Qualification", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getEduQual(), font1));

		cell8.setPhrase(new Phrase("Educational Qualification Date Attained ", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(String.valueOf(qualificationsEntity.getEduQualDateAttained()), font1));

		cell8.setPhrase(new Phrase("CeMap", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getCemap(), font1));

		cell8.setPhrase(new Phrase("CeMap Date Attained", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(String.valueOf(qualificationsEntity.getCemapDateAttained()), font1));

		cell8.setPhrase(new Phrase("MAQ", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getMaq(), font1));

		cell8.setPhrase(new Phrase("MAQ Date Attained", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(String.valueOf(qualificationsEntity.getMaqDateAttained()), font1));

		cell8.setPhrase(new Phrase("CeMap Bridge", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getCemapBridge(), font1));

		cell8.setPhrase(new Phrase("CeMap Bridge Date Attained", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(String.valueOf(qualificationsEntity.getCemapBridgeDateAttained()), font1));

		cell8.setPhrase(new Phrase("FPC/CeFA", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getFpcCefa(), font1));

		cell8.setPhrase(new Phrase("FPC/CeFA Date Attained", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(String.valueOf(qualificationsEntity.getFpcCefaDateAttained()), font1));

		cell8.setPhrase(new Phrase("CF1/CF6", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getCflCf6(), font1));

		cell8.setPhrase(new Phrase("CF1/CF6 Date Attained", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(String.valueOf(qualificationsEntity.getCflCf6DateAttained()), font1));

		cell8.setPhrase(new Phrase("Other", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getOtherRow1Col1(), font1));

		cell8.setPhrase(new Phrase(qualificationsEntity.getOtherRow1Col1() + "Date Attained", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getOtherRow2Col1(), font1));

		cell8.setPhrase(new Phrase("Other", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getOtherRow1Col2(), font1));

		cell8.setPhrase(new Phrase(qualificationsEntity.getOtherRow1Col2() + "Date Attained", font));
		table8.addCell(cell8);
		table8.addCell(new Phrase(qualificationsEntity.getOtherRow2Col2(), font1));

		document.add(table8);

		// SalesInfo pdf

		float columwidth9[] = { 400f, 300f };
		PdfPTable table9 = new PdfPTable(columwidth9);
		// table1.setWidthPercentage(80f); //109f
		table9.setSpacingBefore(7);// 8
		table9.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table9.getDefaultCell().setBorder(0);
		//
		PdfPCell cell9 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell9.setPadding(5);

		cell9.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell9.setPhrase(new Phrase("SALES INFORMATION", subHead));
		table9.addCell(cell);
		table9.addCell(new Phrase());

		SalesInfoEntity salesInfoEntity = salesInfoRepository.findByAdvisorId(id);

		if (salesInfoEntity.getMortgageAdvisor().equals("Y")) {
			cell9.setPhrase(new Phrase("Have you previously worked as a Financial or Mortgage Advisor", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getMortgageAdvisor(), font1));

			cell9.setPhrase(new Phrase("Residential Mortgages (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getResidentialMortgages12(), font1));

			cell9.setPhrase(new Phrase("Residential Mortgages (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getResidentialMortgages24(), font1));

			cell9.setPhrase(new Phrase("Buy to Let (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getBuyToLet12(), font1));

			cell9.setPhrase(new Phrase("Buy to Let (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getBuyToLet24(), font1));

			cell9.setPhrase(new Phrase("Equity Release (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getEquityRelease12(), font1));

			cell9.setPhrase(new Phrase("Equity Release (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getEquityRelease24(), font1));

			cell9.setPhrase(new Phrase("Commercial/Business (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getCommercialBusiness12(), font1));

			cell9.setPhrase(new Phrase("Commercial/Business (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getCommercialBusiness24(), font1));

			cell9.setPhrase(new Phrase("Bridging (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getBridging12(), font1));

			cell9.setPhrase(new Phrase("Bridging (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getBridging24(), font1));

			cell9.setPhrase(new Phrase("Second Charge (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getSecondCharge12(), font1));

			cell9.setPhrase(new Phrase("Second Charge (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getSecondCharge24(), font1));

			cell9.setPhrase(new Phrase("Private Medical Insurance (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getPrivateMedicalInsurance12(), font1));

			cell9.setPhrase(new Phrase("Private Medical Insurance (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getPrivateMedicalInsurance24(), font1));

			cell9.setPhrase(new Phrase("Mortgage Protection (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getMortgageProtection12(), font1));

			cell9.setPhrase(new Phrase("Mortgage Protection (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getMortgageProtection24(), font1));

			cell9.setPhrase(new Phrase("Income Protection (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getIncomeProtection12(), font1));

			cell9.setPhrase(new Phrase("Income Protection (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getIncomeProtection24(), font1));

			cell9.setPhrase(new Phrase("Business Protection (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getBusinessProtection12(), font1));

			cell9.setPhrase(new Phrase("Business Protection (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getBusinessProtection24(), font1));

			cell9.setPhrase(new Phrase("Home Insurance (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getHomeInsurance12(), font1));

			cell9.setPhrase(new Phrase("Home Insurance (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getHomeInsurance24(), font1));

			cell9.setPhrase(new Phrase("Payment Protection Insurance (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getPaymentProtectionInsurance12(), font1));

			cell9.setPhrase(new Phrase("Payment Protection Insurance (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getPaymentProtectionInsurance24(), font1));

			//
			cell9.setPhrase(new Phrase("Total Turnover (no of cases) in 12 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getTotalTurnover12(), font1));

			cell9.setPhrase(new Phrase("Total Turnover (no of cases) in 24 months", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getTotalTurnover24(), font1));

			cell9.setPhrase(new Phrase("Please provide your persistency 12 months rates", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getPersistency12(), font1));

			cell9.setPhrase(new Phrase("Please provide your persistency 24 months rates", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getPersistency24(), font1));

		} else {
			cell9.setPhrase(new Phrase("Have you previously worked as a Financial or Mortgage Advisor", font));
			table9.addCell(cell9);
			table9.addCell(new Phrase(salesInfoEntity.getMortgageAdvisor(), font1));
		}

		document.add(table9);
		// Creatinf financial Pdf

		float columwidth10[] = { 400f, 300f };
		PdfPTable table10 = new PdfPTable(columwidth10);
		// table1.setWidthPercentage(80f); //109f
		table10.setSpacingBefore(7);// 8
		table10.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table10.getDefaultCell().setBorder(0);
		//
		PdfPCell cell10 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell10.setPadding(5);

		cell10.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell10.setPhrase(new Phrase("FINANCIAL INFORMATION", subHead));
		table10.addCell(cell10);
		table10.addCell(new Phrase());

		FinancialInfoEntity financialInfoEntity = financialInfoRepository.findByAdvisorId(id);

		cell10.setPhrase(new Phrase("Principle Residence", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getPrincipleResidence(), font1));

		cell10.setPhrase(new Phrase("Other Properties", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getOtherProperties(), font1));

		cell10.setPhrase(new Phrase("Bank Accounts", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getBankAccounts(), font1));

		cell10.setPhrase(new Phrase("Savings", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getSavings(), font1));

		cell10.setPhrase(new Phrase("Investments", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getInvestments(), font1));

		cell10.setPhrase(new Phrase("Total Assets", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getTotalAssets(), font1));

		cell10.setPhrase(new Phrase("Mortgage", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getMortgage(), font1));

		cell10.setPhrase(new Phrase("Other Mortgages", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getOtherMortgages(), font1));

		cell10.setPhrase(new Phrase("Loans", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getLoans(), font1));

		cell10.setPhrase(new Phrase("Hire Purchase", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getHirePurchase(), font1));

		cell10.setPhrase(new Phrase("Payment Arrangements (eg CCJs/ IVAs)", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getPaymentArrangements(), font1));

		cell10.setPhrase(new Phrase("Industry Debt", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getIndustryDebt(), font1));

		cell10.setPhrase(new Phrase("Total Liabilities", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(financialInfoEntity.getTotalLiabilities(), font1));

		cell10.setPhrase(new Phrase("Net Assets / Liabilities", font));
		table10.addCell(cell10);
		table10.addCell(new Phrase(String.valueOf(Integer.parseInt(financialInfoEntity.getTotalAssets())
				- Integer.parseInt(financialInfoEntity.getTotalLiabilities())), font1));

		document.add(table10);
		// Property pdf

		float columwidth11[] = { 400f, 300f };
		PdfPTable table11 = new PdfPTable(columwidth11);
		// table1.setWidthPercentage(80f); //109f
		table11.setSpacingBefore(7);// 8
		table11.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table11.getDefaultCell().setBorder(0);
		//
		PdfPCell cell11 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell11.setPadding(5);

		cell11.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell11.setPhrase(new Phrase("FINANCIAL PROPERTY", subHead));
		table11.addCell(cell11);
		table11.addCell(new Phrase());

		List<FinancialPropertyEntity> financialPropertyEntities = financialPropertyRepository
				.findByFinancialIdAndAdvisorId(financialInfoEntity.getId(), id);

		for (int i = 0; i < financialPropertyEntities.size(); i++) {
			cell11.setPhrase(new Phrase("Financial Property Name", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialPropertyEntities.get(i).getPropertyName(), font1));

			cell11.setPhrase(new Phrase("Financial Property Type", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialPropertyEntities.get(i).getPropertyType(), font1));

			cell11.setPhrase(new Phrase("Postcode", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialPropertyEntities.get(i).getPostcode(), font1));

			cell11.setPhrase(new Phrase("Value", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialPropertyEntities.get(i).getValue(), font1));

			cell11.setPhrase(new Phrase("Mortgage", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialPropertyEntities.get(i).getMortgage(), font1));

		}

		cell11.setPhrase(new Phrase("Full Name", font));
		table11.addCell(cell11);
		table11.addCell(new Phrase(financialInfoEntity.getFullName(), font1));

		cell11.setPhrase(new Phrase("Email ID", font));
		table11.addCell(cell11);
		table11.addCell(new Phrase(financialInfoEntity.getEmailId(), font1));

		cell11.setPhrase(new Phrase("Phone No", font));
		table11.addCell(cell11);
		table11.addCell(new Phrase(financialInfoEntity.getPhoneNo(), font1));

		if (financialInfoEntity.getMortgageInPlace().equals("Y")) {
			cell11.setPhrase(new Phrase("Do you have a Mortgage in place", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getMortgageInPlace(), font1));

			cell11.setPhrase(new Phrase("Property Value", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getPropertyValue(), font1));

			cell11.setPhrase(new Phrase("Outstanding Value", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getOutstandingValue(), font1));

			cell11.setPhrase(new Phrase("Re-Mortgage Date", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(String.valueOf(financialInfoEntity.getReMortgageDate()), font1));

			cell11.setPhrase(new Phrase("Mortgage Lender", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getMortgageLender(), font1));

			cell11.setPhrase(new Phrase("Current Rate of Interest", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getRateOfInterest(), font1));

			cell11.setPhrase(new Phrase("Outstanding Term", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getOutstandingTerm(), font1));

			cell11.setPhrase(new Phrase("Monthly Payment", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getMonthlyPayment(), font1));
		} else {
			cell11.setPhrase(new Phrase("Do you have a Mortgage in place", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getMortgageInPlace(), font1));
		}
		cell11.setPhrase(new Phrase("Do you have a Will", font));
		table11.addCell(cell11);
		table11.addCell(new Phrase(financialInfoEntity.getHaveAWill(), font1));

		if (financialInfoEntity.getProtection().equals("Y")) {
			cell11.setPhrase(new Phrase("Have you got any Protection Product", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getProtection(), font1));

			cell11.setPhrase(new Phrase("Life Cover", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase("Amount :" + financialInfoEntity.getLifeCoverAmount() + "\r\n" + "Tearm/Age :"
					+ financialInfoEntity.getLifeCoverTerm(), font1));

			cell11.setPhrase(new Phrase("Critical Illness Cover", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase("Amount :" + financialInfoEntity.getCriticalIllnessAmount() + "\r\n"
					+ "Tearm/Age :" + financialInfoEntity.getCriticalIllnessTerm(), font1));

			cell11.setPhrase(new Phrase("Income Protection", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase("Amount :" + financialInfoEntity.getIncomeProtectionAmount() + "\r\n"
					+ "Tearm/Age :" + financialInfoEntity.getIncomeProtectionTerm(), font1));

			cell11.setPhrase(new Phrase("Relevant Life", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase("Amount :" + financialInfoEntity.getRelevantLifeAmount() + "\r\n" + "Tearm/Age :"
					+ financialInfoEntity.getRelevantLifeTerm(), font1));

			cell11.setPhrase(new Phrase("Health Insurance", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase("Amount :" + financialInfoEntity.getHealthInsuranceAmount() + "\r\n"
					+ "Tearm/Age :" + financialInfoEntity.getHealthInsuranceTerm(), font1));

		} else {
			cell11.setPhrase(new Phrase("Have you got any Protection Product", font));
			table11.addCell(cell11);
			table11.addCell(new Phrase(financialInfoEntity.getProtection(), font1));
		}

		document.add(table11);

		// PersonalDetailsEntity pdf

		float columwidth12[] = { 400f, 300f };
		PdfPTable table12 = new PdfPTable(columwidth12);
		// table1.setWidthPercentage(80f); //109f
		table12.setSpacingBefore(7);// 8
		table12.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table12.getDefaultCell().setBorder(0);
		//
		PdfPCell cell12 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell12.setPadding(5);

		cell12.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell12.setPhrase(new Phrase("PERSONAL DETAILS", subHead));
		table12.addCell(cell12);
		table12.addCell(new Phrase());

		PersonalDetailsEntity personalDetailsEntity = personalDetailsRepository.findByAdvisorId(id);
		cell12.setPhrase(new Phrase("Full Name", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getName(), font1));

		cell12.setPhrase(new Phrase("Job title", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getJobTitle(), font1));

		cell12.setPhrase(new Phrase("Start Date", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(String.valueOf(personalDetailsEntity.getStartDate()), font1));

		cell12.setPhrase(new Phrase("Date of birth", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(String.valueOf(personalDetailsEntity.getDateOfBirth()), font1));

		cell12.setPhrase(new Phrase("Home Telephone", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getHomeTelephone(), font1));

		cell12.setPhrase(new Phrase("Mobile", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getMobile(), font1));

		cell12.setPhrase(new Phrase("Email Address", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getEmailAddress(), font1));

		cell12.setPhrase(new Phrase("NI number", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getNiNumber(), font1));

		cell12.setPhrase(new Phrase("Bank name", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getBankName(), font1));

		cell12.setPhrase(new Phrase("Sort code", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getSortCode(), font1));

		cell12.setPhrase(new Phrase("Account number", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(String.valueOf(personalDetailsEntity.getAccountNumber()), font1));

		cell12.setPhrase(new Phrase("Bank address", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(String.valueOf(personalDetailsEntity.getBankAddress()), font1));

		cell12.setPhrase(new Phrase("Kin / emergency contact Name", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getKinName(), font1));

		cell12.setPhrase(new Phrase("Kin Relationship", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getRelationship(), font1));

		cell12.setPhrase(new Phrase("Kin Home Telephone", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getKinTelephone(), font1));

		cell12.setPhrase(new Phrase("Kin Mobile", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getKinMobile(), font1));

		cell12.setPhrase(new Phrase("Kin Address", font));
		table12.addCell(cell12);
		table12.addCell(new Phrase(personalDetailsEntity.getKinAddress(), font1));

		document.add(table12);

		// MedicalDetailsEntity pdf

		float columwidth13[] = { 400f, 300f };
		PdfPTable table13 = new PdfPTable(columwidth13);
		// table1.setWidthPercentage(80f); //109f
		table13.setSpacingBefore(7);// 8
		table13.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table13.getDefaultCell().setBorder(0);
		//
		PdfPCell cell13 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell13.setPadding(5);

		cell13.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell13.setPhrase(new Phrase("MEDICAL DETAILS", subHead));
		table13.addCell(cell13);
		table13.addCell(new Phrase());

		MedicalDetailsEntity medicalDetailsEntity = medicalDetailsRepository.findByAdvisorId(id);

		cell13.setPhrase(new Phrase("Medical Questionnaire Name", font));
		table13.addCell(cell13);
		table13.addCell(new Phrase(medicalDetailsEntity.getMedicalName(), font1));

		cell13.setPhrase(new Phrase("Address", font));
		table13.addCell(cell13);
		table13.addCell(new Phrase(medicalDetailsEntity.getMedicalAddress(), font1));

		cell13.setPhrase(new Phrase("Phone Number", font));
		table13.addCell(cell13);
		table13.addCell(new Phrase(medicalDetailsEntity.getMedicalPhone(), font1));

		cell13.setPhrase(new Phrase("Date of birth", font));
		table13.addCell(cell13);
		table13.addCell(new Phrase(String.valueOf(medicalDetailsEntity.getMedicalDateOfBirth()), font1));

		cell13.setPhrase(new Phrase(
				"How many days / periods of absence have you had from work in the last two years? Days: Periods",
				font));
		table13.addCell(cell13);
		table13.addCell(new Phrase(
				medicalDetailsEntity.getAbsenceFromWorkDays() + ":" + medicalDetailsEntity.getAbsenceFromWorkPeriods(),
				font1));

		cell13.setPhrase(new Phrase("Do you wear glasses", font));
		table13.addCell(cell13);
		table13.addCell(new Phrase(medicalDetailsEntity.getWearGlasses(), font1));

		if (medicalDetailsEntity.getAnyMedication().equals("Y")) {
			cell13.setPhrase(new Phrase("Are you currently taking, or have you been prescribed any medication", font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getAnyMedication(), font1));

			cell13.setPhrase(
					new Phrase("If you have answered yes to any of the above, please give further details", font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getDisabilityFurtherDetails(), font1));

		} else {
			cell13.setPhrase(new Phrase("Are you currently taking, or have you been prescribed any medication", font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getAnyMedication(), font1));
		}
		if (medicalDetailsEntity.getPhysicalMentalCondition().equals("Y")) {
			cell13.setPhrase(new Phrase("Have you ever suffered from any physical or mental condition", font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getPhysicalMentalCondition(), font1));

			cell13.setPhrase(
					new Phrase("If you have answered yes to any of the above, please give further details", font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getDisabilityFurtherDetails(), font1));
		} else {
			cell13.setPhrase(new Phrase("Have you ever suffered from any physical or mental condition", font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getPhysicalMentalCondition(), font1));
		}

		if (medicalDetailsEntity.getSufferredInjury().equals("Y")) {
			cell13.setPhrase(new Phrase(
					"Have you ever suffered from any injury, illness, medical condition, or allergy that may affect your work",
					font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getSufferredInjury(), font1));

			cell13.setPhrase(
					new Phrase("If you have answered yes to any of the above, please give further details", font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getDisabilityFurtherDetails(), font1));
		} else {
			cell13.setPhrase(new Phrase(
					"Have you ever suffered from any injury, illness, medical condition, or allergy that may affect your work",
					font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getSufferredInjury(), font1));
		}
		if (medicalDetailsEntity.getDisability().equals("Y")) {
			cell13.setPhrase(new Phrase("Do you consider yourself to have a disability", font1));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getDisability(), font1));

			cell13.setPhrase(
					new Phrase("If you have answered yes to any of the above, please give further details", font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getDisabilityFurtherDetails(), font1));
		} else {
			cell13.setPhrase(new Phrase("Do you consider yourself to have a disability", font));
			table13.addCell(cell13);
			table13.addCell(new Phrase(medicalDetailsEntity.getDisability(), font1));
		}

		document.add(table13);

		// Declaration Entity

		float columwidth14[] = { 400f, 300f };
		PdfPTable table14 = new PdfPTable(columwidth14);
		// table1.setWidthPercentage(80f); //109f
		table14.setSpacingBefore(7);// 8
		table14.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table14.getDefaultCell().setBorder(0);
		//
		PdfPCell cell14 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell14.setPadding(5);

		cell14.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell14.setPhrase(new Phrase("DECLARATION", subHead));
		table14.addCell(cell14);
		table14.addCell(new Phrase());

		DeclarationEntity declarationEntity = declarationRepository.findByAdvisorId(id);

		cell14.setPhrase(new Phrase("Declaration Post", font));
		table14.addCell(cell14);
		table14.addCell(new Phrase(declarationEntity.getPost(), font1));

		cell14.setPhrase(new Phrase("Declaration Phone", font));
		table14.addCell(cell14);
		table14.addCell(new Phrase(declarationEntity.getPhone(), font1));

		cell14.setPhrase(new Phrase("Declaration Sms", font));
		table14.addCell(cell14);
		table14.addCell(new Phrase(declarationEntity.getSms(), font1));

		cell14.setPhrase(new Phrase("Declaration Email", font));
		table14.addCell(cell14);
		table14.addCell(new Phrase(declarationEntity.getEmail(), font1));

		// cell1.setPhrase(new Phrase("Declaration Signature", font));
		// table1.addCell(cell1);

		// String data=declarationEntity.getSignature();
		// byte[] decodedBytes = Base64.getDecoder().decode(data);
		// table1.addCell(new String(decodedBytes));

		cell14.setPhrase(new Phrase("Declaration Name", font));
		table14.addCell(cell14);
		table14.addCell(new Phrase(declarationEntity.getPrintName(), font1));

		cell14.setPhrase(new Phrase("Declaration Date", font));
		table14.addCell(cell14);
		table14.addCell(new Phrase(String.valueOf(declarationEntity.getDate()), font1));

		cell14.setPhrase(new Phrase("Additional Notes", font));
		table14.addCell(cell14);
		table14.addCell(new Phrase(declarationEntity.getAdditionalNotes(), font1));

		document.add(table14);

		document.close();

		String base64String = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());

		System.out.println("_______________________________________________");
		System.out.println(base64String);
		System.out.println("_______________________________________________");

		EmployeeDocumentEntity empDoc = new EmployeeDocumentEntity();
		empDoc.setAdvisorId(id);
		empDoc.setDocumentType("APPLICATION_FORM");
		empDoc.setDocumentTitle("Application_Form.pdf");
		empDoc.setDocument(base64String);

		employeeDocumentRepository.save(empDoc);

		return empDoc;
	}

	@Override
	public CommonResponse addNotification(NotificationReq request) {
		NotificationEntity entity = new NotificationEntity();
		CommonResponse response = new CommonResponse();

		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		entity.setUserId(request.getUserId());
		entity.setTitle(request.getTitle());
		entity.setDescription(request.getDescription());
		entity.setType(request.getType());
		entity.setCreatedOn(request.getCreatedOn());
		entity.setCreatedBy(request.getCreatedBy());
		entity.setStatus(request.getStatus());

		entity = notificationRepository.save(entity);

		if (entity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public List<NotificationEntity> getNotifications(String userId) {
		List<NotificationEntity> response = notificationRepository.findAllByUserId(userId);
		return response;
	}

	@Override
	public CommonResponse markAsRead(String id) {
		CommonResponse response = new CommonResponse();
		// NotificationEntity entity = (NotificationEntity)
		// notificationRepository.findAllById(Collections.singleton(Long.valueOf(id)));
		NotificationEntity entity = notificationRepository.findAllById(Long.parseLong(id));
		entity.setStatus("READ");
		entity = notificationRepository.save(entity);
		if (entity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public CommonResponse deleteNotification(String id) {
		CommonResponse response = new CommonResponse();
		// NotificationEntity entity = (NotificationEntity)
		// notificationRepository.findAllById(Collections.singleton(Long.valueOf(id)));
		NotificationEntity entity = notificationRepository.findAllById(Long.parseLong(id));
		entity.setStatus("DELETED");
		// entity = notificationRepository.save( entity );
		notificationRepository.delete(entity);
		// if( entity != null) {
		response.setStatus("SUCCESS");
		response.setMessage("Deleted Successfully");
		// }
		// else{
		// response.setStatus("FAILED");
		// response.setMessage("Unable to save. Please try later");
		// }
		return response;
	}
	//
	// @Override
	// public void saveFile(MultipartFile[] files, String JSON_DATA) {
	// try {
	//
	// JSONObject jsonData = new JSONObject(JSON_DATA);
	// for (int i = 0; i < jsonData.length(); ++i) { // All Top Folders - Twice
	// JSONArray jsonArray = jsonData.getJSONArray("folder"+i);
	// for (int j = 0; j < jsonArray.length(); ++j) { // Separate Top Folders - Once
	// JSONObject folderJSON = jsonArray.getJSONObject(j);
	// FileModel parentModel = new FileModel(folderJSON.getString("directoryName"));
	// JSONArray categoryKeys = folderJSON.names();
	// int categorycount = 0;
	// for (int ck = 0; ck <= categoryKeys.length()-1; ++ck) {
	// if(categoryKeys.getString(ck).startsWith("category"))
	// categorycount++;
	// }
	// for (int cc = 0; cc < categorycount; ++cc) { // Category - Twice
	// JSONArray categoryArray = folderJSON.getJSONArray("category"+cc);
	// JSONObject categoryJSON = categoryArray.getJSONObject(0);
	// FileModel categoryModel = new
	// FileModel(categoryJSON.getString("directoryName"),parentModel);
	// parentModel.addChild(categoryModel);
	// JSONArray subCategoryKeys = categoryJSON.names();
	// int subCategorycount = 0;
	// for (int sck = 0; sck <= subCategoryKeys.length()-1; ++sck) {
	// if(subCategoryKeys.getString(sck).startsWith("subCategory"))
	// subCategorycount++;
	// }
	// for (int scc = 0; scc < subCategorycount; ++scc) { // SubCategory Under
	// Category Twice
	// JSONArray subCategoryArray = categoryJSON.getJSONArray("subCategory"+scc);
	// JSONObject subCategoryJSON = subCategoryArray.getJSONObject(0); // File1 &
	// File 2
	// FileModel subCategoryModel = new
	// FileModel(subCategoryJSON.getString("directoryName"),categoryModel);
	// categoryModel.addChild(subCategoryModel);
	// JSONArray filesArray = subCategoryJSON.getJSONArray("files");
	// for (int fa = 0; fa < filesArray.length(); ++fa) {
	// JSONObject filesJSON = filesArray.getJSONObject(fa);
	// FileModel filesModel = new FileModel("fileName"+fa,subCategoryModel);
	// subCategoryModel.addChild(filesModel);
	// filesModel.setFileName(filesJSON.getString("fileName"+fa));
	// String fileName = filesModel.getFileName();
	// if (fileName.contains("...")) {
	// throw new FileSaveException(FileErrors.INVALID_FILE + fileName);
	// }
	// for (MultipartFile multipartFile : files) {
	// if(multipartFile.getOriginalFilename().equals(fileName)){
	// String filename = StringUtils.cleanPath(multipartFile.getOriginalFilename());
	// String extension = StringUtils.getFilenameExtension(filename);
	// filesModel.setContentType(multipartFile.getContentType());
	// filesModel.setFileData(multipartFile.getBytes());
	// filesModel.setFileExtension(extension);
	// filesModel.setDeleted(false);
	// }
	// }
	// }
	// }
	// }
	// fileRepository.save(parentModel);
	// }
	// }
	// } catch (Exception e) {
	// throw new FileSaveException(FileErrors.FILE_NOT_STORED, e);
	// }
	// }
	//
	//
	// public void updateFile(MultipartFile[] files, String JSON_DATA) {
	// FileModel parentModel = null;
	// try {
	//
	// JSONObject jsonData = new JSONObject(JSON_DATA);
	// for (int i = 0; i < jsonData.length(); ++i) { // All Top Folders - Twice
	// JSONArray jsonArray = jsonData.getJSONArray("folder"+i);
	// for (int j = 0; j < jsonArray.length(); ++j) { // Separate Top Folders - Once
	// JSONObject folderJSON = jsonArray.getJSONObject(j);
	// parentModel =
	// fileRepository.findByFolderName(folderJSON.getString("directoryName"));
	// Set<FileModel> children = parentModel.getChildren();
	// for (FileModel child1 : children) {
	// for (FileModel child2 : child1.getChildren()) {
	// JSONArray categoryKeys = folderJSON.names();
	// int categorycount = 0;
	// for (int ck = 0; ck <= categoryKeys.length()-1; ++ck) {
	// if(categoryKeys.getString(ck).startsWith("category"))
	// categorycount++;
	// }
	// for (int cc = 0; cc < categorycount; ++cc) { // Category - Twice
	// JSONArray categoryArray = folderJSON.getJSONArray("category"+cc);
	// JSONObject categoryJSON = categoryArray.getJSONObject(0);
	// JSONArray subCategoryKeys = categoryJSON.names();
	// int subCategorycount = 0;
	// for (int sck = 0; sck <= subCategoryKeys.length()-1; ++sck) {
	// if(subCategoryKeys.getString(sck).startsWith("subCategory"))
	// subCategorycount++;
	// }
	// for (int scc = 0; scc < subCategorycount; ++scc) { // SubCategory Under
	// Category Twice
	// JSONArray subCategoryArray = categoryJSON.getJSONArray("subCategory"+scc);
	// JSONObject subCategoryJSON = subCategoryArray.getJSONObject(0); // File1 &
	// File 2
	// if(child2.getFolderName().equals(subCategoryJSON.getString("directoryName"))){
	// JSONArray filesArray = subCategoryJSON.getJSONArray("files");
	// for (FileModel filesModel : child2.getChildren()) {
	// if(filesModel.getFolderId().getId()==child2.getId()){
	// for (int fa = 0; fa < filesArray.length(); ++fa) {
	// JSONObject filesJSON = filesArray.getJSONObject(fa);
	// if(filesModel.getFolderName().equals("fileName"+fa)) {
	// filesModel.setFileName(filesJSON.getString("fileName"+fa));
	// String fileName = filesModel.getFileName();
	// if (fileName.contains("...")) {
	// throw new FileSaveException(FileErrors.INVALID_FILE + fileName);
	// }
	// for (MultipartFile multipartFile : files) {
	// if(multipartFile.getOriginalFilename().equals(fileName)){
	// String filename = StringUtils.cleanPath(multipartFile.getOriginalFilename());
	// String extension = StringUtils.getFilenameExtension(filename);
	// filesModel.setContentType(multipartFile.getContentType());
	// filesModel.setFileData(multipartFile.getBytes());
	// filesModel.setFileExtension(extension);
	// filesModel.setDeleted(false);
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// fileRepository.save(parentModel);
	// }
	// }
	// } catch (Exception e) {
	// throw new FileSaveException(FileErrors.FILE_NOT_STORED, e);
	// }
	// }
	//
	// public void deleteFile(String JSON_DATA) {
	// FileModel parentModel = null;
	// try {
	//
	// JSONObject jsonData = new JSONObject(JSON_DATA);
	// for (int i = 0; i < jsonData.length(); ++i) { // All Top Folders - Twice
	// JSONArray jsonArray = jsonData.getJSONArray("folder"+i);
	// for (int j = 0; j < jsonArray.length(); ++j) { // Separate Top Folders - Once
	// JSONObject folderJSON = jsonArray.getJSONObject(j);
	// parentModel =
	// fileRepository.findByFolderName(folderJSON.getString("directoryName"));
	// Set<FileModel> children = parentModel.getChildren();
	// for (FileModel child1 : children) {
	// for (FileModel child2 : child1.getChildren()) {
	// JSONArray categoryKeys = folderJSON.names();
	// int categorycount = 0;
	// for (int ck = 0; ck <= categoryKeys.length()-1; ++ck) {
	// if(categoryKeys.getString(ck).startsWith("category"))
	// categorycount++;
	// }
	// for (int cc = 0; cc < categorycount; ++cc) { // Category - Twice
	// JSONArray categoryArray = folderJSON.getJSONArray("category"+cc);
	// JSONObject categoryJSON = categoryArray.getJSONObject(0);
	// JSONArray subCategoryKeys = categoryJSON.names();
	// int subCategorycount = 0;
	// for (int sck = 0; sck <= subCategoryKeys.length()-1; ++sck) {
	// if(subCategoryKeys.getString(sck).startsWith("subCategory"))
	// subCategorycount++;
	// }
	// for (int scc = 0; scc < subCategorycount; ++scc) { // SubCategory Under
	// Category Twice
	// JSONArray subCategoryArray = categoryJSON.getJSONArray("subCategory"+scc);
	// JSONObject subCategoryJSON = subCategoryArray.getJSONObject(0); // File1 &
	// File 2
	// if(child2.getFolderName().equals(subCategoryJSON.getString("directoryName"))){
	// JSONArray filesArray = subCategoryJSON.getJSONArray("files");
	// for (FileModel filesModel : child2.getChildren()) {
	// if(filesModel.getFolderId().getId()==child2.getId()){
	// for (int fa = 0; fa < filesArray.length(); ++fa) {
	// JSONObject filesJSON = filesArray.getJSONObject(fa);
	// if(filesModel.getFolderName().equals("fileName"+fa)) {
	// filesModel.setFileName(filesJSON.getString("fileName"+fa));
	// String fileName = filesModel.getFileName();
	// if (fileName.contains("...")) {
	// throw new FileSaveException(FileErrors.INVALID_FILE + fileName);
	// }
	// if(filesModel.getFileName().equals(fileName)){
	// filesModel.setDeleted(true);
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// fileRepository.save(parentModel);
	// }
	// }
	// } catch (Exception e) {
	// throw new FileSaveException(FileErrors.FILE_NOT_STORED, e);
	// }
	// }
	//
	// public FileResponse getFile(String JSON_DATA) {
	// FileModel parentModel = null;
	// FileResponse response = null;
	// try {
	//
	// JSONObject jsonData = new JSONObject(JSON_DATA);
	// for (int i = 0; i < jsonData.length(); ++i) { // All Top Folders - Twice
	// JSONArray jsonArray = jsonData.getJSONArray("folder"+i);
	// for (int j = 0; j < jsonArray.length(); ++j) { // Separate Top Folders - Once
	// JSONObject folderJSON = jsonArray.getJSONObject(j);
	// parentModel =
	// fileRepository.findByFolderName(folderJSON.getString("directoryName"));
	// Set<FileModel> children = parentModel.getChildren();
	// for (FileModel child1 : children) {
	// for (FileModel child2 : child1.getChildren()) {
	// JSONArray categoryKeys = folderJSON.names();
	// int categorycount = 0;
	// for (int ck = 0; ck <= categoryKeys.length()-1; ++ck) {
	// if(categoryKeys.getString(ck).startsWith("category"))
	// categorycount++;
	// }
	// for (int cc = 0; cc < categorycount; ++cc) { // Category - Twice
	// JSONArray categoryArray = folderJSON.getJSONArray("category"+cc);
	// JSONObject categoryJSON = categoryArray.getJSONObject(0);
	// JSONArray subCategoryKeys = categoryJSON.names();
	// int subCategorycount = 0;
	// for (int sck = 0; sck <= subCategoryKeys.length()-1; ++sck) {
	// if(subCategoryKeys.getString(sck).startsWith("subCategory"))
	// subCategorycount++;
	// }
	// for (int scc = 0; scc < subCategorycount; ++scc) { // SubCategory Under
	// Category Twice
	// JSONArray subCategoryArray = categoryJSON.getJSONArray("subCategory"+scc);
	// JSONObject subCategoryJSON = subCategoryArray.getJSONObject(0); // File1 &
	// File 2
	// if(child2.getFolderName().equals(subCategoryJSON.getString("directoryName"))){
	// JSONArray filesArray = subCategoryJSON.getJSONArray("files");
	// for (FileModel filesModel : child2.getChildren()) {
	// if(filesModel.getFolderId().getId()==child2.getId()){
	// for (int fa = 0; fa < filesArray.length(); ++fa) {
	// JSONObject filesJSON = filesArray.getJSONObject(fa);
	// if(filesModel.getFolderName().equals("fileName"+fa)) {
	// filesModel.setFileName(filesJSON.getString("fileName"+fa));
	// String fileName = filesModel.getFileName();
	// if (fileName.contains("...")) {
	// throw new FileSaveException(FileErrors.INVALID_FILE + fileName);
	// }
	// if(filesModel.getFileName().equals(fileName) &&
	// filesModel.isDeleted()==false){
	// response = new FileResponse();
	// response.setMessage("File Downloaded Successfully");
	// String encodeToString =
	// Base64.getEncoder().encodeToString(filesModel.getFileData());
	// response.setFileData(encodeToString);
	// response.setContentType(filesModel.getContentType());
	// response.setFileExtension(filesModel.getFileExtension());
	// return response;
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// }
	// } catch (Exception e) {
	// throw new FileSaveException(FileErrors.FILE_NOT_STORED, e);
	// }
	// return response;
	// }
	//
	// public FileDetails getJson(String fileJson, MultipartFile file) {
	// FileDetails fileDetails = new FileDetails();
	// try {
	// ObjectMapper objectMapper = new ObjectMapper();
	// fileDetails = objectMapper.readValue(fileJson, FileDetails.class);
	// } catch (IOException err) {
	// System.out.printf("Error", err.toString());
	// }
	// return fileDetails;
	// }
	//
	// public static void copyNonNullProperties(Object src, Object target) {
	// BeanUtils.copyProperties(src, target, getNullPropertyNames(src));
	// }
	//
	// public static String[] getNullPropertyNames (Object source) {
	// final BeanWrapper src = new BeanWrapperImpl(source);
	// java.beans.PropertyDescriptor[] pds = src.getPropertyDescriptors();
	//
	// Set<String> emptyNames = new HashSet<String>();
	// for(java.beans.PropertyDescriptor pd : pds) {
	// Object srcValue = src.getPropertyValue(pd.getName());
	// if (srcValue == null) emptyNames.add(pd.getName());
	// }
	// String[] result = new String[emptyNames.size()];
	// return emptyNames.toArray(result);
	// }

	public EmployeeDocumentEntity interviewExport(String advisorId) throws IOException {

		AdvisorEntity advisorEntities = advisorRepository.findByAdvisorId(advisorId);
		CommonResponse response1 = new CommonResponse();

		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

		Document document = new Document(PageSize.A4);
		// PdfWriter.getInstance(document, response.getOutputStream());
		PdfWriter.getInstance(document, byteArrayOutputStream);
		// opening the documnet
		document.open();

		// Font
		Font fontTitle = FontFactory.getFont(FontFactory.COURIER);
		fontTitle.setSize(16);

		Image img = Image.getInstance("https://wmdev.theassay.co.uk/assets/img/wealthmax.png");
		img.scaleAbsolute(100f, 24f);
		document.add(img);

		Paragraph paragraph = new Paragraph("EMPLOYEE INTERVIEW FORM", fontTitle);
		// paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
		paragraph.setAlignment(Paragraph.ALIGN_CENTER);

		Font fontParagraph = FontFactory.getFont(FontFactory.HELVETICA);
		fontParagraph.setSize(12);

		document.add(paragraph);

		// Table
		float columwidth[] = { 300f, 300f };
		PdfPTable table = new PdfPTable(columwidth);
		table.setWidthPercentage(60f); // 109f
		table.setSpacingBefore(7);// 8
		table.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table.getDefaultCell().setBorder(0);

		// cell
		PdfPCell cell = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell.setPadding(5);
		cell.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);
		Font font = FontFactory.getFont(FontFactory.COURIER);
		font.setSize(10);
		font.setColor(Color.gray);

		Font font1 = FontFactory.getFont(FontFactory.COURIER);
		font1.setSize(10);
		font1.setColor(Color.lightGray);

		Font subHead = FontFactory.getFont(FontFactory.COURIER_BOLD);
		font1.setSize(12);
		font1.setColor(Color.black);

		cell.setPhrase(new Phrase("Name of Recruiting Manager", font));
		table.addCell(cell);
		table.addCell(new Phrase(advisorEntities.getRecruitingManager(), font1));

		cell.setPhrase(new Phrase("Full Name of Candidate ", font));
		table.addCell(cell);
		table.addCell(new Phrase(advisorEntities.getNameOfCandidate(), font1));

		cell.setPhrase(new Phrase("Date of meeting", font));
		table.addCell(cell);
		table.addCell(new Phrase(advisorEntities.getDomeeting(), font1));

		cell.setPhrase(new Phrase("Email ID", font));
		table.addCell(cell);
		table.addCell(new Phrase(advisorEntities.getEmailId(), font1));

		cell.setPhrase(new Phrase("Phone Number", font));
		table.addCell(cell);
		table.addCell(new Phrase(advisorEntities.getPhoneNo(), font1));

		cell.setPhrase(new Phrase("Designation", font));
		table.addCell(cell);
		table.addCell(new Phrase(advisorEntities.getDesignation(), font1));

		cell.setPhrase(new Phrase("Introducer", font));
		table.addCell(cell);
		table.addCell(new Phrase(advisorEntities.getIntroducerName(), font1));

		// cell.setPhrase(new Phrase("Reporting Manager", font));
		// table.addCell(cell);
		// table.addCell(advisorEntities);

		document.add(table);

		// New table
		float columwidth1[] = { 400f, 300f };
		PdfPTable table1 = new PdfPTable(columwidth1);
		// table1.setWidthPercentage(80f); //109f
		table1.setSpacingBefore(7);// 8
		table1.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table1.getDefaultCell().setBorder(0);
		//
		PdfPCell cell1 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell1.setPadding(5);

		cell1.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell1.setPhrase(new Phrase("PART 1 - CURRENT POSITION/ FUTURE ASPIRATION", subHead));
		table1.addCell(cell1);
		table1.addCell(new Phrase());

		cell1.setPhrase(
				new Phrase("Income-Approximately how much income have you earned over the past 12 months", font));
		table1.addCell(cell1);
		table1.addCell(new Phrase(String.valueOf(advisorEntities.getIncome()), font1));

		cell1.setPhrase(new Phrase("Income-Approximately how much income would you like to be earning per year", font));
		table1.addCell(cell1);
		table1.addCell(new Phrase(String.valueOf(advisorEntities.getIncomeToEarn()), font1));

		cell1.setPhrase(new Phrase(
				"Goals – Next 5 Years :what would you like to have achieved in your personal and business life", font));
		table1.addCell(cell1);
		table1.addCell(new Phrase(advisorEntities.getGoals(), font1));

		document.add(table1);

		// New table
		float columwidth2[] = { 400f, 300f };
		PdfPTable table2 = new PdfPTable(columwidth2);
		// table1.setWidthPercentage(80f); //109f
		table2.setSpacingBefore(7);// 8
		table2.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table2.getDefaultCell().setBorder(0);
		//
		PdfPCell cell2 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell2.setPadding(5);

		cell2.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell2.setPhrase(new Phrase("PART 2 – APPROACH STRATEGY", subHead));
		table2.addCell(cell2);
		table2.addCell(new Phrase());

		cell2.setPhrase(
				new Phrase("Where do you anticipate you will get your clients from? Please give details", font));
		table2.addCell(cell2);
		table2.addCell(new Phrase(advisorEntities.getClients(), font1));

		cell2.setPhrase(
				new Phrase("In what manner would you approach people that are not friends and family members", font));
		table2.addCell(cell2);
		table2.addCell(new Phrase(advisorEntities.getFamilyMembers(), font1));

		cell2.setPhrase(new Phrase("How would you go about asking for referrals & recommendations", font));
		table2.addCell(cell2);
		table2.addCell(new Phrase(advisorEntities.getReferrals(), font1));

		document.add(table2);

		// New table
		float columwidth3[] = { 400f, 300f };
		PdfPTable table3 = new PdfPTable(columwidth3);
		// table1.setWidthPercentage(80f); //109f
		table3.setSpacingBefore(7);// 8
		table3.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table3.getDefaultCell().setBorder(0);
		//
		PdfPCell cell3 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell3.setPadding(5);

		cell3.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell3.setPhrase(new Phrase("PART 3 – COMPETENCY QUESTIONS", subHead));
		table3.addCell(cell3);
		table3.addCell(new Phrase());

		cell3.setPhrase(new Phrase(
				"Explain how you build rapport with people? Can you give me an example of a time when you’ve done this effectively",
				font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getRapport(), font1));

		cell3.setPhrase(new Phrase(
				"Can you give an example of when you had to persuade someone to accept your point of view", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getPersuade(), font1));

		cell3.setPhrase(new Phrase("What does customer satisfaction mean to you", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getCustomerSatisfaction(), font1));

		cell3.setPhrase(new Phrase("What do you think people most want from an Wealthmax Protection Adviser", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getWealthmaxProtection(), font1));

		cell3.setPhrase(new Phrase("What would you do to ensure that you treat your customers fairly", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getFairly(), font1));

		cell3.setPhrase(new Phrase(
				"Give a work example of a time you have needed to learn a large amount of information and pass it on to someone else",
				font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getWorkExample(), font1));

		cell3.setPhrase(new Phrase("What motivates you and How do you handle problems or negativity in life", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getMotivates(), font1));

		cell3.setPhrase(new Phrase("Tell me about achievements that you are especially proud of", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getAchievements(), font1));

		cell3.setPhrase(new Phrase(
				"it’s raining, it’s cold, two appointments have cancelled and you have no further appointments planned, what would you do",
				font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getFurtherAppointments(), font1));

		cell3.setPhrase(new Phrase("What do you think you would find most enjoyable about the role", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getRole(), font1));

		cell3.setPhrase(
				new Phrase("Why do you think we should offer you a contract as an Wealthmax Protection Adviser", font));
		table3.addCell(cell3);
		table3.addCell(new Phrase(advisorEntities.getProtectionAdviser(), font1));

		document.add(table3);

		// New table
		float columwidth4[] = { 400f, 300f };
		PdfPTable table4 = new PdfPTable(columwidth4);
		// table1.setWidthPercentage(80f); //109f
		table4.setSpacingBefore(7);// 8
		table4.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table4.getDefaultCell().setBorder(0);
		//
		PdfPCell cell4 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		// text comt
		cell4.setPadding(5);

		cell4.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell4.setPhrase(new Phrase("PART 4 – INFORMATION FORM REVIEW/CLOSE-FILL BY MANAGER/INTERVIEWER", subHead));
		table4.addCell(cell4);
		table4.addCell(new Phrase());

		cell4.setPhrase(
				new Phrase("Gaps in work history – what they were doing and how they can substantiate this", font));
		table4.addCell(cell4);
		table4.addCell(new Phrase(advisorEntities.getSubstantiate(), font1));

		cell4.setPhrase(new Phrase("Reasons for leaving previous posts", font));
		table4.addCell(cell4);
		table4.addCell(new Phrase(advisorEntities.getReasons(), font1));

		cell4.setPhrase(new Phrase("Availability of referees and ensure all contact details are provided", font));
		table4.addCell(cell4);
		table4.addCell(new Phrase(advisorEntities.getReferees(), font1));

		cell4.setPhrase(new Phrase("Name of Introducer (if applicable)", font));
		table4.addCell(cell4);
		table4.addCell(new Phrase(advisorEntities.getIntroducerName(), font1));

		document.add(table4);

		// New table
		float columwidth5[] = { 400f, 300f };
		PdfPTable table5 = new PdfPTable(columwidth5);
		// table1.setWidthPercentage(80f); //109f
		table5.setSpacingBefore(7);// 8
		table5.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table5.getDefaultCell().setBorder(0);
		//
		PdfPCell cell5 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell5.setPadding(5);

		cell5.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell5.setPhrase(new Phrase("Face to Face Meeting Questionnaire : Review Checklist", subHead));
		table5.addCell(cell5);
		table5.addCell(new Phrase());

		cell5.setPhrase(new Phrase(
				"Does the candidate’s previous work history clearly demonstrate that they have progressed within their career indicating ambition and aspiration",
				font));
		table5.addCell(cell5);
		table5.addCell(new Phrase(advisorEntities.getAspiration(), font1));

		cell5.setPhrase(
				new Phrase("Is the candidate looking to build a professional career in financial Services", font));
		table5.addCell(cell5);
		table5.addCell(new Phrase(advisorEntities.getFinancialServices(), font1));

		cell5.setPhrase(new Phrase(
				"Do you feel the candidate will be easy to train, considering their ability to learn new product and use the systems and technology",
				font));
		table5.addCell(cell5);
		table5.addCell(new Phrase(advisorEntities.getTechnology(), font1));

		cell5.setPhrase(new Phrase(
				"Does the Candidate is commited to Attend Trainings & Competentance Programs orginased by Wealthmax",
				font));
		table5.addCell(cell5);
		table5.addCell(new Phrase(advisorEntities.getTrainings(), font1));

		cell5.setPhrase(new Phrase(
				"Does the candidate have financial commitments that would influence that amount they would need to earn",
				font));
		table5.addCell(cell5);
		table5.addCell(new Phrase(advisorEntities.getEarn(), font1));

		cell5.setPhrase(new Phrase(
				"Was the candidate suitably dressed? If No, consider impact on clients and in our ability to give professional advice",
				font));
		table5.addCell(cell5);
		table5.addCell(new Phrase(advisorEntities.getDressed(), font1));

		cell5.setPhrase(new Phrase(
				"Did the candidate arrive on time? If No – did they contact you to advise they were running late? (Consider impact on clients and whether this will affect",
				font));
		table5.addCell(cell5);
		table5.addCell(new Phrase(advisorEntities.getArriveOnTime(), font1));

		document.add(table5);

		// New table
		float columwidth6[] = { 400f, 300f };
		PdfPTable table6 = new PdfPTable(columwidth6);
		// table1.setWidthPercentage(80f); //109f
		table6.setSpacingBefore(7);// 8
		table6.setHorizontalAlignment(Element.ALIGN_LEFT);
		// Color blue = new Color(0, 200, 0);
		table6.getDefaultCell().setBorder(0);
		//
		PdfPCell cell6 = new PdfPCell();
		// cell.setBackgroundColor(Color.ORANGE);
		cell6.setPadding(5);

		cell6.setBorder(0);
		// cell.setBackgroundColor(Color.LIGHT_GRAY);

		cell6.setPhrase(new Phrase("List the Pros & Cons of taking this candidate on:", subHead));
		table6.addCell(cell6);
		table6.addCell(new Phrase());

		cell6.setPhrase(new Phrase("Pros", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(advisorEntities.getPros(), font1));

		cell6.setPhrase(new Phrase("Cons", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(advisorEntities.getCons(), font1));

		cell6.setPhrase(new Phrase("Notes", font));
		table6.addCell(cell6);
		table6.addCell(new Phrase(advisorEntities.getNotes(), font1));

		document.add(table6);

		document.close();

		String base64String = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());

		EmployeeDocumentEntity empDoc = new EmployeeDocumentEntity();
		empDoc.setAdvisorId(advisorId);
		empDoc.setDocumentType("INTERVIEW_FORM");
		empDoc.setDocumentTitle("Interview_Form.pdf");
		empDoc.setDocument(base64String);

		employeeDocumentRepository.save(empDoc);

		return empDoc;
	}

	public List<CommonObject> getEmployeeList() {

		List<AdvisorEntity> advList = this.advisorRepository.getEmployeeList();
		List<CommonObject> response = new ArrayList<>();
		for (int i = 0; i < advList.size(); i++) {
			CommonObject tmp = new CommonObject();

			tmp.setField1(advList.get(i).getNameOfCandidate());
			tmp.setField2(advList.get(i).getEmailId());
			tmp.setField3("" + advList.get(i).getApprovedDate());
			tmp.setField4(advList.get(i).getAdvisorId());
			response.add(tmp);
		}
		return response;
	}

	// Exam Accept Instructions
	@Override
	public ExamAcceptInstructionsEntity getExamAcceptInstructionsById(Long id) {

		ExamAcceptInstructionsEntity examAcceptInstructionsEntity = null;
		try {
			examAcceptInstructionsEntity = this.examAcceptInstructionsRepository.findExamAcceptInstructionById(id);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

		return examAcceptInstructionsEntity;
	}

	@Override
	public List<ExamAcceptInstructionsEntity> getAllExamAcceptInstructions() {

		List<ExamAcceptInstructionsEntity> list = this.examAcceptInstructionsRepository.findAll();
		// TODO Auto-generated method stub
		return list;
	}

	@Override
	public CommonResponse addExamInstruction(ExamAcceptInstructionsReq request) {

		CommonResponse response = new CommonResponse();

		// ExamAcceptInstructionsEntity entity = new ExamAcceptInstructionsEntity();

		ExamAcceptInstructionsEntity entity = examAcceptInstructionsMapper.dtoToEntity(request);
		if (request.getId() != null) {
			entity.setId(request.getId());
		}

		// entity.setExamId(request.getExamId());
		Date date = new Date();
		entity.setExamAcceptInstructions(date);
		// entity.setExamAcceptInstructions(request.getExamAcceptInstructions());
		examAcceptInstructionsRepository.save(entity);

		if (entity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;
	}

	@Override
	public CommonResponse deleteExamAcceptInstructionsById(Long id) {
		CommonResponse response = new CommonResponse();
		try {
			this.examAcceptInstructionsRepository.deleteById(id);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;
	}

	public List<CommonObject> getEmployeeRoles() {
		List<CommonObject> response = this.advisorRepository.getEmployeeRoles();
		// List<CommonObject> response = new ArrayList<>();
		// for(int i=0; i<advList.size(); i++){
		// CommonObject tmp = new CommonObject();
		// tmp.setField1(advList.get(i).getField1());
		// response.add(tmp);
		// }
		return response;
	}

	public List<ExamSummaryEntity> getAllEmployeeExams() {
		List<ExamSummaryEntity> response = this.examSummaryRepository.getAllEmployeeExams();
		return response;
	}

	public List<ExamSummaryEntity> getAllAdvisorExams(String advisorId) {
		List<ExamSummaryEntity> response = this.examSummaryRepository.getAllAdvisorExams(advisorId);
		return response;
	}

	// send grid

	// @Value("${sendgrid.key}")
	// private String sendGridKey() throws IOException{
	// Email from = new Email("noreply@wealthmax.co.uk");
	// String subject = "Sending with SendGrid is Fun";
	// Email to = new Email("ss@theassay.co.uk");
	// Content content = new Content("text/plain", "and easy to do anywhere, even
	// with Java");
	// Mail mail = new Mail(from, subject, to, content);

	// SendGrid sg = new SendGrid(System.getenv("sendgrid.key"));
	// Request request = new Request();
	// try {
	// request.setMethod(Method.POST);
	// request.setEndpoint("mail/send");
	// request.setBody(mail.build());
	// Response response = sg.api(request);
	// System.out.println(response.getStatusCode());
	// System.out.println(response.getBody());
	// System.out.println(response.getHeaders());
	// } catch (IOException ex) {
	// throw ex;
	// }
	// return "Mail Sent";

	// }

	// send grid
	// @Override
	// public Response sendemail(EmailRequest emailrequest) {
	// String emailName = "WealthMAx";

	// Mail mail = new Mail(new Email(emailrequest.getFrom()),
	// emailrequest.getSubject(),
	// new Email(emailrequest.getTo(), emailrequest.getCc()),
	// new Content("text/html", emailrequest.getBody()));
	// mail.setReplyTo(new Email("WealthMax<noreply@wealthmax.co.uk>"));
	// Request request = new Request();

	// Response response = null;

	// try {

	// request.setMethod(Method.POST);
	// request.addHeader(emailName, emailName);

	// request.setEndpoint("mail/send");

	// request.setBody(mail.build());

	// response = this.sendGrid.api(request);

	// } catch (IOException ex) {

	// System.out.println(ex.getMessage());

	// }

	// return response;

	// }

	// Get Reporting
	@Override
	public List<AdvisorEntity> getReporting(String id, String recruitingManagerId) {
		List<AdvisorEntity> response = advisorRepository.getReporting(id, recruitingManagerId);

		return response;
	}

	// Get Introducer
	@Override
	public List<AdvisorEntity> getIntroducer(String advisorId, String recruitingManagerId) {
		List<AdvisorEntity> response = advisorRepository.getIntroducer(advisorId, recruitingManagerId);
		return response;

	}

	// public void sendAdvisorMail(String recipient, String name, String password){
	// String to;
	// String subject="";
	// String body="";
	// EmailRequest req=new EmailRequest(to, subject, body);

	// NotificationTemplateEntity entity =
	// notificationTemplateRepository.findByNotificationId("WELCOME_MAIL");
	// req.setTo(to);
	// req.setSubject(entity.getNotificationSubject());
	// String mailContent = entity.getNotificationContent();
	// mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;",name);
	// mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;",recipient);
	// mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE3&gt;&gt;",password);
	// req.setBody(mailContent.toString());

	// Mail mail = new Mail(new Email("WealthMax<noreply@wealthmax.co.uk>"),
	// req.getSubject(),
	// new Email(req.getTo()),
	// new Content("text/plain", req.getBody()));
	// mail.setReplyTo(new Email("WealthMax<noreply@wealthmax.co.uk>"));
	// Request request = new Request();

	// Response response = null;

	// try {

	// request.setMethod(Method.POST);

	// request.setEndpoint("mail/send");

	// request.setBody(mail.build());

	// response=this.sendGrid.api(request);
	// System.out.println("Mail successfully sent");
	// System.out.println(response);

	// } catch (IOException ex) {

	// System.out.println(ex.getMessage());

	// }

	// //System.out.println(response);

	// }

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.theassay.wealthmax.advisorapp.service.AdvisorApplicationService#
	 * sendemailList(com.theassay.wealthmax.advisorapp.dto.EmailReqList)
	 */
	// @Override
	// public Response sendemailList(EmailReqList emailReqList) {

	// // toList.add("emailReqList.getToList()");

	// // Personalization personalization = new Personalization();
	// Response response = null;

	// for (int i = 0; i < emailReqList.getToList().size(); i++) {

	// Mail mail = new Mail(new Email("WealthMax<noreply@wealthmax.co.uk>"),
	// emailReqList.getSubject(),
	// new Email(emailReqList.getToList().get(i).toString()),
	// new Content("text/html", emailReqList.getBody()));
	// mail.setReplyTo(new Email("WealthMax<noreply@wealthmax.co.uk>"));
	// Request request = new Request();

	// try {

	// request.setMethod(Method.POST);

	// request.setEndpoint("mail/send");

	// request.setBody(mail.build());

	// response = this.sendGrid.api(request);

	// } catch (IOException ex) {

	// System.out.println(ex.getMessage());

	// }

	// }

	// return response;

	// }

	// Document Library related functions

	public List<CategoryEntity> getCategories() {
		List<CategoryEntity> response = categoryRepository.findAll();
		return response;
	}

	public CategoryEntity addCategory(CategoryEntity entity) {
		System.out.println(entity);
		entity.setStatus("ACTIVE");
		entity = categoryRepository.save(entity);
		System.out.println(entity);
		return entity;
	}

	public List<SubCategoryEntity> getSubCategories(Long categoryId) {
		List<SubCategoryEntity> response = subCategoryRepository.findAllByCategoryId(categoryId);
		return response;
	}

	public SubCategoryEntity addSubCategory(SubCategoryEntity entity) {
		subCategoryRepository.save(entity);
		return entity;
	}

	public List<TopicEntity> getTopics(Long subCategoryId) {
		List<TopicEntity> response = topicRepository.findAllBySubCategoryId(subCategoryId);
		return response;
	}

	public TopicEntity addTopic(TopicEntity entity) {
		topicRepository.save(entity);
		return entity;
	}

	public LibraryDocumentEntity addLibraryDocument(LibraryDocumentEntity entity) {
		libraryDocumentRepository.save(entity);
		return entity;
	}

	public String getLibraryDocuments() {
		String response = libraryDocumentRepository.getLibraryDocuments();
		return response;

	}

	// Cpd Register

	@Override
	public CommonResponse addCpdRegister(CpdRegisterReq request) {

		// CpdRegisterEntity entity = new CpdRegisterEntity();
		CpdRegisterEntity entity = cpdRegisterMapper.dtoToEntity(request);

		CommonResponse response = new CommonResponse();
		AdvisorEntity advRes = this.advisorRepository.findByAdvisorId(request.getAdvisorId());

		if (request.getId() != null) {
			entity.setId(request.getId());
		}

		// entity.setId(request.getId());
		// entity.setAdvisorId(request.getAdvisorId());
		// entity.setCourseName(request.getCourseName());
		// entity.setCategory(request.getCategory());
		// entity.setFormat(request.getFormat());
		// entity.setState(request.getState());
		// entity.setLocation(request.getLocation());
		// SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-YYYY
		// HH:mm:ss");

		// String date = simpleDateFormat.format(new Date());
		// entity.setDate(request.getDate());
		// entity.setCertificate1(request.getCertificate1());
		// entity.setCertificate2(request.getCertificate2());
		// entity.setCertificate3(request.getCertificate3());
		// entity.setCertificate4(request.getCertificate4());
		// entity.setMinutes(request.getMinutes());
		// entity.setHours(request.getHours());
		// entity.setCpdActivity(request.getCpdActivity());
		// entity.setActivity(request.getActivity());
		// entity.setRequirements(request.getRequirements());
		// entity.setComments(request.getComments());
		// entity.setRegisterCpdHours(request.getRegisterCpdHours());
		// entity.setPercentage(request.getPercentage());
		entity.setNameOfTheCandidate(advRes.getNameOfCandidate());
		// entity.setNumberOfCpdAttempts(request.getNumberOfCpdAttempts());
		// entity.setExamId(request.getExamId());

		cpdRegisterRepository.save(entity);

		if (entity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
			  NotificationEntity notificationentityManagerId = new NotificationEntity();
					notificationentityManagerId.setUserId(complianceEmail);
					notificationentityManagerId
							.setTitle(advRes.getNameOfCandidate() + " Successfully uploaded the CPD ");
					notificationentityManagerId.setDescription(advRes.getNameOfCandidate() + " successfully uploaded " + request.getCourseName() +" CPD documentation");
					notificationentityManagerId.setCreatedOn("" + request.getDate());
					notificationentityManagerId.setType("UPLOADED CPD");
					notificationRepository.save(notificationentityManagerId);

				NotificationEntity notificationentityManagerId1 = new NotificationEntity();
					notificationentityManagerId1.setUserId(directorEmail);
					notificationentityManagerId1
							.setTitle(advRes.getNameOfCandidate() + " Successfully uploaded the CPD ");
					notificationentityManagerId1.setDescription(advRes.getNameOfCandidate() + " successfully uploaded " + request.getCourseName() +" CPD documentation");
					notificationentityManagerId1.setCreatedOn("" + request.getDate());
					notificationentityManagerId1.setType("UPLOADED CPD");
					notificationRepository.save(notificationentityManagerId1);
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}


		return response;

	}

	@Override
	public List<CpdRegisterEntity> getAllCpdRegistrations() {
		List<CpdRegisterEntity> response = this.cpdRegisterRepository.getAllCpdRegister();
		List<CpdRegisterEntity> sanitizedResponse = new ArrayList<>();

		for (CpdRegisterEntity entity : response) {
			AdvisorEntity advRes = this.advisorRepository.findByAdvisorId(entity.getAdvisorId());
			CpdRegisterEntity sanitizedEntity = new CpdRegisterEntity();
			sanitizedEntity.setId(entity.getId());
			sanitizedEntity.setAdvisorId(entity.getAdvisorId());
			sanitizedEntity.setCourseName(entity.getCourseName());
			sanitizedEntity.setCategory(entity.getCategory());
			sanitizedEntity.setFormat(entity.getFormat());
			sanitizedEntity.setState(entity.getState());
			sanitizedEntity.setLocation(entity.getLocation());
			// SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MMM-YYYY
			// HH:mm:ss");

			// String date = simpleDateFormat.format(new Date());
			sanitizedEntity.setDate(entity.getDate());
			sanitizedEntity.setHours(entity.getHours());
			sanitizedEntity.setMinutes(entity.getMinutes());
			sanitizedEntity.setCpdActivity(entity.getCpdActivity());
			sanitizedEntity.setActivity(entity.getActivity());
			sanitizedEntity.setCreatedDate(entity.getCreatedDate());
			// entity.setRequirements(request.getRequirements());
			sanitizedEntity.setComments(entity.getComments());
			// sanitizedEntity.setRegisterCpdHours(entity.getRegisterCpdHours());
			// sanitizedEntity.setPercentage(entity.getPercentage());
			sanitizedEntity.setNameOfTheCandidate(advRes.getNameOfCandidate());
			// sanitizedEntity.setNumberOfCpdAttempts(entity.getNumberOfCpdAttempts());
			// sanitizedEntity.setExamId(entity.getExamId());
			if (entity.getCertificate4() != null) {

				sanitizedEntity.setCertificate1("");
				sanitizedEntity.setCertificate2("");
				sanitizedEntity.setCertificate3("");
				sanitizedEntity.setCertificate4("");
			} else if (entity.getCertificate3() != null) {
				sanitizedEntity.setCertificate1("");
				sanitizedEntity.setCertificate2("");
				sanitizedEntity.setCertificate3("");
				sanitizedEntity.setCertificate4(null);

			} else if (entity.getCertificate2() != null) {
				sanitizedEntity.setCertificate1("");
				sanitizedEntity.setCertificate2("");
				sanitizedEntity.setCertificate3(null);
				sanitizedEntity.setCertificate4(null);

			} else {
				sanitizedEntity.setCertificate1("");
				sanitizedEntity.setCertificate2(null);
				sanitizedEntity.setCertificate3(null);
				sanitizedEntity.setCertificate4(null);
			}

			// Add the sanitized entity to the list
			sanitizedResponse.add(sanitizedEntity);
		}

		return sanitizedResponse;
	}
	// @Override
	// public List<CpdRegisterEntity> getAllCpdRegistrations() {
	// List<CpdRegisterEntity> response =
	// this.cpdRegisterRepository.getAllCpdRegister();

	// for(int i=0;i<response.size();i++){

	// CpdRegisterEntity entity=response.get(i);
	// entity.setCertificate1("");
	// entity.setCertificate2("");
	// entity.setCertificate3("");
	// entity.setCertificate4("");
	// response.set(i,entity);
	// }

	// return response;
	// }

	@Override
	public List<CpdRegisterEntity> getCpdByadvisorId(String advisorId) {

		List<CpdRegisterEntity> cpdRegister = null;
		try {
			cpdRegister = this.cpdRegisterRepository.findCpdByadvisorId(advisorId);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return cpdRegister;

	}

	@Override
	public CommonResponse deleteByCpdId(Long id) {
		CommonResponse response = new CommonResponse();
		try {
			this.cpdRegisterRepository.deleteById(id);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;
	}

	// Exam Helping Material
	@Override
	public CommonResponse addExamHelpingMaterial(ExamMaterialReq request) {

		CommonResponse response = new CommonResponse();
		// ExamMaterialEntity entity = new ExamMaterialEntity();
		ExamMaterialEntity entity = examMaterialMapper.dtoToEntity(request);

		if (request.getId() != null) {
			entity.setId(request.getId());
		}
		// entity.setExamId(request.getExamId());
		// entity.setExamMaterialTitle(request.getExamMaterialTitle());
		// entity.setExamMaterialType(request.getExamMaterialType());
		// entity.setExamMaterial(request.getExamMaterial());

		examMaterialRepository.save(entity);

		if (entity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}
		return response;

	}

	@Override
	public List<ExamMaterialEntity> getAllMaterials() {

		List<ExamMaterialEntity> response = examMaterialRepository.findAll();
		return response;

	}

	@Override
	public CommonResponse deleteExamMaterialById(Long id) {

		CommonResponse response = new CommonResponse();
		try {
			this.examMaterialRepository.deleteById(id);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;

	}

	@Override
	public List<ExamMaterialEntity> getExamMaterialById(Long examId, int examMaterialType) {

		List<ExamMaterialEntity> examMaterial = this.examMaterialRepository.findMaterialById(examId, examMaterialType);

		return examMaterial;

	}
	// Get Interview Form

	@Override
	public AdvisorEntity getByAdvisorId(String advisorId) {
		AdvisorEntity advisorentity = null;
		try {
			advisorentity = this.advisorRepository.findByAdvisorId(advisorId);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return advisorentity;

	}

	@Override
	public List<AdvisorEntity> getAllAdvisors() {
		List<AdvisorEntity> response = this.advisorRepository.findAll();
		return response;
	}

	// Forget Password
	// @Override
	// public String getPasswordToEmail(String emailid){
	// String getemail=advisorRepository.getEmailId(emailid);
	// CommonResponse response=new CommonResponse();
	// //String getPassword=advisorRepository.getPassword(emailid);
	// //if(getemail.equals(emailid)){
	// String getPassword=advisorRepository.getPassword(emailid);
	// // response.setStatus("SUCCESS");
	// // response.setMessage("Email exist");
	// return String.valueOf(getPassword);

	// // }else{
	// // return "Email does not exsist";
	// // }

	// //return response;
	// }

	@Override
	public void sendPasswordToMail(String emailid) {
		String getemail = advisorRepository.getEmailId(emailid);
		CommonResponse response = new CommonResponse();

		String getPassword = advisorRepository.getPassword(emailid);

		// return String.valueOf(getPassword);

		if (getemail.equals(emailid)) {
			EmailRequest emailReq = new EmailRequest();

			NotificationTemplateEntity entity = notificationTemplateRepository
					.findByNotificationId("Generating_password");

			emailReq.setSubject(entity.getNotificationSubject());
			emailReq.setTo(emailid);
			String mailContent = entity.getNotificationContent();
			// mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", name);
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", emailid);
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;", getPassword);

			emailReq.setBody(mailContent.toString());
			sendemail(emailReq);
			System.out.println("Going to Send");
			// Transport.send(message);
			System.out.println("Mail successfully sent");
			response.setStatus("Sucess");
		} else {
			response.setStatus("Email does not exsist");
		}

		// try {
		// if(getPassword !=null){
		// EmailRequest emailReq = new EmailRequest();

		// NotificationTemplateEntity entity =
		// notificationTemplateRepository.findByNotificationId("Generating_password");

		// emailReq.setSubject(entity.getNotificationSubject());
		// emailReq.setTo(emailid);
		// String mailContent = entity.getNotificationContent();
		// //mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", name);
		// mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", emailid);
		// mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;",
		// getPassword);

		// emailReq.setBody(mailContent.toString());
		// sendemail(emailReq);
		// System.out.println("Going to Send");
		// // Transport.send(message);
		// System.out.println("Mail successfully sent");
		// }
		// } catch (Exception mex) {
		// mex.printStackTrace();
		// }

	}

	// New Test Preview

	@Override
	public List<ExamAnswerEntity> getNewTestPreview(int examId, String advisorId, int examNumberOfQuestions) {
		List<ExamAnswerEntity> listAnsweEntity = null;
		try {
			listAnsweEntity = this.examAnswerRepository.findNewTestPreview(examId, advisorId, examNumberOfQuestions);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return listAnsweEntity;

	}

	// Get Director Introducer
	@Override
	public List<AdvisorEntity> getDirectorIntroducer() {
		List<AdvisorEntity> response = advisorRepository.setDirectorIntroducer();
		return response;

	}

	@Override
	public List<AdvisorEntity> getReportingAsmEsm() {
		List<AdvisorEntity> response = advisorRepository.setReportingAsmEsm();
		return response;

	}

	@Override
	public List<AdvisorEntity> getAllByInitiated(String status, String emailId) {
		List<AdvisorEntity> response = null;
		if ("INITIATED".equals(status) || "INPROGRESS".equals(status) || "HRREVIEW".equals(status)
				|| "DIRECTORREVIEW".equals(status) || "REJECTED".equals(status) || "APPROVED".equals(status)) {
			response = advisorRepository.getAllIinitiates(status, emailId);
		}

		else {
			response = advisorRepository.findAllByRecruitingManager(status);
		}
		return response;
	}

	// certificate

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.theassay.wealthmax.advisorapp.service.AdvisorApplicationService#
	 * certificateGeneratoe(javax.servlet.http.HttpServletResponse,
	 * java.lang.String, java.lang.Long)
	 */
	// @Override
	// public EmployeeDocumentEntity certificateGeneratoe(String advisorId, Long id)
	// throws IOException {

	// CpdRegisterEntity cpdRegisterEntity = cpdRegisterRepository.findCpdById(id);
	// AdvisorEntity advisorEntity = advisorRepository.findByAdvisorId(advisorId);

	// ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
	// // Document document = new Document(PageSize.A4);
	// // PdfWriter.getInstance(document, response.getOutputStream());
	// // PdfWriter.getInstance(document, byteArrayOutputStream);

	// // opening the documnet
	// // document.open();

	// Rectangle pageSize = new Rectangle(650, 910);
	// Document document = new Document(pageSize);
	// PdfWriter writer = PdfWriter.getInstance(document, byteArrayOutputStream);

	// // opening the documnet
	// document.open();

	// // BG
	// Image imagebg = Image.getInstance("https://i.imgur.com/sYl1w44.jpg");
	// PdfContentByte canvas = writer.getDirectContentUnder();
	// imagebg.scaleAbsolute(650, 910);
	// imagebg.setAbsolutePosition(0, 0);
	// canvas.saveState();
	// PdfGState state = new PdfGState();
	// // state.setFillOpacity(0.1f);
	// canvas.setGState(state);
	// canvas.addImage(imagebg);
	// canvas.restoreState();

	// Font fontParagraph = FontFactory.getFont(FontFactory.TIMES_BOLD);
	// fontParagraph.setColor(10, 03, 63);
	// fontParagraph.setSize(25);

	// Paragraph paragraph = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph);

	// Paragraph paragraph1 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph1.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph1);

	// Paragraph paragraph2 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph2.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph2);

	// Paragraph paragraph3 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph3.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph3);

	// Paragraph paragraph4 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph4.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph4);

	// Paragraph paragraph5 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph5.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph5);

	// Paragraph paragraph6 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph6.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph6);

	// Paragraph paragraph7 = new Paragraph(advisorEntity.getNameOfCandidate(),
	// fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph7.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph7);

	// Paragraph paragraph8 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph8.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph8);

	// Paragraph paragraph9 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph9.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph9);

	// Paragraph paragraph10 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph10.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph10);

	// Font cpdName = FontFactory.getFont(FontFactory.TIMES_BOLD);
	// cpdName.setColor(226, 91, 27);
	// cpdName.setSize(20);

	// Paragraph paragraph11 = new Paragraph(" ", cpdName);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph11.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph11);

	// Paragraph paragraph12 = new Paragraph(cpdRegisterEntity.getCourseName(),
	// cpdName);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph12.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph12);

	// Paragraph paragraph13 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph13.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph13);

	// Paragraph paragraph14 = new Paragraph(cpdRegisterEntity.getPercentage() + "
	// %", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph14.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph14);

	// Paragraph paragraph15 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph15.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph15);

	// Paragraph paragraph16 = new Paragraph(" ", fontParagraph);
	// // paragraph.setAlignment(paragraph.ALIGN_BOTTOM);
	// paragraph16.setAlignment(Paragraph.ALIGN_CENTER);
	// document.add(paragraph16);

	// // Table
	// float columwidth[] = { 700f, 200f };
	// PdfPTable table = new PdfPTable(columwidth);
	// table.setWidthPercentage(100f); // 109f
	// table.setSpacingBefore(7);// 8
	// table.setSpacingAfter(10);
	// table.setHorizontalAlignment(Element.ALIGN_RIGHT);
	// // Color blue = new Color(0, 200, 0);
	// table.getDefaultCell().setBorder(0);

	// // cell

	// PdfPCell cell = new PdfPCell();
	// // cell.setBackgroundColor(Color.ORANGE);
	// // cell.setPadding(20);
	// // cell.setPaddingRight(10);
	// cell.setPaddingTop(3);
	// cell.setPaddingLeft(140);
	// cell.setBorder(0);
	// // cell.setBackgroundColor(Color.LIGHT_GRAY);
	// Font font = FontFactory.getFont(FontFactory.COURIER);
	// font.setSize(10);
	// font.setColor(Color.darkGray);

	// Font font1 = FontFactory.getFont(FontFactory.COURIER);
	// font1.setSize(10);
	// font1.setColor(Color.gray);

	// Font subHead = FontFactory.getFont(FontFactory.HELVETICA);
	// subHead.setSize(18);
	// subHead.setColor(Color.black);

	// cell.setPhrase(new Phrase(cpdRegisterEntity.getDate(), subHead));
	// table.addCell(cell);
	// table.addCell(new
	// Phrase(String.valueOf(cpdRegisterEntity.getRegisterCpdHours()), subHead));

	// document.add(table);

	// document.close();
	// writer.close();

	// String base64String =
	// Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());

	// System.out.println("_______________________________________________");
	// System.out.println(base64String);
	// System.out.println("_______________________________________________");

	// EmployeeDocumentEntity empDoc = new EmployeeDocumentEntity();
	// empDoc.setAdvisorId(advisorId);
	// empDoc.setDocumentType("CERTIFICATE");
	// empDoc.setDocumentTitle("Generated Certificate");
	// empDoc.setDocument(base64String);

	// employeeDocumentRepository.save(empDoc);

	// return empDoc;

	// }

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.theassay.wealthmax.advisorapp.service.AdvisorApplicationService#
	 * sendCpdNotificationToMail(java.util.List, java.lang.String, int)
	 */
	@Override
	public void sendCpdNotificationToMail(List recipient, String examname, int examduration, String designation) {

		try {
			CommonResponse response = new CommonResponse();

			EmailReqList emailReqList = new EmailReqList();

			NotificationTemplateEntity entity = notificationTemplateRepository
					.findByNotificationId("CPD_GENERATED_MAIL");

			emailReqList.setSubject(entity.getNotificationSubject());
			emailReqList.setToList(recipient);
			String mailContent = entity.getNotificationContent();
			// mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", name);
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE1&gt;&gt;", examname);
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE2&gt;&gt;", designation);
			mailContent = mailContent.replace("&lt;&lt;&lt;VARIABLE3&gt;&gt;", String.valueOf(examduration));

			emailReqList.setBody(mailContent.toString());
			sendemailList(emailReqList);
			System.out.println("Going to Send");
			// Transport.send(message);
			System.out.println("Mail successfully sent");
			response.setStatus("Sucess");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public CommonResponse deleteLibraryDocumentById(Long documentId) {
		CommonResponse response = new CommonResponse();
		try {
			this.libraryDocumentRepository.deleteBydocumentId(documentId);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;

	}

	@Override
	public List<LibraryDocumentEntity> getBySubCategoryId(Long subCategoryId) {

		List<LibraryDocumentEntity> response = this.libraryDocumentRepository.findBySubCategoryId(subCategoryId);
		return response;
	}

	@Override
	public List<LibraryDocumentEntity> getByCategoryId(Long categoryId) {
		List<LibraryDocumentEntity> response = this.libraryDocumentRepository.findByCategoryId(categoryId);
		return response;

	}

	@Override
	public List<LibraryDocumentEntity> getByTopicId(Long topicId) {
		List<LibraryDocumentEntity> response = this.libraryDocumentRepository.findByTopicId(topicId);
		return response;

	}

	@Override
	public List<LibraryDocumentEntity> getAllLibraryDocument() {
		List<LibraryDocumentEntity> response = this.libraryDocumentRepository.findAll();
		return response;
	}

	@Override
	public CommonResponse deleteByCategoryId(Long categoryId) {

		CommonResponse response = new CommonResponse();
		try {
			this.categoryRepository.deleteByCategoryId(categoryId);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;
	}

	@Override
	public CommonResponse deleteBySubCategoryId(Long subCategoryId) {
		CommonResponse response = new CommonResponse();
		try {
			this.subCategoryRepository.deleteBySubCategoryId(subCategoryId);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;

	}

	@Override
	public CommonResponse deleteByTopicId(Long topicId) {
		CommonResponse response = new CommonResponse();
		try {
			this.topicRepository.deleteByTopicId(topicId);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;
	}

	@Override
	public CommonResponse deleteByUseId(Long id) {
		CommonResponse response = new CommonResponse();
		try {
			this.notificationRepository.deleteById(id);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;
	}

	@Override
	public CommonResponse deleteAllNotifications(String userId) {
		CommonResponse response = new CommonResponse();
		try {
			this.notificationRepository.deleteByUserId(userId);
			response.setStatus("SUCCESS");
			response.setMessage("Deleted Successfully");
		} catch (Exception ex) {
			response.setStatus("FAILED");
			response.setMessage("Unable to Delete. Please try later");
		}
		return response;
	}

	@Override
	public List<AdvisorEntity> getAllByInitiatedByEmial(String emailId) {
		List<AdvisorEntity> response = advisorRepository.getAllIinitiatesByemailId(emailId);
		return response;
	}

	@Override
	public ExamSummaryEntity getCpdByExamId(String advisorId, int examId) {
		ExamSummaryEntity response = this.examSummaryRepository.findcpdByExamId(advisorId, examId);
		return response;
	}

	@Override
	public CpdRegisterEntity getCpdAdvisorById(Long id) {
		CpdRegisterEntity response = this.cpdRegisterRepository.findCpdById(id);
		return response;
	}

	@Override
	public List<ExmAtemptsEntity> getAllCpdAtemptsCount(String advisorId) {
		List<ExmAtemptsEntity> response = this.examAtemptsRepository.getAllAdvisorExamsAtempts(advisorId);
		return response;
	}

	@Override
	public List<AdvisorEntity> getAllStatusToDir() {
		List<AdvisorEntity> response = this.advisorRepository.findAllStatusDir();
		return response;
	}

	@Override
	public ExamMaterialEntity getCpdMaterial(Long id) {
		ExamMaterialEntity response = this.examMaterialRepository.findCpdMaterialById(id);
		return response;
	}

	@Override
	public List<LibraryDocumentEntity> getVideoBySubCategoryId(Long subCategoryId, int materialType) {

		List<LibraryDocumentEntity> response = this.libraryDocumentRepository.findVideoBySubCategoryId(subCategoryId,
				materialType);
		return response;
	}

	@Override
	public List<LibraryDocumentEntity> getVideoByCategoryId(Long categoryId, int materialType) {
		List<LibraryDocumentEntity> response = this.libraryDocumentRepository.findVideoByCategoryId(categoryId,
				materialType);
		return response;

	}

	@Override
	public List<LibraryDocumentEntity> getVideoByTopicId(Long topicId, int materialType) {
		List<LibraryDocumentEntity> response = this.libraryDocumentRepository.findVideoByTopicId(topicId, materialType);
		return response;

	}

	@Override
	public EmployeeDocumentEntity getEmpDocumentById(Long id) {
		EmployeeDocumentEntity response = this.employeeDocumentRepository.findEmployeeDocumentById(id);
		return response;

	}

	@Override
	public DocumentsEntity getDocumentById(Long id) {
		DocumentsEntity response = this.documentsRepository.findDocumentById(id);
		return response;
	}

	@Override
	public LibraryDocumentEntity getLibraryDocumentById(Long documentId) {
		LibraryDocumentEntity response = this.libraryDocumentRepository.findLibraryDocumentBydocumentId(documentId);
		return response;
	}

	@Override
	public List<ExmAtemptsEntity> getAllCpdAtemptsCountByGroup(String advisorId) {
		AdvisorEntity adv = this.advisorRepository.findByAdvisorId(advisorId);
		List<ExmAtemptsEntity> response = this.examAtemptsRepository.getAllAdvisorExamsAtemptsByGroup(advisorId,
				adv.getDesignation());
		return response;
	}

	@Override
	public List<CpdRegisterEntity> getingAllCpdRegister(Integer pageNumber, Integer pageSize) {

		Pageable page = PageRequest.of(pageNumber, pageSize);

		Page<CpdRegisterEntity> pageGet = this.cpdRegisterRepository.findAll(page);

		// List<CpdRegisterEntity> entity=pageGet.getContent();

		// List<CpdRegisterRes> content=entity.stream().map((CpdRegisterEntity) ->
		// modelMapper.map(CpdRegisterEntity,
		// CpdRegisterRes.class)).collect(Collectors.toList());

		return pageGet.getContent();
	}

	// public CpdRegisterRes entityToDto(CpdRegisterEntity entity){
	// CpdRegisterRes response =this.modelMapper.map(entity,CpdRegisterRes.class);
	// return response;
	// }
	@Override
	public List<CpdRegisterEntity> getSearchList(String nameOfTheCandidate, Integer pageNumber, Integer pageSize) {

		Pageable page = PageRequest.of(pageNumber, pageSize);

		Page<CpdRegisterEntity> pageGet = this.cpdRegisterRepository.findSearchList(nameOfTheCandidate, page);

		List<CpdRegisterEntity> response = pageGet.getContent();

		System.out.println(response);
		return response;
	}

	@Override
	public List<CpdRegisterEntity> getTeamCpdSummary(String advisorId, String emailId) {

		List<CpdRegisterEntity> response = this.cpdRegisterRepository.findTeamCpdSummary(advisorId, emailId);
		return response;
	}

	@Override
	public List<NotificationEntity> sendNotification(List emailId, String name, String designation) {
		// TODO Auto-generated method stub
		List<NotificationEntity> notifications = new ArrayList<>();

		for (int i = 0; i < emailId.size(); i++) {
			NotificationEntity notificationentity = new NotificationEntity();
			notificationentity.setUserId(emailId.get(i).toString());
			notificationentity.setTitle(name + "'s Application is rejected by Director");
			notificationentity.setDescription(
					"Director rejected the appliction of  " + name + " for the " + designation + " role.");
			Date createdDate = new Date();
			notificationentity.setCreatedOn("" + createdDate);
			notificationentity.setType("REJECTED");
			notificationRepository.save(notificationentity);

			notifications.add(notificationentity);
		}

		return notifications;

	}

	@Override
	public CommonResponse addExamSummary(ExamSummaryReq request) {

		// ExamSummaryEntity examSummaryEntity = new ExamSummaryEntity();
		ExamSummaryEntity examSummaryEntity = examSummaryMapper.dtoToEntity(request);
		CommonResponse response = new CommonResponse();
		AdvisorEntity advRes = this.advisorRepository.findByAdvisorId(request.getAdvisorId());

		if (request.getId() != null) {
			examSummaryEntity.setId(request.getId());
		}
		// examSummaryEntity.setId(request.getId());
		// examSummaryEntity.setExamTitle(request.getExamTitle());
		// examSummaryEntity.setAdvisorId(request.getAdvisorId());
		// examSummaryEntity.setExamStatus(request.getExamStatus());
		// examSummaryEntity.setPercentage(request.getPercentage());
		// examSummaryEntity.setCpdHours(request.getCpdHours());
		// examSummaryEntity.setCategory(request.getCategory());
		// examSummaryEntity.setFormat(request.getFormat());
		// examSummaryEntity.setNumberOfAttempts(request.getNumberOfAttempts());
		// examSummaryEntity.setNumberOfCpdAttempts(request.getNumberOfCpdAttempts());
		// examSummaryEntity.setExamId(request.getExamId());
		// examSummaryEntity.setNameOfTheCandidate(advRes.getNameOfCandidate());
		// examSummaryEntity.setActivity(request.getActivity());
		Date date = new Date();

		// Create a SimpleDateFormat instance with the desired format
		String desiredFormat = "dd/MM/yyyy, HH:mm:ss";
		SimpleDateFormat sdf = new SimpleDateFormat(desiredFormat);
		examSummaryEntity.setDate(date);

		examSummaryRepository.save(examSummaryEntity);
		if (examSummaryEntity != null) {
			response.setStatus("SUCCESS");
			response.setMessage("Saved Successfully");
		} else {
			response.setStatus("FAILED");
			response.setMessage("Unable to save. Please try later");
		}

		return response;
	}

	@Override
	public List<ExamSummaryEntity> getTeamSummary(String advisorId, String emailId) {

		List<ExamSummaryEntity> response = this.examSummaryRepository.findTeamSummary(advisorId, emailId);
		return response;
	}

	@Override
	public ExamSummaryEntity getFinancialAdvisorById(Long id) {
		ExamSummaryEntity response = this.examSummaryRepository.findCpdById(id);
		return response;
	}

	@Override
	public List<ExamSummaryEntity> getLatestRecord(String advisorId) {
		List<ExamSummaryEntity> response = this.examSummaryRepository.getThreeRecords(advisorId);
		return response;
	}

	@Override
	public int getExamHoursSum(String advisorId) {
		int response = this.examSummaryRepository.getHoursCOunt(advisorId);
		return response;
	}

	@Override
	public List<CpdRegisterEntity> getLatestCPdRegister(String advisorId) {
		List<CpdRegisterEntity> response = this.cpdRegisterRepository.getLAtestCPdRegister(advisorId);
		return response;
	}

	@Override
	public int getRegisterHoursSum(String advisorId) {
		int response = this.cpdRegisterRepository.getRegisterHours(advisorId);
		return response;
	}

	@Override
	public int getStatusCount(String emailId, String status) {
		int response = this.advisorRepository.findStatusCount(emailId, status);
		return response;
	}

	public List<AdvisorEntity> getAdvisorByStatus(String emailId, String status) {
		List<AdvisorEntity> response = this.advisorRepository.findAdvisorByStatus(emailId, status);
		return response;
	}

	@Override
	public ExamSummaryEntity updatePercentage(int percentage, String advisorId, int examId) {
		ExamSummaryEntity response = this.examSummaryRepository.findLatestRecord(advisorId, examId);
		AdvisorEntity advRes = this.advisorRepository.findByAdvisorId(advisorId);

		if (response != null) {
			response.setPercentage(percentage);
			examSummaryRepository.save(response);
		}
		if(percentage>=80){
			NotificationEntity notificationentityManagerId = new NotificationEntity();
					notificationentityManagerId.setUserId(complianceEmail);
					notificationentityManagerId
							.setTitle(advRes.getNameOfCandidate() + " Successfully completed the "+response.getExamTitle() +" exam");
					notificationentityManagerId.setDescription(advRes.getNameOfCandidate() + " successfully completed " + response.getExamTitle() +" with " +percentage +" %");
					notificationentityManagerId.setCreatedOn("" + response.getDate());
					notificationentityManagerId.setType("Completed Exam");
					notificationRepository.save(notificationentityManagerId);

				NotificationEntity notificationentityManagerId1 = new NotificationEntity();
					notificationentityManagerId1.setUserId(directorEmail);
					notificationentityManagerId1
							.setTitle(advRes.getNameOfCandidate() + " Successfully completed the "+response.getExamTitle() +" exam");
					notificationentityManagerId1.setDescription(advRes.getNameOfCandidate() + " successfully completed " + response.getExamTitle() +" with " +percentage +" %");
					notificationentityManagerId1.setCreatedOn("" + response.getDate());
					notificationentityManagerId1.setType("Completed Exam");
					notificationRepository.save(notificationentityManagerId1);

		}else{
			NotificationEntity notificationentityManagerId = new NotificationEntity();
					notificationentityManagerId.setUserId(complianceEmail);
					notificationentityManagerId
							.setTitle(advRes.getNameOfCandidate() + " Failed to complete the "+response.getExamTitle() +" exam");
					notificationentityManagerId.setDescription(advRes.getNameOfCandidate() + " Faield to complete " + response.getExamTitle() +" with " +percentage +" %");
					notificationentityManagerId.setCreatedOn("" + response.getDate());
					notificationentityManagerId.setType("Uncompleted Exam");
					notificationRepository.save(notificationentityManagerId);

				NotificationEntity notificationentityManagerId1 = new NotificationEntity();
					notificationentityManagerId1.setUserId(directorEmail);
					notificationentityManagerId1
							.setTitle(advRes.getNameOfCandidate() + " Failed to complete the "+response.getExamTitle() +" exam");
					notificationentityManagerId1.setDescription(advRes.getNameOfCandidate() + " Faield to complete " + response.getExamTitle() +" with " +percentage +" %");
					notificationentityManagerId1.setCreatedOn("" + response.getDate());
					notificationentityManagerId1.setType("Uncompleted Exam");
					notificationRepository.save(notificationentityManagerId1);
			
		}
		return response;
	}

	public AdvisorEntity updateDesignation(String advisorId, String designation) {
		AdvisorEntity response = this.advisorRepository.findByAdvisorId(advisorId);

		if (response != null) {
			response.setDesignation(designation);
			advisorRepository.save(response);
		}
		return response;
	}

	public AdvisorEntity updatePassword(String advisorId, String password) {
		AdvisorEntity response = this.advisorRepository.findByAdvisorId(advisorId);

		if (response != null) {
			response.setPassword(password);
			advisorRepository.save(response);
		}
		return response;
	}

	@Override
	public Response sendemail(EmailRequest emailrequest) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'sendemail'");
	}

	@Override
	public Response sendemailList(EmailReqList emailReqList) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'sendemailList'");
	}
	@Override
	public List<ExamSummaryEntity> getExamUsers(int examId) {

		List<ExamSummaryEntity> list = this.examSummaryRepository.getExamUserRecords(examId);
		return list;
	}
	
	  public List<ExamSummaryEntity> updateExamAttempts(String advisorId,int examId) {
	        List<ExamSummaryEntity> responses = new ArrayList<>();
	        
	        List<ExamSummaryEntity>examSummaryEntities =  this.examSummaryRepository.getUserExamRecords(advisorId, examId);

	        for (ExamSummaryEntity entity : examSummaryEntities) {
	        	System.out.println(entity);
	            if (entity != null) {
	                // Update the fields as needed
	            	entity.setNumberOfCpdAttempts(0);

	                // Save the updated entity
	                examSummaryRepository.save(entity);

	                // Add the updated entity to the list
	                responses.add(entity);
	            }
	        }

	        return responses;
	    }
		@Override
		public CommonResponse deleteCpdById(Long id) {
			CommonResponse response = new CommonResponse();
			try {
				this.cpdRegisterRepository.deleteCpdById(id);
				response.setStatus("SUCCESS");
				response.setMessage("Deleted Successfully");
			} catch (Exception ex) {
				response.setStatus("FAILED");
				response.setMessage("Unable to Delete. Please try later");
			}
			return response;
		}
}