package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name="EmployerLocationSICCodeEntity")
@Table(name="TNC_EMT_LOCATION_SIC_CODE")
public class EmployerLocationSICCodeEntity implements Serializable {

	private static final long serialVersionUID = 8775935666378279192L;
	
	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_EMPR_LOC_SIC_SEQ")
	//@SequenceGenerator(name="TNC_EMPR_LOC_SIC_SEQ", sequenceName="TNC_EMPR_LOC_SIC_SEQ", allocationSize=1)
	@Column(name = "LOC_SIC_ID", nullable = false)
	private Long locationSICID;
	@Column(name = "EMPR_ID")
	private Long employerId;
	@Column(name = "LOC_ID")
	private Long locationId;
	@Column(name = "RLT_EMPR_ID")
	private Long relatedEmployerId;
	
	@Column(name = "CAT_ID", nullable = false)
	private Long categoryId;

	@Column(name = "SIC_CDE")
	private Long sicCode;
	
	
	@Column(name = "USERID", length = 10,updatable=false)
	private String userId;

	@Column(name = "EDI_SIC_CDE")
	private String ediSICCode;
	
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
	

	public Long getLocationSICID() {
		return locationSICID;
	}

	public void setLocationSICID(Long locationSICID) {
		this.locationSICID = locationSICID;
	}

	public Long getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}

	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}

	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public Long getSicCode() {
		return sicCode;
	}

	public void setSicCode(Long sicCode) {
		this.sicCode = sicCode;
	}

	public String getEdiSICCode() {
		return ediSICCode;
	}

	public void setEdiSICCode(String ediSICCode) {
		this.ediSICCode = ediSICCode;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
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

	@Override
	public String toString() {
		return "EmployerLocationSICCodeEntity [locationSICID=" + locationSICID + ", employerId=" + employerId
				+ ", locationId=" + locationId + ", relatedEmployerId=" + relatedEmployerId + ", categoryId="
				+ categoryId + ", sicCode=" + sicCode + ", userId=" + userId + ", ediSICCode=" + ediSICCode
				+ ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", action=" + action + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((categoryId == null) ? 0 : categoryId.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((ediSICCode == null) ? 0 : ediSICCode.hashCode());
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((locationId == null) ? 0 : locationId.hashCode());
		result = prime * result + ((locationSICID == null) ? 0 : locationSICID.hashCode());
		result = prime * result + ((relatedEmployerId == null) ? 0 : relatedEmployerId.hashCode());
		result = prime * result + ((sicCode == null) ? 0 : sicCode.hashCode());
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
		EmployerLocationSICCodeEntity other = (EmployerLocationSICCodeEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (categoryId == null) {
			if (other.categoryId != null)
				return false;
		} else if (!categoryId.equals(other.categoryId))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (ediSICCode == null) {
			if (other.ediSICCode != null)
				return false;
		} else if (!ediSICCode.equals(other.ediSICCode))
			return false;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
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
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
			return false;
		if (locationSICID == null) {
			if (other.locationSICID != null)
				return false;
		} else if (!locationSICID.equals(other.locationSICID))
			return false;
		if (relatedEmployerId == null) {
			if (other.relatedEmployerId != null)
				return false;
		} else if (!relatedEmployerId.equals(other.relatedEmployerId))
			return false;
		if (sicCode == null) {
			if (other.sicCode != null)
				return false;
		} else if (!sicCode.equals(other.sicCode))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		return true;
	}

}
