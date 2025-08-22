package com.tn.gov.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "DecisionDetailHistoryEntity")
@Table(name = "TNC_TC_DCSN_DTL_HST")
public class DecisionDetailHistoryEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775969146378984512L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "DCSN_DTL_HST_SEQ")
	@SequenceGenerator(name = "DCSN_DTL_HST_SEQ", sequenceName = "DCSN_DTL_HST_SEQ", allocationSize = 1)
	@Column(name = "TC_DCSN_DTL_HST_ID", length = 15)
	private Long decisionDetailHistoryId;
	
	@Column(name = "TC_DCSN_DTL_ID", length = 15)
	private Long decisionDetailId;
	

	@Column(name = "TC_DCSN_ID", length = 15)
	private Long decisionId;
	

	@Column(name = "DCSN_SBMT_DTE")
	private Date decisionSubmittedDate;

	@Column(name = "IS_APPL_RQST")
	private Boolean isAppealRequested;
	@Column(name = "APPL_PLC", length = 30)
	private String appealPlace;
	@Column(name = "APPL_RQST_RCV_DTE")
	private Date appealRequestReceivedDate;
	@Column(name = "APPL_RQST_RCV_FRM", length = 50)
	private String appealRequestReceivedFrom;
	@Column(name = "APPL_RQST_RCV_FRM_ROLE", length = 50)
	private String appealRequestReceivedFromRole;
	

	@Column(name = "AFFDVT_INDIGENCY_RCV_DTE")
	private Date affidavitIndigencyReceivedDate;
	@Column(name = "IS_AFFDVT_INDIGENCY_RCV")
	private Boolean isAffidavitIndigencyReceived;
	@Column(name = "IS_FEE_RCV")
	private Boolean isFeesReceived;
	@Column(name = "AMT_RCV", length = 15, scale = 2)
	private BigDecimal amountReceived;
	@Column(name = "IS_APPL_FILE_TME")
	private Boolean isAppealFiledTimely;
	@Column(name = "IS_APPL_SVE")
	private Boolean isAppealSaved;	
	@Column(name = "IS_APPL_SBMT")
	private Boolean isAppealSubmitted;
	@Column(name = "DUE_DTE")
	private Date dueDate;
	
	@Column(name = "STA", length = 30)
	private String status;
	@Column(name = "STA_CDE", length = 5)
	private String statusCode;
	
	@Transient
	private String action;


	
	public String getStatusCode() {
		return statusCode;
	}


	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}


	public Long getDecisionDetailHistoryId() {
		return decisionDetailHistoryId;
	}


	public void setDecisionDetailHistoryId(Long decisionDetailHistoryId) {
		this.decisionDetailHistoryId = decisionDetailHistoryId;
	}


	public Date getDueDate() {
		return dueDate;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public void setDueDate(Date dueDate) {
		this.dueDate = dueDate;
	}

	public String getAppealRequestReceivedFromRole() {
		return appealRequestReceivedFromRole;
	}


	public void setAppealRequestReceivedFromRole(
			String appealRequestReceivedFromRole) {
		this.appealRequestReceivedFromRole = appealRequestReceivedFromRole;
	}

	public Long getDecisionId() {
		return decisionId;
	}


	public Boolean getIsAppealFiledTimely() {
		return isAppealFiledTimely;
	}


	public void setIsAppealFiledTimely(Boolean isAppealFiledTimely) {
		this.isAppealFiledTimely = isAppealFiledTimely;
	}


	public Boolean getIsAppealRequested() {
		return isAppealRequested;
	}


	public void setIsAppealRequested(Boolean isAppealRequested) {
		this.isAppealRequested = isAppealRequested;
	}


	public Boolean getIsFeesReceived() {
		return isFeesReceived;
	}


	public void setIsFeesReceived(Boolean isFeesReceived) {
		this.isFeesReceived = isFeesReceived;
	}


	public void setDecisionId(Long decisionId) {
		this.decisionId = decisionId;
	}

	
	public Long getDecisionDetailId() {
		return decisionDetailId;
	}


	public void setDecisionDetailId(Long decisionDetailId) {
		this.decisionDetailId = decisionDetailId;
	}


	public Boolean getIsAppealSaved() {
		return isAppealSaved;
	}


	public void setIsAppealSaved(Boolean isAppealSaved) {
		this.isAppealSaved = isAppealSaved;
	}


	public Boolean getIsAppealSubmitted() {
		return isAppealSubmitted;
	}


	public void setIsAppealSubmitted(Boolean isAppealSubmitted) {
		this.isAppealSubmitted = isAppealSubmitted;
	}


	public Date getDecisionSubmittedDate() {
		return decisionSubmittedDate;
	}


	public void setDecisionSubmittedDate(Date decisionSubmittedDate) {
		this.decisionSubmittedDate = decisionSubmittedDate;
	}

	public String getAppealPlace() {
		return appealPlace;
	}


	public void setAppealPlace(String appealPlace) {
		this.appealPlace = appealPlace;
	}


	public Date getAppealRequestReceivedDate() {
		return appealRequestReceivedDate;
	}


	public void setAppealRequestReceivedDate(Date appealRequestReceivedDate) {
		this.appealRequestReceivedDate = appealRequestReceivedDate;
	}


	public String getAppealRequestReceivedFrom() {
		return appealRequestReceivedFrom;
	}


	public void setAppealRequestReceivedFrom(String appealRequestReceivedFrom) {
		this.appealRequestReceivedFrom = appealRequestReceivedFrom;
	}


	public Date getAffidavitIndigencyReceivedDate() {
		return affidavitIndigencyReceivedDate;
	}


	public void setAffidavitIndigencyReceivedDate(
			Date affidavitIndigencyReceivedDate) {
		this.affidavitIndigencyReceivedDate = affidavitIndigencyReceivedDate;
	}


	public Boolean getIsAffidavitIndigencyReceived() {
		return isAffidavitIndigencyReceived;
	}


	public void setIsAffidavitIndigencyReceived(Boolean isAffidavitIndigencyReceived) {
		this.isAffidavitIndigencyReceived = isAffidavitIndigencyReceived;
	}


	public BigDecimal getAmountReceived() {
		return amountReceived;
	}


	public void setAmountReceived(BigDecimal amountReceived) {
		this.amountReceived = amountReceived;
	}


	public String getAction() {
		return action;
	}


	public void setAction(String action) {
		this.action = action;
	}


	@Override
	public String toString() {
		return "DecisionDetailHistoryEntity [decisionDetailHistoryId="
				+ decisionDetailHistoryId + ", decisionDetailId="
				+ decisionDetailId + ", decisionId=" + decisionId
				+ ", decisionSubmittedDate=" + decisionSubmittedDate
				+ ", isAppealRequested=" + isAppealRequested + ", appealPlace="
				+ appealPlace + ", appealRequestReceivedDate="
				+ appealRequestReceivedDate + ", appealRequestReceivedFrom="
				+ appealRequestReceivedFrom
				+ ", appealRequestReceivedFromRole="
				+ appealRequestReceivedFromRole
				+ ", affidavitIndigencyReceivedDate="
				+ affidavitIndigencyReceivedDate
				+ ", isAffidavitIndigencyReceived="
				+ isAffidavitIndigencyReceived + ", isFeesReceived="
				+ isFeesReceived + ", amountReceived=" + amountReceived
				+ ", isAppealFiledTimely=" + isAppealFiledTimely
				+ ", isAppealSaved=" + isAppealSaved + ", isAppealSubmitted="
				+ isAppealSubmitted + ", dueDate=" + dueDate + ", status="
				+ status + ", action=" + action + "]";
	}

	
	
	
}
