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

@Entity(name = "URClosurePreAdmissionDEntity")
@Table(name = "TNC_CUT_UR_CLOS_PREAD_D")  
public class URClosurePreAdmissionDEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "UR_CLOS_ID")
	private Long urClosureTd;

	@Column(name = "AUTH_LGTH_STAY")
	private Long authLengthStay;

	@Column(name = "ACTL_LGTH_STAY")
	private Long actualLengthStay;

	@Column(name = "RQST_LGTH_STAY")
	private Long rqstLengthStay;

	@Column(name = "DSPNCY_CDE")
	private Long despencyCode;

	@Column(name = "DTE_FRM")
	private Date dateFrom;

	@Column(name = "DTE_TO")
	private Date dateTo;

	@Column(name = "IN_PTNT_SVGS")
	private BigDecimal inPetientSavings;

	@Column(name = "CMNT")
	private String comment;

	@Column(name = "USERID")
	private String userId;

	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Column(name = "PREAD_RVW_IND")
	private String preAdmReviewInd;

	@Column(name = "PREAD_RVW_CMNT")
	private String preAdmReviewComment;

	@Transient
	private String action;

	@Transient
	private String success;

	public Long getUrClosureTd() {
		return urClosureTd;
	}

	public void setUrClosureTd(Long urClosureTd) {
		this.urClosureTd = urClosureTd;
	}

	public Long getAuthLengthStay() {
		return authLengthStay;
	}

	public void setAuthLengthStay(Long authLengthStay) {
		this.authLengthStay = authLengthStay;
	}

	public Long getActualLengthStay() {
		return actualLengthStay;
	}

	public void setActualLengthStay(Long actualLengthStay) {
		this.actualLengthStay = actualLengthStay;
	}

	public Long getRqstLengthStay() {
		return rqstLengthStay;
	}

	public void setRqstLengthStay(Long rqstLengthStay) {
		this.rqstLengthStay = rqstLengthStay;
	}

	public Long getDespencyCode() {
		return despencyCode;
	}

	public void setDespencyCode(Long despencyCode) {
		this.despencyCode = despencyCode;
	}

	public Date getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(Date dateFrom) {
		this.dateFrom = dateFrom;
	}

	public Date getDateTo() {
		return dateTo;
	}

	public void setDateTo(Date dateTo) {
		this.dateTo = dateTo;
	}

	public BigDecimal getInPetientSavings() {
		return inPetientSavings;
	}

	public void setInPetientSavings(BigDecimal inPetientSavings) {
		this.inPetientSavings = inPetientSavings;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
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

	public String getPreAdmReviewInd() {
		return preAdmReviewInd;
	}

	public void setPreAdmReviewInd(String preAdmReviewInd) {
		this.preAdmReviewInd = preAdmReviewInd;
	}

	public String getPreAdmReviewComment() {
		return preAdmReviewComment;
	}

	public void setPreAdmReviewComment(String preAdmReviewComment) {
		this.preAdmReviewComment = preAdmReviewComment;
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