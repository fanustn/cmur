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

@Entity(name = "UrClosureDiagDEntity") // tnc_cut_ur_clos_diag_d
@Table(name = "TNC_CUT_UR_CLOS_DIAG_D")
public class UrClosureDiagDEntity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	@Id
	@Column(name = "RVW_TYP")
	private String rvwType;

	@Column(name = "UR_CLOS_ID")
	private Long urClosureId;

	@Column(name = "ASSGT_ID")
	private Long cmAssgtId;

	@Column(name = "DIAG_CDE")
	private Long cmDiagnosisCode;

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

	@Column(name = "DIAG_CDE_CH")
	private String cmDiagnosisCodeCh;

	@Column(name = "DIAG_CDE_CH_10")
	private String cmDiagnosisCodeCh10;

	@Transient
	private String descreption;

	@Transient
	private String action;

	@Transient
	private String success;

	public String getRvwType() {
		return rvwType;
	}

	public void setRvwType(String rvwType) {
		this.rvwType = rvwType;
	}

	public Long getUrClosureId() {
		return urClosureId;
	}

	public void setUrClosureId(Long urClosureId) {
		this.urClosureId = urClosureId;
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

	public String getDescreption() {
		return descreption;
	}

	public void setDescreption(String descreption) {
		this.descreption = descreption;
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
