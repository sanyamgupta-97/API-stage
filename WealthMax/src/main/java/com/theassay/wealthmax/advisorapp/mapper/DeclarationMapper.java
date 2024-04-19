package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.DeclarationReq;
import com.theassay.wealthmax.advisorapp.dto.DeclarationRes;
import com.theassay.wealthmax.advisorapp.enity.DeclarationEntity;

@Mapper(componentModel="spring")
public interface DeclarationMapper {
    DeclarationEntity dtoToEntity(DeclarationReq declarationReq);

    @Mapping(target = "status", constant = "SUCCESS")
    DeclarationRes entityToDto(DeclarationEntity entity);
}
