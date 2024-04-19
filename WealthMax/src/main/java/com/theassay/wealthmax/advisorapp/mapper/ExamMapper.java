package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.ExamReq;
import com.theassay.wealthmax.advisorapp.enity.ExamEntity;

@Mapper(componentModel = "spring")
public interface ExamMapper {

    ExamEntity dtoToEntity(ExamReq examReq );
    ExamReq entityToDto(ExamEntity examEntity );

}
