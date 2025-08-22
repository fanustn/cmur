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

@Entity(name = "CmClosureD3Entity")
@Table(name = "TNC_CUT_CM_CLOSURE_D3")
public class CmClosureD3Entity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	
	@Id
	@Column(name = "CM_CLOS_ID")
	private Long cmClosureId;

	@Column(name = "RSN_ID")
	private Long cmRsnId;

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
	private String saveAcpl;
	
	@Transient
	private String action;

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

	@Transient
	private String success;
	

	public String getSaveAcpl() {
		return saveAcpl;
	}

	public void setSaveAcpl(String saveAcpl) {
		this.saveAcpl = saveAcpl;
	}

	public Long getCmClosureId() {
		return cmClosureId;
	}

	public void setCmClosureId(Long cmClosureId) {
		this.cmClosureId = cmClosureId;
	}

	public Long getCmRsnId() {
		return cmRsnId;
	}

	public void setCmRsnId(Long cmRsnId) {
		this.cmRsnId = cmRsnId;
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

}
