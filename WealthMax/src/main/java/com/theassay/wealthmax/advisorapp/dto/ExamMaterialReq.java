package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

@Data
public class ExamMaterialReq {

    private Long id;
    private Long examId;
    private String examMaterialTitle;
    private int examMaterialType;
    private String examMaterial;
    
}
