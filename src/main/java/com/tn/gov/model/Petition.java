package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

public class Petition implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String petitionId;
	private String petitionDesc;
	private String createBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date createDate;
	private String lastUpdateBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;
	
	public String getPetitionId() {
		return petitionId;
	}
	public void setPetitionId(String petitionId) {
		this.petitionId = petitionId;
	}
	public String getPetitionDesc() {
		return petitionDesc;
	}
	public void setPetitionDesc(String petitionDesc) {
		this.petitionDesc = petitionDesc;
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
	public String getLastUpdateBy() {
		return lastUpdateBy;
	}
	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}
	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}
	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}
	
	@Override
	public String toString() {
		return "Petition [petitionId=" + petitionId + ", petitionDesc="
				+ petitionDesc + ",  createBy=" + createBy + ", createDate="
				+ createDate + ", lastUpdateBy=" + lastUpdateBy
				+ ", lastUpdateDate=" + lastUpdateDate + "]";
	}
	
}
