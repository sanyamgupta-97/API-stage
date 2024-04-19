package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.AuthorisationReq;
import com.theassay.wealthmax.advisorapp.enity.AuthorisationEntity;
import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;


@Mapper(componentModel = "spring")
public interface AuthorisationMapper {

    AuthorisationEntity dtoToEntity(AuthorisationReq authorisationReq);

    
    @Mapping(target = "status", constant = "SUCCESS")
    AuthorizationRes entityToDto(AuthorisationEntity authorisationEntity);



}
