package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Transient;

public class ClaimantMaster implements Serializable {
	
	private static final long serialVersionUID = 8775212345312345292L;

	private Long claimantId;
	
	private String claimantFirstName;
	private String claimantMiddleInitial;
	private String claimantLastName;
	private String claimantLastNameSuff;
	private String claimantSsn;
	private Date claimantDob;
	private Date claimantDobDT;
	private Long claimantPhone;
	private Integer claimantGender;
	private String claimantAddress1;
	private String claimantAddress2;
	private String claimantCity;
	private String claimantStateCode;
	private String securityId;
	private Integer claimantZip1;	
	private Integer claimantZip2;
	private String claimantOutOfCountry;
	private Integer claimantCounty;
	private Date closeDate;
	private Date closeDateDT;
	
	private String userId;
    private String createdDate;
	private String lastUpdatedBy;
    private String lastUpdatedDate;

	private Integer validated;

	private boolean success;
	private String error;
	private Long employeeId;
	private String qualifier;
	
	@Transient
	private String action;

	public boolean getSuccess() {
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

	public Long getClaimantId() {
		return claimantId;
	}

	public void setClaimantId(Long claimantId) {
		this.claimantId = claimantId;
	}

	public String getClaimantFirstName() {
		return claimantFirstName;
	}

	public void setClaimantFirstName(String claimantFirstName) {
		this.claimantFirstName = claimantFirstName;
	}

	public String getClaimantMiddleInitial() {
		return claimantMiddleInitial;
	}

	public void setClaimantMiddleInitial(String claimantMiddleInitial) {
		this.claimantMiddleInitial = claimantMiddleInitial;
	}

	public String getClaimantLastName() {
		return claimantLastName;
	}

	public void setClaimantLastName(String claimantLastName) {
		this.claimantLastName = claimantLastName;
	}

	
	
	public String getClaimantLastNameSuff() {
		return claimantLastNameSuff;
	}

	public void setClaimantLastNameSuff(String claimantLastNameSuff) {
		this.claimantLastNameSuff = claimantLastNameSuff;
	}

	public String getClaimantSsn() {
		return claimantSsn;
	}

	public void setClaimantSsn(String claimantSsn) {
		this.claimantSsn = claimantSsn;
	}

	public Date getClaimantDob() {
		return claimantDob;
	}

	public void setClaimantDob(Date claimantDob) {
		this.claimantDob = claimantDob;
	}

	public Long getClaimantPhone() {
		return claimantPhone;
	}

	public void setClaimantPhone(Long claimantPhone) {
		this.claimantPhone = claimantPhone;
	}

	public Integer getClaimantGender() {
		return claimantGender;
	}

	public void setClaimantGender(Integer claimantGender) {
		this.claimantGender = claimantGender;
	}

	public String getClaimantAddress1() {
		return claimantAddress1;
	}

	public void setClaimantAddress1(String claimantAddress1) {
		this.claimantAddress1 = claimantAddress1;
	}

	public String getClaimantAddress2() {
		return claimantAddress2;
	}

	public void setClaimantAddress2(String claimantAddress2) {
		this.claimantAddress2 = claimantAddress2;
	}

	public String getClaimantCity() {
		return claimantCity;
	}

	public void setClaimantCity(String claimantCity) {
		this.claimantCity = claimantCity;
	}

	public String getClaimantStateCode() {
		return claimantStateCode;
	}

	public void setClaimantStateCode(String claimantStateCode) {
		this.claimantStateCode = claimantStateCode;
	}

	public Integer getClaimantZip1() {
		return claimantZip1;
	}

	public void setClaimantZip1(Integer claimantZip1) {
		this.claimantZip1 = claimantZip1;
	}

	public Integer getClaimantZip2() {
		return claimantZip2;
	}

	public void setClaimantZip2(Integer claimantZip2) {
		this.claimantZip2 = claimantZip2;
	}

	public String getClaimantOutOfCountry() {
		return claimantOutOfCountry;
	}

	public void setClaimantOutOfCountry(String claimantOutOfCountry) {
		this.claimantOutOfCountry = claimantOutOfCountry;
	}

	public Integer getClaimantCounty() {
		return claimantCounty;
	}

	public void setClaimantCounty(Integer claimantCounty) {
		this.claimantCounty = claimantCounty;
	}

	public Date getCloseDate() {
		return closeDate;
	}

	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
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

	public Integer getValidated() {
		return validated;
	}

	public void setValidated(Integer validated) {
		this.validated = validated;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public Date getClaimantDobDT() {
		return claimantDobDT;
	}

	public void setClaimantDobDT(Date claimantDobDT) {
		this.claimantDobDT = claimantDobDT;
	}

	public Date getCloseDateDT() {
		return closeDateDT;
	}

	public void setCloseDateDT(Date closeDateDT) {
		this.closeDateDT = closeDateDT;
	}
	
	public String getSecurityId() {
		return securityId;
	}

	public void setSecurityId(String securityId) {
		this.securityId = securityId;
	}

	
	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public String getQualifier() {
		return qualifier;
	}

	public void setQualifier(String qualifier) {
		this.qualifier = qualifier;
	}

	

	@Override
	public String toString() {
		return "ClaimantMaster [claimantId=" + claimantId + ", claimantFirstName=" + claimantFirstName
				+ ", claimantMiddleInitial=" + claimantMiddleInitial + ", claimantLastName=" + claimantLastName + ", claimantLastNameSuff=" + claimantLastNameSuff
				+ ", claimantSsn=" + claimantSsn + ", claimantDob=" + claimantDob + ", claimantDobDT=" + claimantDobDT
				+ ", claimantPhone=" + claimantPhone + ", claimantGender=" + claimantGender + ", claimantAddress1="
				+ claimantAddress1 + ", claimantAddress2=" + claimantAddress2 + ", claimantCity=" + claimantCity
				+ ", claimantStateCode=" + claimantStateCode + ", claimantZip1=" + claimantZip1 + ", claimantZip2="
				+ claimantZip2 + ", claimantOutOfCountry=" + claimantOutOfCountry + ", claimantCounty=" + claimantCounty
				+ ", closeDate=" + closeDate + ", closeDateDT=" + closeDateDT + ", userId=" + userId + ", createdDate="
				+ createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate
				+ ", validated=" + validated + ", success=" + success + ", error=" + error + ", action=" + action + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((claimantAddress1 == null) ? 0 : claimantAddress1.hashCode());
		result = prime * result + ((claimantAddress2 == null) ? 0 : claimantAddress2.hashCode());
		result = prime * result + ((claimantCity == null) ? 0 : claimantCity.hashCode());
		result = prime * result + ((claimantCounty == null) ? 0 : claimantCounty.hashCode());
		result = prime * result + ((claimantDob == null) ? 0 : claimantDob.hashCode());
		result = prime * result + ((claimantDobDT == null) ? 0 : claimantDobDT.hashCode());
		result = prime * result + ((claimantFirstName == null) ? 0 : claimantFirstName.hashCode());
		result = prime * result + ((claimantGender == null) ? 0 : claimantGender.hashCode());
		result = prime * result + ((claimantId == null) ? 0 : claimantId.hashCode());
		result = prime * result + ((claimantLastName == null) ? 0 : claimantLastName.hashCode());
		result = prime * result + ((claimantMiddleInitial == null) ? 0 : claimantMiddleInitial.hashCode());
		result = prime * result + ((claimantOutOfCountry == null) ? 0 : claimantOutOfCountry.hashCode());
		result = prime * result + ((claimantPhone == null) ? 0 : claimantPhone.hashCode());
		result = prime * result + ((claimantSsn == null) ? 0 : claimantSsn.hashCode());
		result = prime * result + ((claimantStateCode == null) ? 0 : claimantStateCode.hashCode());
		result = prime * result + ((claimantZip1 == null) ? 0 : claimantZip1.hashCode());
		result = prime * result + ((claimantZip2 == null) ? 0 : claimantZip2.hashCode());
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((closeDateDT == null) ? 0 : closeDateDT.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((validated == null) ? 0 : validated.hashCode());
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
		ClaimantMaster other = (ClaimantMaster) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (claimantAddress1 == null) {
			if (other.claimantAddress1 != null)
				return false;
		} else if (!claimantAddress1.equals(other.claimantAddress1))
			return false;
		if (claimantAddress2 == null) {
			if (other.claimantAddress2 != null)
				return false;
		} else if (!claimantAddress2.equals(other.claimantAddress2))
			return false;
		if (claimantCity == null) {
			if (other.claimantCity != null)
				return false;
		} else if (!claimantCity.equals(other.claimantCity))
			return false;
		if (claimantCounty == null) {
			if (other.claimantCounty != null)
				return false;
		} else if (!claimantCounty.equals(other.claimantCounty))
			return false;
		if (claimantDob == null) {
			if (other.claimantDob != null)
				return false;
		} else if (!claimantDob.equals(other.claimantDob))
			return false;
		if (claimantDobDT == null) {
			if (other.claimantDobDT != null)
				return false;
		} else if (!claimantDobDT.equals(other.claimantDobDT))
			return false;
		if (claimantFirstName == null) {
			if (other.claimantFirstName != null)
				return false;
		} else if (!claimantFirstName.equals(other.claimantFirstName))
			return false;
		if (claimantGender == null) {
			if (other.claimantGender != null)
				return false;
		} else if (!claimantGender.equals(other.claimantGender))
			return false;
		if (claimantId == null) {
			if (other.claimantId != null)
				return false;
		} else if (!claimantId.equals(other.claimantId))
			return false;
		if (claimantLastName == null) {
			if (other.claimantLastName != null)
				return false;
		} else if (!claimantLastName.equals(other.claimantLastName))
			return false;
		if (claimantMiddleInitial == null) {
			if (other.claimantMiddleInitial != null)
				return false;
		} else if (!claimantMiddleInitial.equals(other.claimantMiddleInitial))
			return false;
		if (claimantOutOfCountry == null) {
			if (other.claimantOutOfCountry != null)
				return false;
		} else if (!claimantOutOfCountry.equals(other.claimantOutOfCountry))
			return false;
		if (claimantPhone == null) {
			if (other.claimantPhone != null)
				return false;
		} else if (!claimantPhone.equals(other.claimantPhone))
			return false;
		if (claimantSsn == null) {
			if (other.claimantSsn != null)
				return false;
		} else if (!claimantSsn.equals(other.claimantSsn))
			return false;
		if (claimantStateCode == null) {
			if (other.claimantStateCode != null)
				return false;
		} else if (!claimantStateCode.equals(other.claimantStateCode))
			return false;
		if (claimantZip1 == null) {
			if (other.claimantZip1 != null)
				return false;
		} else if (!claimantZip1.equals(other.claimantZip1))
			return false;
		if (claimantZip2 == null) {
			if (other.claimantZip2 != null)
				return false;
		} else if (!claimantZip2.equals(other.claimantZip2))
			return false;
		if (closeDate == null) {
			if (other.closeDate != null)
				return false;
		} else if (!closeDate.equals(other.closeDate))
			return false;
		if (closeDateDT == null) {
			if (other.closeDateDT != null)
				return false;
		} else if (!closeDateDT.equals(other.closeDateDT))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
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
		if (success != other.success)
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		if (validated == null) {
			if (other.validated != null)
				return false;
		} else if (!validated.equals(other.validated))
			return false;
		return true;
	}




}
