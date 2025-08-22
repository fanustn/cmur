package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PartyAdditionalIssuesInclusion implements Serializable {
	private static final long serialVersionUID = -1544926228193358525L;
	private Long partyId;
	private String partyRole;
	private String partyName;
	private Long dcnAIId;
	private Integer partyPageNos;
	
	private List<PartyAdditionalIssuesDates> partyAIDates = new ArrayList<PartyAdditionalIssuesDates> ();
	private PartyAdditionalIssuesDates partyAIDate = new PartyAdditionalIssuesDates();
	private String partyAIDatesString;
	private Date partyAddDate;
	private String error;
	private Date createDate;

	private Date lastUpdateDate;

	private String createBy;

	private String lastUpdateBy;
	private Long partyUserId;
	
	public Long getPartyUserId() {
		return partyUserId;
	}
	public void setPartyUserId(Long partyUserId) {
		this.partyUserId = partyUserId;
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
	public List<PartyAdditionalIssuesDates> getPartyAIDates() {
		return partyAIDates;
	}
	public void setPartyAIDates(
			List<PartyAdditionalIssuesDates> partyAIDates) {
		this.partyAIDates = partyAIDates;
	}
	public Date getPartyAddDate() {
		return partyAddDate;
	}
	public void setPartyAddDate(Date partyAddDate) {
		this.partyAddDate = partyAddDate;
	}
	public PartyAdditionalIssuesDates getPartyAIDate() {
		return partyAIDate;
	}
	public void setPartyAIDate(PartyAdditionalIssuesDates partyAIDate) {
		this.partyAIDate = partyAIDate;
	}
	public String getPartyAIDatesString() {
		return partyAIDatesString;
	}
	public void setPartyAIDatesString(String partyAIDatesString) {
		this.partyAIDatesString = partyAIDatesString;
	}
	public Long getPartyId() {
		return partyId;
	}
	public void setPartyId(Long partyId) {
		this.partyId = partyId;
	}
	public String getPartyRole() {
		return partyRole;
	}
	public void setPartyRole(String partyRole) {
		this.partyRole = partyRole;
	}
	public String getPartyName() {
		return partyName;
	}
	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}
	public Long getDcnAIId() {
		return dcnAIId;
	}
	public void setDcnAIId(Long dcnAIId) {
		this.dcnAIId = dcnAIId;
	}
	public Integer getPartyPageNos() {
		return partyPageNos;
	}
	public void setPartyPageNos(Integer partyPageNos) {
		this.partyPageNos = partyPageNos;
	}
	@Override
	public String toString() {
		return "PartyAdditionalIssuesInclusion [partyId=" + partyId
				+ ", partyRole=" + partyRole + ", partyName=" + partyName
				+ ", dcnAIId=" + dcnAIId + ", partyPageNos=" + partyPageNos
				+ ", partyAIDates=" + partyAIDates + ", partyAIDate="
				+ partyAIDate + ", partyAIDatesString=" + partyAIDatesString
				+ ", partyAddDate=" + partyAddDate + ", error=" + error
				+ ", createDate=" + createDate + ", lastUpdateDate="
				+ lastUpdateDate + ", createBy=" + createBy + ", lastUpdateBy="
				+ lastUpdateBy + ", partyUserId=" + partyUserId + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((dcnAIId == null) ? 0 : dcnAIId.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result
				+ ((partyAIDate == null) ? 0 : partyAIDate.hashCode());
		result = prime * result
				+ ((partyAIDates == null) ? 0 : partyAIDates.hashCode());
		result = prime
				* result
				+ ((partyAIDatesString == null) ? 0 : partyAIDatesString
						.hashCode());
		result = prime * result
				+ ((partyAddDate == null) ? 0 : partyAddDate.hashCode());
		result = prime * result + ((partyId == null) ? 0 : partyId.hashCode());
		result = prime * result
				+ ((partyName == null) ? 0 : partyName.hashCode());
		result = prime * result
				+ ((partyPageNos == null) ? 0 : partyPageNos.hashCode());
		result = prime * result
				+ ((partyRole == null) ? 0 : partyRole.hashCode());
		result = prime * result
				+ ((partyUserId == null) ? 0 : partyUserId.hashCode());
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
		PartyAdditionalIssuesInclusion other = (PartyAdditionalIssuesInclusion) obj;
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
		if (dcnAIId == null) {
			if (other.dcnAIId != null)
				return false;
		} else if (!dcnAIId.equals(other.dcnAIId))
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
		if (partyAIDate == null) {
			if (other.partyAIDate != null)
				return false;
		} else if (!partyAIDate.equals(other.partyAIDate))
			return false;
		if (partyAIDates == null) {
			if (other.partyAIDates != null)
				return false;
		} else if (!partyAIDates.equals(other.partyAIDates))
			return false;
		if (partyAIDatesString == null) {
			if (other.partyAIDatesString != null)
				return false;
		} else if (!partyAIDatesString.equals(other.partyAIDatesString))
			return false;
		if (partyAddDate == null) {
			if (other.partyAddDate != null)
				return false;
		} else if (!partyAddDate.equals(other.partyAddDate))
			return false;
		if (partyId == null) {
			if (other.partyId != null)
				return false;
		} else if (!partyId.equals(other.partyId))
			return false;
		if (partyName == null) {
			if (other.partyName != null)
				return false;
		} else if (!partyName.equals(other.partyName))
			return false;
		if (partyPageNos == null) {
			if (other.partyPageNos != null)
				return false;
		} else if (!partyPageNos.equals(other.partyPageNos))
			return false;
		if (partyRole == null) {
			if (other.partyRole != null)
				return false;
		} else if (!partyRole.equals(other.partyRole))
			return false;
		if (partyUserId == null) {
			if (other.partyUserId != null)
				return false;
		} else if (!partyUserId.equals(other.partyUserId))
			return false;
		return true;
	}

	
}
