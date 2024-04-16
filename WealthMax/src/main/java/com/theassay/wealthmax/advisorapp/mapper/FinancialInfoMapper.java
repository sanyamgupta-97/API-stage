package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.FinancialInfoReq;
import com.theassay.wealthmax.advisorapp.enity.FinancialInfoEntity;
import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;
@Mapper(componentModel = "spring")
public interface FinancialInfoMapper {
    FinancialInfoEntity dtoToEntity(FinancialInfoReq req);

         
    @Mapping(target = "status", constant = "SUCCESS")
    FinancialInfoRes entityToDto(FinancialInfoEntity entity);

}
