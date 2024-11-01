package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.CpdRegisterEntity;
import com.theassay.wealthmax.advisorapp.enity.ExamSummaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ExamSummaryRepository extends JpaRepository<ExamSummaryEntity,Integer> {
    
    // String baseQuery =  " select " +
    //                     " a.id, a.exam_title, " +
    //                     " a.exam_group, " +
    //                     "a.category,"+
    //                     "a.format,"+
    //                     "a.number_of_attempts,"+
    //                     " b.advisor_id , " +
    //                    // " b.submitted_date_time ,"+
    //                     " a.exam_starting_date , " +
    //                     " a.exam_ending_date , " +
    //                     " a.cpd_hours, " +
    //                     " a.exam_status, " +
    //                     " '' as exam_result, " +
    //                     " case " +
    //                     "  when a.exam_group = 'ALL' then ( " +
    //                     "  select " +
    //                     "   count(1) " +
    //                     "  from " +
    //                     "   advisor_master am)  " +
    //                     "  else ( " +
    //                     "  select " +
    //                     "   count(1) " +
    //                     "  from " +
    //                     "   advisor_master c " +
    //                     "  where " +
    //                     "   c.designation = a.exam_group ) " +
    //                     " end as total_users, " +
    //                     " count(distinct b.advisor_id) as attempted_users, " +
    //                     " a.exam_number_of_questions as total_questions, " +
    //                     " sum(b.result) as total_correct_answers, " +
    //                     " (sum(b.result)/a.exam_number_of_questions)*100 as percentage " +
    //                     " from " +
    //                     " exam_master a, " +
    //                     " exam_answers b" ;

    //  String whereClauseAll =        " where " +
    //                                 " a.id = b.exam_id " ;

    //  String whereClauseAdvisor = " and b.advisor_id = ?1 ";

    //  String whereClauseAdvisorExam = " and a.id = ?2 and b.exam_id = ?2 ";

    //  String groupBy =   " group by a.id, a.exam_title, " +
    //                     " a.exam_group, " +
    //                     " b.advisor_id, " +
    //                     " a.exam_starting_date , " +
    //                     " a.exam_ending_date , " +
    //                     " a.exam_status, " +
    //                     "a.category,"+
    //                     "a.format,"+
    //                     "a.number_of_attempts,"+
    //                     " a.exam_number_of_questions order by a.exam_starting_date desc     ";

    @Query(value = "select * from exam_result_summary cr order by cr.id desc", nativeQuery = true)
    List<ExamSummaryEntity> getAllEmployeeExams();

    @Query(value = "select * from exam_result_summary cr inner join (select advisor_id , exam_id,max(number_of_cpd_attempts) number_of_cpd_attempts from exam_result_summary where advisor_id = ?1 group by advisor_id ,exam_id)b on cr.advisor_id = b.advisor_id and cr.exam_id = b.exam_id and cr.number_of_cpd_attempts = b.number_of_cpd_attempts order by cr.id desc", nativeQuery = true)
    List<ExamSummaryEntity> getAllAdvisorExams(String advisorId);

    @Query(value = " select * from exam_result_summary cr inner join (	select	advisor_id ,exam_id, max(number_of_cpd_attempts) number_of_cpd_attempts	from exam_result_summary where	advisor_id =?1	and exam_id =?2	group by advisor_id,exam_id )b on cr.advisor_id = b.advisor_id and cr.exam_id =b.exam_id and cr.number_of_cpd_attempts = b.number_of_cpd_attempts", nativeQuery = true)
    ExamSummaryEntity findcpdByExamId(String advisorId,int examId);


    @Query(value ="select * from exam_result_summary cr  where advisor_id IN(select advisor_id from advisor_master am where advisor_id =?1 union select advisor_id from advisor_master am where recruiting_manager_id in( select email_id from advisor_master am2 where recruiting_manager_id =?2 or email_id =?2)) order by cr.id desc ", nativeQuery = true)
    List<ExamSummaryEntity> findTeamSummary(String advisorId,String emailId);

    ExamSummaryEntity findCpdById(Long id);


    @Query(value = "SELECT * FROM exam_result_summary ers  where advisor_id  = ?1 ORDER BY id DESC LIMIT 3", nativeQuery = true)
    List<ExamSummaryEntity> getThreeRecords(String advisorId);

    @Query(value = "SELECT sum(cpd_houtrs*60) FROM exam_result_summary ers  WHERE advisor_id  = ?1", nativeQuery = true)
    int getHoursCOunt(String advisorId);

    
    @Query(value = "select * from  exam_result_summary WHERE id in ( SELECT id  FROM exam_result_summary  WHERE advisor_id = ?1 AND exam_id = ?2 ORDER BY id DESC LIMIT 1)", nativeQuery = true)
    ExamSummaryEntity findLatestRecord(String advisorId,int examId);

    @Query(value = "SELECT * FROM exam_result_summary ers  where advisor_id  = ?1 and exam_id=?2", nativeQuery = true)
    List<ExamSummaryEntity> getUserExamRecords(String advisorId,int examId);

    @Query(value = "WITH ranked_records AS (\n" + 
    		"	    SELECT\n" + 
    		"	        \"id\",\n" + 
    		"	        \"advisor_id\",\n" + 
    		"	        \"exam_title\",\n" + 
    		"	        \"percentage\",\n" + 
    		"	        \"category\",\n" + 
    		"	        \"format\",\n" + 
    		"	        \"number_of_attempts\",\n" + 
    		"	        \"activity\",\n" + 
    		"	        \"cpd_houtrs\",\n" + 
    		"	        \"date\",\n" + 
    		"	        \"exam_id\",\n" + 
    		"	        \"name_of_candidate\",\n" + 
    		"	        \"number_of_cpd_attempts\",\n" + 
    		"	        \"exam_status\",\n" + 
    		"	        ROW_NUMBER() OVER (PARTITION BY \"advisor_id\" ORDER BY \"number_of_cpd_attempts\" DESC) AS rn\n" + 
    		"	    FROM\n" + 
    		"	    exam_result_summary where exam_id=?1\n" + 
    		"	)\n" + 
    		"	SELECT\n" + 
    		"	    \"id\",\n" + 
    		"	    \"advisor_id\",\n" + 
    		"	    \"exam_title\",\n" + 
    		"	    \"percentage\",\n" + 
    		"	    \"category\",\n" + 
    		"	    \"format\",\n" + 
    		"	    \"number_of_attempts\",\n" + 
    		"	    \"activity\",\n" + 
    		"	    \"cpd_houtrs\",\n" + 
    		"	    \"date\",\n" + 
    		"	    \"exam_id\",\n" + 
    		"	    \"name_of_candidate\",\n" + 
    		"	    \"number_of_cpd_attempts\",\n" + 
    		"	    \"exam_status\"\n" + 
    		"	FROM\n" + 
    		"	    ranked_records\n" + 
    		"	WHERE\n" + 
    		"	    rn = 1;", nativeQuery = true)
    List<ExamSummaryEntity> getExamUserRecords(int examId);
}


