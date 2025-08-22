package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.SequenceGenerator;

@Embeddable
public class EmployerIndividualPKEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935666378971292L;
	
	@Column(name = "EMPR_ID")
	private Long employerId;
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_EMPR_INDV_SEQ")
	@SequenceGenerator(name="TNC_EMPR_INDV_SEQ", sequenceName="TNC_EMPR_INDV_SEQ", allocationSize=1)
	@Column(name = "INDV_ID")
	private Long individualId;
	
	public EmployerIndividualPKEntity() {}
	
	public EmployerIndividualPKEntity(Long employerId, Long individualId) {
		this.employerId = employerId;
		this.individualId = individualId;
	}

	public Long getEmployerId() {
		return employerId;
	}

	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}

	public Long getIndividualId() {
		return individualId;
	}

	public void setIndividualId(Long individualId) {
		this.individualId = individualId;
	}

	@Override
	public String toString() {
		return "EmployerIndividualPKEntity [employerId=" + employerId + ", individualId=" + individualId + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((individualId == null) ? 0 : individualId.hashCode());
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
		EmployerIndividualPKEntity other = (EmployerIndividualPKEntity) obj;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (individualId == null) {
			if (other.individualId != null)
				return false;
		} else if (!individualId.equals(other.individualId))
			return false;
		return true;
	}
	
}
