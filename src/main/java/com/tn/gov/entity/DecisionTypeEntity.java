package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "DecisionTypeEntity")
@Table(name = "TNC_DCSN_TYP_MSTR")
public class DecisionTypeEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775767146376979012L;
	@Id
	@Column(name = "DCSN_TYP_ID", length = 2)
	private Long decisionTypeId;
	
	@Column(name = "DCSN_TYP_DESC", length = 50)
	private String decisionTypeDescription;
	
	@Column(name = "CT_TYP", length = 2)
	private String courtType;
	
	@Transient
	private String action;

	public Long getDecisionTypeId() {
		return decisionTypeId;
	}

	public String getCourtType() {
		return courtType;
	}

	public void setCourtType(String courtType) {
		this.courtType = courtType;
	}

	public void setDecisionTypeId(Long decisionTypeId) {
		this.decisionTypeId = decisionTypeId;
	}

	public String getDecisionTypeDescription() {
		return decisionTypeDescription;
	}

	public void setDecisionTypeDescription(String decisionTypeDescription) {
		this.decisionTypeDescription = decisionTypeDescription;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "DecisionTypeEntity [decisionTypeId=" + decisionTypeId
				+ ", decisionTypeDescription=" + decisionTypeDescription
				+ ", courtType=" + courtType + ", action=" + action + "]";
	}


	
}
