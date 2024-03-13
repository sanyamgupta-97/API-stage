package com.theassay.wealthmax.advisorapp.dto;


import java.util.*;

public class EmailRequest {

	private String to;
	private String subject;
	private String body;
	private String cc;
	private String from="WealthMax<noreply@wealthmax.co.uk>";
	
	
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	public EmailRequest(String to, String subject, String body,String from) {
		super();
		this.to = to;
		this.subject = subject;
		this.body = body;
		this.from=from;
	}
	
	public EmailRequest(){
		super();
	}
    
}
