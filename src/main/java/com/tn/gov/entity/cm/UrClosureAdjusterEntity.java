package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "UrClosureAdjusterEntity")
@Table(name = "TNC_MAIN_ADJUSTER_DTLS")
public class UrClosureAdjusterEntity implements Serializable {

	private static final long serialVersionUID = 4729437223500456826L;

	@Id
	@Column(name = "TRANS_ID")
	private Double urTransId;

	@Column(name = "MDUL_ID")
	private String moduleId;

	@Column(name = "ADJ_NME")
	private String adjusterName;

	@Column(name = "ADJ_EMAIL")
	private String adjusterEmail;

	@Column(name = "CMPLY_EMAIL")
	private String cmplyEmail;

	@Column(name = "PHNE")
	private Double phoneNumber;

	@Column(name = "FAX")
	private Double faxNumber;

	@Column(name = "USERID")
	private String userId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;


	@Transient
	private String action;

	@Transient
	private String success;

	public Double getUrTransId() {
		return urTransId;
	}

	public void setUrTransId(Double urTransId) {
		this.urTransId = urTransId;
	}

	public String getModuleId() {
		return moduleId;
	}

	public void setModuleId(String moduleId) {
		this.moduleId = moduleId;
	}

	public String getAdjusterName() {
		return adjusterName;
	}

	public void setAdjusterName(String adjusterName) {
		this.adjusterName = adjusterName;
	}

	public String getAdjusterEmail() {
		return adjusterEmail;
	}

	public void setAdjusterEmail(String adjusterEmail) {
		this.adjusterEmail = adjusterEmail;
	}

	public String getCmplyEmail() {
		return cmplyEmail;
	}

	public void setCmplyEmail(String cmplyEmail) {
		this.cmplyEmail = cmplyEmail;
	}

	public Double getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(Double phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public Double getFaxNumber() {
		return faxNumber;
	}

	public void setFaxNumber(Double faxNumber) {
		this.faxNumber = faxNumber;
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
