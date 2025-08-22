package com.tn.gov.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "FroiPhysicianHospitalEntity")
@Table(name = "TNC_CLT_CLMNT_PHYSN_HOSP_DTL")
public class FroiPhysicianHospitalEntity {
	@Id
	@Column(name = "CLM_TRAN_NBR")
	private Long claimtransNumber;
	
	@Column(name = "PHYSN_ID")
	private Long physicianId;
	
	@Column(name = "HOSP_ID")
	private Long hospitalId;
	
	@Column(name = "USERID", length = 10,updatable=false)
	private String userId;
	 
	@Temporal(TemporalType.DATE)
    @Column(name = "DTE_CRTE", nullable = false, updatable=false)
    private Date createdDate;

	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	
    @Temporal(TemporalType.DATE)
    @Column(name = "DTE_LAST_UPDT", nullable = false)
    private Date lastUpdatedDate;
    
    @Transient
  	private String action;
  	
  	@Transient
  	private String success;

	public Long getClaimtransNumber() {
		return claimtransNumber;
	}

	public void setClaimtransNumber(Long claimtransNumber) {
		this.claimtransNumber = claimtransNumber;
	}

	public Long getPhysicianId() {
		return physicianId;
	}

	public void setPhysicianId(Long physicianId) {
		this.physicianId = physicianId;
	}

	public Long getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Long hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getSuccess() {
		return success;
	}

	public void setSuccess(String success) {
		this.success = success;
	}
   
}
