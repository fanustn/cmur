package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ClaimEmployer  implements Serializable  {

	
	private static final long serialVersionUID = 1L;
	
	
	
	private Long claimEmployerId;
	private Long rfaId;
	private String stateFileYr;
	private String stateFileNumber;
	private Long claimId;
	private Long employerId;
	private Long insuranceId;
	private Long attorneyId;
	private Long tpaId;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date createDate;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
    private Date lastUpdateDate;

	private String createBy;

	private String lastUpdateBy;
	
	private boolean success;
	
	private String error;
	private String isUpdated;
	
	private String employeeName;
	private String employerName;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date rfaEntryDate;
	private String asistanceReqestedFor;
	private String employeeSSN;
	private Long clmntId;
	
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
    private Date dateOfInjury;
	private boolean selectRfaFlag = false;

	
	
	public boolean isSelectRfaFlag() {
		return selectRfaFlag;
	}

	public void setSelectRfaFlag(boolean selectRfaFlag) {
		this.selectRfaFlag = selectRfaFlag;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getEmployerName() {
		return employerName;
	}

	public void setEmployerName(String employerName) {
		this.employerName = employerName;
	}

	public Date getRfaEntryDate() {
		return rfaEntryDate;
	}

	public void setRfaEntryDate(Date rfaEntryDate) {
		this.rfaEntryDate = rfaEntryDate;
	}

	public String getAsistanceReqestedFor() {
		return asistanceReqestedFor;
	}

	public void setAsistanceReqestedFor(String asistanceReqestedFor) {
		this.asistanceReqestedFor = asistanceReqestedFor;
	}

	public String getEmployeeSSN() {
		return employeeSSN;
	}

	public void setEmployeeSSN(String employeeSSN) {
		this.employeeSSN = employeeSSN;
	}

	public Long getClmntId() {
		return clmntId;
	}

	public void setClmntId(Long clmntId) {
		this.clmntId = clmntId;
	}

	public String getIsUpdated() {
		return isUpdated;
	}

	public void setIsUpdated(String isUpdated) {
		this.isUpdated = isUpdated;
	}

	public Date getDateOfInjury() {
		return dateOfInjury;
	}

	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}

	public Long getInsuranceId() {
		return insuranceId;
	}

	public void setInsuranceId(Long insuranceId) {
		this.insuranceId = insuranceId;
	}

	public Long getAttorneyId() {
		return attorneyId;
	}

	public void setAttorneyId(Long attorneyId) {
		this.attorneyId = attorneyId;
	}

	public Long getTpaId() {
		return tpaId;
	}

	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}

	public Long getClaimEmployerId() {
		return claimEmployerId;
	}

	public void setClaimEmployerId(Long claimEmployerId) {
		this.claimEmployerId = claimEmployerId;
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
		result = prime * result + ((rfaId == null) ? 0 : rfaId.hashCode());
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
		ClaimEmployer other = (ClaimEmployer) obj;
		if (rfaId == null) {
			if (other.rfaId != null)
				return false;
		} else if (!rfaId.equals(other.rfaId))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "ClaimEmployer [claimEmployerId=" + claimEmployerId + ", rfaId="
				+ rfaId + ", stateFileYr=" + stateFileYr + ", stateFileNumber="
				+ stateFileNumber + ", claimId=" + claimId + ", employerId="
				+ employerId + ", insuranceId=" + insuranceId + ", attorneyId="
				+ attorneyId + ", tpaId=" + tpaId + ", createDate="
				+ createDate + ", lastUpdateDate=" + lastUpdateDate
				+ ", createBy=" + createBy + ", lastUpdateBy=" + lastUpdateBy
				+ ", success=" + success + ", error=" + error + "]";
	}

	

}
