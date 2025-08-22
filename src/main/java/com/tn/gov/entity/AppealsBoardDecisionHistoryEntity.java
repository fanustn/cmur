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
import javax.persistence.Transient;

@Entity(name = "AppealsBoardDecisionHistoryEntity")
@Table(name = "TNC_AB_DCSN_HST")
public class AppealsBoardDecisionHistoryEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775969786378979212L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "AB_DCSN_HST_SEQ")
	@SequenceGenerator(name = "AB_DCSN_HST_SEQ", sequenceName = "AB_DCSN_HST_SEQ", allocationSize = 1)
	@Column(name = "AB_DCSN_HST_ID", length = 15)
	private Long appealsBoardDecisionHistoryId;
	
	@Column(name = "AB_DCSN_ID", length = 15)
	private Long appealsBoardDecisionId;
	
	@Column(name = "TC_DCSN_DTL_ID", length = 15)
	private Long trialCourtDecisionDetailId;
	
	
	@Column(name = "RVW_DUE_DTE")
	private Date reviewDueDate;

	@Column(name = "DCSN_DTE")
	private Date decisionDate;
	
	@Column(name = "DCSN_SBMT_DTE")
	private Date decisionSubmittedDate;
	
	@Column(name = "DCSN_TYP_ID", length = 2)
	private Long decisionTypeId;
	
	@Column(name = "DCSN_NOTE", length = 200)
	private String decisionNote;
	
	@Column(name = "SUPPL_DCSN_INFO_ID", length = 2)
	private Long supplementalDecisionInfoId;
	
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

	public Long getAppealsBoardDecisionId() {
		return appealsBoardDecisionId;
	}

	public Long getAppealsBoardDecisionHistoryId() {
		return appealsBoardDecisionHistoryId;
	}

	public void setAppealsBoardDecisionHistoryId(Long appealsBoardDecisionHistoryId) {
		this.appealsBoardDecisionHistoryId = appealsBoardDecisionHistoryId;
	}

	public void setAppealsBoardDecisionId(Long appealsBoardDecisionId) {
		this.appealsBoardDecisionId = appealsBoardDecisionId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getTrialCourtDecisionDetailId() {
		return trialCourtDecisionDetailId;
	}

	public void setTrialCourtDecisionDetailId(Long trialCourtDecisionDetailId) {
		this.trialCourtDecisionDetailId = trialCourtDecisionDetailId;
	}

	public Date getReviewDueDate() {
		return reviewDueDate;
	}

	public void setReviewDueDate(Date reviewDueDate) {
		this.reviewDueDate = reviewDueDate;
	}

	public Date getDecisionDate() {
		return decisionDate;
	}

	public void setDecisionDate(Date decisionDate) {
		this.decisionDate = decisionDate;
	}

	public Date getDecisionSubmittedDate() {
		return decisionSubmittedDate;
	}

	public void setDecisionSubmittedDate(Date decisionSubmittedDate) {
		this.decisionSubmittedDate = decisionSubmittedDate;
	}

	public Long getDecisionTypeId() {
		return decisionTypeId;
	}

	public void setDecisionTypeId(Long decisionTypeId) {
		this.decisionTypeId = decisionTypeId;
	}

	public String getDecisionNote() {
		return decisionNote;
	}

	public void setDecisionNote(String decisionNote) {
		this.decisionNote = decisionNote;
	}

	public Long getSupplementalDecisionInfoId() {
		return supplementalDecisionInfoId;
	}

	public void setSupplementalDecisionInfoId(Long supplementalDecisionInfoId) {
		this.supplementalDecisionInfoId = supplementalDecisionInfoId;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	@Override
	public String toString() {
		return "AppealsBoardDecisionHistoryEntity [appealsBoardDecisionHistoryId="
				+ appealsBoardDecisionHistoryId
				+ ", appealsBoardDecisionId="
				+ appealsBoardDecisionId
				+ ", trialCourtDecisionDetailId="
				+ trialCourtDecisionDetailId
				+ ", reviewDueDate="
				+ reviewDueDate
				+ ", decisionDate="
				+ decisionDate
				+ ", decisionSubmittedDate="
				+ decisionSubmittedDate
				+ ", decisionTypeId="
				+ decisionTypeId
				+ ", decisionNote="
				+ decisionNote
				+ ", supplementalDecisionInfoId="
				+ supplementalDecisionInfoId
				+ ", status="
				+ status
				+ ", action=" + action + "]";
	}

	
	
}
