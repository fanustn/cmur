package com.tn.gov.entity.coverage;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "TPAMasterEntity")
@Table(name = "TNC_COT_TPA")
public class TPAMasterEntity implements Serializable {

	private static final long serialVersionUID = 8775935666378279192L;

	@Id
	//@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TNC_COT_TPA_SEQ")
	//@SequenceGenerator(name = "TNC_COT_TPA_SEQ", sequenceName = "TNC_COT_TPA_SEQ", allocationSize = 1)
	@Column(name = "THRD_PARTY_ADM_ID")
	private Long tpaId;
	@Column(name = "THRD_PARTY_ADM_NME")
	private String tpaName;
	@Column(name = "THRD_PARTY_ADM_FEIN")
	private String tpaFein;
	@Column(name = "RLT_THRD_PARTY_ADM_ID")
	private Long relatedTPAId;
	@Column(name = "USERID", length = 10, updatable = false)
	private String userId;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_CRTE", nullable = false, updatable = false)
	private Date createdDate;
	@Column(name = "LAST_UPDT_BY", length = 10)
	private String lastUpdatedBy;
	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT", nullable = false)
	private Date lastUpdatedDate;
	@Column(name = "STA")
	private Integer status;

	@Transient
	private String action;

	/**
	 * @return the tpaId
	 */
	public Long getTpaId() {
		return tpaId;
	}

	/**
	 * @param tpaId the tpaId to set
	 */
	public void setTpaId(Long tpaId) {
		this.tpaId = tpaId;
	}

	/**
	 * @return the tpaName
	 */
	public String getTpaName() {
		return tpaName;
	}

	/**
	 * @param tpaName the tpaName to set
	 */
	public void setTpaName(String tpaName) {
		this.tpaName = tpaName;
	}

	/**
	 * @return the tpaFein
	 */
	public String getTpaFein() {
		return tpaFein;
	}

	/**
	 * @param tpaFein the tpaFein to set
	 */
	public void setTpaFein(String tpaFein) {
		this.tpaFein = tpaFein;
	}

	/**
	 * @return the relatedTPAId
	 */
	public Long getRelatedTPAId() {
		return relatedTPAId;
	}

	/**
	 * @param relatedTPAId the relatedTPAId to set
	 */
	public void setRelatedTPAId(Long relatedTPAId) {
		this.relatedTPAId = relatedTPAId;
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
	 * @return the status
	 */
	public Integer getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(Integer status) {
		this.status = status;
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
		return "TPAMasterEntity [tpaId=" + tpaId + ", tpaName=" + tpaName + ", tpaFein=" + tpaFein + ", relatedTPAId="
				+ relatedTPAId + ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy="
				+ lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate + ", status=" + status + ", action=" + action
				+ "]";
	}


}
