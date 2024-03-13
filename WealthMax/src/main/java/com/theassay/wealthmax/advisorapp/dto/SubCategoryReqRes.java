package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class SubCategoryReqRes implements Serializable {
    private Long subCateforyId;
    private String subCategoryName;
    private Long categoryId;
    private String status;
}
