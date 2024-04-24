package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

@Data
public class NotificationRes implements Serializable {
    private Long id;
    private String title;
    private String description;
    private String userId;
    private String createdOn;
    private String createdBy;
    private String type;
    private String status;
}
