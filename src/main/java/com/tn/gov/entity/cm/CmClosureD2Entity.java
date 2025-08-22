package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "CmClosureD2Entity")
@Table(name = "TNC_CUT_CM_CLOSURE_D2")
public class CmClosureD2Entity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;


	@Id
	@Column(name = "CM_CLOS_ID")
	private Long cmClosureId;

	@Column(name = "ASSGT_ID")
	private Long cmAssgtId;

	@Column(name = "PROC_ID")
	private Long procedureCode;
	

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

	@Transient
	private String action;
	
	@Transient
	private String success;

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

	
	public Long getProcedureCode() {
		return procedureCode;
	}

	public void setProcedureCode(Long procedureCode) {
		this.procedureCode = procedureCode;
	}
}
