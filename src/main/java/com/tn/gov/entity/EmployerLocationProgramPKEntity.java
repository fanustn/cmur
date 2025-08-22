package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class EmployerLocationProgramPKEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935666378971292L;
	
	@Column(name = "EMPR_ID")
	private Long employerId;
	@Column(name = "LOC_ID")
	private Long locationId;
	@Column(name = "PGM_TYP")
	private Integer programType;
	
	public EmployerLocationProgramPKEntity() {}
	
	

	public EmployerLocationProgramPKEntity(Long employerId, Long locationId, Integer programType) {
		this.employerId = employerId;
		this.locationId = locationId;
		this.programType = programType;
	}



	@Override
	public String toString() {
		return "EmployerLocationProgramPKEntity [employerId=" + employerId + ", locationId=" + locationId
				+ ", programType=" + programType + "]";
	}



	public Long getLocationId() {
		return locationId;
	}



	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}



	public Integer getProgramType() {
		return programType;
	}



	public void setProgramType(Integer programType) {
		this.programType = programType;
	}



	public Long getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}



	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((locationId == null) ? 0 : locationId.hashCode());
		result = prime * result + ((programType == null) ? 0 : programType.hashCode());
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
		EmployerLocationProgramPKEntity other = (EmployerLocationProgramPKEntity) obj;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
			return false;
		if (programType == null) {
			if (other.programType != null)
				return false;
		} else if (!programType.equals(other.programType))
			return false;
		return true;
	}


}
