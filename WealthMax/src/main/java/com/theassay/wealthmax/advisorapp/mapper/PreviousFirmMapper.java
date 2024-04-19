package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.PreviousFirmReq;
import com.theassay.wealthmax.advisorapp.dto.PreviousFirmRes;
import com.theassay.wealthmax.advisorapp.enity.PreviousFirmEntity;

@Mapper(componentModel = "spring")
public interface PreviousFirmMapper {

    PreviousFirmEntity dtoToEntity(PreviousFirmReq previousFirmReq);
    
    PreviousFirmRes entityToDto(PreviousFirmEntity previousFirmEntity);
}   
