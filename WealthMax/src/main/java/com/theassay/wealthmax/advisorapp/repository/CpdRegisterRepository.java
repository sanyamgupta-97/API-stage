package com.theassay.wealthmax.advisorapp.repository;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.theassay.wealthmax.advisorapp.enity.CpdRegisterEntity;

public interface CpdRegisterRepository extends JpaRepository<CpdRegisterEntity, Long>{

    //@Query(value = "select cr.exam_id,cr.id,cr.location,cr.location,cr.state,cr.minutes,cr.register_cpd_hours,cr.cpd_comments,cr.advisor_id,cr.course_name,cr.category,cr.format,cr.activity,cr.date,cr.number_of_cpd_attempts,cr.percentage,cr.cpd_activity,cr.name_of_candidate,cr.certificate_one,cr.certificate_two,cr.certificate_three,cr.certificate_four from cpd_register cr inner join (	select	advisor_id ,exam_id,	max(number_of_cpd_attempts) number_of_cpd_attempts	from	cpd_register where advisor_id = ?1	group by	advisor_id ,exam_id)b on	cr.advisor_id = b.advisor_id and cr.exam_id =b.exam_id	and cr.number_of_cpd_attempts = b.number_of_cpd_attempts order by cr.id desc", nativeQuery = true)
    @Query(value ="select * from cpd_register cr where advisor_id =?1 order by id desc" , nativeQuery = true)
    List<CpdRegisterEntity> findCpdByadvisorId(String advisorId);

    CpdRegisterEntity findCpdById(Long id);

    //@Query(value = "select cr.exam_id,cr.id,cr.location,cr.location,cr.state,cr.minutes,cr.register_cpd_hours,cr.cpd_comments,cr.advisor_id,cr.course_name,cr.category,cr.format,cr.activity,cr.date,cr.number_of_cpd_attempts,cr.percentage,cr.cpd_activity,cr.name_of_candidate,cr.certificate_one,cr.certificate_two,cr.certificate_three,cr.certificate_four from cpd_register cr inner join (	select	advisor_id ,exam_id,	max(number_of_cpd_attempts) number_of_cpd_attempts	from	cpd_register	group by	advisor_id ,exam_id)b on	cr.advisor_id = b.advisor_id and cr.exam_id =b.exam_id	and cr.number_of_cpd_attempts = b.number_of_cpd_attempts order by cr.id desc", nativeQuery = true)
    @Query(value ="select * from cpd_register order by id desc" , nativeQuery = true)
    List<CpdRegisterEntity> getAllCpdRegister();
    
    @Query(value = " select cr.exam_id,cr.id,cr.location,cr.location,cr.state,cr.minutes,cr.register_cpd_hours,cr.cpd_comments,cr.advisor_id,cr.course_name,cr.category,cr.format,cr.activity,cr.date,cr.number_of_cpd_attempts,cr.percentage,cr.cpd_activity,cr.name_of_candidate,cr.certificate_one,cr.certificate_two,cr.certificate_three,cr.certificate_four from cpd_register cr inner join (	select	advisor_id ,exam_id, max(number_of_cpd_attempts) number_of_cpd_attempts	from cpd_register where	advisor_id =?1	and exam_id =?2	group by advisor_id,exam_id )b on cr.advisor_id = b.advisor_id and cr.exam_id =b.exam_id and cr.number_of_cpd_attempts = b.number_of_cpd_attempts", nativeQuery = true)
    CpdRegisterEntity findcpdByExamId(String advisorId,int examId);

    // @Query(value ="select * from cpd_register cr where  advisor_id =?1 and id =?2", nativeQuery = true )
    // CpdRegisterEntity findCpdByadvisorIdId(String advisorId,Long id);


    @Query(value ="SELECT * FROM cpd_register p WHERE " +"p.name_of_candidate LIKE CONCAT('%',:nameOfTheCandidate,'%')", nativeQuery = true)
    Page<CpdRegisterEntity> findSearchList(String nameOfTheCandidate,Pageable pageable);
    


    @Query(value ="select * from cpd_register cr  where advisor_id IN(select advisor_id from advisor_master am where advisor_id =?1 union select advisor_id from advisor_master am where recruiting_manager_id in( select email_id from advisor_master am2 where recruiting_manager_id =?2 or email_id =?2)) order by cr.id desc ", nativeQuery = true)
    List<CpdRegisterEntity> findTeamCpdSummary(String advisorId,String emailId);


    @Query(value ="SELECT * FROM cpd_register cr where advisor_id  = ?1 ORDER BY id DESC LIMIT 3", nativeQuery = true)
     List<CpdRegisterEntity> getLAtestCPdRegister(String advisorId);


     @Query(value ="SELECT SUM(minutes) FROM cpd_register WHERE advisor_id = ?1" , nativeQuery = true)
     int getRegisterHours(String advisorId);

     void deleteCpdById(Long id);

}
