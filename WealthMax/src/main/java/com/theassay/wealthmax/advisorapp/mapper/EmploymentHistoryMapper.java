package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.EmploymentHistoryRes;
import com.theassay.wealthmax.advisorapp.dto.EmploymentHistroryReq;
import com.theassay.wealthmax.advisorapp.enity.EmploymentHistroryEntity;

@Mapper(componentModel="spring")
public interface EmploymentHistoryMapper {

    EmploymentHistroryEntity dtoToEntity(EmploymentHistroryReq employeeDocumentReq);

    @Mapping(target = "status", constant = "SUCCESS")
    EmploymentHistoryRes entityToDto(EmploymentHistroryEntity employmentHistroryEntity);


}
