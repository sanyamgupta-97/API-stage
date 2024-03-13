package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.dto.AdvisorRes;
import com.theassay.wealthmax.advisorapp.enity.AdvisorEntity;
import com.theassay.wealthmax.common.CommonObject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdvisorRepository extends JpaRepository<AdvisorEntity, Long> {

	// @Query(value = "select * from advisor_master am where advisor_id =?1 union
	// all select * from advisor_master am where area_manager_id =?1 and
	// status='APPROVED' ", nativeQuery = true)
	//@Query(value = "select * from advisor_master am  where advisor_id =?1 union all select * from advisor_master am  where (area_manager_id =?1 or (recruiting_manager_id = (select email_id from advisor_master where advisor_id =?1))) and status='APPROVED' ", nativeQuery = true)
	//Previous @Query(value = "select * from advisor_master am where advisor_id = ?1 union all select * from advisor_master am where area_manager_id = ?2 and designation = 'AREA SALES MANAGER'  and status = 'APPROVED' ", nativeQuery = true)
	@Query(value = "select * from advisor_master am where advisor_id = ?1 union select * from advisor_master am where recruiting_manager_id  = ?2 and designation IN ('Area Sales Manager','Executive Sales Manager')  and status = 'APPROVED'  order by name_of_candidate", nativeQuery = true)
	List<AdvisorEntity> getReporting(String id,String recruitingManagerId);

	@Query(value = "select * from advisor_master am where advisor_id =?1 union select * from advisor_master am where recruiting_manager_id in(select email_id from advisor_master am2 where recruiting_manager_id =?2 or email_id =?2) order by name_of_candidate", nativeQuery = true)
	List<AdvisorEntity> getIntroducer(String advisorId, String recruitingManagerId);
	
	@Query(value = "select * from advisor_master where status = 'APPROVED' order by name_of_candidate", nativeQuery = true)
	List<AdvisorEntity> setDirectorIntroducer();

	@Query(value = "select * from advisor_master am where  designation in ('Director','Area Sales Manager','Executive Sales Manager') and status = 'APPROVED' order by name_of_candidate", nativeQuery = true)
	List<AdvisorEntity> setReportingAsmEsm();

	AdvisorEntity findByAdvisorId(String advisorId);

	//@Query(value = "select * from advisor_master am where status =?1 and recruiting_manager_id =?2 union select * from advisor_master am where status = ?1 and recruiting_manager_id in( select email_id from advisor_master am2 where recruiting_manager_id = ?2 and role = 'AREA SALES MANAGER')",nativeQuery=true)
	//@Query(value = "select * from advisor_master am where status =?1 ",nativeQuery=true)

	 
    @Query(value = "select * from advisor_master am where status = ?1 order by id desc ", nativeQuery = true)          
	List<AdvisorEntity> findAllByStatus(String status);
    
	@Query(value = "select * from advisor_master am where status = ?1 order by id desc ", nativeQuery = true)
	List<AdvisorEntity> findAllByRecruitingManager(String managerId);

	@Query(value = "select * from advisor_master where approved_date is not null and status ='APPROVED' order by approved_date desc", nativeQuery = true)
	List<AdvisorEntity> getEmployeeList();

	@Query(value = "select distinct designation as field1, '' as field2, '' as field3, '' as field4, '' as field5, '' as field6 from advisor_master", nativeQuery = true)
	List<CommonObject> getEmployeeRoles();
	 

	@Query(value = "select email_id from advisor_master am where  email_id = ?1", nativeQuery = true)
	String getEmailId(String emailid);
	// //List<AdvisorEntity> findBbyEmailId(String emailId);

	@Query(value = "select password from advisor_master am where  email_id = ?1", nativeQuery = true)
	String getPassword(String emailid);


	@Query(value = "select * from advisor_master am where status =?1 and recruiting_manager_id =?2 union select * from advisor_master am where status = ?1 and recruiting_manager_id in( select email_id from advisor_master am2 where recruiting_manager_id = ?2 and role = 'Area Sales Manager')", nativeQuery=true)
	List<AdvisorEntity> getAllIinitiates(String status, String emailId);

	@Query(value = "select * from advisor_master am where status in('INITIATED','INPROGRESS','APPROVED') and recruiting_manager_id =?1 union select * from advisor_master am where status in('INITIATED','INPROGRESS','APPROVED') and recruiting_manager_id in( select email_id from advisor_master am2 where	recruiting_manager_id = ?1	and role = 'Area Sales Manager') order by id desc ", nativeQuery=true)
	List<AdvisorEntity> getAllIinitiatesByemailId(String emailId);


	//Below querys are used in add exam for notifications 
	@Query(value = "select *  from advisor_master am where designation = ?1 and status = 'APPROVED'", nativeQuery = true)
	List<AdvisorEntity> getRecordsAgainstDesignation(String designation);

	@Query(value ="select * from advisor_master am  where  designation in('Onboarding','Protection Trainee Consultant','Area Sales Manager','Executive Sales Manager','Senior Protection Consultant','Principle Appointed Representative','Director') and status='APPROVED'", nativeQuery = true)
	List<AdvisorEntity> getAllRecords();

	@Query(value = "select * from advisor_master am where status in('INITIATED', 'INPROGRESS', 'APPROVED') order by sent_date desc", nativeQuery = true)
	List<AdvisorEntity> findAllStatusDir();

	@Query(value = "SELECT COUNT(*) AS approved_count FROM advisor_master am where ( recruiting_manager_id = ?1 or ( recruiting_manager_id IN ( SELECT email_id FROM advisor_master am2 WHERE recruiting_manager_id = ?1 and role = 'Area Sales Manager')) ) AND status = ?2", nativeQuery = true)
	int findStatusCount(String emailId,String status);



	@Query(value = "SELECT * FROM advisor_master am where ( recruiting_manager_id = ?1 or ( recruiting_manager_id IN ( SELECT email_id FROM advisor_master am2  WHERE recruiting_manager_id = ?1    and role = 'Area Sales Manager'))) AND status = ?2", nativeQuery = true)
	List<AdvisorEntity> findAdvisorByStatus(String emailId,String status);
	
	
	@Query(value= "select *  from advisor_master where advisor_id  in (select advisor_id from exam_result_summary where exam_id=?1 group by advisor_id  )",nativeQuery = true)
	List<AdvisorEntity> getUserExams(Long examId);

}