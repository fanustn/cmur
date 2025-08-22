package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name="SelfInsuredEmployerDEntity")
@Table(name="TNC_EMT_SELF_INSURED_EMPLOYERD")
public class SelfInsuredEmployerDEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935589378971292L;
	
	@Column(name = "EMPR_ID")
	private Long employerId;
	
	@Column(name = "LOC_ID")
	private Long locationId;
	
	@Column(name = "RLT_EMPR_ID")
	private Long relatedEmployerId;
	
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
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_SELF_INSD_D_SEQ")
	//@SequenceGenerator(name="TNC_SELF_INSD_D_SEQ", sequenceName="TNC_SELF_INSD_D_SEQ", allocationSize=1)
	@Column(name = "DTL_TRAN_ID")
	private Long dtlTranId;
	
	@Column(name = "HDR_TRAN_ID")
	private Long hdrTranId;
	
	@Column(name = "EFCT_DTE")
	private Date effectiveDate;
	
	@Column(name = "RCV_DTE")
	private Date receiveDate;
	
	@Column(name = "CNCL_DTE")
	private Date cancelDate;
	
	@Column(name = "CNCL_RCV_DTE")
	private Date cancelReceiveDate;
	
	@Column(name = "RSN")
	private String reason;
	
	@Transient
	private String action;

	public Long getEmployerId() {
		return employerId;
	}



	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}



	public Long getLocationId() {
		return locationId;
	}



	public void setLocationId(Long locationId) {
		this.locationId = locationId;
	}



	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}



	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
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



	public Long getDtlTranId() {
		return dtlTranId;
	}



	public void setDtlTranId(Long dtlTranId) {
		this.dtlTranId = dtlTranId;
	}



	public Long getHdrTranId() {
		return hdrTranId;
	}



	public void setHdrTranId(Long hdrTranId) {
		this.hdrTranId = hdrTranId;
	}



	public Date getEffectiveDate() {
		return effectiveDate;
	}



	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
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



	public String getAction() {
		return action;
	}



	public void setAction(String action) {
		this.action = action;
	}



	@Override
	public String toString() {
		return "SelfInsuredEmployerDEntity [dtlTranId=" + dtlTranId + ", hdrTranId=" + hdrTranId + ", locationId="
				+ locationId + ", employerId=" + employerId + ", relatedEmployerId=" + relatedEmployerId + ", userId="
				+ userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate="
				+ lastUpdatedDate + ", effectiveDate=" + effectiveDate + ", receiveDate=" + receiveDate + ", cancelDate=" + cancelDate 
				+ " cancelReceiveDate=" + cancelReceiveDate + ", reason=" + reason + ", + action=" + action + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SelfInsuredEmployerDEntity other = (SelfInsuredEmployerDEntity) obj;		
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
			return false;
		if (relatedEmployerId == null) {
			if (other.relatedEmployerId != null)
				return false;
		} else if (!relatedEmployerId.equals(other.relatedEmployerId))
			return false;
		if (effectiveDate == null) {
			if (other.effectiveDate != null)
				return false;
		} else if (!effectiveDate.equals(other.effectiveDate))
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
		if (dtlTranId == null) {
			if (other.dtlTranId != null)
				return false;
		} else if (!dtlTranId.equals(other.dtlTranId))
			return false;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		return true;
	}

	
	
	
}
