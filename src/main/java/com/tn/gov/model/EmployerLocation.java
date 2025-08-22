package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Transient;

public class EmployerLocation implements Serializable {
	
	private static final long serialVersionUID = 8775935589378971292L;
	
	private Long locationId;
	private Integer leaseLocation;
	private String locationName;
	private Integer coverageType;
	private String homeOfficeIndicator;
	private Long addressId;
	private Integer addressType;
	private Long employerId;
	
	private Long relatedEmployerId;
	
	private Boolean detailsExist;
	
	private String closeDate;
	private Date closeDateDT;
	private Integer numberOfEmployees;

	private String userId;

    private String createdDate;
	private String lastUpdatedBy;
    private String lastUpdatedDate;

    
	private Boolean historyFlag;

	private String printOnDate;

	private Integer locationCreationIndicator;
	
	private Boolean ediFlag;
	private String employerUICode;
	
	@Transient
	private String action;

	public Date getCloseDateDT() {
		return closeDateDT;
	}

	public void setCloseDateDT(Date closeDateDT) {
		this.closeDateDT = closeDateDT;
	}

	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}

	public Integer getLeaseLocation() {
		return leaseLocation;
	}

	public void setLeaseLocation(Integer leaseLocation) {
		this.leaseLocation = leaseLocation;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public Integer getCoverageType() {
		return coverageType;
	}

	public void setCoverageType(Integer coverageType) {
		this.coverageType = coverageType;
	}

	public String getHomeOfficeIndicator() {
		return homeOfficeIndicator;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public String getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	public void setLastUpdatedDate(String lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

	public void setHomeOfficeIndicator(String homeOfficeIndicator) {
		this.homeOfficeIndicator = homeOfficeIndicator;
	}

	public Long getAddressId() {
		return addressId;
	}

	public void setAddressId(Long addressId) {
		this.addressId = addressId;
	}

	public Integer getAddressType() {
		return addressType;
	}

	public void setAddressType(Integer addressType) {
		this.addressType = addressType;
	}

	public Long getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}

	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}

	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
	}

	public Boolean getDetailsExist() {
		return detailsExist;
	}

	public void setDetailsExist(Boolean detailsExist) {
		this.detailsExist = detailsExist;
	}

	public String getCloseDate() {
		return closeDate;
	}

	public void setCloseDate(String closeDate) {
		this.closeDate = closeDate;
	}

	public Integer getNumberOfEmployees() {
		return numberOfEmployees;
	}

	public void setNumberOfEmployees(Integer numberOfEmployees) {
		this.numberOfEmployees = numberOfEmployees;
	}

	public Boolean getHistoryFlag() {
		return historyFlag;
	}

	public void setHistoryFlag(Boolean historyFlag) {
		this.historyFlag = historyFlag;
	}

	public String getPrintOnDate() {
		return printOnDate;
	}

	public void setPrintOnDate(String printOnDate) {
		this.printOnDate = printOnDate;
	}

	public Integer getLocationCreationIndicator() {
		return locationCreationIndicator;
	}

	public void setLocationCreationIndicator(Integer locationCreationIndicator) {
		this.locationCreationIndicator = locationCreationIndicator;
	}

	public Boolean getEdiFlag() {
		return ediFlag;
	}

	public void setEdiFlag(Boolean ediFlag) {
		this.ediFlag = ediFlag;
	}

	public String getEmployerUICode() {
		return employerUICode;
	}

	public void setEmployerUICode(String employerUICode) {
		this.employerUICode = employerUICode;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "EmployerLocation [locationId=" + locationId + ", leaseLocation=" + leaseLocation
				+ ", locationName=" + locationName + ", coverageType=" + coverageType + ", homeOfficeIndicator="
				+ homeOfficeIndicator + ", addressId=" + addressId + ", addressType=" + addressType + ", employerId="
				+ employerId + ", relatedEmployerId=" + relatedEmployerId + ", detailsExist=" + detailsExist
				+ ", closeDate=" + closeDate + ", numberOfEmployees=" + numberOfEmployees + ", userId=" + userId
				+ ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", historyFlag=" + historyFlag + ", printOnDate=" + printOnDate
				+ ", locationCreationIndicator=" + locationCreationIndicator + ", ediFlag=" + ediFlag
				+ ", employerUICode=" + employerUICode + ", action=" + action + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((addressId == null) ? 0 : addressId.hashCode());
		result = prime * result + ((addressType == null) ? 0 : addressType.hashCode());
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((coverageType == null) ? 0 : coverageType.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((detailsExist == null) ? 0 : detailsExist.hashCode());
		result = prime * result + ((ediFlag == null) ? 0 : ediFlag.hashCode());
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((employerUICode == null) ? 0 : employerUICode.hashCode());
		result = prime * result + ((historyFlag == null) ? 0 : historyFlag.hashCode());
		result = prime * result + ((homeOfficeIndicator == null) ? 0 : homeOfficeIndicator.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((leaseLocation == null) ? 0 : leaseLocation.hashCode());
		result = prime * result + ((locationCreationIndicator == null) ? 0 : locationCreationIndicator.hashCode());
		result = prime * result + ((locationId == null) ? 0 : locationId.hashCode());
		result = prime * result + ((locationName == null) ? 0 : locationName.hashCode());
		result = prime * result + ((numberOfEmployees == null) ? 0 : numberOfEmployees.hashCode());
		result = prime * result + ((printOnDate == null) ? 0 : printOnDate.hashCode());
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
		EmployerLocation other = (EmployerLocation) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (addressId == null) {
			if (other.addressId != null)
				return false;
		} else if (!addressId.equals(other.addressId))
			return false;
		if (addressType == null) {
			if (other.addressType != null)
				return false;
		} else if (!addressType.equals(other.addressType))
			return false;
		if (closeDate == null) {
			if (other.closeDate != null)
				return false;
		} else if (!closeDate.equals(other.closeDate))
			return false;
		if (coverageType == null) {
			if (other.coverageType != null)
				return false;
		} else if (!coverageType.equals(other.coverageType))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (detailsExist == null) {
			if (other.detailsExist != null)
				return false;
		} else if (!detailsExist.equals(other.detailsExist))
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
		if (employerUICode == null) {
			if (other.employerUICode != null)
				return false;
		} else if (!employerUICode.equals(other.employerUICode))
			return false;
		if (historyFlag == null) {
			if (other.historyFlag != null)
				return false;
		} else if (!historyFlag.equals(other.historyFlag))
			return false;
		if (homeOfficeIndicator == null) {
			if (other.homeOfficeIndicator != null)
				return false;
		} else if (!homeOfficeIndicator.equals(other.homeOfficeIndicator))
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
		if (leaseLocation == null) {
			if (other.leaseLocation != null)
				return false;
		} else if (!leaseLocation.equals(other.leaseLocation))
			return false;
		if (locationCreationIndicator == null) {
			if (other.locationCreationIndicator != null)
				return false;
		} else if (!locationCreationIndicator.equals(other.locationCreationIndicator))
			return false;
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
			return false;
		if (locationName == null) {
			if (other.locationName != null)
				return false;
		} else if (!locationName.equals(other.locationName))
			return false;
		if (numberOfEmployees == null) {
			if (other.numberOfEmployees != null)
				return false;
		} else if (!numberOfEmployees.equals(other.numberOfEmployees))
			return false;
		if (printOnDate == null) {
			if (other.printOnDate != null)
				return false;
		} else if (!printOnDate.equals(other.printOnDate))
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
