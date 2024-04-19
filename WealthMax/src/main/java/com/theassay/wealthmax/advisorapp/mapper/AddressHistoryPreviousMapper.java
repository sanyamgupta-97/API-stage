package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.theassay.wealthmax.advisorapp.dto.AddressHistoryPreviousReq;
import com.theassay.wealthmax.advisorapp.dto.AddressHistoryReq;
import com.theassay.wealthmax.advisorapp.enity.PreviousAddressEntity;
import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;

@Mapper(componentModel = "spring")

public interface AddressHistoryPreviousMapper {
    @Mapping(source = "advisorId", target = "createdBy")
    @Mapping(source = "advisorId", target = "lastUpdatedBy")
    PreviousAddressEntity addressHistoryReqToPreviousAddressEntity(AddressHistoryPreviousReq addressHistoryPreviousReq);
    AddressHistoryPreviousRes entityToDto(PreviousAddressEntity previousAddressEntity);
    
}


