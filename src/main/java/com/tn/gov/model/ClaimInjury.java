package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;


import com.fasterxml.jackson.annotation.JsonFormat;

public class ClaimInjury implements Serializable  {

	
	private static final long serialVersionUID = 1L;
	
	private Long claimInjuryId;
	private String rfaId;
	private String stateFileYr;
	private String stateFileNumber;
	private Long claimId;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date createDate;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
    private Date lastUpdateDate;

	private String createBy;

	private String lastUpdateBy;
	
	private boolean success;
	
	private String error;
	
	
	
	
	public Long getClaimInjuryId() {
		return claimInjuryId;
	}
	public void setClaimInjuryId(Long claimInjuryId) {
		this.claimInjuryId = claimInjuryId;
	}
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public String getRfaId() {
		return rfaId;
	}
	public void setRfaId(String rfaId) {
		this.rfaId = rfaId;
	}
	public String getStateFileYr() {
		return stateFileYr;
	}
	public void setStateFileYr(String stateFileYr) {
		this.stateFileYr = stateFileYr;
	}
	public String getStateFileNumber() {
		return stateFileNumber;
	}
	public void setStateFileNumber(String stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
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
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result
				+ ((claimInjuryId == null) ? 0 : claimInjuryId.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + ((rfaId == null) ? 0 : rfaId.hashCode());
		result = prime * result
				+ ((stateFileNumber == null) ? 0 : stateFileNumber.hashCode());
		result = prime * result
				+ ((stateFileYr == null) ? 0 : stateFileYr.hashCode());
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
		ClaimInjury other = (ClaimInjury) obj;
		if (claimId == null) {
			if (other.claimId != null)
				return false;
		} else if (!claimId.equals(other.claimId))
			return false;
		if (claimInjuryId == null) {
			if (other.claimInjuryId != null)
				return false;
		} else if (!claimInjuryId.equals(other.claimInjuryId))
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
		if (rfaId == null) {
			if (other.rfaId != null)
				return false;
		} else if (!rfaId.equals(other.rfaId))
			return false;
		if (stateFileNumber == null) {
			if (other.stateFileNumber != null)
				return false;
		} else if (!stateFileNumber.equals(other.stateFileNumber))
			return false;
		if (stateFileYr == null) {
			if (other.stateFileYr != null)
				return false;
		} else if (!stateFileYr.equals(other.stateFileYr))
			return false;
		return true;
	}
	@Override
	public String toString() {
		return "ClaimInjury [claimInjuryId=" + claimInjuryId + ", rfaId="
				+ rfaId + ", stateFileYr=" + stateFileYr + ", stateFileNumber="
				+ stateFileNumber + ", claimId=" + claimId + ", createDate="
				+ createDate + ", lastUpdateDate=" + lastUpdateDate
				+ ", createBy=" + createBy + ", lastUpdateBy=" + lastUpdateBy
				+ "]";
	}
	
	
	
	
	
	

}
