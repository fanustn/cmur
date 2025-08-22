package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "URNotificationDetailsEntity")
@Table(name = "TNC_CUT_UR_NOTIFICATION_D")
public class URNotificationDetailsEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "UR_NOTE_ID")
	private Long urNotificationId;

	@Column(name = "TRHLD_ID")
	private Long thresholdId;

	@Column(name = "USERID")
	private String userId;

	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	public Long getUrNotificationId() {
		return urNotificationId;
	}

	public void setUrNotificationId(Long urNotificationId) {
		this.urNotificationId = urNotificationId;
	}

	public Long getThresholdId() {
		return thresholdId;
	}

	public void setThresholdId(Long thresholdId) {
		this.thresholdId = thresholdId;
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

}