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

@Entity(name = "IAIABCSourceEntity")
@Table(name = "TNC_CLT_IAIABC_SOURCE")
public class IAIABCSourceEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	/*@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_CLT_IAIABC_SOURCE_SEQ")
	@SequenceGenerator(name = "TNC_CLT_IAIABC_SOURCE_SEQ", sequenceName = "TNC_CLT_IAIABC_SOURCE_SEQ", allocationSize = 1)*/
	@Column(name = "IA_SRCE_ID",nullable = false)
	private String iaSrceId;
	@Column(name = "IA_SRCE_DESC")
	private String iaSrceDesc;
	@Column(name = "CLOS_DTE")
	@Temporal(TemporalType.DATE)
	private Date closeDate;
	@Column(name = "USERID", length = 10)
	private String userId;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_CRTE")
	private Date createdDate;
	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;
	@Column(name = "IA_SRCE_CAT_ID")
	private String iaSrceCatId;
	@Transient
	private String action;
	/**
	 * @return the iaSrceId
	 */
	public String getIaSrceId() {
		return iaSrceId;
	}
	/**
	 * @param iaSrceId the iaSrceId to set
	 */
	public void setIaSrceId(String iaSrceId) {
		this.iaSrceId = iaSrceId;
	}
	/**
	 * @return the iaSrceDesc
	 */
	public String getIaSrceDesc() {
		return iaSrceDesc;
	}
	/**
	 * @param iaSrceDesc the iaSrceDesc to set
	 */
	public void setIaSrceDesc(String iaSrceDesc) {
		this.iaSrceDesc = iaSrceDesc;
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
	 * @return the iaSrceCatId
	 */
	public String getIaSrceCatId() {
		return iaSrceCatId;
	}
	/**
	 * @param iaSrceCatId the iaSrceCatId to set
	 */
	public void setIaSrceCatId(String iaSrceCatId) {
		this.iaSrceCatId = iaSrceCatId;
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
		return "IAIABCSourceEntity [iaSrceId=" + iaSrceId + ", iaSrceDesc=" + iaSrceDesc + ", closeDate=" + closeDate
				+ ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", iaSrceCatId=" + iaSrceCatId + ", action=" + action + "]";
	}
	
	
}
