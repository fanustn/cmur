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

@Entity(name="IAIABCBodyPartCategoryEntity")
@Table(name="TNC_CLT_IAIABC_BODY_PART_CAT")
public class IAIABCBodyPartCategoryEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "IA_BODY_PART_CAT_ID", nullable = false)
	private String iaBodyPartCatId;
	
	@Column(name = "IA_BODY_PART_CAT_DESC", nullable = false)
	private String iaBodyPartCatDesc;
	
	@Column(name = "CLOS_DTE")
	private Date closeDate;
	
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

	

	@Transient
	private String action;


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
	 * @return the iaBodyPartCatDesc
	 */
	public String getIaBodyPartCatDesc() {
		return iaBodyPartCatDesc;
	}

	/**
	 * @param iaBodyPartCatDesc the iaBodyPartCatDesc to set
	 */
	public void setIaBodyPartCatDesc(String iaBodyPartCatDesc) {
		this.iaBodyPartCatDesc = iaBodyPartCatDesc;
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
		return "IAIABCBodyPartCategoryEntity [iaBodyPartCatId=" + iaBodyPartCatId + ", iaBodyPartCatDesc="
				+ iaBodyPartCatDesc + ", closeDate=" + closeDate + ", userId=" + userId + ", createdDate=" 
				+ createdDate + ", lastUpdatedBy="
				+ lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate  + ", action="
				+ action + "]";
	}

	
	
	
	
}
