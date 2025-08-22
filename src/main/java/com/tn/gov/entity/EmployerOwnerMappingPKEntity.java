package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

@Embeddable
public class EmployerOwnerMappingPKEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935666378971292L;
	
	@Column(name = "EMPR_ID")
	private Long employerId;
	@Column(name = "OWNR_ID")
	private Long ownerId;
	
	public EmployerOwnerMappingPKEntity() {}
	
	

	public EmployerOwnerMappingPKEntity(Long employerId, Long ownerId) {
		this.employerId = employerId;
		this.ownerId = ownerId;
	}



	@Override
	public String toString() {
		return "EmployerOwnerMappingPKEntity [employerId=" + employerId + ", ownerId=" + ownerId
				+  "]";
	}



	public Long getOwnerId() {
		return ownerId;
	}



	public void setOwnerId(Long ownerId) {
		this.ownerId = ownerId;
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
		result = prime * result + ((ownerId == null) ? 0 : ownerId.hashCode());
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
		EmployerOwnerMappingPKEntity other = (EmployerOwnerMappingPKEntity) obj;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (ownerId == null) {
			if (other.ownerId != null)
				return false;
		} else if (!ownerId.equals(other.ownerId))
			return false;
		return true;
	}


}
