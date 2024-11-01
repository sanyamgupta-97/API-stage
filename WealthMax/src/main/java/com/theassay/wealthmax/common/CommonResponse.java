package com.theassay.wealthmax.common;

import lombok.Data;

@Data
public class CommonResponse {

	public String status;
	public void setStatus(String status) {
		this.status = status;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String message;
	public String id;
	
}
