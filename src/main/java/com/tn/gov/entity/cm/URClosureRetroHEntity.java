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

@Entity(name = "URClosureRetroHEntity")
@Table(name = "TNC_CUT_UR_CLOS_Retro_H")
public class URClosureRetroHEntity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	@Id
	@Column(name = "UR_CLOS_ID")
	private Long urClosureId;

	@Column(name = "TOT_SVGS")
	private Long totalSavings;

	@Column(name = "CMNT")
	private String comment;

	@Column(name = "USERID")
	private String urUserId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Column(name = "ER_CARE_IND")
	private String erCareInd;

	@Column(name = "ER_CARE_CMNT")
	private String erCareComment;

	@Transient
	private String description;

	@Transient
	private String action;

	@Transient
	private String success;

	public Long getUrClosureId() {
		return urClosureId;
	}

	public void setUrClosureId(Long urClosureId) {
		this.urClosureId = urClosureId;
	}

	public Long getTotalSavings() {
		return totalSavings;
	}

	public void setTotalSavings(Long totalSavings) {
		this.totalSavings = totalSavings;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getUrUserId() {
		return urUserId;
	}

	public void setUrUserId(String urUserId) {
		this.urUserId = urUserId;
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

	public String getErCareInd() {
		return erCareInd;
	}

	public void setErCareInd(String erCareInd) {
		this.erCareInd = erCareInd;
	}

	public String getErCareComment() {
		return erCareComment;
	}

	public void setErCareComment(String erCareComment) {
		this.erCareComment = erCareComment;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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
