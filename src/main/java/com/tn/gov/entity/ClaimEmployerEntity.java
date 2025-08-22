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

@Entity(name="ClaimEmployerEntity")
@Table(name="TNC_CT_CLM_EMPR_MSTR")
public class ClaimEmployerEntity extends AbstractDateEntity implements Serializable {

	
	private static final long serialVersionUID = 1L;
	
	/*@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="CLM_EMPR_MSTR_SEQ")
	@SequenceGenerator(name="CLM_EMPR_MSTR_SEQ", sequenceName="CLM_EMPR_MSTR_SEQ", allocationSize=1)
	@Column(name = "CLM_EMPR_ID")
	private Long claimEmployerId;*/
	
	@Column(name = "CLM_ID")
	private Long claimId;
	


	@Column(name = "IS_UPDT")
	private String isUpdated;

	@Column(name = "ST_FILE_NBR")
	private String stateFileNumber;
	
	@Column(name = "ST_FILE_YR")
	private String stateFileYr;
	
	@Id
	@Column(name = "RFA_ID")
	private Long rfaId;
	
	@Column(name = "EMPR_ID")
	private Long employerId;
	
	@Column(name = "INS_ID")
	private Long insuranceId;
	
	@Column(name = "ATTY_ID")
	private Long attorneyId;
	
	@Column(name = "TPA_ID")
	private Long tpaId;
	
	@Column(name = "DTE_OF_INJR")
	private Date dateOfInjury;
	
	public Date getDateOfInjury() {
		return dateOfInjury;
	}

	public void setDateOfInjury(Date dateOfInjury) {
		this.dateOfInjury = dateOfInjury;
	}


	

	public String getIsUpdated() {
		return isUpdated;
	}

	public void setIsUpdated(String isUpdated) {
		this.isUpdated = isUpdated;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public String getStateFileNumber() {
		return stateFileNumber;
	}

	public void setStateFileNumber(String stateFileNumber) {
		this.stateFileNumber = stateFileNumber;
	}

	public String getStateFileYr() {
		return stateFileYr;
	}

	public void setStateFileYr(String stateFileYr) {
		this.stateFileYr = stateFileYr;
	}

	public Long getRfaId() {
		return rfaId;
	}

	public void setRfaId(Long rfaId) {
		this.rfaId = rfaId;
	}

	public Long getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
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

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result
				+ ((attorneyId == null) ? 0 : attorneyId.hashCode());
		/*result = prime * result
				+ ((claimEmployerId == null) ? 0 : claimEmployerId.hashCode());*/
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result
				+ ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result
				+ ((insuranceId == null) ? 0 : insuranceId.hashCode());
		result = prime * result + ((rfaId == null) ? 0 : rfaId.hashCode());
		result = prime * result
				+ ((stateFileNumber == null) ? 0 : stateFileNumber.hashCode());
		result = prime * result
				+ ((stateFileYr == null) ? 0 : stateFileYr.hashCode());
		result = prime * result + ((tpaId == null) ? 0 : tpaId.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		ClaimEmployerEntity other = (ClaimEmployerEntity) obj;
		if (attorneyId == null) {
			if (other.attorneyId != null)
				return false;
		} else if (!attorneyId.equals(other.attorneyId))
			return false;
		/*if (claimEmployerId == null) {
			if (other.claimEmployerId != null)
				return false;
		} else if (!claimEmployerId.equals(other.claimEmployerId))
			return false;*/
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
		if (insuranceId == null) {
			if (other.insuranceId != null)
				return false;
		} else if (!insuranceId.equals(other.insuranceId))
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
		return true;
	}

	@Override
	public String toString() {
		return "ClaimEmployerEntity [claimId=" + claimId + ", stateFileNumber="
				+ stateFileNumber + ", stateFileYr=" + stateFileYr + ", rfaId="
				+ rfaId + ", employerId=" + employerId + ", insuranceId="
				+ insuranceId + ", attorneyId=" + attorneyId + ", tpaId="
				+ tpaId + "]";
	}


	
	


}
