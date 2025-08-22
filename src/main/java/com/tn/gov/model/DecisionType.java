package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;


public class DecisionType implements Serializable {

	private static final long serialVersionUID = -1059148740427019578L;
	
	private Long decisionTypeId;
	private String decisionTypeDescription;

	private String createBy;
	private String lastUpdateBy;
	private Date createDate;

    private Date lastUpdateDate;
    private String courtType;
    
	public String getCourtType() {
		return courtType;
	}

	public void setCourtType(String courtType) {
		this.courtType = courtType;
	}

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

	public Long getDecisionTypeId() {
		return decisionTypeId;
	}

	public void setDecisionTypeId(Long decisionTypeId) {
		this.decisionTypeId = decisionTypeId;
	}

	public String getDecisionTypeDescription() {
		return decisionTypeDescription;
	}

	public void setDecisionTypeDescription(String decisionTypeDescription) {
		this.decisionTypeDescription = decisionTypeDescription;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((courtType == null) ? 0 : courtType.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime
				* result
				+ ((decisionTypeDescription == null) ? 0
						: decisionTypeDescription.hashCode());
		result = prime * result
				+ ((decisionTypeId == null) ? 0 : decisionTypeId.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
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
		DecisionType other = (DecisionType) obj;
		if (courtType == null) {
			if (other.courtType != null)
				return false;
		} else if (!courtType.equals(other.courtType))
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
		if (decisionTypeDescription == null) {
			if (other.decisionTypeDescription != null)
				return false;
		} else if (!decisionTypeDescription
				.equals(other.decisionTypeDescription))
			return false;
		if (decisionTypeId == null) {
			if (other.decisionTypeId != null)
				return false;
		} else if (!decisionTypeId.equals(other.decisionTypeId))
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
		return "DecisionType [decisionTypeId=" + decisionTypeId
				+ ", decisionTypeDescription=" + decisionTypeDescription
				+ ", createBy=" + createBy + ", lastUpdateBy=" + lastUpdateBy
				+ ", createDate=" + createDate + ", lastUpdateDate="
				+ lastUpdateDate + ", courtType=" + courtType + "]";
	}
	
	
}
