package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ScheduleSubType implements Serializable {

	private static final long serialVersionUID = -3099905876406960978L;
	private Long scheduleSubTypeId;
	private Long scheduleTypeId;
	private String scheduleSubTypeName;
	private String createBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date createDate;
	private String lastUpdateBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;

	

	public Long getScheduleSubTypeId() {
		return scheduleSubTypeId;
	}

	public void setScheduleSubTypeId(Long scheduleSubTypeId) {
		this.scheduleSubTypeId = scheduleSubTypeId;
	}

	public Long getScheduleTypeId() {
		return scheduleTypeId;
	}

	public void setScheduleTypeId(Long scheduleTypeId) {
		this.scheduleTypeId = scheduleTypeId;
	}

	public String getScheduleSubTypeName() {
		return scheduleSubTypeName;
	}

	public void setScheduleSubTypeName(String scheduleSubTypeName) {
		this.scheduleSubTypeName = scheduleSubTypeName;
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
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime
				* result
				+ ((scheduleSubTypeId == null) ? 0 : scheduleSubTypeId
						.hashCode());
		result = prime
				* result
				+ ((scheduleSubTypeName == null) ? 0 : scheduleSubTypeName
						.hashCode());
		result = prime * result
				+ ((scheduleTypeId == null) ? 0 : scheduleTypeId.hashCode());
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
		ScheduleSubType other = (ScheduleSubType) obj;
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
		if (scheduleSubTypeId == null) {
			if (other.scheduleSubTypeId != null)
				return false;
		} else if (!scheduleSubTypeId.equals(other.scheduleSubTypeId))
			return false;
		if (scheduleSubTypeName == null) {
			if (other.scheduleSubTypeName != null)
				return false;
		} else if (!scheduleSubTypeName.equals(other.scheduleSubTypeName))
			return false;
		if (scheduleTypeId == null) {
			if (other.scheduleTypeId != null)
				return false;
		} else if (!scheduleTypeId.equals(other.scheduleTypeId))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "ScheduleSubType [scheduleSubTypeId=" + scheduleSubTypeId
				+ ", scheduleTypeId=" + scheduleTypeId
				+ ", scheduleSubTypeName=" + scheduleSubTypeName
				+ ", createBy=" + createBy + ", createDate=" + createDate
				+ ", lastUpdateBy=" + lastUpdateBy + ", lastUpdateDate="
				+ lastUpdateDate + "]";
	}
}
