package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class CategoryReq implements Serializable {
    private final String categoryName;
}
