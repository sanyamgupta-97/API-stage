package com.theassay.wealthmax.advisorapp.mapper;

import org.mapstruct.Mapper;

import com.theassay.wealthmax.advisorapp.dto.CategoryReq;
import com.theassay.wealthmax.advisorapp.enity.CategoryEntity;

@Mapper(componentModel = "spring")

public interface CategoryMapper {

    CategoryEntity dtoToEntity(CategoryReq categoryReq);

    CategoryReq EntityToDto( CategoryEntity categoryEntity);

}
