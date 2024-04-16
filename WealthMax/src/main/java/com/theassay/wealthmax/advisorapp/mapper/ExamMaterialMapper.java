package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.ExamMaterialReq;
import com.theassay.wealthmax.advisorapp.enity.ExamMaterialEntity;

@Mapper(componentModel = "spring")
public interface ExamMaterialMapper {
    
    ExamMaterialEntity dtoToEntity(ExamMaterialReq examMaterialReq);

    ExamMaterialReq EntityToDto(ExamMaterialEntity examMaterialEntity);
}
