package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.ExamAnswerEntity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ExamAnswerRepository extends JpaRepository<ExamAnswerEntity,Long>{
    public ExamAnswerEntity getAnswerById(Long id);

    @Query(value = "select * from exam_answers where exam_id = ?1 and advisor_id = ?2 order by id",nativeQuery = true)
    List<ExamAnswerEntity> findTestPreview(int examId,String advisorId);


    @Query(value = "select * from exam_answers where exam_id = ?1 and advisor_id = ?2 order by id desc limit ?3",nativeQuery = true)
    List<ExamAnswerEntity> findNewTestPreview(int examId,String advisorId,int examNumberOfQuestions);

    
    String baseQuery =  " select  * from exam_answers " +
    "b.total_questions,"+
    "b.total_correct_answers,"+
    "b.percentage,"+
    " from " +
    " exam_answers a,"+
    "exam_result_summary b" ;

    String whereClauseAll=" where " +
    " exam_id = ?1 and advisor_id = ?2 order by id " ;

    @Query(value = baseQuery+whereClauseAll,nativeQuery = true)
    List<ExamAnswerEntity> findTestResult(int examId,String advisorId);


    
}
