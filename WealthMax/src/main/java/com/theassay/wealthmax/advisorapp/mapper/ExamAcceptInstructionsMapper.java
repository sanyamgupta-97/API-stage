
package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.ExamAcceptInstructionsReq;
import com.theassay.wealthmax.advisorapp.enity.ExamAcceptInstructionsEntity;

@Mapper(componentModel="spring")
public interface ExamAcceptInstructionsMapper {

    // @Mapping(target = "examAcceptInstructions", expression = "java(new java.util.Date())")
    ExamAcceptInstructionsEntity dtoToEntity(ExamAcceptInstructionsReq ExamAcceptInstructionsReq);

}
