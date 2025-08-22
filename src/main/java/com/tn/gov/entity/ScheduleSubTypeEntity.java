package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity(name = "ScheduleSubTypeEntity")
@Table(name = "TNC_CT_SCHD_SUB_TYP_MSTR")
public class ScheduleSubTypeEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = -301086680209514761L;
	@Id
	@Column(name = "SCHD_SUB_TYP_ID")
	private Long scheduleSubTypeId;
	@Column(name = "SCHD_TYP_ID")
	private Long scheduleTypeId;
	@Column(name = "SCHD_SUB_TYP_DESC")
	private String scheduleSubTypeName;

	
	public Long getScheduleSubTypeId() {
		return scheduleSubTypeId;
	}


	public void setScheduleSubTypeId(Long scheduleSubTypeId) {
		this.scheduleSubTypeId = scheduleSubTypeId;
	}


	public Long getScheduleTypeId() {
		return scheduleTypeId;
	}


	public void setScheduleTypeId(Long scheduleTypeId) {
		this.scheduleTypeId = scheduleTypeId;
	}


	public String getScheduleSubTypeName() {
		return scheduleSubTypeName;
	}


	public void setScheduleSubTypeName(String scheduleSubTypeName) {
		this.scheduleSubTypeName = scheduleSubTypeName;
	}


	@Override
	public String toString() {
		return "ScheduleSubTypeEntity [scheduleSubTypeId=" + scheduleSubTypeId
				+ ", scheduleTypeId=" + scheduleTypeId
				+ ", scheduleSubTypeName=" + scheduleSubTypeName + "]";
	}
}
