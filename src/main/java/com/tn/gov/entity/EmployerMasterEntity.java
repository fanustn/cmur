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

@Entity(name="EmployerMasterEntity")
@Table(name="TNC_EMT_EMPLOYER")
public class EmployerMasterEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935666378971292L;
	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_EMPR_MSTR_SEQ")
	//@SequenceGenerator(name="TNC_EMPR_MSTR_SEQ", sequenceName="TNC_EMPR_MSTR_SEQ", allocationSize=1)
	@Column(name = "EMPR_ID")
	private Long employerId;
	@Column(name = "EMPR_NME")
	private String employerName;
	@Column(name = "RLT_EMPR_ID")
	private Long relatedEmployerId;
	@Column(name = "SSN_FLG")
	private Integer ssnFlag;
	@Column(name = "BUS_TYP")
	private Integer businessType;
	@Column(name = "TYP_OF_BUS")
	private String businessDescription;
	@Column(name = "OWNRSHP_TYP")
	private Integer ownershipType;
	@Column(name = "FEIN")
	private String fein;
	@Column(name = "RLT_FEIN")
	private String relatedFein;
	@Column(name = "MDUL_ID")
	private String moduleId;
	@Column(name = "FORM_ID")
	private String formId;
	@Column(name = "REM")
	private String remarks;
	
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

	@Column(name = "CLOS_DTE")
	private Date closeDate;
	@Column(name = "EDI_FLG")
	private Boolean ediFlag;

	@Column(name = "CI_INDICATOR")
	private Long ciIndicator;


	@Transient
	private String action;


	public Long getEmployerId() {
		return employerId;
	}


	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}


	public String getEmployerName() {
		return employerName;
	}


	public void setEmployerName(String employerName) {
		this.employerName = employerName;
	}


	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}


	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
	}


	public Integer getSsnFlag() {
		return ssnFlag;
	}


	public void setSsnFlag(Integer ssnFlag) {
		this.ssnFlag = ssnFlag;
	}


	public Integer getBusinessType() {
		return businessType;
	}


	public void setBusinessType(Integer businessType) {
		this.businessType = businessType;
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


	public String getBusinessDescription() {
		return businessDescription;
	}


	public void setBusinessDescription(String businessDescription) {
		this.businessDescription = businessDescription;
	}


	public Integer getOwnershipType() {
		return ownershipType;
	}


	public void setOwnershipType(Integer ownershipType) {
		this.ownershipType = ownershipType;
	}


	public String getFein() {
		return fein;
	}


	public void setFein(String fein) {
		this.fein = fein;
	}


	public String getRelatedFein() {
		return relatedFein;
	}


	public void setRelatedFein(String relatedFein) {
		this.relatedFein = relatedFein;
	}


	public String getModuleId() {
		return moduleId;
	}


	public void setModuleId(String moduleId) {
		this.moduleId = moduleId;
	}


	public String getFormId() {
		return formId;
	}


	public void setFormId(String formId) {
		this.formId = formId;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Long getCiIndicator() {
		return ciIndicator;
	}


	public void setCiIndicator(Long CiIndicator) {
		this.ciIndicator= ciIndicator;
	}


	public Date getCloseDate() {
		return closeDate;
	}


	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}


	public Boolean getEdiFlag() {
		return ediFlag;
	}


	public void setEdiFlag(Boolean ediFlag) {
		this.ediFlag = ediFlag;
	}


	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}


	@Override
	public String toString() {
		return "EmployerMasterEntity [employerId=" + employerId + ", employerName=" + employerName
				+ ", relatedEmployerId=" + relatedEmployerId + ", ssnFlag=" + ssnFlag + ", businessType=" + businessType
				+ ", businessDescription=" + businessDescription + ", ownershipType=" + ownershipType + ", fein=" + fein
				+ ", relatedFein=" + relatedFein + ", moduleId=" + moduleId + ", formId=" + formId + ", remarks="
				+ remarks + ", userId=" + userId + ", createdDate=" + createdDate + ", lastUpdatedBy=" + lastUpdatedBy
				+ ", lastUpdatedDate=" + lastUpdatedDate + ", closeDate=" + closeDate + ", ediFlag=" + ediFlag
				+", ciIndicator=" + ciIndicator +", action=" + action + "]";
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((businessDescription == null) ? 0 : businessDescription.hashCode());
		result = prime * result + ((businessType == null) ? 0 : businessType.hashCode());
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((ediFlag == null) ? 0 : ediFlag.hashCode());
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((employerName == null) ? 0 : employerName.hashCode());
		result = prime * result + ((fein == null) ? 0 : fein.hashCode());
		result = prime * result + ((formId == null) ? 0 : formId.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((moduleId == null) ? 0 : moduleId.hashCode());
		result = prime * result + ((ownershipType == null) ? 0 : ownershipType.hashCode());
		result = prime * result + ((relatedEmployerId == null) ? 0 : relatedEmployerId.hashCode());
		result = prime * result + ((relatedFein == null) ? 0 : relatedFein.hashCode());
		result = prime * result + ((remarks == null) ? 0 : remarks.hashCode());
		result = prime * result + ((ssnFlag == null) ? 0 : ssnFlag.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
		result = prime * result + ((ciIndicator == null) ? 0 : ciIndicator.hashCode());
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
		EmployerMasterEntity other = (EmployerMasterEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (businessDescription == null) {
			if (other.businessDescription != null)
				return false;
		} else if (!businessDescription.equals(other.businessDescription))
			return false;
		if (businessType == null) {
			if (other.businessType != null)
				return false;
		} else if (!businessType.equals(other.businessType))
			return false;
		if (closeDate == null) {
			if (other.closeDate != null)
				return false;
		} else if (!closeDate.equals(other.closeDate))
			return false;
		if (createdDate == null) {
			if (other.createdDate != null)
				return false;
		} else if (!createdDate.equals(other.createdDate))
			return false;
		if (ediFlag == null) {
			if (other.ediFlag != null)
				return false;
		} else if (!ediFlag.equals(other.ediFlag))
			return false;
		if (employerId == null) {
			if (other.employerId != null)
				return false;
		} else if (!employerId.equals(other.employerId))
			return false;
		if (employerName == null) {
			if (other.employerName != null)
				return false;
		} else if (!employerName.equals(other.employerName))
			return false;
		if (fein == null) {
			if (other.fein != null)
				return false;
		} else if (!fein.equals(other.fein))
			return false;
		if (formId == null) {
			if (other.formId != null)
				return false;
		} else if (!formId.equals(other.formId))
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
		if (moduleId == null) {
			if (other.moduleId != null)
				return false;
		} else if (!moduleId.equals(other.moduleId))
			return false;
		if (ownershipType == null) {
			if (other.ownershipType != null)
				return false;
		} else if (!ownershipType.equals(other.ownershipType))
			return false;
		if (relatedEmployerId == null) {
			if (other.relatedEmployerId != null)
				return false;
		} else if (!relatedEmployerId.equals(other.relatedEmployerId))
			return false;
		if (relatedFein == null) {
			if (other.relatedFein != null)
				return false;
		} else if (!relatedFein.equals(other.relatedFein))
			return false;
		if (remarks == null) {
			if (other.remarks != null)
				return false;
		} else if (!remarks.equals(other.remarks))
			return false;
		if (ciIndicator == null) {
			if (other.ciIndicator != null)
				return false;
		} else if (!ciIndicator.equals(other.ciIndicator))
			return false;
		if (ssnFlag == null) {
			if (other.ssnFlag != null)
				return false;
		} else if (!ssnFlag.equals(other.ssnFlag))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		return true;
	}
	
	
}
