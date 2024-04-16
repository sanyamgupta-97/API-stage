package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.EmployeeDocumentsReq;
import com.theassay.wealthmax.advisorapp.enity.EmployeeDocumentEntity;

@Mapper(componentModel="spring")
public interface EmployeeDocumentsMapper {
    
    EmployeeDocumentEntity dtoToEntity(EmployeeDocumentsReq employeeDocumentsReq);
    

}
