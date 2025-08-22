package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name="StateMasterEntity")
@Table(name="TNC_EMT_STATE")
public class StateMasterEntity implements Serializable {

	private static final long serialVersionUID = 8775935666378279192L;
	
	@Id
	@Column(name = "ST_CDE", nullable = false)
	private String stateCode;
	
	@Column(name = "ST_NME", nullable = false)
	private String stateName;
	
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

    @Temporal(TemporalType.DATE)
	@Column(name = "CLOS_DTE")
	private Date closeDate;

	@Transient
	private String action;
	
	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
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

	public Date getCloseDate() {
		return closeDate;
	}

	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}

	@Override
	public String toString() {
		return "StateMasterEntity [stateCode=" + stateCode + ", stateName=" + stateName + ", userId=" + userId
				+ ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", closeDate=" + closeDate + ", action=" + action + "]";
	}
	
	
}
