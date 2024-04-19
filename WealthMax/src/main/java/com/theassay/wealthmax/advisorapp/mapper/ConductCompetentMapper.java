package com.theassay.wealthmax.advisorapp.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.ConductCompetentReq;
import com.theassay.wealthmax.advisorapp.dto.ConductReq;
import com.theassay.wealthmax.advisorapp.enity.ConductCompetentAdviserEntity;
import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;

@Mapper(componentModel = "spring")

public interface ConductCompetentMapper {

    ConductCompetentAdviserEntity dtoToEntity(ConductCompetentReq conductCompetentReq);

    ConductCompetentRes entityToDto(ConductCompetentAdviserEntity conductCompetentAdviserEntity);
    
}

