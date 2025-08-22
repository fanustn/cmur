package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ClaimEmployerDetail implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Long rfaId;
	private String stateFileYr;
	private String stateFileNumber;
	private Long claimId;
	private Long employerId;
	private String employerName;
	private Long carrierid;
	private String carrierName;
	private Long tpaId;
	private String tpaName;
	private Long attorneyId;
	private String attorneyName;
	private String isUpdated;
	
	private Employer employer;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="MM-dd-yyyy")
	private Date dateOfInjury;
	private Boolean success;
	
	private String error;
	
	
	
	public String getIsUpdated() {
		return isUpdated;
	}
	public void setIsUpdated(String isUpdated) {
		this.isUpdated = isUpdated;
	}
	public Boolean getSuccess() {
		return success;
	}
	public void setSuccess(Boolean success) {
		this.success = success;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public Long getAttorneyId() {
		return attorneyId;
	}
	public void setAttorneyId(Long attorneyId) {
		this.attorneyId = attorneyId;
	}
	public String getAttorneyName() {
		return attorneyName;
	}
	public void setAttorneyName(String attorneyName) {
		this.attorneyName = attorneyName;
	}
	public Long getRfaId() {
		return rfaId;
	}
	public void setRfaId(Long rfaId) {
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
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public Long getEmployerId() {
		return employerId;
	}
	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}
	public String getEmployerName() {
		return employerName;
	}
	public void setEmployerName(String employerName) {
		this.employerName = employerName;
	}
	public Long getCarrierid() {
		return carrierid;
	}
	public void setCarrierid(Long carrierid) {
		this.carrierid = carrierid;
	}
	public String getCarrierName() {
		return carrierName;
	}
	public void setCarrierName(String carrierName) {
		this.carrierName = carrierName;
	}
	public Long getTpaId() {
		return tpaId;
	}
	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}
	public String getTpaName() {
		return tpaName;
	}
	public void setTpaName(String tpaName) {
		this.tpaName = tpaName;
	}
	
	
	
	public Date getDateOfInjury() {
		return dateOfInjury;
	}
	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}
	public Employer getEmployer() {
		return employer;
	}
	public void setEmployer(Employer employer) {
		this.employer = employer;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((attorneyId == null) ? 0 : attorneyId.hashCode());
		result = prime * result
				+ ((attorneyName == null) ? 0 : attorneyName.hashCode());
		result = prime * result
				+ ((carrierName == null) ? 0 : carrierName.hashCode());
		result = prime * result
				+ ((carrierid == null) ? 0 : carrierid.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result
				+ ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result
				+ ((employerName == null) ? 0 : employerName.hashCode());
		result = prime * result + ((rfaId == null) ? 0 : rfaId.hashCode());
		result = prime * result
				+ ((stateFileNumber == null) ? 0 : stateFileNumber.hashCode());
		result = prime * result
				+ ((stateFileYr == null) ? 0 : stateFileYr.hashCode());
		result = prime * result + ((tpaId == null) ? 0 : tpaId.hashCode());
		result = prime * result + ((tpaName == null) ? 0 : tpaName.hashCode());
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
		ClaimEmployerDetail other = (ClaimEmployerDetail) obj;
		if (attorneyId == null) {
			if (other.attorneyId != null)
				return false;
		} else if (!attorneyId.equals(other.attorneyId))
			return false;
		if (attorneyName == null) {
			if (other.attorneyName != null)
				return false;
		} else if (!attorneyName.equals(other.attorneyName))
			return false;
		if (carrierName == null) {
			if (other.carrierName != null)
				return false;
		} else if (!carrierName.equals(other.carrierName))
			return false;
		if (carrierid == null) {
			if (other.carrierid != null)
				return false;
		} else if (!carrierid.equals(other.carrierid))
			return false;
		if (claimId == null) {
			if (other.claimId != null)
				return false;
		} else if (!claimId.equals(other.claimId))
			return false;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (employerName == null) {
			if (other.employerName != null)
				return false;
		} else if (!employerName.equals(other.employerName))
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
		if (tpaId == null) {
			if (other.tpaId != null)
				return false;
		} else if (!tpaId.equals(other.tpaId))
			return false;
		if (tpaName == null) {
			if (other.tpaName != null)
				return false;
		} else if (!tpaName.equals(other.tpaName))
			return false;
		return true;
	}
	@Override
	public String toString() {
		return "ClaimEmployerDetail [rfaId=" + rfaId + ", stateFileYr="
				+ stateFileYr + ", stateFileNumber=" + stateFileNumber
				+ ", claimId=" + claimId + ", employerId=" + employerId
				+ ", employerName=" + employerName + ", carrierid=" + carrierid
				+ ", carrierName=" + carrierName + ", tpaId=" + tpaId
				+ ", tpaName=" + tpaName + ", attorneyId=" + attorneyId
				+ ", attorneyName=" + attorneyName + "]";
	}
	
	
	
	
	
}
