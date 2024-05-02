package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.FinancialInfoReq;
import com.theassay.wealthmax.advisorapp.dto.FinancialInfoRes;
import com.theassay.wealthmax.advisorapp.enity.FinancialInfoEntity;


@Mapper(componentModel = "spring")
public interface FinancialInfoMapper {

    //@Mapping(source = "haveAwill", target = "haveAWill")
    FinancialInfoEntity dtoToEntity(FinancialInfoReq req);

         
    @Mapping(target = "status", constant = "SUCCESS")
   // @Mapping(source = "haveAWill", target = "haveAwill")
    FinancialInfoRes entityToDto(FinancialInfoEntity entity);

}
