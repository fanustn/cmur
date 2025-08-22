package com.tn.gov.model;

import java.io.Serializable;

public class AppealsBrdDecn implements Serializable {
	private static final long serialVersionUID = -1544926228193358525L;
	private Long appealsBoardDecisionId;
	private Long trialCourtDecisionDetailId;
	private String reviewDueDate;
	private String decisionDate;
	private String decisionSubmittedDate;
	private Long decisionTypeId;
	private String decisionNote;
	private Long supplementalDecisionInfoId;
    private String status;
    private String statusCode;
    
    
    private String decisionType;
	private String supplementalDecisionInfo;
	
	
	
	public String getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public String getDecisionType() {
		return decisionType;
	}
	public void setDecisionType(String decisionType) {
		this.decisionType = decisionType;
	}
	public String getSupplementalDecisionInfo() {
		return supplementalDecisionInfo;
	}
	public void setSupplementalDecisionInfo(String supplementalDecisionInfo) {
		this.supplementalDecisionInfo = supplementalDecisionInfo;
	}
	public Long getAppealsBoardDecisionId() {
		return appealsBoardDecisionId;
	}
	public void setAppealsBoardDecisionId(Long appealsBoardDecisionId) {
		this.appealsBoardDecisionId = appealsBoardDecisionId;
	}
	public Long getTrialCourtDecisionDetailId() {
		return trialCourtDecisionDetailId;
	}
	public void setTrialCourtDecisionDetailId(Long trialCourtDecisionDetailId) {
		this.trialCourtDecisionDetailId = trialCourtDecisionDetailId;
	}
	public String getReviewDueDate() {
		return reviewDueDate;
	}
	public void setReviewDueDate(String reviewDueDate) {
		this.reviewDueDate = reviewDueDate;
	}
	public String getDecisionDate() {
		return decisionDate;
	}
	public void setDecisionDate(String decisionDate) {
		this.decisionDate = decisionDate;
	}
	public String getDecisionSubmittedDate() {
		return decisionSubmittedDate;
	}
	public void setDecisionSubmittedDate(String decisionSubmittedDate) {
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "AppealsBrdDecn [appealsBoardDecisionId="
				+ appealsBoardDecisionId + ", trialCourtDecisionDetailId="
				+ trialCourtDecisionDetailId + ", reviewDueDate="
				+ reviewDueDate + ", decisionDate=" + decisionDate
				+ ", decisionSubmittedDate=" + decisionSubmittedDate
				+ ", decisionTypeId=" + decisionTypeId + ", decisionNote="
				+ decisionNote + ", supplementalDecisionInfoId="
				+ supplementalDecisionInfoId + ", status=" + status
				+ ", decisionType=" + decisionType
				+ ", supplementalDecisionInfo=" + supplementalDecisionInfo
				+ "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((appealsBoardDecisionId == null) ? 0
						: appealsBoardDecisionId.hashCode());
		result = prime * result
				+ ((decisionDate == null) ? 0 : decisionDate.hashCode());
		result = prime * result
				+ ((decisionNote == null) ? 0 : decisionNote.hashCode());
		result = prime
				* result
				+ ((decisionSubmittedDate == null) ? 0 : decisionSubmittedDate
						.hashCode());
		result = prime * result
				+ ((decisionType == null) ? 0 : decisionType.hashCode());
		result = prime * result
				+ ((decisionTypeId == null) ? 0 : decisionTypeId.hashCode());
		result = prime * result
				+ ((reviewDueDate == null) ? 0 : reviewDueDate.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime
				* result
				+ ((supplementalDecisionInfo == null) ? 0
						: supplementalDecisionInfo.hashCode());
		result = prime
				* result
				+ ((supplementalDecisionInfoId == null) ? 0
						: supplementalDecisionInfoId.hashCode());
		result = prime
				* result
				+ ((trialCourtDecisionDetailId == null) ? 0
						: trialCourtDecisionDetailId.hashCode());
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
		AppealsBrdDecn other = (AppealsBrdDecn) obj;
		if (appealsBoardDecisionId == null) {
			if (other.appealsBoardDecisionId != null)
				return false;
		} else if (!appealsBoardDecisionId.equals(other.appealsBoardDecisionId))
			return false;
		if (decisionDate == null) {
			if (other.decisionDate != null)
				return false;
		} else if (!decisionDate.equals(other.decisionDate))
			return false;
		if (decisionNote == null) {
			if (other.decisionNote != null)
				return false;
		} else if (!decisionNote.equals(other.decisionNote))
			return false;
		if (decisionSubmittedDate == null) {
			if (other.decisionSubmittedDate != null)
				return false;
		} else if (!decisionSubmittedDate.equals(other.decisionSubmittedDate))
			return false;
		if (decisionType == null) {
			if (other.decisionType != null)
				return false;
		} else if (!decisionType.equals(other.decisionType))
			return false;
		if (decisionTypeId == null) {
			if (other.decisionTypeId != null)
				return false;
		} else if (!decisionTypeId.equals(other.decisionTypeId))
			return false;
		if (reviewDueDate == null) {
			if (other.reviewDueDate != null)
				return false;
		} else if (!reviewDueDate.equals(other.reviewDueDate))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (supplementalDecisionInfo == null) {
			if (other.supplementalDecisionInfo != null)
				return false;
		} else if (!supplementalDecisionInfo
				.equals(other.supplementalDecisionInfo))
			return false;
		if (supplementalDecisionInfoId == null) {
			if (other.supplementalDecisionInfoId != null)
				return false;
		} else if (!supplementalDecisionInfoId
				.equals(other.supplementalDecisionInfoId))
			return false;
		if (trialCourtDecisionDetailId == null) {
			if (other.trialCourtDecisionDetailId != null)
				return false;
		} else if (!trialCourtDecisionDetailId
				.equals(other.trialCourtDecisionDetailId))
			return false;
		return true;
	}
	
    
}
