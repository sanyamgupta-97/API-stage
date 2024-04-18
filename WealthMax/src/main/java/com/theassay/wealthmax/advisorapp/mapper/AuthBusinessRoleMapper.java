package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.AuthorisationReq;
import com.theassay.wealthmax.advisorapp.enity.AuthBusinessRoleEntity;
import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;

@Mapper(componentModel = "spring")
public interface AuthBusinessRoleMapper {

    AuthBusinessRoleEntity dtoToEntity( AuthorisationRoles authorisationRoles);

    AuthorisationRolesRes entityToDto(AuthBusinessRoleEntity  authBusinessRoleEntity);
    
}
