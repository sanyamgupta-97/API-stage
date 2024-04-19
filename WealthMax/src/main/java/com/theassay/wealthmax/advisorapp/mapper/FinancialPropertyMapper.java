package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.FinancialPropertyReq;
import com.theassay.wealthmax.advisorapp.enity.FinancialPropertyEntity;
import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;
@Mapper(componentModel = "spring")
public interface FinancialPropertyMapper {
    
    FinancialPropertyEntity dtoToEntity(FinancialPropertyReq req);
    FinancialPropertyRes entityToDto(FinancialPropertyEntity entity);

}
