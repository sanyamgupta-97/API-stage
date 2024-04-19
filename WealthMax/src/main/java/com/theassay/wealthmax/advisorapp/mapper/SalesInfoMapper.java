package com.theassay.wealthmax.advisorapp.mapper;
import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SalesInfoMapper {

    SalesInfoEntity dtoToEntity(SalesInfoReq salesInfoReq);
        
    @Mapping(target = "status", constant = "SUCCESS")
    SalesInfoRes entityToDto(SalesInfoEntity salesInfoEntity);

}
