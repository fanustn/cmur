package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class HearingType implements Serializable {

	private static final long serialVersionUID = -3099905876406960978L;
	private Long hearingTypeId;
	private String hearingTypeName;
	private String createBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date createDate;
	private String lastUpdateBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;

	public Long getHearingTypeId() {
		return hearingTypeId;
	}

	public void setHearingTypeId(Long hearingTypeId) {
		this.hearingTypeId = hearingTypeId;
	}

	public String getHearingTypeName() {
		return hearingTypeName;
	}

	public void setHearingTypeName(String hearingTypeName) {
		this.hearingTypeName = hearingTypeName;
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
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result + ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((hearingTypeId == null) ? 0 : hearingTypeId.hashCode());
		result = prime * result + ((hearingTypeName == null) ? 0 : hearingTypeName.hashCode());
		result = prime * result + ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result + ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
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
		HearingType other = (HearingType) obj;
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
		if (hearingTypeId == null) {
			if (other.hearingTypeId != null)
				return false;
		} else if (!hearingTypeId.equals(other.hearingTypeId))
			return false;
		if (hearingTypeName == null) {
			if (other.hearingTypeName != null)
				return false;
		} else if (!hearingTypeName.equals(other.hearingTypeName))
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
		return true;
	}

	@Override
	public String toString() {
		return "HearingType [hearingTypeId=" + hearingTypeId + ", hearingTypeName=" + hearingTypeName + ", createBy="
				+ createBy + ", createDate=" + createDate + ", lastUpdateBy=" + lastUpdateBy + ", lastUpdateDate="
				+ lastUpdateDate + "]";
	}
}
