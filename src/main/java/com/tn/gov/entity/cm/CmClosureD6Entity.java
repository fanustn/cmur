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

@Entity(name = "CmClosureD6Entity")
@Table(name = "TNC_CUT_CM_CLOSURE_D6")
public class CmClosureD6Entity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	@Id
	@Column(name = "CM_CLOS_ID")
	private Long cmClosureId;

	@Column(name = "CM_PRI_RGST_ID")
	private Long cmPriRegId;

	@Column(name = "CM_PRI_RGST_NBR")
	private String cmPriRegNum;

	@Column(name = "CM_SEC_RGST_ID")
	private Long cmSecRegId;

	@Column(name = "CM_SEC_RGST_NBR")
	private String cmSecRegNbr;

	@Column(name = "CM_TER_RGST_ID")
	private Long cmTerRegId;

	@Column(name = "CM_TER_RGST_NBR")
	private String cmTerRegNbr;

	@Column(name = "EE_NOTE_CLM_CLOS_IND")
	private Long eeNoteClmClosureInd;

	@Column(name = "EE_NOTE_CLM_CLOS")
	private String eeNoteClaimClosure;

	@Column(name = "EE_ABLE_RTW_IND")
	private Long empAbleReturnInd;

	@Column(name = "EE_ABLE_RTW")
	private String empAbleRtw;

	@Column(name = "EE_PRSCR_OPIOIDS_IND")
	private Long empPrscrOpiodsInd;

	@Column(name = "EE_PRSCR_OPIOIDS")
	private String EmprPrscrOpiods;

	@Column(name = "ACCESS_TO_CARE_IND")
	private Long accessToCareInd;

	@Column(name = "ACCESS_TO_CARE")
	private String accessToCare;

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

	public Long getCmClosureId() {
		return cmClosureId;
	}

	public void setCmClosureId(Long cmClosureId) {
		this.cmClosureId = cmClosureId;
	}

	public Long getCmPriRegId() {
		return cmPriRegId;
	}

	public void setCmPriRegId(Long cmPriRegId) {
		this.cmPriRegId = cmPriRegId;
	}

	public String getCmPriRegNum() {
		return cmPriRegNum;
	}

	public void setCmPriRegNum(String cmPriRegNum) {
		this.cmPriRegNum = cmPriRegNum;
	}

	public Long getCmSecRegId() {
		return cmSecRegId;
	}

	public void setCmSecRegId(Long cmSecRegId) {
		this.cmSecRegId = cmSecRegId;
	}

	public String getCmSecRegNbr() {
		return cmSecRegNbr;
	}

	public void setCmSecRegNbr(String cmSecRegNbr) {
		this.cmSecRegNbr = cmSecRegNbr;
	}

	public Long getCmTerRegId() {
		return cmTerRegId;
	}

	public void setCmTerRegId(Long cmTerRegId) {
		this.cmTerRegId = cmTerRegId;
	}

	public String getCmTerRegNbr() {
		return cmTerRegNbr;
	}

	public void setCmTerRegNbr(String cmTerRegNbr) {
		this.cmTerRegNbr = cmTerRegNbr;
	}

	public Long getEeNoteClmClosureInd() {
		return eeNoteClmClosureInd;
	}

	public void setEeNoteClmClosureInd(Long eeNoteClmClosureInd) {
		this.eeNoteClmClosureInd = eeNoteClmClosureInd;
	}

	public String getEeNoteClaimClosure() {
		return eeNoteClaimClosure;
	}

	public void setEeNoteClaimClosure(String eeNoteClaimClosure) {
		this.eeNoteClaimClosure = eeNoteClaimClosure;
	}

	public Long getEmpAbleReturnInd() {
		return empAbleReturnInd;
	}

	public void setEmpAbleReturnInd(Long empAbleReturnInd) {
		this.empAbleReturnInd = empAbleReturnInd;
	}

	public String getEmpAbleRtw() {
		return empAbleRtw;
	}

	public void setEmpAbleRtw(String empAbleRtw) {
		this.empAbleRtw = empAbleRtw;
	}

	public Long getEmpPrscrOpiodsInd() {
		return empPrscrOpiodsInd;
	}

	public void setEmpPrscrOpiodsInd(Long empPrscrOpiodsInd) {
		this.empPrscrOpiodsInd = empPrscrOpiodsInd;
	}

	public String getEmprPrscrOpiods() {
		return EmprPrscrOpiods;
	}

	public void setEmprPrscrOpiods(String emprPrscrOpiods) {
		EmprPrscrOpiods = emprPrscrOpiods;
	}

	public Long getAccessToCareInd() {
		return accessToCareInd;
	}

	public void setAccessToCareInd(Long accessToCareInd) {
		this.accessToCareInd = accessToCareInd;
	}

	public String getAccessToCare() {
		return accessToCare;
	}

	public void setAccessToCare(String accessToCare) {
		this.accessToCare = accessToCare;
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
