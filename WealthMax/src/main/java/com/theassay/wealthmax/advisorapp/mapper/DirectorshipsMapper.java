package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.DirectorshipsList;
import com.theassay.wealthmax.advisorapp.dto.DirectorshipsReq;
import com.theassay.wealthmax.advisorapp.dto.DirectorshipsRes;
import com.theassay.wealthmax.advisorapp.enity.DirectorshipsEntity;

@Mapper(componentModel="spring")
public interface DirectorshipsMapper {

    DirectorshipsEntity dtoToEntity(DirectorshipsReq directorshipsListReq);
    DirectorshipsEntity dtoToEntity(DirectorshipsList directorshipsList);

    DirectorshipsRes entityToDto(DirectorshipsEntity directorshipsEntity);
    


}
