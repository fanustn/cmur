package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name="EmployerOwnerMappingEntity")
@Table(name="TNC_EMT_EMPLOYER_OWNER_MAPPING")
public class EmployerOwnerMappingEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935589378971292L;

	@EmbeddedId
	private EmployerOwnerMappingPKEntity employerOwnerMappingPKEntity;
	
	@Column(name = "RLT_EMPR_ID")
	private Long relatedEmployerId;
	
	@Column(name = "USERID", length = 10,updatable=false)
	private String userId;

	 
	@Temporal(TemporalType.DATE)
    @Column(name = "DTE_CRTE", nullable = false, updatable=false)
    private Date createdDate;

	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	
    @Temporal(TemporalType.DATE)
    @Column(name = "DTE_LAST_UPDT", nullable = false)
    private Date lastUpdatedDate;

  	@Transient
	private String action;

	public EmployerOwnerMappingPKEntity getEmployerOwnerMappingPKEntity() {
		return employerOwnerMappingPKEntity;
	}

	public void setEmployerOwnerMappingPKEntity(EmployerOwnerMappingPKEntity employerOwnerMappingPKEntity) {
		this.employerOwnerMappingPKEntity = employerOwnerMappingPKEntity;
	}

	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}

	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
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

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "EmployerOwnerMappingEntity [employerOwnerMappingPKEntity=" + employerOwnerMappingPKEntity
				+ ", relatedEmployerId=" + relatedEmployerId + ", userId=" + userId + ", createdDate=" + createdDate
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", action=" + action
				+ "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result
				+ ((employerOwnerMappingPKEntity == null) ? 0 : employerOwnerMappingPKEntity.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((relatedEmployerId == null) ? 0 : relatedEmployerId.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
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
		EmployerOwnerMappingEntity other = (EmployerOwnerMappingEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (employerOwnerMappingPKEntity == null) {
			if (other.employerOwnerMappingPKEntity != null)
				return false;
		} else if (!employerOwnerMappingPKEntity.equals(other.employerOwnerMappingPKEntity))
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
		if (relatedEmployerId == null) {
			if (other.relatedEmployerId != null)
				return false;
		} else if (!relatedEmployerId.equals(other.relatedEmployerId))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		return true;
	}


}
