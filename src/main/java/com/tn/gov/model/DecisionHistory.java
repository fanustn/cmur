package com.tn.gov.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class DecisionHistory implements Serializable {

	private static final long serialVersionUID = -1059148740427019578L;
	private Long decisionHistoryId;
	private Long decisionId;
	
	private Long scheduleId;
	private Long claimId;
	private Long decisionTypeId;
	private String decisionDate;
	private String decisionNote;
	private String decisionSaveDate;
	private String acknowledgeNote;
	private String acknowledgeDate;
	
	private String createBy;
	private String lastUpdateBy;
	private Date createDate;
    private Date lastUpdateDate;
	
    private String decisionTypeDescription;
    
    private String action;
	private boolean success;
	private String error;
    
	private DecisionDetail decisionDetail;
	private List<DecisionDetail> decisionDetails = new ArrayList<DecisionDetail>();
	
	
	public Long getDecisionHistoryId() {
		return decisionHistoryId;
	}
	public void setDecisionHistoryId(Long decisionHistoryId) {
		this.decisionHistoryId = decisionHistoryId;
	}
	public String getAcknowledgeNote() {
		return acknowledgeNote;
	}
	public void setAcknowledgeNote(String acknowledgeNote) {
		this.acknowledgeNote = acknowledgeNote;
	}
	public String getAcknowledgeDate() {
		return acknowledgeDate;
	}
	public void setAcknowledgeDate(String acknowledgeDate) {
		this.acknowledgeDate = acknowledgeDate;
	}
	public String getDecisionTypeDescription() {
		return decisionTypeDescription;
	}
	public void setDecisionTypeDescription(String decisionTypeDescription) {
		this.decisionTypeDescription = decisionTypeDescription;
	}
	public DecisionDetail getDecisionDetail() {
		return decisionDetail;
	}
	public void setDecisionDetail(DecisionDetail decisionDetail) {
		this.decisionDetail = decisionDetail;
	}
	public List<DecisionDetail> getDecisionDetails() {
		return decisionDetails;
	}
	public void setDecisionDetails(List<DecisionDetail> decisionDetails) {
		this.decisionDetails = decisionDetails;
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
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getCreateBy() {
		return createBy;
	}
	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}
	public String getDecisionSaveDate() {
		return decisionSaveDate;
	}
	public void setDecisionSaveDate(String decisionSaveDate) {
		this.decisionSaveDate = decisionSaveDate;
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
	public Long getDecisionId() {
		return decisionId;
	}
	public void setDecisionId(Long decisionId) {
		this.decisionId = decisionId;
	}
	public Long getScheduleId() {
		return scheduleId;
	}
	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
	}
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public Long getDecisionTypeId() {
		return decisionTypeId;
	}
	public void setDecisionTypeId(Long decisionTypeId) {
		this.decisionTypeId = decisionTypeId;
	}
	public String getDecisionDate() {
		return decisionDate;
	}
	public void setDecisionDate(String decisionDate) {
		this.decisionDate = decisionDate;
	}
	public String getDecisionNote() {
		return decisionNote;
	}
	public void setDecisionNote(String decisionNote) {
		this.decisionNote = decisionNote;
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((acknowledgeDate == null) ? 0 : acknowledgeDate.hashCode());
		result = prime * result
				+ ((acknowledgeNote == null) ? 0 : acknowledgeNote.hashCode());
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result
				+ ((decisionDate == null) ? 0 : decisionDate.hashCode());
		result = prime * result
				+ ((decisionDetail == null) ? 0 : decisionDetail.hashCode());
		result = prime * result
				+ ((decisionDetails == null) ? 0 : decisionDetails.hashCode());
		result = prime
				* result
				+ ((decisionHistoryId == null) ? 0 : decisionHistoryId
						.hashCode());
		result = prime * result
				+ ((decisionId == null) ? 0 : decisionId.hashCode());
		result = prime * result
				+ ((decisionNote == null) ? 0 : decisionNote.hashCode());
		result = prime
				* result
				+ ((decisionSaveDate == null) ? 0 : decisionSaveDate.hashCode());
		result = prime
				* result
				+ ((decisionTypeDescription == null) ? 0
						: decisionTypeDescription.hashCode());
		result = prime * result
				+ ((decisionTypeId == null) ? 0 : decisionTypeId.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result
				+ ((scheduleId == null) ? 0 : scheduleId.hashCode());
		result = prime * result + (success ? 1231 : 1237);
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
		DecisionHistory other = (DecisionHistory) obj;
		if (acknowledgeDate == null) {
			if (other.acknowledgeDate != null)
				return false;
		} else if (!acknowledgeDate.equals(other.acknowledgeDate))
			return false;
		if (acknowledgeNote == null) {
			if (other.acknowledgeNote != null)
				return false;
		} else if (!acknowledgeNote.equals(other.acknowledgeNote))
			return false;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (claimId == null) {
			if (other.claimId != null)
				return false;
		} else if (!claimId.equals(other.claimId))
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
		if (decisionDetail == null) {
			if (other.decisionDetail != null)
				return false;
		} else if (!decisionDetail.equals(other.decisionDetail))
			return false;
		if (decisionDetails == null) {
			if (other.decisionDetails != null)
				return false;
		} else if (!decisionDetails.equals(other.decisionDetails))
			return false;
		if (decisionHistoryId == null) {
			if (other.decisionHistoryId != null)
				return false;
		} else if (!decisionHistoryId.equals(other.decisionHistoryId))
			return false;
		if (decisionId == null) {
			if (other.decisionId != null)
				return false;
		} else if (!decisionId.equals(other.decisionId))
			return false;
		if (decisionNote == null) {
			if (other.decisionNote != null)
				return false;
		} else if (!decisionNote.equals(other.decisionNote))
			return false;
		if (decisionSaveDate == null) {
			if (other.decisionSaveDate != null)
				return false;
		} else if (!decisionSaveDate.equals(other.decisionSaveDate))
			return false;
		if (decisionTypeDescription == null) {
			if (other.decisionTypeDescription != null)
				return false;
		} else if (!decisionTypeDescription
				.equals(other.decisionTypeDescription))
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
		if (scheduleId == null) {
			if (other.scheduleId != null)
				return false;
		} else if (!scheduleId.equals(other.scheduleId))
			return false;
		if (success != other.success)
			return false;
		return true;
	}
	@Override
	public String toString() {
		return "DecisionHistory [decisionHistoryId=" + decisionHistoryId
				+ ", decisionId=" + decisionId + ", scheduleId=" + scheduleId
				+ ", claimId=" + claimId + ", decisionTypeId=" + decisionTypeId
				+ ", decisionDate=" + decisionDate + ", decisionNote="
				+ decisionNote + ", decisionSaveDate=" + decisionSaveDate
				+ ", acknowledgeNote=" + acknowledgeNote + ", acknowledgeDate="
				+ acknowledgeDate + ", createBy=" + createBy
				+ ", lastUpdateBy=" + lastUpdateBy + ", createDate="
				+ createDate + ", lastUpdateDate=" + lastUpdateDate
				+ ", decisionTypeDescription=" + decisionTypeDescription
				+ ", action=" + action + ", success=" + success + ", error="
				+ error + ", decisionDetail=" + decisionDetail
				+ ", decisionDetails=" + decisionDetails + "]";
	}
	

}
