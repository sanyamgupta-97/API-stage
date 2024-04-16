package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.AddressHistoryReq;
import com.theassay.wealthmax.advisorapp.enity.CurrentAddressEntity;
import com.theassay.wealthmax.advisorapp.dto.*;
@Mapper(componentModel="spring")
public interface CurrentAdressMapper {
    @Mapping(source = "advisorId", target = "createdBy")
    @Mapping(source = "advisorId", target = "lastUpdatedBy")
    CurrentAddressEntity dtoToEntity(AddressHistoryReq AdressHistoryReq);

    @Mapping(target = "status", constant = "SUCCESS")
    AddressHistoryRes entityToDto(CurrentAddressEntity currentAddressEntity);

}
