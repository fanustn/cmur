package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "HearingTypeEntity")
@Table(name = "TNC_CT_HEAR_TYP_MSTR")
public class HearingTypeEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = -301086680209514761L;
	@Id
	@Column(name = "HEAR_TYP_ID")
	private Long hearingTypeId;
	@Column(name = "HEAR_TYP_DESC")
	private String hearingTypeName;

	public Long getHearingTypeId() {
		return hearingTypeId;
	}

	public void setHearingTypeId(Long hearingTypeId) {
		this.hearingTypeId = hearingTypeId;
	}

	public String getHearingTypeName() {
		return hearingTypeName;
	}

	public void setHearingTypeName(String hearingTypeName) {
		this.hearingTypeName = hearingTypeName;
	}

	@Override
	public String toString() {
		return "HearingTypeEntity [hearingTypeId=" + hearingTypeId + ", hearingTypeName=" + hearingTypeName + "]";
	}
}
