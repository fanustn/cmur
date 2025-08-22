package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "CMThresholdEntity")
@Table(name = "TNC_CUT_THRLD")
public class CMThresholdEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "TRHLD_ID")
	private Long thresholdId;

	@Column(name = "TRHLD_TYP")
	private Long thresholdType;

	@Column(name = "TRHLD_DESC")
	private String thresholdDescription;

	@Column(name = "CLOS_DTE")
	private Date closedDate;

	@Column(name = "USERID")
	private String userId;

	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	public Long getThresholdId() {
		return thresholdId;
	}

	public void setThresholdId(Long thresholdId) {
		this.thresholdId = thresholdId;
	}

	public Long getThresholdType() {
		return thresholdType;
	}

	public void setThresholdType(Long thresholdType) {
		this.thresholdType = thresholdType;
	}

	public String getThresholdDescription() {
		return thresholdDescription;
	}

	public void setThresholdDescription(String thresholdDescription) {
		this.thresholdDescription = thresholdDescription;
	}

	public Date getClosedDate() {
		return closedDate;
	}

	public void setClosedDate(Date closedDate) {
		this.closedDate = closedDate;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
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
		return "CMThresholdEntity [thresholdId=" + thresholdId + ", thresholdType=" + thresholdType
				+ ", thresholdDescription=" + thresholdDescription + ", closedDate=" + closedDate + ", userId=" + userId
				+ ", dateCreated=" + dateCreated + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", action=" + action + "]";
	}
}