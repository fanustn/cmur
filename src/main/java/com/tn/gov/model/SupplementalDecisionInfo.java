package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;


public class SupplementalDecisionInfo implements Serializable {

	private static final long serialVersionUID = -1059148740427019578L;
	
	private Long supplementalDecisionInfoId;
	
	private String supplementalDecisionInfoDescription;
	private String createBy;
	private String lastUpdateBy;
	private Date createDate;

    private Date lastUpdateDate;
   
	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public String getLastUpdateBy() {
		return lastUpdateBy;
	}

	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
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

	public Long getSupplementalDecisionInfoId() {
		return supplementalDecisionInfoId;
	}

	public void setSupplementalDecisionInfoId(Long supplementalDecisionInfoId) {
		this.supplementalDecisionInfoId = supplementalDecisionInfoId;
	}

	public String getSupplementalDecisionInfoDescription() {
		return supplementalDecisionInfoDescription;
	}

	public void setSupplementalDecisionInfoDescription(
			String supplementalDecisionInfoDescription) {
		this.supplementalDecisionInfoDescription = supplementalDecisionInfoDescription;
	}

	@Override
	public String toString() {
		return "SupplementalDecisionInfo [supplementalDecisionInfoId="
				+ supplementalDecisionInfoId
				+ ", supplementalDecisionInfoDescription="
				+ supplementalDecisionInfoDescription + ", createBy="
				+ createBy + ", lastUpdateBy=" + lastUpdateBy + ", createDate="
				+ createDate + ", lastUpdateDate=" + lastUpdateDate + "]";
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
				+ ((supplementalDecisionInfoDescription == null) ? 0
						: supplementalDecisionInfoDescription.hashCode());
		result = prime
				* result
				+ ((supplementalDecisionInfoId == null) ? 0
						: supplementalDecisionInfoId.hashCode());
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
		SupplementalDecisionInfo other = (SupplementalDecisionInfo) obj;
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
		if (supplementalDecisionInfoDescription == null) {
			if (other.supplementalDecisionInfoDescription != null)
				return false;
		} else if (!supplementalDecisionInfoDescription
				.equals(other.supplementalDecisionInfoDescription))
			return false;
		if (supplementalDecisionInfoId == null) {
			if (other.supplementalDecisionInfoId != null)
				return false;
		} else if (!supplementalDecisionInfoId
				.equals(other.supplementalDecisionInfoId))
			return false;
		return true;
	}

	
}
