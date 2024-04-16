package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.QualificationRes;
import com.theassay.wealthmax.advisorapp.dto.QualificationsReq;
import com.theassay.wealthmax.advisorapp.enity.QualificationsEntity;

@Mapper(componentModel = "spring")
public interface QualificationMapper {
    QualificationsEntity dtoToEntity(QualificationsReq qualificationsReq);
    @Mapping(target = "status", constant = "SUCCESS" )
    QualificationRes entityToDto(QualificationsEntity qualificationsEntity);
}
