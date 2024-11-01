package com.theassay.wealthmax.advisorapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.theassay.wealthmax.advisorapp.enity.ExmAtemptsEntity;

public interface ExamAtemptsRepository extends JpaRepository<ExmAtemptsEntity,Long> {

     
    String baseQuery = "select " +
                    " em.id," +
                    " em.exam_description," +
                    " em.exam_duration," +
                    " em.exam_ending_date," + 
                    " em.exam_group," +
                    " em.exam_number_of_questions," +
                    " em.exam_starting_date," +
                    " em.exam_title," +
                    " em.exam_status," +
                    " em.exam_number_of_questions_added," +
                    " em.exam_instructions," +
                    " em.cpd_hours," +
                    " em.category," +
                    " em.cpd_activity," +
                    " em.format," +
                    " em.number_of_attempts," +
                    " coalesce(max(cr.number_of_cpd_attempts),0) as number_of_cpd_attempts " +
                " from" +
                    " exam_master em " +
                " left join exam_result_summary cr on " +  
                    " em.id = cr.exam_id " +
                    " and cr.advisor_id =?1 "+
                 " group by cr.advisor_id, cr.exam_id, em.id " +
                 " order by id desc " ;


    @Query(value = baseQuery,nativeQuery = true)
    List<ExmAtemptsEntity> getAllAdvisorExamsAtempts(String advisorId);

    String baseQuery1 = "select " +
                    " em.id," +
                    " em.exam_description," +
                    " em.exam_duration," +
                    " em.exam_ending_date," + 
                    " em.exam_group," +
                    " em.exam_number_of_questions," +
                    " em.exam_starting_date," +
                    " em.exam_title," +
                    " em.exam_status," +
                    " em.exam_number_of_questions_added," +
                    " em.exam_instructions," +
                    " em.cpd_hours," +
                    " em.category," +
                    " em.cpd_activity," +
                    " em.format," +
                    " em.number_of_attempts," +
                    " coalesce(max(cr.number_of_cpd_attempts),0) as number_of_cpd_attempts " +
                " from" +
                    " exam_master em " +
                " left join exam_result_summary cr on " +  
                    " em.id = cr.exam_id " +
                    " and cr.advisor_id =?1 "+
                    " where em.exam_group =?2 or em.exam_group='All'"+
                 " group by cr.advisor_id, cr.exam_id, em.id " +
                 " order by id desc " ;


    @Query(value = baseQuery1,nativeQuery = true)
    List<ExmAtemptsEntity> getAllAdvisorExamsAtemptsByGroup(String advisorId,String examGroup);
}
