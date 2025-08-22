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


@Entity(name="BRTAsgnToSpecialistEntity")
@Table(name="TNC_BRT_ASGN_TO_SPECIALIST")
public class BRTAsgnToSpecialistEntity implements Serializable {

	private static final long serialVersionUID = 6338689146349560684L;

	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_BRT_ASGN_TO_SPECIALIST_SEQ")
	//@SequenceGenerator(name="TNC_BRT_ASGN_TO_SPECIALIST_SEQ", sequenceName="TNC_BRT_ASGN_TO_SPECIALIST_SEQ", allocationSize=1)
	@Column(name = "RFA_ID", nullable = false)
	private Long rfaId;
	
	@Column(name = "SPCL_ID")
	private String specialistId;
	
	@Column(name = "ASGN_DTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date assignDate;
	
	@Column(name = "USERID")
	private String userId;
	
	@Column(name = "DTE_CRTE")
	@Temporal(TemporalType.TIMESTAMP)
	private Date createdDate;
	
	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;
	
	@Column(name = "DTE_LAST_UPDT")
	@Temporal(TemporalType.TIMESTAMP)
	private Date lastUpdatedDate;
	
	@Column(name = "PRV_SPCL_ID")
	private String previousSpecialistId;
	
	@Transient
	private String action;
	
	@Transient
	private String success;

	public Long getRfaId() {
		return rfaId;
	}

	public void setRfaId(Long rfaId) {
		this.rfaId = rfaId;
	}

	public String getSpecialistId() {
		return specialistId;
	}

	public void setSpecialistId(String specialistId) {
		this.specialistId = specialistId;
	}

	public Date getAssignDate() {
		return assignDate;
	}

	public void setAssignDate(Date assignDate) {
		this.assignDate = assignDate;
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

	public String getPreviousSpecialistId() {
		return previousSpecialistId;
	}

	public void setPreviousSpecialistId(String previousSpecialistId) {
		this.previousSpecialistId = previousSpecialistId;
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
