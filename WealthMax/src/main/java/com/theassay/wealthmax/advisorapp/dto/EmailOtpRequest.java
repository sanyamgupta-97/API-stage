package com.theassay.wealthmax.advisorapp.dto;

public class EmailOtpRequest {
	
	
	
	private String to;
	private String body="Your verifiction code is :"+"9274392";
	public void setBody(String body) {
		this.body = body;
	}
	private String subject;

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getBody() {
		return body;
	}
	
	public String getSubject() {
		return subject;
	}
	
	
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	
}

