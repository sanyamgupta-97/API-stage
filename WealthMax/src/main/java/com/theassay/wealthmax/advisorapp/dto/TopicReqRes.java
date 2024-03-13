package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class TopicReqRes implements Serializable {
    private Long topicId;
    private String topicName;
    private Long categoryId;
    private Long subCategoryId;
    private String status;
}
