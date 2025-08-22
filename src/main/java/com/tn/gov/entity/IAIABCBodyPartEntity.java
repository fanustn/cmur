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

@Entity(name = "IAIABCBodyPartEntity")
@Table(name = "TNC_CLT_IAIABC_BODY_PART")
public class  IAIABCBodyPartEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	/*@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CLT_IAIABC_SOURCE_SEQ")
	@SequenceGenerator(name = "TNC_CLT_IAIABC_SOURCE_SEQ", sequenceName = "TNC_CLT_IAIABC_SOURCE_SEQ", allocationSize = 1)*/
	@Column(name = "IA_BODY_PART_ID",nullable = false)
	private String iaBodyPartId;
	@Column(name = "IA_BODY_PART_DESC")
	private String iaBodyPartDesc;
	@Column(name = "CLOS_DTE")
	@Temporal(TemporalType.DATE)
	private Date closeDate;
	@Column(name = "USERID", length = 10)
	private String userId;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_CRTE", nullable = false, updatable = false)
	private Date createdDate;
	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT", nullable = false)
	private Date lastUpdatedDate;
	@Column(name = "IA_BODY_PART_CAT_ID",nullable = false)
	private String iaBodyPartCatId;
	@Transient
	private String action;
	
	/**
	 * @return the iaBodyPartId
	 */
	public String getIaBodyPartId() {
		return iaBodyPartId;
	}
	/**
	 * @param iaBodyPartId the iaBodyPartId to set
	 */
	public void setIaBodyPartId(String iaBodyPartId) {
		this.iaBodyPartId = iaBodyPartId;
	}
	/**
	 * @return the iaBodyPartDesc
	 */
	public String getIaBodyPartDesc() {
		return iaBodyPartDesc;
	}
	/**
	 * @param iaBodyPartDesc the iaBodyPartDesc to set
	 */
	public void setIaBodyPartDesc(String iaBodyPartDesc) {
		this.iaBodyPartDesc = iaBodyPartDesc;
	}
	/**
	 * @return the iaBodyPartCatId
	 */
	public String getIaBodyPartCatId() {
		return iaBodyPartCatId;
	}
	/**
	 * @param iaBodyPartCatId the iaBodyPartCatId to set
	 */
	public void setIaBodyPartCatId(String iaBodyPartCatId) {
		this.iaBodyPartCatId = iaBodyPartCatId;
	}
	/**
	 * @return the closeDate
	 */
	public Date getCloseDate() {
		return closeDate;
	}
	/**
	 * @param closeDate the closeDate to set
	 */
	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}
	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}
	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}
	/**
	 * @return the createdDate
	 */
	public Date getCreatedDate() {
		return createdDate;
	}
	/**
	 * @param createdDate the createdDate to set
	 */
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	/**
	 * @return the lastUpdatedBy
	 */
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	/**
	 * @param lastUpdatedBy the lastUpdatedBy to set
	 */
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	/**
	 * @return the lastUpdatedDate
	 */
	public Date getLastUpdatedDate() {
		return lastUpdatedDate;
	}
	/**
	 * @param lastUpdatedDate the lastUpdatedDate to set
	 */
	public void setLastUpdatedDate(Date lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}
	
	/**
	 * @return the action
	 */
	public String getAction() {
		return action;
	}
	/**
	 * @param action the action to set
	 */
	public void setAction(String action) {
		this.action = action;
	}
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "IAIABCBodyPartEntity [iaBodyPartId=" + iaBodyPartId + ", iaBodyPartDesc=" + iaBodyPartDesc
				+ ", closeDate=" + closeDate + ", userId=" + userId + ", createdDate=" + createdDate
				+ ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", iaBodyPartCatId="
				+ iaBodyPartCatId + ", action=" + action + "]";
	}
	
	
	
}
