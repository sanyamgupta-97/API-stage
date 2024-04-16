package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.AdvisorReq;
import com.theassay.wealthmax.advisorapp.dto.AdvisorRes;
import com.theassay.wealthmax.advisorapp.enity.AdvisorEntity;


@Mapper(componentModel = "spring")
public interface AdvisorMapper {

    AdvisorEntity dtoToEntity(AdvisorReq advisorReq);
    AdvisorRes entityToDto(AdvisorEntity advisorEntity);



}
