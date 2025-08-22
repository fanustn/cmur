package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity(name="ClaimInjuryEntity")
@Table(name="TNC_CT_CLM_INJR_MSTR")
public class ClaimInjuryEntity extends AbstractDateEntity implements Serializable {

	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="CLM_INJR_MSTR_SEQ")
	@SequenceGenerator(name="CLM_INJR_MSTR_SEQ", sequenceName="CLM_INJR_MSTR_SEQ", allocationSize=1)
	@Column(name = "CLM_INJR_ID")
	private Long claimInjuryId;
	
	@Column(name = "CLM_ID")
	private Long claimId;
	
	@Column(name = "ST_FILE_NBR")
	private String stateFileNumber;
	
	@Column(name = "ST_FILE_YR")
	private String stateFileYr;
	
	@Column(name = "RFA_ID")
	private String rfaId;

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

	public String getRfaId() {
		return rfaId;
	}

	public void setRfaId(String rfaId) {
		this.rfaId = rfaId;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result
				+ ((claimInjuryId == null) ? 0 : claimInjuryId.hashCode());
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
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		ClaimInjuryEntity other = (ClaimInjuryEntity) obj;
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
		return "ClaimInjuryEntity [claimInjuryId=" + claimInjuryId
				+ ", claimId=" + claimId + ", stateFileNumber="
				+ stateFileNumber + ", stateFileYr=" + stateFileYr + ", rfaId="
				+ rfaId + "]";
	}

	


}
