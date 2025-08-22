package com.tn.gov.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name="EmployerIndividualEntity")
@Table(name="TNC_EMT_EMPLOYER_INDIVIDUAL")
public class EmployerIndividualEntity implements Serializable {
	
	private static final long serialVersionUID = 8775935666378971292L;

	/*@EmbeddedId
	private EmployerIndividualPKEntity employerIndividualPKId;*/
	
	@Column(name = "EMPR_ID")
	private Long employerId;
	@Id
	//@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="TNC_EMPR_INDV_SEQ")
	//@SequenceGenerator(name="TNC_EMPR_INDV_SEQ", sequenceName="TNC_EMPR_INDV_SEQ", allocationSize=1)
	@Column(name = "INDV_ID")
	private Long individualId;
	
	@Column(name = "RLT_EMPR_ID")
	private Long relatedEmployerId;
	@Column(name = "CLOS_DTE")
	private Date closeDate;
	
	@Column(name = "OWNR_NME")
	private String ownerName;
	@Column(name = "OWNR_TYP")
	private Integer ownerType;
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

	@Column(name = "HST_FLG")
	private Boolean historyFlag;
	
	@Column(name = "INDV_FRST_NME")
	private String individualFirstName;
	@Column(name = "INDV_MID_INI")
	private String individualmiddleInitial;
	@Column(name = "INDV_LAST_NME")
	private String individualLastName;
	
	@Column(name = "EDI_FLG")
	private Boolean ediFlag;


	@Transient
	private String action;


	/*public EmployerIndividualPKEntity getEmployerIndividualPKId() {
		return employerIndividualPKId;
	}


	public void setEmployerIndividualPKId(EmployerIndividualPKEntity employerIndividualPKId) {
		this.employerIndividualPKId = employerIndividualPKId;
	}*/


	public Long getEmployerId() {
		return employerId;
	}


	public void setEmployerId(Long employerId) {
		this.employerId = employerId;
	}


	public Long getIndividualId() {
		return individualId;
	}


	public void setIndividualId(Long individualId) {
		this.individualId = individualId;
	}


	public Long getRelatedEmployerId() {
		return relatedEmployerId;
	}


	public void setRelatedEmployerId(Long relatedEmployerId) {
		this.relatedEmployerId = relatedEmployerId;
	}


	public Date getCloseDate() {
		return closeDate;
	}


	public void setCloseDate(Date closeDate) {
		this.closeDate = closeDate;
	}


	public String getOwnerName() {
		return ownerName;
	}


	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}


	public Integer getOwnerType() {
		return ownerType;
	}


	public void setOwnerType(Integer ownerType) {
		this.ownerType = ownerType;
	}


	public String getRemarks() {
		return remarks;
	}


	public void setRemarks(String remarks) {
		this.remarks = remarks;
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


	public Boolean getHistoryFlag() {
		return historyFlag;
	}


	public void setHistoryFlag(Boolean historyFlag) {
		this.historyFlag = historyFlag;
	}


	public String getIndividualFirstName() {
		return individualFirstName;
	}


	public void setIndividualFirstName(String individualFirstName) {
		this.individualFirstName = individualFirstName;
	}


	public String getIndividualmiddleInitial() {
		return individualmiddleInitial;
	}


	public void setIndividualmiddleInitial(String individualmiddleInitial) {
		this.individualmiddleInitial = individualmiddleInitial;
	}


	public String getIndividualLastName() {
		return individualLastName;
	}


	public void setIndividualLastName(String individualLastName) {
		this.individualLastName = individualLastName;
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
		return "EmployerIndividualEntity [employerId=" + employerId + ", individualId=" + individualId
				+ ", relatedEmployerId=" + relatedEmployerId + ", closeDate=" + closeDate + ", ownerName=" + ownerName
				+ ", ownerType=" + ownerType + ", remarks=" + remarks + ", userId=" + userId + ", createdDate="
				+ createdDate + ", lastUpdatedBy=" + lastUpdatedBy + ", lastUpdatedDate=" + lastUpdatedDate
				+ ", historyFlag=" + historyFlag + ", individualFirstName=" + individualFirstName
				+ ", individualmiddleInitial=" + individualmiddleInitial + ", individualLastName=" + individualLastName
				+ ", ediFlag=" + ediFlag + ", action=" + action + "]";
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((closeDate == null) ? 0 : closeDate.hashCode());
		result = prime * result + ((createdDate == null) ? 0 : createdDate.hashCode());
		result = prime * result + ((ediFlag == null) ? 0 : ediFlag.hashCode());
		result = prime * result + ((employerId == null) ? 0 : employerId.hashCode());
		result = prime * result + ((historyFlag == null) ? 0 : historyFlag.hashCode());
		result = prime * result + ((individualFirstName == null) ? 0 : individualFirstName.hashCode());
		result = prime * result + ((individualId == null) ? 0 : individualId.hashCode());
		result = prime * result + ((individualLastName == null) ? 0 : individualLastName.hashCode());
		result = prime * result + ((individualmiddleInitial == null) ? 0 : individualmiddleInitial.hashCode());
		result = prime * result + ((lastUpdatedBy == null) ? 0 : lastUpdatedBy.hashCode());
		result = prime * result + ((lastUpdatedDate == null) ? 0 : lastUpdatedDate.hashCode());
		result = prime * result + ((ownerName == null) ? 0 : ownerName.hashCode());
		result = prime * result + ((ownerType == null) ? 0 : ownerType.hashCode());
		result = prime * result + ((relatedEmployerId == null) ? 0 : relatedEmployerId.hashCode());
		result = prime * result + ((remarks == null) ? 0 : remarks.hashCode());
		result = prime * result + ((userId == null) ? 0 : userId.hashCode());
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
		EmployerIndividualEntity other = (EmployerIndividualEntity) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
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
		if (historyFlag == null) {
			if (other.historyFlag != null)
				return false;
		} else if (!historyFlag.equals(other.historyFlag))
			return false;
		if (individualFirstName == null) {
			if (other.individualFirstName != null)
				return false;
		} else if (!individualFirstName.equals(other.individualFirstName))
			return false;
		if (individualId == null) {
			if (other.individualId != null)
				return false;
		} else if (!individualId.equals(other.individualId))
			return false;
		if (individualLastName == null) {
			if (other.individualLastName != null)
				return false;
		} else if (!individualLastName.equals(other.individualLastName))
			return false;
		if (individualmiddleInitial == null) {
			if (other.individualmiddleInitial != null)
				return false;
		} else if (!individualmiddleInitial.equals(other.individualmiddleInitial))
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
		if (ownerName == null) {
			if (other.ownerName != null)
				return false;
		} else if (!ownerName.equals(other.ownerName))
			return false;
		if (ownerType == null) {
			if (other.ownerType != null)
				return false;
		} else if (!ownerType.equals(other.ownerType))
			return false;
		if (relatedEmployerId == null) {
			if (other.relatedEmployerId != null)
				return false;
		} else if (!relatedEmployerId.equals(other.relatedEmployerId))
			return false;
		if (remarks == null) {
			if (other.remarks != null)
				return false;
		} else if (!remarks.equals(other.remarks))
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		return true;
	}


	
}
