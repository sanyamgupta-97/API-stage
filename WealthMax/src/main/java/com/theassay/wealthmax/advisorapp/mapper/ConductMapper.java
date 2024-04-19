package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.ConductReq;
import com.theassay.wealthmax.advisorapp.dto.ConductRes;
import com.theassay.wealthmax.advisorapp.enity.ConductEntity;

@Mapper(componentModel = "spring")

public interface ConductMapper {
    
    ConductEntity dtoToEntity(ConductReq conductReq);
    
    @Mapping(target = "status", constant = "SUCCESS")
    ConductRes entityToDto(ConductEntity conductEntity);

}
