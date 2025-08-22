package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;



public class ExternalWCSubType implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long wcSubTypeId;
	
	private Long wcTypeId;
	
	private String wcSubTypeDesc;
	
	private String createBy;
	
	private Date createDate;
	
	private Date lastUpdateDate;
	private String lastUpdateBy;
	
	private Boolean isExternalAccess;
	
	private Boolean isExternalUploadAccess;
	
	private Boolean isExternalDownloadAccess;
	
	
	public Boolean getIsExternalAccess() {
		return isExternalAccess;
	}
	public void setIsExternalAccess(Boolean isExternalAccess) {
		this.isExternalAccess = isExternalAccess;
	}
	public Boolean getIsExternalUploadAccess() {
		return isExternalUploadAccess;
	}
	public void setIsExternalUploadAccess(Boolean isExternalUploadAccess) {
		this.isExternalUploadAccess = isExternalUploadAccess;
	}
	public Boolean getIsExternalDownloadAccess() {
		return isExternalDownloadAccess;
	}
	public void setIsExternalDownloadAccess(Boolean isExternalDownloadAccess) {
		this.isExternalDownloadAccess = isExternalDownloadAccess;
	}
	public Long getWcSubTypeId() {
		return wcSubTypeId;
	}
	public void setWcSubTypeId(Long wcSubTypeId) {
		this.wcSubTypeId = wcSubTypeId;
	}
	public Long getWcTypeId() {
		return wcTypeId;
	}
	public void setWcTypeId(Long wcTypeId) {
		this.wcTypeId = wcTypeId;
	}
	public String getWcSubTypeDesc() {
		return wcSubTypeDesc;
	}
	public void setWcSubTypeDesc(String wcSubTypeDesc) {
		this.wcSubTypeDesc = wcSubTypeDesc;
	}
	public String getCreateBy() {
		return createBy;
	}
	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}
	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}
	public String getLastUpdateBy() {
		return lastUpdateBy;
	}
	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}
	@Override
	public String toString() {
		return "ExternalWCSubType [wcSubTypeId=" + wcSubTypeId + ", wcTypeId="
				+ wcTypeId + ", wcSubTypeDesc=" + wcSubTypeDesc + ", createBy="
				+ createBy + ", createDate=" + createDate + ", lastUpdateDate="
				+ lastUpdateDate + ", lastUpdateBy=" + lastUpdateBy
				+ ", isExternalAccess=" + isExternalAccess
				+ ", isExternalUploadAccess=" + isExternalUploadAccess
				+ ", isExternalDownloadAccess=" + isExternalDownloadAccess
				+ "]";
	}
	
	

}
