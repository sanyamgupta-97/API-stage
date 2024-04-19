
package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.DocumentsReq;
import com.theassay.wealthmax.advisorapp.dto.DocumentsRes;
import com.theassay.wealthmax.advisorapp.enity.DocumentsEntity;

@Mapper(componentModel="spring")
public interface DocumentsMapper {
    
    DocumentsEntity dtoToEntity(DocumentsReq documentsReq);

    @Mapping(target = "status", constant = "SUCCESS")
    DocumentsRes entityToDto(DocumentsEntity documentsEntity);

}
