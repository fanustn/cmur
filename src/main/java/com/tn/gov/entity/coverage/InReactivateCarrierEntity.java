package com.tn.gov.entity.coverage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "InReactivateCarrierEntity")
@Table(name = "TNC_COT_INACTIVE_CARRIER")
public class InReactivateCarrierEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "CARR_ID", nullable = false)
	private Long carrierId;
	
	@Temporal(TemporalType.DATE)
    @Column(name = "EFCT_DTE")
    private Date effectiveDate;
	
	@Temporal(TemporalType.DATE)
    @Column(name = "RCV_DTE")
    private Date receivedDate;
	
	@Temporal(TemporalType.DATE)
    @Column(name = "REACTV_DTE")
    private Date reactivateDate;
	
	@Column(name = "RSN")
	private Integer reason;	
	
	@Column(name = "USERID")
	private String userId;

	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_CRTE")
	private Date createdDate;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.DATE)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;
	
	@Column(name = "RLT_CARR_ID", nullable = false)
	private Long relatedCarrierId;
    
    @Transient
	private String action;

	/**
	 * @return the carrierId
	 */
	public Long getCarrierId() {
		return carrierId;
	}

	/**
	 * @param carrierId the carrierId to set
	 */
	public void setCarrierId(Long carrierId) {
		this.carrierId = carrierId;
	}

	/**
	 * @return the effectiveDate
	 */
	public Date getEffectiveDate() {
		return effectiveDate;
	}

	/**
	 * @param effectiveDate the effectiveDate to set
	 */
	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	/**
	 * @return the receivedDate
	 */
	public Date getReceivedDate() {
		return receivedDate;
	}

	/**
	 * @param receivedDate the receivedDate to set
	 */
	public void setReceivedDate(Date receivedDate) {
		this.receivedDate = receivedDate;
	}

	/**
	 * @return the reactivateDate
	 */
	public Date getReactivateDate() {
		return reactivateDate;
	}

	/**
	 * @param reactivateDate the reactivateDate to set
	 */
	public void setReactivateDate(Date reactivateDate) {
		this.reactivateDate = reactivateDate;
	}

	/**
	 * @return the reason
	 */
	public Integer getReason() {
		return reason;
	}

	/**
	 * @param reason the reason to set
	 */
	public void setReason(Integer reason) {
		this.reason = reason;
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
	 * @return the relatedCarrierId
	 */
	public Long getRelatedCarrierId() {
		return relatedCarrierId;
	}

	/**
	 * @param relatedCarrierId the relatedCarrierId to set
	 */
	public void setRelatedCarrierId(Long relatedCarrierId) {
		this.relatedCarrierId = relatedCarrierId;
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
		return "InReactivateCarrierEntity [carrierId=" + carrierId + ", effectiveDate=" + effectiveDate
				+ ", receivedDate=" + receivedDate + ", reactivateDate=" + reactivateDate + ", reason=" + reason
				+ ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", relatedCarrierId=" + relatedCarrierId + ", action="
				+ action + "]";
	}

	
	
	
}
