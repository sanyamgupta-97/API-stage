package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.QuestionReq;
import com.theassay.wealthmax.advisorapp.enity.QuestionEntity;

@Mapper(componentModel = "spring")
public interface QuestionMapper {
    QuestionEntity dtoToEntity(QuestionReq questionReq) ;
    QuestionReq entityToDto(QuestionEntity questionEntity);


}
