package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Transient;

public class EmployerIndividual implements Serializable {
	
	private static final long serialVersionUID = 8775935666378971292L;

	private Long employerId;
	private Long individualId;
	
	private Long relatedEmployerId;
	private Date closeDate;
	
	private String ownerName;
	private Integer ownerType;
	private String ownerTypeDesc;
	private String remarks;
	
	private String userId;
    private Date createdDate;
	private String lastUpdatedBy;
    private Date lastUpdatedDate;

	private Boolean historyFlag;
	
	private String individualFirstName;
	private String individualmiddleInitial;
	private String individualLastName;
	
	private Boolean ediFlag;

	private boolean success;
	private String error;	
	private String action;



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


	public Long getEmployerId() {
		return employerId;
	}


	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}


	public Long getIndividualId() {
		return individualId;
	}


	public void setIndividualId(Long individualId) {
		this.individualId = individualId;
	}


	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}


	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
	}


	public Date getCloseDate() {
		return closeDate;
	}


	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}


	public String getOwnerName() {
		return ownerName;
	}


	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}


	public Integer getOwnerType() {
		return ownerType;
	}


	public void setOwnerType(Integer ownerType) {
		this.ownerType = ownerType;
	}


	/**
	 * @return the ownerTypeDesc
	 */
	public String getOwnerTypeDesc() {
		return ownerTypeDesc;
	}


	/**
	 * @param ownerTypeDesc the ownerTypeDesc to set
	 */
	public void setOwnerTypeDesc(String ownerTypeDesc) {
		this.ownerTypeDesc = ownerTypeDesc;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}


	public String getUserId() {
		return userId;
	}


	public void setUserId(String userId) {
		this.userId = userId;
	}


	public Date getCreatedDate() {
		return createdDate;
	}


	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}


	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}


	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}


	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}


	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}


	public Boolean getHistoryFlag() {
		return historyFlag;
	}


	public void setHistoryFlag(Boolean historyFlag) {
		this.historyFlag = historyFlag;
	}


	public String getIndividualFirstName() {
		return individualFirstName;
	}


	public void setIndividualFirstName(String individualFirstName) {
		this.individualFirstName = individualFirstName;
	}


	public String getIndividualmiddleInitial() {
		return individualmiddleInitial;
	}


	public void setIndividualmiddleInitial(String individualmiddleInitial) {
		this.individualmiddleInitial = individualmiddleInitial;
	}


	public String getIndividualLastName() {
		return individualLastName;
	}


	public void setIndividualLastName(String individualLastName) {
		this.individualLastName = individualLastName;
	}


	public Boolean getEdiFlag() {
		return ediFlag;
	}


	public void setEdiFlag(Boolean ediFlag) {
		this.ediFlag = ediFlag;
	}


	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}


	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "EmployerIndividual [employerId=" + employerId + ", individualId=" + individualId
				+ ", relatedEmployerId=" + relatedEmployerId + ", closeDate=" + closeDate + ", ownerName=" + ownerName
				+ ", ownerType=" + ownerType + ", ownerTypeDesc=" + ownerTypeDesc + ", remarks=" + remarks + ", userId="
				+ userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", historyFlag=" + historyFlag + ", individualFirstName=" + individualFirstName
				+ ", individualmiddleInitial=" + individualmiddleInitial + ", individualLastName=" + individualLastName
				+ ", ediFlag=" + ediFlag + ", success=" + success + ", error=" + error + ", action=" + action + "]";
	}


	/* (non-Javadoc)
	 * @see java.lang.Object#hashCode()
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((ediFlag == null) ? 0 : ediFlag.hashCode());
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((historyFlag == null) ? 0 : historyFlag.hashCode());
		result = prime * result + ((individualFirstName == null) ? 0 : individualFirstName.hashCode());
		result = prime * result + ((individualId == null) ? 0 : individualId.hashCode());
		result = prime * result + ((individualLastName == null) ? 0 : individualLastName.hashCode());
		result = prime * result + ((individualmiddleInitial == null) ? 0 : individualmiddleInitial.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((ownerName == null) ? 0 : ownerName.hashCode());
		result = prime * result + ((ownerType == null) ? 0 : ownerType.hashCode());
		result = prime * result + ((ownerTypeDesc == null) ? 0 : ownerTypeDesc.hashCode());
		result = prime * result + ((relatedEmployerId == null) ? 0 : relatedEmployerId.hashCode());
		result = prime * result + ((remarks == null) ? 0 : remarks.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		return result;
	}


	/* (non-Javadoc)
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EmployerIndividual other = (EmployerIndividual) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (closeDate == null) {
			if (other.closeDate != null)
				return false;
		} else if (!closeDate.equals(other.closeDate))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (ediFlag == null) {
			if (other.ediFlag != null)
				return false;
		} else if (!ediFlag.equals(other.ediFlag))
			return false;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (historyFlag == null) {
			if (other.historyFlag != null)
				return false;
		} else if (!historyFlag.equals(other.historyFlag))
			return false;
		if (individualFirstName == null) {
			if (other.individualFirstName != null)
				return false;
		} else if (!individualFirstName.equals(other.individualFirstName))
			return false;
		if (individualId == null) {
			if (other.individualId != null)
				return false;
		} else if (!individualId.equals(other.individualId))
			return false;
		if (individualLastName == null) {
			if (other.individualLastName != null)
				return false;
		} else if (!individualLastName.equals(other.individualLastName))
			return false;
		if (individualmiddleInitial == null) {
			if (other.individualmiddleInitial != null)
				return false;
		} else if (!individualmiddleInitial.equals(other.individualmiddleInitial))
			return false;
		if (lastUpdatedBy == null) {
			if (other.lastUpdatedBy != null)
				return false;
		} else if (!lastUpdatedBy.equals(other.lastUpdatedBy))
			return false;
		if (lastUpdatedDate == null) {
			if (other.lastUpdatedDate != null)
				return false;
		} else if (!lastUpdatedDate.equals(other.lastUpdatedDate))
			return false;
		if (ownerName == null) {
			if (other.ownerName != null)
				return false;
		} else if (!ownerName.equals(other.ownerName))
			return false;
		if (ownerType == null) {
			if (other.ownerType != null)
				return false;
		} else if (!ownerType.equals(other.ownerType))
			return false;
		if (ownerTypeDesc == null) {
			if (other.ownerTypeDesc != null)
				return false;
		} else if (!ownerTypeDesc.equals(other.ownerTypeDesc))
			return false;
		if (relatedEmployerId == null) {
			if (other.relatedEmployerId != null)
				return false;
		} else if (!relatedEmployerId.equals(other.relatedEmployerId))
			return false;
		if (remarks == null) {
			if (other.remarks != null)
				return false;
		} else if (!remarks.equals(other.remarks))
			return false;
		if (success != other.success)
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		return true;
	}


	


	
}
