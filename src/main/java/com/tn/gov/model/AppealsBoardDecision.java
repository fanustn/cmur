package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class AppealsBoardDecision implements Serializable {

	private static final long serialVersionUID = -1059178640427019578L;
	private Long appealsBoardDecisionId;
	private Long trialCourtDecisionDetailId;
	private String reviewDueDate;
	private String decisionDate;
	private String decisionSubmittedDate;
	private Long decisionTypeId;
	private String decisionNote;
	private Long supplementalDecisionInfoId;
	private String createBy;
	private String lastUpdateBy;
	private Date createDate;
    private Date lastUpdateDate;
    private String status;
    private String statusCode;
    
    private String action;
	private boolean success;
	private String error;
	private List<AppealsBoardDecisionHistory> aplBrdDecnHstyList = new ArrayList<AppealsBoardDecisionHistory>();
	private List<AppealsBrdDecn> aplBrdDecnTable = new ArrayList<AppealsBrdDecn>();
	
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
	public List<AppealsBrdDecn> getAplBrdDecnTable() {
		return aplBrdDecnTable;
	}
	public void setAplBrdDecnTable(List<AppealsBrdDecn> aplBrdDecnTable) {
		this.aplBrdDecnTable = aplBrdDecnTable;
	}
	public List<AppealsBoardDecisionHistory> getAplBrdDecnHstyList() {
		return aplBrdDecnHstyList;
	}
	public void setAplBrdDecnHstyList(
			List<AppealsBoardDecisionHistory> aplBrdDecnHstyList) {
		this.aplBrdDecnHstyList = aplBrdDecnHstyList;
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
	public Long getAppealsBoardDecisionId() {
		return appealsBoardDecisionId;
	}
	public void setAppealsBoardDecisionId(Long appealsBoardDecisionId) {
		this.appealsBoardDecisionId = appealsBoardDecisionId;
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
	public String getCreateBy() {
		return createBy;
	}
	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}
	public String getLastUpdateBy() {
		return lastUpdateBy;
	}
	public void setLastUpdateBy(String lastUpdateBy) {
		this.lastUpdateBy = lastUpdateBy;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}
	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime
				* result
				+ ((aplBrdDecnHstyList == null) ? 0 : aplBrdDecnHstyList
						.hashCode());
		result = prime * result
				+ ((aplBrdDecnTable == null) ? 0 : aplBrdDecnTable.hashCode());
		result = prime
				* result
				+ ((appealsBoardDecisionId == null) ? 0
						: appealsBoardDecisionId.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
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
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result
				+ ((reviewDueDate == null) ? 0 : reviewDueDate.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + (success ? 1231 : 1237);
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
		AppealsBoardDecision other = (AppealsBoardDecision) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (aplBrdDecnHstyList == null) {
			if (other.aplBrdDecnHstyList != null)
				return false;
		} else if (!aplBrdDecnHstyList.equals(other.aplBrdDecnHstyList))
			return false;
		if (aplBrdDecnTable == null) {
			if (other.aplBrdDecnTable != null)
				return false;
		} else if (!aplBrdDecnTable.equals(other.aplBrdDecnTable))
			return false;
		if (appealsBoardDecisionId == null) {
			if (other.appealsBoardDecisionId != null)
				return false;
		} else if (!appealsBoardDecisionId.equals(other.appealsBoardDecisionId))
			return false;
		if (createBy == null) {
			if (other.createBy != null)
				return false;
		} else if (!createBy.equals(other.createBy))
			return false;
		if (createDate == null) {
			if (other.createDate != null)
				return false;
		} else if (!createDate.equals(other.createDate))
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
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (lastUpdateBy == null) {
			if (other.lastUpdateBy != null)
				return false;
		} else if (!lastUpdateBy.equals(other.lastUpdateBy))
			return false;
		if (lastUpdateDate == null) {
			if (other.lastUpdateDate != null)
				return false;
		} else if (!lastUpdateDate.equals(other.lastUpdateDate))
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
		if (success != other.success)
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
	@Override
	public String toString() {
		return "AppealsBoardDecision [appealsBoardDecisionId="
				+ appealsBoardDecisionId + ", trialCourtDecisionDetailId="
				+ trialCourtDecisionDetailId + ", reviewDueDate="
				+ reviewDueDate + ", decisionDate=" + decisionDate
				+ ", decisionSubmittedDate=" + decisionSubmittedDate
				+ ", decisionTypeId=" + decisionTypeId + ", decisionNote="
				+ decisionNote + ", supplementalDecisionInfoId="
				+ supplementalDecisionInfoId + ", createBy=" + createBy
				+ ", lastUpdateBy=" + lastUpdateBy + ", createDate="
				+ createDate + ", lastUpdateDate=" + lastUpdateDate
				+ ", status=" + status + ", action=" + action + ", success="
				+ success + ", error=" + error + ", aplBrdDecnHstyList="
				+ aplBrdDecnHstyList + ", aplBrdDecnTable=" + aplBrdDecnTable
				+ ", decisionType=" + decisionType
				+ ", supplementalDecisionInfo=" + supplementalDecisionInfo
				+ "]";
	}
    
	
	
	
}
