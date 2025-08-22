package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

public class PartyAdditionalIssuesDates implements Serializable {
	private static final long serialVersionUID = -1544926228193358525L;
	private Long partyDatesId;
	private Long partyId;
	private String partyAdditionalIssuesDate;
	private String error;
	private Date createDate;

	private Date lastUpdateDate;

	private String createBy;

	private String lastUpdateBy;
	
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
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public Long getPartyId() {
		return partyId;
	}
	public void setPartyId(Long partyId) {
		this.partyId = partyId;
	}
	
	public Long getPartyDatesId() {
		return partyDatesId;
	}
	public void setPartyDatesId(Long partyDatesId) {
		this.partyDatesId = partyDatesId;
	}
	public String getPartyAdditionalIssuesDate() {
		return partyAdditionalIssuesDate;
	}
	public void setPartyAdditionalIssuesDate(String partyAdditionalIssuesDate) {
		this.partyAdditionalIssuesDate = partyAdditionalIssuesDate;
	}
	@Override
	public String toString() {
		return "PartyAdditionalIssuesDates [partyDatesId=" + partyDatesId
				+ ", partyId=" + partyId + ", partyAdditionalIssuesDate="
				+ partyAdditionalIssuesDate + ", error=" + error
				+ ", createDate=" + createDate + ", lastUpdateDate="
				+ lastUpdateDate + ", createBy=" + createBy + ", lastUpdateBy="
				+ lastUpdateBy + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime
				* result
				+ ((partyAdditionalIssuesDate == null) ? 0
						: partyAdditionalIssuesDate.hashCode());
		result = prime * result
				+ ((partyDatesId == null) ? 0 : partyDatesId.hashCode());
		result = prime * result + ((partyId == null) ? 0 : partyId.hashCode());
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
		PartyAdditionalIssuesDates other = (PartyAdditionalIssuesDates) obj;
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
		if (partyAdditionalIssuesDate == null) {
			if (other.partyAdditionalIssuesDate != null)
				return false;
		} else if (!partyAdditionalIssuesDate
				.equals(other.partyAdditionalIssuesDate))
			return false;
		if (partyDatesId == null) {
			if (other.partyDatesId != null)
				return false;
		} else if (!partyDatesId.equals(other.partyDatesId))
			return false;
		if (partyId == null) {
			if (other.partyId != null)
				return false;
		} else if (!partyId.equals(other.partyId))
			return false;
		return true;
	}

	
}
