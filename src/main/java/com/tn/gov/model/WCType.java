package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;



public class WCType implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Long wcTypeId;

	private Long formTypeId;
	
	private String wcTypeDesc;
	
	private String createBy;

	private Date createDate;

	private Date lastUpdateDate;
	private String lastUpdateBy;


    private Date closeDate;
	
	public Long getWcTypeId() {
		return wcTypeId;
	}

	public void setWcTypeId(Long wcTypeId) {
		this.wcTypeId = wcTypeId;
	}

	public Long getFormTypeId() {
		return formTypeId;
	}

	public void setFormTypeId(Long formTypeId) {
		this.formTypeId = formTypeId;
	}

	public String getWcTypeDesc() {
		return wcTypeDesc;
	}

	public void setWcTypeDesc(String wcTypeDesc) {
		this.wcTypeDesc = wcTypeDesc;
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

	public Date getCloseDate() {
		return closeDate;
	}

	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result + ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((formTypeId == null) ? 0 : formTypeId.hashCode());
		result = prime * result + ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result + ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + ((wcTypeDesc == null) ? 0 : wcTypeDesc.hashCode());
		result = prime * result + ((wcTypeId == null) ? 0 : wcTypeId.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		WCType other = (WCType) obj;
		if (closeDate == null) {
			if (other.closeDate != null)
				return false;
		} else if (!closeDate.equals(other.closeDate))
			return false;
		if (createBy == null) {
			if (other.createBy != null)
				return false;
		} else if (!createBy.equals(other.createBy))
			return false;
		if (createDate == null) {
			if (other.createDate != null)
				return false;
		} else if (!createDate.equals(other.createDate))
			return false;
		if (formTypeId == null) {
			if (other.formTypeId != null)
				return false;
		} else if (!formTypeId.equals(other.formTypeId))
			return false;
		if (lastUpdateBy == null) {
			if (other.lastUpdateBy != null)
				return false;
		} else if (!lastUpdateBy.equals(other.lastUpdateBy))
			return false;
		if (lastUpdateDate == null) {
			if (other.lastUpdateDate != null)
				return false;
		} else if (!lastUpdateDate.equals(other.lastUpdateDate))
			return false;
		if (wcTypeDesc == null) {
			if (other.wcTypeDesc != null)
				return false;
		} else if (!wcTypeDesc.equals(other.wcTypeDesc))
			return false;
		if (wcTypeId == null) {
			if (other.wcTypeId != null)
				return false;
		} else if (!wcTypeId.equals(other.wcTypeId))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "WCType [wcTypeId=" + wcTypeId + ", formTypeId=" + formTypeId + ", wcTypeDesc=" + wcTypeDesc
				+ ", createBy=" + createBy + ", createDate=" + createDate + ", lastUpdateDate=" + lastUpdateDate
				+ ", lastUpdateBy=" + lastUpdateBy + ", closeDate=" + closeDate + "]";
	}

	
	
	

}
