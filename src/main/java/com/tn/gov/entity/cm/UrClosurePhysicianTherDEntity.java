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

@Entity(name = "UrClosurePhysicianTherDEntity")
@Table(name = "TNC_CUT_UR_CLOS_PHY_THER_D")
public class UrClosurePhysicianTherDEntity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	@Id
	@Column(name = "UR_CLOS_ID")
	private Long urClosureId;
	@Id
	@Column(name = "ASSGT_ID")
	private Long assgtId;

	@Column(name = "PROC_ID")
	private Long procId;

	@Column(name = "DSPNCY_CDE")
	private Long despencyCode;

	@Column(name = "COST")
	private Double cost;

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
	private Long cptCode;

	public Long getCptCode() {
		return cptCode;
	}

	public void setCptCode(Long cptCode) {
		this.cptCode = cptCode;
	}

	public Long getUrClosureId() {
		return urClosureId;
	}

	public void setUrClosureId(Long urClosureId) {
		this.urClosureId = urClosureId;
	}

	public Long getAssgtId() {
		return assgtId;
	}

	public void setAssgtId(Long assgtId) {
		this.assgtId = assgtId;
	}

	public Long getProcId() {
		return procId;
	}

	public void setProcId(Long procId) {
		this.procId = procId;
	}

	public Long getDespencyCode() {
		return despencyCode;
	}

	public void setDespencyCode(Long despencyCode) {
		this.despencyCode = despencyCode;
	}

	public Double getCost() {
		return cost;
	}

	public void setCost(Double cost) {
		this.cost = cost;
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

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

}
