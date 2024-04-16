package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.ExamAnswerReq;
import com.theassay.wealthmax.advisorapp.enity.ExamAnswerEntity;

@Mapper(componentModel="spring")
public interface ExamAnswerMapper {

    ExamAnswerEntity dtoToEntity(ExamAnswerReq examAnswerReq );
    ExamAnswerReq entityToDto(ExamAnswerEntity examAnswerEntity);


}
