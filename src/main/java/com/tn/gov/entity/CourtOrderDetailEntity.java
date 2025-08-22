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

@Entity(name = "CourtOrderDetailEntity")
@Table(name = "TNC_CLT_CT_ORDR_DTL")
public class CourtOrderDetailEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_CLT_CT_ORDR_DTL_SEQ")
	//@SequenceGenerator(name="TNC_CLT_CT_ORDR_DTL_SEQ", sequenceName="TNC_CLT_CT_ORDR_DTL_SEQ", allocationSize=1)	
	@Column(name = "CT_ORDR_DTL_ID", nullable = false)	
	private Long courtOrderDtlId;
	
	@Column(name = "CT_ORDR_ID", nullable = false)	
	private Long courtOrderId;
	
	@Column(name = "ATTY_ID", nullable = false)
	private Long attorneyId;
	
	@Column(name = "ATTY_TYP")
	private Long attorneyType;

	@Column(name = "USERID")
	private String userId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date createdDate;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;	
	
	@Transient
	private String action;

	/**
	 * @return the courtOrderDtlId
	 */
	public Long getCourtOrderDtlId() {
		return courtOrderDtlId;
	}

	/**
	 * @param courtOrderDtlId the courtOrderDtlId to set
	 */
	public void setCourtOrderDtlId(Long courtOrderDtlId) {
		this.courtOrderDtlId = courtOrderDtlId;
	}

	/**
	 * @return the courtOrderId
	 */
	public Long getCourtOrderId() {
		return courtOrderId;
	}

	/**
	 * @param courtOrderId the courtOrderId to set
	 */
	public void setCourtOrderId(Long courtOrderId) {
		this.courtOrderId = courtOrderId;
	}

	/**
	 * @return the attorneyId
	 */
	public Long getAttorneyId() {
		return attorneyId;
	}

	/**
	 * @param attorneyId the attorneyId to set
	 */
	public void setAttorneyId(Long attorneyId) {
		this.attorneyId = attorneyId;
	}

	/**
	 * @return the attorneyType
	 */
	public Long getAttorneyType() {
		return attorneyType;
	}

	/**
	 * @param attorneyType the attorneyType to set
	 */
	public void setAttorneyType(Long attorneyType) {
		this.attorneyType = attorneyType;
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
		return "CourtOrderDetailEntity [courtOrderDtlId=" + courtOrderDtlId + ", courtOrderId=" + courtOrderId
				+ ", attorneyId=" + attorneyId + ", attorneyType=" + attorneyType + ", userId=" + userId
				+ ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", action=" + action + "]";
	}
}
