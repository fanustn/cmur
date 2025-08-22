package com.tn.gov.entity.cm;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

@Entity(name = "URClosureChiroDEntity")
@Table(name = "TNC_CUT_UR_CLOS_CHIRO_D")
public class URClosureChiroDEntity implements Serializable {

	private static final long serialVersionUID = 4729437223500456825L;

	@Id
	@Column(name = "UR_CLOS_ID")
	private Long urClosureId;
   @Id
	@Column(name = "ASSGT_ID")
	private Long assgtId;

	@Column(name = "RQST_SERV")
	private String requestService;

	@Column(name = "COST")
	private BigDecimal cost;

	@Column(name = "AUTH_SERV")
	private String autherisedService;

	@Column(name = "DSPNCY_CDE")
	private Long despencyCode;

	@Column(name = "SVGS")
	private Long savings;

	@Column(name = "USERID")
	private String userId;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_CRTE")
	private Date dateCreated;

	@Column(name = "LAST_UPDT_BY")
	private String lastUpdatedBy;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "DTE_LAST_UPDT")
	private Date lastUpdatedDate;

	@Transient
	private String action;

	@Transient
	private String success;

	public Long getUrClosureId() {
		return urClosureId;
	}

	public void setUrClosureId(Long urClosureId) {
		this.urClosureId = urClosureId;
	}

	public Long getAssgtId() {
		return assgtId;
	}

	public void setAssgtId(Long assgtId) {
		this.assgtId = assgtId;
	}

	public String getRequestService() {
		return requestService;
	}

	public void setRequestService(String requestService) {
		this.requestService = requestService;
	}

	public BigDecimal getCost() {
		return cost;
	}

	public void setCost(BigDecimal cost) {
		this.cost = cost;
	}

	public String getAutherisedService() {
		return autherisedService;
	}

	public void setAutherisedService(String autherisedService) {
		this.autherisedService = autherisedService;
	}

	public Long getDespencyCode() {
		return despencyCode;
	}

	public void setDespencyCode(Long despencyCode) {
		this.despencyCode = despencyCode;
	}

	public Long getSavings() {
		return savings;
	}

	public void setSavings(Long savings) {
		this.savings = savings;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Date getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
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

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getSuccess() {
		return success;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((assgtId == null) ? 0 : assgtId.hashCode());
		result = prime * result + ((urClosureId == null) ? 0 : urClosureId.hashCode());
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
		URClosureChiroDEntity other = (URClosureChiroDEntity) obj;
		if (assgtId == null) {
			if (other.assgtId != null)
				return false;
		} else if (!assgtId.equals(other.assgtId))
			return false;
		if (urClosureId == null) {
			if (other.urClosureId != null)
				return false;
		} else if (!urClosureId.equals(other.urClosureId))
			return false;
		return true;
	}

	public void setSuccess(String success) {
		this.success = success;
	}

}
