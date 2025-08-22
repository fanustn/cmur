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

@Entity(name = "CmClosureD1Entity")
@Table(name = "TNC_CUT_CM_CLOSURE_D1")
public class CmClosureD1Entity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	
    @Id
	@Column(name = "CM_CLOS_ID")
	private Long cmClosureId;

	@Column(name = "ASSGT_ID")
	private Long cmAssgtId;

	@Column(name = "DIAG_CDE")
	private Long cmDiagnosisCode;

	/* this does not exist on the table DTE: 7.17.25
	 * @Column(name = "CM_SEC_RGST_ID") private Long cmSecRegId;
	 */

	@Column(name = "USERID")
	private String cmUserId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Column(name = "DIAG_CDE_CH")
	private String cmDiagnosisCodeCh;

	@Column(name = "DIAG_CDE_CH_10")
	private String cmDiagnosisCodeCh10;
	
	
	@Transient
	private String description;
	
	@Transient
	private String action;

	@Transient
	private String success;

//	public Long getUrRegistrationID() {
//		return urRegistrationID;
//	}
//
//	public void setUrRegistrationID(Long urRegistrationID) {
//		this.urRegistrationID = urRegistrationID;
//	}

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

	public Long getCmClosureId() {
		return cmClosureId;
	}

	public void setCmClosureId(Long cmClosureId) {
		this.cmClosureId = cmClosureId;
	}

	public Long getCmAssgtId() {
		return cmAssgtId;
	}

	public void setCmAssgtId(Long cmAssgtId) {
		this.cmAssgtId = cmAssgtId;
	}

	public Long getCmDiagnosisCode() {
		return cmDiagnosisCode;
	}

	public void setCmDiagnosisCode(Long cmDiagnosisCode) {
		this.cmDiagnosisCode = cmDiagnosisCode;
	}
	/*
	 * public Long getCmSecRegId() { return cmSecRegId; }
	 * 
	 * public void setCmSecRegId(Long cmSecRegId) { this.cmSecRegId = cmSecRegId; }
	 */

	public String getCmUserId() {
		return cmUserId;
	}

	public void setCmUserId(String cmUserId) {
		this.cmUserId = cmUserId;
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

	public String getCmDiagnosisCodeCh() {
		return cmDiagnosisCodeCh;
	}

	public void setCmDiagnosisCodeCh(String cmDiagnosisCodeCh) {
		this.cmDiagnosisCodeCh = cmDiagnosisCodeCh;
	}

	public String getCmDiagnosisCodeCh10() {
		return cmDiagnosisCodeCh10;
	}

	public void setCmDiagnosisCodeCh10(String cmDiagnosisCodeCh10) {
		this.cmDiagnosisCodeCh10 = cmDiagnosisCodeCh10;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
