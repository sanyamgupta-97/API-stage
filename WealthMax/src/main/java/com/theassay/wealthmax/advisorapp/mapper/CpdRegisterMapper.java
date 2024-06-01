package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.CpdRegisterReq;
import com.theassay.wealthmax.advisorapp.enity.CpdRegisterEntity;

@Mapper(componentModel = "spring")
public interface CpdRegisterMapper {
  //@Mapping(target = "cpdStatus", constant = "pending")
    CpdRegisterEntity dtoToEntity(CpdRegisterReq cpdRegisterReq);
    CpdRegisterReq  entityToDto(CpdRegisterEntity cpdRegisterEntity);

}
