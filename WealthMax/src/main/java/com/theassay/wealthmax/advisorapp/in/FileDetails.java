package com.theassay.wealthmax.advisorapp.in;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public class FileDetails {
	private String Id;
	private String fileName;
	private String fileDesc;
	private String category;
	private String sub_category1;
	private String sub_category2;
	public String getId() {
		return Id;
	}
	public void setId(String id) {
		Id = id;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getFileDesc() {
		return fileDesc;
	}
	public void setFileDesc(String fileDesc) {
		this.fileDesc = fileDesc;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getSub_category1() {
		return sub_category1;
	}
	public void setSub_category1(String sub_category1) {
		this.sub_category1 = sub_category1;
	}
	public String getSub_category2() {
		return sub_category2;
	}
	public void setSub_category2(String sub_category2) {
		this.sub_category2 = sub_category2;
	}


}
