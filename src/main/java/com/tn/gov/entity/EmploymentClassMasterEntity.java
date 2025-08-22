package com.tn.gov.entity;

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

@Entity(name="EmploymentClassMasterEntity")
@Table(name="TNC_CLT_EMPLM_CLASS_MASTER")
public class EmploymentClassMasterEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CLT_EMPLM_CLS_MSTR_SEQ")
	//@SequenceGenerator(name="TNC_CLT_EMPLM_CLS_MSTR_SEQ", sequenceName="TNC_CLT_EMPLM_CLS_MSTR_SEQ", allocationSize=1)
	@Column(name = "EMPLMT_CLS_CDE", nullable = false)
	private String emplmtClassCode;
	
	@Column(name = "EMPLMT_CLS_DESC", nullable = false)
	private String emplmtClassDesc;
	
	@Column(name = "USERID", length = 10,updatable=false)
	private String userId;

	 
	@Temporal(TemporalType.DATE)
    @Column(name = "DTE_CRTE", nullable = false, updatable=false)
    private Date createdDate;

	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	
    @Temporal(TemporalType.DATE)
    @Column(name = "DTE_LAST_UPDT", nullable = false)
    private Date lastUpdatedDate;

    @Temporal(TemporalType.DATE)
	@Column(name = "CLOS_DTE")
	private Date closeDate;

	@Transient
	private String action;

	public String getEmplmtClassCode() {
		return emplmtClassCode;
	}

	public void setEmplmtClassCode(String emplmtClassCode) {
		this.emplmtClassCode = emplmtClassCode;
	}

	public String getEmplmtClassDesc() {
		return emplmtClassDesc;
	}

	public void setEmplmtClassDesc(String emplmtClassDesc) {
		this.emplmtClassDesc = emplmtClassDesc;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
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

	public Date getCloseDate() {
		return closeDate;
	}

	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	
	
}
