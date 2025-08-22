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

@Entity(name = "URClosureChiroHEntity")
@Table(name = "TNC_CUT_UR_CLOS_CHIRO_H")
public class URClosureChiroHEntity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	@Id
	@Column(name = "UR_CLOS_ID")
	private Long urClosureId;

	@Column(name = "TOT_SVGS")
	private Double totalSavings;

	@Column(name = "LGTH_TMNT_WK")
	private Double lengthTmntWeek;

	@Column(name = "TOT_COST_TMNT")
	private Double totalCostTmnt;

	@Column(name = "CMNT")
	private String comment;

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

	public Long getUrClosureId() {
		return urClosureId;
	}

	public void setUrClosureId(Long urClosureId) {
		this.urClosureId = urClosureId;
	}

	public Double getTotalSavings() {
		return totalSavings;
	}

	public void setTotalSavings(Double totalSavings) {
		this.totalSavings = totalSavings;
	}

	public Double getLengthTmntWeek() {
		return lengthTmntWeek;
	}

	public void setLengthTmntWeek(Double lengthTmntWeek) {
		this.lengthTmntWeek = lengthTmntWeek;
	}

	public Double getTotalCostTmnt() {
		return totalCostTmnt;
	}

	public void setTotalCostTmnt(Double totalCostTmnt) {
		this.totalCostTmnt = totalCostTmnt;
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
