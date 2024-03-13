package com.theassay.wealthmax.advisorapp.dto;

import java.util.List;

public class EmailReqList {

    private List toList;
    private String body;
    private String subject;

    public List getToList() {
        return toList;
    }

    public void setToList(List toList) {
        this.toList = toList;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public EmailReqList(List toList, String body, String subject) {
        this.toList = toList;
        this.body = body;
        this.subject = subject;
    }

    public EmailReqList() {
        super();
    }
}
