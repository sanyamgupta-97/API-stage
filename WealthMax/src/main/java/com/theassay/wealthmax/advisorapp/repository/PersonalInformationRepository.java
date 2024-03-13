package com.theassay.wealthmax.advisorapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.theassay.wealthmax.advisorapp.dto.AdvisorList;
import com.theassay.wealthmax.advisorapp.dto.PersonalInformationRes;
import com.theassay.wealthmax.advisorapp.enity.PersonalInformationEntity;

@Repository
public interface PersonalInformationRepository extends JpaRepository<PersonalInformationEntity, Long>{

	@Query(value = "select id, advisor_id, title, full_name, email_address, ar_name, telephone, mobile, date_of_birth, ni_number, nationality, previous_name, date_of_name_change, hear_about_us, reason_for_change, individual_ref_num, bdm_referencename, job_title, compliance_comments from personal_information where advisor_id = ?1", nativeQuery = true)
	PersonalInformationRes getPersonalInformationById(String id);

	PersonalInformationEntity findByAdvisorId(String advisorId);

	List<AdvisorList> findAllByAdvisorStatus(String advisorStatus);

}