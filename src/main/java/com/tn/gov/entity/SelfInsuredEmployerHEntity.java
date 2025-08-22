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

@Entity(name="SelfInsuredEmployerHEntity")
@Table(name="TNC_EMT_SELF_INSURED_EMPLOYERH")
public class SelfInsuredEmployerHEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935589378971292L;
	
	@Column(name = "EMPR_ID")
	private Long employerId;
	
	@Column(name = "EFCT_DTE")
	private Date effectiveDate;
	
	@Column(name = "RLT_EMPR_ID")
	private Long relatedEmployerId;
	
	@Column(name = "RCV_DTE")
	private Date receiveDate;
	
	@Column(name = "CNCL_DTE")
	private Date cancelDate;
	
	@Column(name = "CNCL_RCV_DTE")
	private Date cancelReceiveDate;
	
	@Column(name = "RSN")
	private String reason;
	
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
		
	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_SELF_INSD_H_SEQ")
	//@SequenceGenerator(name="TNC_SELF_INSD_H_SEQ", sequenceName="TNC_SELF_INSD_H_SEQ", allocationSize=1)
	@Column(name = "HDR_TRAN_ID")
	private Long hdrTranId;
	
	@Column(name = "PRNT_EMPR_ID")
	private Long parentEmployerId;
	
	@Transient
	private String action;



	public Long getEmployerId() {
		return employerId;
	}



	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}



	public Date getEffectiveDate() {
		return effectiveDate;
	}



	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}



	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}



	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
	}



	public Date getReceiveDate() {
		return receiveDate;
	}



	public void setReceiveDate(Date receiveDate) {
		this.receiveDate = receiveDate;
	}



	public Date getCancelDate() {
		return cancelDate;
	}



	public void setCancelDate(Date cancelDate) {
		this.cancelDate = cancelDate;
	}



	public Date getCancelReceiveDate() {
		return cancelReceiveDate;
	}



	public void setCancelReceiveDate(Date cancelReceiveDate) {
		this.cancelReceiveDate = cancelReceiveDate;
	}



	public String getReason() {
		return reason;
	}



	public void setReason(String reason) {
		this.reason = reason;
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



	public Long getHdrTranId() {
		return hdrTranId;
	}



	public void setHdrTranId(Long hdrTranId) {
		this.hdrTranId = hdrTranId;
	}



	public Long getParentEmployerId() {
		return parentEmployerId;
	}



	public void setParentEmployerId(Long parentEmployerId) {
		this.parentEmployerId = parentEmployerId;
	}



	public String getAction() {
		return action;
	}



	public void setAction(String action) {
		this.action = action;
	}



	@Override
	public String toString() {
		return "SelfInsuredEmployerHEntity [hdrTranId=" + hdrTranId + ", employerId=" + employerId + ", effectiveDate="
				+ effectiveDate + ", relatedEmployerId=" + relatedEmployerId + ", receiveDate=" + receiveDate
				+ ", cancelDate=" + cancelDate + ", cancelReceiveDate=" + cancelReceiveDate + ", reason=" + reason
				+ ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", parentEmployerId=" + parentEmployerId + ", action="
				+ action + "]";
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;		
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((effectiveDate == null) ? 0 : effectiveDate.hashCode());
		result = prime * result + ((relatedEmployerId == null) ? 0 : relatedEmployerId.hashCode());
		result = prime * result + ((receiveDate == null) ? 0 : receiveDate.hashCode());
		result = prime * result + ((cancelDate == null) ? 0 : cancelDate.hashCode());
		result = prime * result + ((cancelReceiveDate == null) ? 0 : cancelReceiveDate.hashCode());
		result = prime * result + ((reason == null) ? 0 : reason.hashCode());		
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());		
		result = prime * result + ((hdrTranId == null) ? 0 : hdrTranId.hashCode());
		result = prime * result + ((parentEmployerId == null) ? 0 : parentEmployerId.hashCode());
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		return result;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SelfInsuredEmployerHEntity other = (SelfInsuredEmployerHEntity) obj;		
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (effectiveDate == null) {
			if (other.effectiveDate != null)
				return false;
		} else if (!effectiveDate.equals(other.effectiveDate))
			return false;
		if (relatedEmployerId == null) {
			if (other.relatedEmployerId != null)
				return false;
		} else if (!relatedEmployerId.equals(other.relatedEmployerId))
			return false;		
		if (receiveDate == null) {
			if (other.receiveDate != null)
				return false;
		} else if (!receiveDate.equals(other.receiveDate))
			return false;
		if (cancelDate == null) {
			if (other.cancelDate != null)
				return false;
		} else if (!cancelDate.equals(other.cancelDate))
			return false;
		if (cancelReceiveDate == null) {
			if (other.cancelReceiveDate != null)
				return false;
		} else if (!cancelReceiveDate.equals(other.cancelReceiveDate))
			return false;
		if (reason == null) {
			if (other.reason != null)
				return false;
		} else if (!reason.equals(other.reason))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (lastUpdatedBy == null) {
			if (other.lastUpdatedBy != null)
				return false;
		} else if (!lastUpdatedBy.equals(other.lastUpdatedBy))
			return false;
		if (lastUpdatedDate == null) {
			if (other.lastUpdatedDate != null)
				return false;
		} else if (!lastUpdatedDate.equals(other.lastUpdatedDate))
			return false;		
		if (hdrTranId == null) {
			if (other.hdrTranId != null)
				return false;
		} else if (!hdrTranId.equals(other.hdrTranId))
			return false;
		if (parentEmployerId == null) {
			if (other.parentEmployerId != null)
				return false;
		} else if (!parentEmployerId.equals(other.parentEmployerId))
			return false;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		return true;
	}

}
