package com.theassay.wealthmax.advisorapp.repository;

import com.theassay.wealthmax.advisorapp.enity.AdvisorEntity;
import com.theassay.wealthmax.advisorapp.enity.ExamEntity;

import com.theassay.wealthmax.common.CommonObject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ExamRepository extends JpaRepository<ExamEntity,Integer> {

    public ExamEntity getExamByid(Long id);

    public ExamEntity findAllById(Long id);

//    @Query(value = "select * from advisor_master order by id desc", nativeQuery = true)
//    List<CommonObject> getEmployeeExams();

    void deleteById(Long id);

    @Query(value ="select * from exam_master  order by id desc", nativeQuery = true)
    public List<ExamEntity> findingAll();
}
