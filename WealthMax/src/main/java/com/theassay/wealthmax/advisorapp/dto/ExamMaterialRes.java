package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class ExamMaterialRes {

    private Long id;
    private Long examId;
    private String examMaterialTitle;
    private int examMaterialType;
    private String examMaterial;
    
}
