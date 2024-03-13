package com.theassay.wealthmax.advisorapp.dto;

public class FileResponse {

	private String Id;
	private String title;
	private String fileDesc;
	private String category;
	private String sub_category1;
	private String sub_category2;
	private String fileData;
	private String message;
	public String getId() {
		return Id;
	}
	public void setId(String id) {
		Id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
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
	public String getFileData() {
		return fileData;
	}
	public void setFileData(String fileData) {
		this.fileData = fileData;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
}
