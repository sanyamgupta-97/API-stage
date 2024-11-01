package com.theassay.wealthmax.advisorapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theassay.wealthmax.advisorapp.enity.ExamAcceptInstructionsEntity;

public interface ExamAcceptInstructionsRepository extends JpaRepository<ExamAcceptInstructionsEntity,Long>{


    ExamAcceptInstructionsEntity findExamAcceptInstructionById(Long id);
    
}
