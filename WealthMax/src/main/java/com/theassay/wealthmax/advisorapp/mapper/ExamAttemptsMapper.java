package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.ExamAtemptsReq;
import com.theassay.wealthmax.advisorapp.enity.ExmAtemptsEntity;

@Mapper(componentModel = "spring")
public interface ExamAttemptsMapper {

    ExmAtemptsEntity dtoToEntity(ExamAtemptsReq req);

    ExamAtemptsReq entityToDto(ExmAtemptsEntity exmAtemptsEntity);
}
