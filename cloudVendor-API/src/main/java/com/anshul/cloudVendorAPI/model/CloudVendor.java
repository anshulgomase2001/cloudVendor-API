package com.anshul.cloudVendorAPI.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cloud_vendor")
public class CloudVendor {
	
	@Id
	private String clId;
	private String clName;
	private String clAddress;
	private String clPhoneNo;
	
	public CloudVendor(String clId, String clName, String clAddress, String clPhoneNo) {
		super();
		this.clId = clId;
		this.clName = clName;
		this.clAddress = clAddress;
		this.clPhoneNo = clPhoneNo;
	}

	
	public String getClId() {
		return clId;
	}

	public void setClId(String clId) {
		this.clId = clId;
	}

	public String getClName() {
		return clName;
	}

	public void setClName(String clName) {
		this.clName = clName;
	}

	public String getClAddress() {
		return clAddress;
	}

	public void setClAddress(String clAddress) {
		this.clAddress = clAddress;
	}

	public String getClPhoneNo() {
		return clPhoneNo;
	}

	public void setClPhoneNo(String clPhoneNo) {
		this.clPhoneNo = clPhoneNo;
	}
	
	

}
