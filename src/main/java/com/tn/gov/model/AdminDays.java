package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;

import com.fasterxml.jackson.annotation.JsonFormat;

public class AdminDays implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long adminDaysId;
	private String adminDaysName;
	private Long adminDaysCount;
	private String createBy;
	private Date createDate;
	private String lastUpdateBy;
	private Date lastUpdateDate;
	private String action;
	private boolean success;
	private String error;
    
	
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public Long getAdminDaysId() {
		return adminDaysId;
	}
	public void setAdminDaysId(Long adminDaysId) {
		this.adminDaysId = adminDaysId;
	}
	public String getAdminDaysName() {
		return adminDaysName;
	}
	public void setAdminDaysName(String adminDaysName) {
		this.adminDaysName = adminDaysName;
	}
	public Long getAdminDaysCount() {
		return adminDaysCount;
	}
	public void setAdminDaysCount(Long adminDaysCount) {
		this.adminDaysCount = adminDaysCount;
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
		return "AdminDays [adminDaysId=" + adminDaysId + ", adminDaysName="
				+ adminDaysName + ", adminDaysCount=" + adminDaysCount
				+ ", createBy=" + createBy + ", createDate=" + createDate
				+ ", lastUpdateBy=" + lastUpdateBy + ", lastUpdateDate="
				+ lastUpdateDate + ", action=" + action + ", success="
				+ success + ", error=" + error + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result
				+ ((adminDaysCount == null) ? 0 : adminDaysCount.hashCode());
		result = prime * result
				+ ((adminDaysId == null) ? 0 : adminDaysId.hashCode());
		result = prime * result
				+ ((adminDaysName == null) ? 0 : adminDaysName.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + (success ? 1231 : 1237);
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
		AdminDays other = (AdminDays) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (adminDaysCount == null) {
			if (other.adminDaysCount != null)
				return false;
		} else if (!adminDaysCount.equals(other.adminDaysCount))
			return false;
		if (adminDaysId == null) {
			if (other.adminDaysId != null)
				return false;
		} else if (!adminDaysId.equals(other.adminDaysId))
			return false;
		if (adminDaysName == null) {
			if (other.adminDaysName != null)
				return false;
		} else if (!adminDaysName.equals(other.adminDaysName))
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
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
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
		if (success != other.success)
			return false;
		return true;
	}
	

}
