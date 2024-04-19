package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.CpdRegisterReq;
import com.theassay.wealthmax.advisorapp.enity.CpdRegisterEntity;

@Mapper(componentModel = "spring")
public interface CpdRegisterMapper {

    CpdRegisterEntity dtoToEntity(CpdRegisterReq cpdRegisterReq);
    CpdRegisterReq  entityToDto(CpdRegisterEntity cpdRegisterEntity);

}
