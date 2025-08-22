package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "SupplementalDecisionInfoEntity")
@Table(name = "TNC_SUPPL_DCSN_MSTR")
public class SupplementalDecisionInfoEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775581146376979012L;
	@Id
	@Column(name = "SUPPL_DCSN_ID", length = 2)
	private Long supplementalDecisionInfoId;
	
	@Column(name = "SUPPL_DCSN_DESC", length = 50)
	private String supplementalDecisionInfoDescription;
	
	@Transient
	private String action;

	public Long getSupplementalDecisionInfoId() {
		return supplementalDecisionInfoId;
	}

	public void setSupplementalDecisionInfoId(Long supplementalDecisionInfoId) {
		this.supplementalDecisionInfoId = supplementalDecisionInfoId;
	}

	public String getSupplementalDecisionInfoDescription() {
		return supplementalDecisionInfoDescription;
	}

	public void setSupplementalDecisionInfoDescription(
			String supplementalDecisionInfoDescription) {
		this.supplementalDecisionInfoDescription = supplementalDecisionInfoDescription;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "SupplementalDecisionInfoEntity [supplementalDecisionInfoId="
				+ supplementalDecisionInfoId
				+ ", supplementalDecisionInfoDescription="
				+ supplementalDecisionInfoDescription + ", action=" + action
				+ "]";
	}

	
	
}
