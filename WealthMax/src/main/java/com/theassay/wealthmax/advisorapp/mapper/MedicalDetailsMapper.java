package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.MedicalDetailsReq;
import com.theassay.wealthmax.advisorapp.dto.MedicalDetailsRes;
import com.theassay.wealthmax.advisorapp.enity.MedicalDetailsEntity;

@Mapper(componentModel = "spring")
public interface MedicalDetailsMapper {

    MedicalDetailsEntity dtoToEntity(MedicalDetailsReq medicalDetailsReq);

    @Mapping(target = "status", constant = "SUCCESS")
    MedicalDetailsRes entityToDto(MedicalDetailsEntity medicalDetailsEntity);
    
}
