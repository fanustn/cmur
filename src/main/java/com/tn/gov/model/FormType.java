package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

//import com.fasterxml.jackson.annotation.JsonFormat;

public class FormType implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long formTypeId;

	private Long moduleId;

	private String formTypeDesc;
	
	private String createBy;
	//@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date createDate;
	//@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;
	private String lastUpdateBy;
	public Long getFormTypeId() {
		return formTypeId;
	}
	public void setFormTypeId(Long formTypeId) {
		this.formTypeId = formTypeId;
	}
	public Long getModuleId() {
		return moduleId;
	}
	public void setModuleId(Long moduleId) {
		this.moduleId = moduleId;
	}
	public String getFormTypeDesc() {
		return formTypeDesc;
	}
	public void setFormTypeDesc(String formTypeDesc) {
		this.formTypeDesc = formTypeDesc;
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
	
	
}