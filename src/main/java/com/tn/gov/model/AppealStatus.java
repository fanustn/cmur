package com.tn.gov.model;

import java.io.Serializable;

public class AppealStatus implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String statusCode;
	private int statusCount;
	public String getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public int getStatusCount() {
		return statusCount;
	}
	public void setStatusCount(int statusCount) {
		this.statusCount = statusCount;
	}
	@Override
	public String toString() {
		return "AppealStatus [statusCode=" + statusCode + ", statusCount="
				+ statusCount + "]";
	}
	
	
	
	
	

}
