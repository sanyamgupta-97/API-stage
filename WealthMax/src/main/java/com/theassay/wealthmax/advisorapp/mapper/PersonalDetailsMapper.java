package com.theassay.wealthmax.advisorapp.mapper;
import com.theassay.wealthmax.advisorapp.enity.PersonalDetailsEntity;
import com.theassay.wealthmax.advisorapp.dto.PersonalDetailsReq;
import com.theassay.wealthmax.advisorapp.dto.PersonalDetailsRes;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonalDetailsMapper {

    PersonalDetailsEntity dtoToEntity(PersonalDetailsReq personalDetailsReq);
    
    @Mapping(target = "status", constant = "SUCCESS")
    PersonalDetailsRes entityToDto(PersonalDetailsEntity personalDetailsEntity);

}
