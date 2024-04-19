package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.ExamSummaryReq;
import com.theassay.wealthmax.advisorapp.enity.ExamSummaryEntity;

@Mapper(componentModel = "spring")
public interface ExamSummaryMapper {

    ExamSummaryEntity dtoToEntity(ExamSummaryReq examSummaryReq);

}
