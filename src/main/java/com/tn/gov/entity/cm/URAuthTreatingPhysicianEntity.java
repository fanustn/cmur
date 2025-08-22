package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "URAuthTreatingPhysicianEntity")
@Table(name = "TNC_CUT_AUTH_TREAT_PHYSN")
public class URAuthTreatingPhysicianEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "AT_PHYSN_ID")
	private Long authPhysicianId;

	@Column(name = "AT_FRST_NME")
	private String authPhysicianFstName;

	@Column(name = "AT_MID_INIT")
	private String authPhysicianMidInit;

	@Column(name = "AT_LAST_NME")
	private String authPhysicianLastName;

	@Column(name = "AT_STR1")
	private String authStreet1;

	@Column(name = "AT_STR2")
	private String authStreet2;

	@Column(name = "AT_CTY")
	private String authCity;

	@Column(name = "AT_ST")
	private String authState;

	@Column(name = "AT_ZIP1")
	private Long authZip1;

	@Column(name = "AT_ZIP2")
	private Long authZip2;

	@Column(name = "AT_PHNE")
	private Long authPhNumber;

	@Column(name = "AT_FAX")
	private Long authFax;

	@Column(name = "USERID")
	private String userId;

	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Transient
	private String action;

	@Transient
	private String success;

	public Long getAuthPhysicianId() {
		return authPhysicianId;
	}

	public void setAuthPhysicianId(Long authPhysicianId) {
		this.authPhysicianId = authPhysicianId;
	}

	public String getAuthPhysicianFstName() {
		return authPhysicianFstName;
	}

	public void setAuthPhysicianFstName(String authPhysicianFstName) {
		this.authPhysicianFstName = authPhysicianFstName;
	}

	public String getAuthPhysicianMidInit() {
		return authPhysicianMidInit;
	}

	public void setAuthPhysicianMidInit(String authPhysicianMidInit) {
		this.authPhysicianMidInit = authPhysicianMidInit;
	}

	public String getAuthPhysicianLastName() {
		return authPhysicianLastName;
	}

	public void setAuthPhysicianLastName(String authPhysicianLastName) {
		this.authPhysicianLastName = authPhysicianLastName;
	}

	public String getAuthStreet1() {
		return authStreet1;
	}

	public void setAuthStreet1(String authStreet1) {
		this.authStreet1 = authStreet1;
	}

	public String getAuthStreet2() {
		return authStreet2;
	}

	public void setAuthStreet2(String authStreet2) {
		this.authStreet2 = authStreet2;
	}

	public String getAuthCity() {
		return authCity;
	}

	public void setAuthCity(String authCity) {
		this.authCity = authCity;
	}

	public String getAuthState() {
		return authState;
	}

	public void setAuthState(String authState) {
		this.authState = authState;
	}

	public Long getAuthZip1() {
		return authZip1;
	}

	public void setAuthZip1(Long authZip1) {
		this.authZip1 = authZip1;
	}

	public Long getAuthZip2() {
		return authZip2;
	}

	public void setAuthZip2(Long authZip2) {
		this.authZip2 = authZip2;
	}

	public Long getAuthPhNumber() {
		return authPhNumber;
	}

	public void setAuthPhNumber(Long authPhNumber) {
		this.authPhNumber = authPhNumber;
	}

	public Long getAuthFax() {
		return authFax;
	}

	public void setAuthFax(Long authFax) {
		this.authFax = authFax;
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