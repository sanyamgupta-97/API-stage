package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.theassay.wealthmax.advisorapp.dto.AdvisorReq;
import com.theassay.wealthmax.advisorapp.dto.PersonalInformationReq;
import com.theassay.wealthmax.advisorapp.enity.PersonalInformationEntity;


@Mapper(componentModel = "spring")

public interface PersonalInformationMapper {
    @Mapping(source = "advisorId", target = "advisorId")
    @Mapping(source = "nameOfCandidate", target = "fullName")
    @Mapping(source = "recruitingManager", target = "arName")
    @Mapping(source = "introducerName", target = "bdmReferenceName")
    @Mapping(source = "emailId", target = "emailAddress")
    @Mapping(source = "phoneNo", target = "telePhone")
    @Mapping(source = "designation", target = "jobTitle")
    @Mapping(source = "comments", target = "complianceComments")

    PersonalInformationEntity  dtoToEntity (AdvisorReq advisorReq ) ;
    //  @AfterMapping
    // default void setAdvisorStatus(@MappingTarget PersonalInformationEntity personalEntity) {
    //     personalEntity.setAdvisorStatus("INITIATED");
    // }

    @Mapping(target = "advisorStatus", constant = "INPROGRESS")
    @Mapping(source = "advisorId", target = "lastUpdatedBy")
    @Mapping(source = "referredBy", target = "createdBy")
    @Mapping(target = "createdOn", expression = "java(new java.sql.Timestamp(System.currentTimeMillis()))")
    @Mapping(target = "lastUpdatedOn", expression = "java(new java.sql.Timestamp(System.currentTimeMillis()))")

    PersonalInformationEntity dtoToEntity (PersonalInformationReq personalInformationReq);

    PersonalInformationReq EntityToDto (PersonalInformationEntity personalInformationEntity);


}
