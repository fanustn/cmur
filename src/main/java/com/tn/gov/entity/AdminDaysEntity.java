package com.tn.gov.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "AdminDaysEntity")
@Table(name = "TNC_ADM_DAYS_MSTR")
public class AdminDaysEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="ADM_DAYS_MSTR_SEQ")
	@SequenceGenerator(name="ADM_DAYS_MSTR_SEQ", sequenceName="ADM_DAYS_MSTR_SEQ", allocationSize=1)
	@Column(name = "ADM_DAYS_ID")
	private Long adminDaysId;
	@Column(name = "ADM_DAYS_NME")
	private String adminDaysName;
	@Column(name = "ADM_DAYS_CNT")
	private Long adminDaysCount;
	@Transient
	private String action;

	
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	@Override
	public String toString() {
		return "AdminDaysEntity [adminDaysId=" + adminDaysId
				+ ", adminDaysName=" + adminDaysName + ", adminDaysCount="
				+ adminDaysCount + ", action=" + action + "]";
	}
	public Long getAdminDaysId() {
		return adminDaysId;
	}
	public void setAdminDaysId(Long adminDaysId) {
		this.adminDaysId = adminDaysId;
	}
	public String getAdminDaysName() {
		return adminDaysName;
	}
	public void setAdminDaysName(String adminDaysName) {
		this.adminDaysName = adminDaysName;
	}
	public Long getAdminDaysCount() {
		return adminDaysCount;
	}
	public void setAdminDaysCount(Long adminDaysCount) {
		this.adminDaysCount = adminDaysCount;
	}

	
}
