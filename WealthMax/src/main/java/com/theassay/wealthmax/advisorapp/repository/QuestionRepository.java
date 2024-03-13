package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.QuestionEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestionRepository extends JpaRepository<QuestionEntity, Integer> {

    // @Query(value = "select * from question_master where exam_id = ?1 order by
    // random()",nativeQuery = true)
    public QuestionEntity findAllExamById(Long examId);

   

    @Query(value = "select * from question_master where exam_id = ?1 order by random() LIMIT ?2", nativeQuery = true)
    public List<QuestionEntity> findAllByExamId(Long examId,int examNumberOfQuestions); 
    // TODO Auto-generated method st

    @Query(value = "select * from question_master where exam_id = ?1 order by random() ", nativeQuery = true)
    public List<QuestionEntity> findAllRandomByExamId(Long examId);




    // @Query(value = "select * from question_master order by random()",nativeQuery
    // = true)
    // public List<QuestionEntity> findAllQuesion();

    void deleteById(Long id);
}
