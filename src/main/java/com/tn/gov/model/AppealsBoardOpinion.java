package com.tn.gov.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;


public class AppealsBoardOpinion implements Serializable {

	private static final long serialVersionUID = -1059178640427019578L;

	
	private Long trialCourtDecisionId;
	
	private String judge;
	
	private String opinionDate;
	
	private String opinionSubmittedDate;
	
	private String opinionNote;
	
	private String createBy;
	private String lastUpdateBy;
	private Date createDate;
    private Date lastUpdateDate;
    private String statusCode;
    
    private String action;
	private boolean success;
	private String error;
	private String judgeName;
	private Long opinionDecisionTypeId;
	private Long opinionSupplementalDecisionInfoId;
	
	private String opinionDecisionType;
	private String opinionSupplementalDecisionInfo;
	private Boolean selectedAppealsBoardOpinion;
	
	
	public Boolean isSelectedAppealsBoardOpinion() {
		return selectedAppealsBoardOpinion;
	}
	public void setSelectedAppealsBoardOpinion(Boolean selectedAppealsBoardOpinion) {
		this.selectedAppealsBoardOpinion = selectedAppealsBoardOpinion;
	}
	public String getJudgeName() {
		return judgeName;
	}
	public String getOpinionDecisionType() {
		return opinionDecisionType;
	}
	public void setOpinionDecisionType(String opinionDecisionType) {
		this.opinionDecisionType = opinionDecisionType;
	}
	public String getOpinionSupplementalDecisionInfo() {
		return opinionSupplementalDecisionInfo;
	}
	public void setOpinionSupplementalDecisionInfo(
			String opinionSupplementalDecisionInfo) {
		this.opinionSupplementalDecisionInfo = opinionSupplementalDecisionInfo;
	}
	public Long getOpinionDecisionTypeId() {
		return opinionDecisionTypeId;
	}
	public void setOpinionDecisionTypeId(Long opinionDecisionTypeId) {
		this.opinionDecisionTypeId = opinionDecisionTypeId;
	}
	public Long getOpinionSupplementalDecisionInfoId() {
		return opinionSupplementalDecisionInfoId;
	}
	public void setOpinionSupplementalDecisionInfoId(
			Long opinionSupplementalDecisionInfoId) {
		this.opinionSupplementalDecisionInfoId = opinionSupplementalDecisionInfoId;
	}
	public void setJudgeName(String judgeName) {
		this.judgeName = judgeName;
	}
	public Long getTrialCourtDecisionId() {
		return trialCourtDecisionId;
	}
	public void setTrialCourtDecisionId(Long trialCourtDecisionId) {
		this.trialCourtDecisionId = trialCourtDecisionId;
	}
	public String getJudge() {
		return judge;
	}
	public void setJudge(String judge) {
		this.judge = judge;
	}
	public String getOpinionDate() {
		return opinionDate;
	}
	public void setOpinionDate(String opinionDate) {
		this.opinionDate = opinionDate;
	}
	public String getOpinionSubmittedDate() {
		return opinionSubmittedDate;
	}
	public void setOpinionSubmittedDate(String opinionSubmittedDate) {
		this.opinionSubmittedDate = opinionSubmittedDate;
	}
	public String getOpinionNote() {
		return opinionNote;
	}
	public void setOpinionNote(String opinionNote) {
		this.opinionNote = opinionNote;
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
	public String getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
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
	public String toString() {
		return "AppealsBoardOpinion [trialCourtDecisionId="
				+ trialCourtDecisionId + ", judge=" + judge + ", opinionDate="
				+ opinionDate + ", opinionSubmittedDate="
				+ opinionSubmittedDate + ", opinionNote=" + opinionNote
				+ ", createBy=" + createBy + ", lastUpdateBy=" + lastUpdateBy
				+ ", createDate=" + createDate + ", lastUpdateDate="
				+ lastUpdateDate + ", statusCode=" + statusCode + ", action="
				+ action + ", success=" + success + ", error=" + error
				+ ", judgeName=" + judgeName + ", opinionDecisionTypeId="
				+ opinionDecisionTypeId
				+ ", opinionSupplementalDecisionInfoId="
				+ opinionSupplementalDecisionInfoId + ", opinionDecisionType="
				+ opinionDecisionType + ", opinionSupplementalDecisionInfo="
				+ opinionSupplementalDecisionInfo
				+ ", selectedAppealsBoardOpinion="
				+ selectedAppealsBoardOpinion + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((judge == null) ? 0 : judge.hashCode());
		result = prime * result
				+ ((judgeName == null) ? 0 : judgeName.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result
				+ ((opinionDate == null) ? 0 : opinionDate.hashCode());
		result = prime
				* result
				+ ((opinionDecisionType == null) ? 0 : opinionDecisionType
						.hashCode());
		result = prime
				* result
				+ ((opinionDecisionTypeId == null) ? 0 : opinionDecisionTypeId
						.hashCode());
		result = prime * result
				+ ((opinionNote == null) ? 0 : opinionNote.hashCode());
		result = prime
				* result
				+ ((opinionSubmittedDate == null) ? 0 : opinionSubmittedDate
						.hashCode());
		result = prime
				* result
				+ ((opinionSupplementalDecisionInfo == null) ? 0
						: opinionSupplementalDecisionInfo.hashCode());
		result = prime
				* result
				+ ((opinionSupplementalDecisionInfoId == null) ? 0
						: opinionSupplementalDecisionInfoId.hashCode());
		result = prime * result + (selectedAppealsBoardOpinion ? 1231 : 1237);
		result = prime * result
				+ ((statusCode == null) ? 0 : statusCode.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime
				* result
				+ ((trialCourtDecisionId == null) ? 0 : trialCourtDecisionId
						.hashCode());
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
		AppealsBoardOpinion other = (AppealsBoardOpinion) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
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
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (judge == null) {
			if (other.judge != null)
				return false;
		} else if (!judge.equals(other.judge))
			return false;
		if (judgeName == null) {
			if (other.judgeName != null)
				return false;
		} else if (!judgeName.equals(other.judgeName))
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
		if (opinionDate == null) {
			if (other.opinionDate != null)
				return false;
		} else if (!opinionDate.equals(other.opinionDate))
			return false;
		if (opinionDecisionType == null) {
			if (other.opinionDecisionType != null)
				return false;
		} else if (!opinionDecisionType.equals(other.opinionDecisionType))
			return false;
		if (opinionDecisionTypeId == null) {
			if (other.opinionDecisionTypeId != null)
				return false;
		} else if (!opinionDecisionTypeId.equals(other.opinionDecisionTypeId))
			return false;
		if (opinionNote == null) {
			if (other.opinionNote != null)
				return false;
		} else if (!opinionNote.equals(other.opinionNote))
			return false;
		if (opinionSubmittedDate == null) {
			if (other.opinionSubmittedDate != null)
				return false;
		} else if (!opinionSubmittedDate.equals(other.opinionSubmittedDate))
			return false;
		if (opinionSupplementalDecisionInfo == null) {
			if (other.opinionSupplementalDecisionInfo != null)
				return false;
		} else if (!opinionSupplementalDecisionInfo
				.equals(other.opinionSupplementalDecisionInfo))
			return false;
		if (opinionSupplementalDecisionInfoId == null) {
			if (other.opinionSupplementalDecisionInfoId != null)
				return false;
		} else if (!opinionSupplementalDecisionInfoId
				.equals(other.opinionSupplementalDecisionInfoId))
			return false;
		if (selectedAppealsBoardOpinion != other.selectedAppealsBoardOpinion)
			return false;
		if (statusCode == null) {
			if (other.statusCode != null)
				return false;
		} else if (!statusCode.equals(other.statusCode))
			return false;
		if (success != other.success)
			return false;
		if (trialCourtDecisionId == null) {
			if (other.trialCourtDecisionId != null)
				return false;
		} else if (!trialCourtDecisionId.equals(other.trialCourtDecisionId))
			return false;
		return true;
	}
	
	
	
	
}
