package com.theassay.wealthmax.advisorapp.mapper;
import com.theassay.wealthmax.advisorapp.dto.*;
import com.theassay.wealthmax.advisorapp.enity.*;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NotificationTemplateMapper {

    NotificationTemplateEntity dtoToEntity(NotificationTemplateReq notificationTemplateReq);
    NotificationTemplateRes entityToDto(NotificationTemplateEntity notificationTemplateEntity);

}
