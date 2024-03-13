package com.theassay.wealthmax.advisorapp.dto;

import lombok.Data;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.Date;

@Data
public class NotificationRes implements Serializable {
    private final Long id;
    private final String title;
    private final String description;
    private final String userId;
    private final String createdOn;
    private final String createdBy;
    private String type;
    private final String status;
}
