package com.tn.gov.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class DecisionDetail implements Serializable {

	private static final long serialVersionUID = -1059148740427019578L;
	private Long decisionDetailId;
	
	private Long decisionId;
	private String decisionSubmittedDate;
	private Boolean isAppealRequested;
	private String appealPlace;
	private String appealRequestReceivedDate;
	private String appealRequestReceivedFrom;
	private String affidavitIndigencyReceivedDate;
	private Boolean isAffidavitIndigencyReceived;
	private Boolean isFeesReceived;
	private BigDecimal amountReceived;
	private String createBy;
	private String lastUpdateBy;
	private Date createDate;
    private Date lastUpdateDate;
    
	private Boolean isAppealFiledTimely;

    private Boolean isAppealSaved;
    private Boolean isAppealSubmitted;
    private String dueDate;
    
    private String appealRequestReceivedFromRole;
    private String appealRequestReceivedFromName;
    private List<AppealItem> appealRequestList = new ArrayList<AppealItem>();

    private List<AppealItem> appealItemForRole = new ArrayList<AppealItem>();
    private Boolean isDecisionDetailSelected;
    private Long decisionTypeId;
    private String decisionTypeDescription;
    private String action;
	private boolean success;
	private String error;
	
	private AppealsBoardDecision appealsBoardDecision;
	
	private String status;
	private String statusCode;
	
	private Boolean isEditClicked;
	private List<DecisionDetailHistory> decnDtlHstyList = new ArrayList<DecisionDetailHistory>();
	
	
	
	

	public String getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public List<DecisionDetailHistory> getDecnDtlHstyList() {
		return decnDtlHstyList;
	}
	public void setDecnDtlHstyList(List<DecisionDetailHistory> decnDtlHstyList) {
		this.decnDtlHstyList = decnDtlHstyList;
	}
	public Boolean getIsEditClicked() {
		return isEditClicked;
	}
	public void setIsEditClicked(Boolean isEditClicked) {
		this.isEditClicked = isEditClicked;
	}
	public AppealsBoardDecision getAppealsBoardDecision() {
		return appealsBoardDecision;
	}
	public void setAppealsBoardDecision(AppealsBoardDecision appealsBoardDecision) {
		this.appealsBoardDecision = appealsBoardDecision;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Long getDecisionTypeId() {
		return decisionTypeId;
	}
	public void setDecisionTypeId(Long decisionTypeId) {
		this.decisionTypeId = decisionTypeId;
	}
	public String getDecisionTypeDescription() {
		return decisionTypeDescription;
	}
	public void setDecisionTypeDescription(String decisionTypeDescription) {
		this.decisionTypeDescription = decisionTypeDescription;
	}
	public Boolean getIsDecisionDetailSelected() {
		return isDecisionDetailSelected;
	}
	public void setIsDecisionDetailSelected(Boolean isDecisionDetailSelected) {
		this.isDecisionDetailSelected = isDecisionDetailSelected;
	}
	public Long getDecisionDetailId() {
		return decisionDetailId;
	}
	public Boolean getIsAppealFiledTimely() {
		return isAppealFiledTimely;
	}
	public void setIsAppealFiledTimely(Boolean isAppealFiledTimely) {
		this.isAppealFiledTimely = isAppealFiledTimely;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getAppealRequestReceivedFromRole() {
		return appealRequestReceivedFromRole;
	}
	public void setAppealRequestReceivedFromRole(
			String appealRequestReceivedFromRole) {
		this.appealRequestReceivedFromRole = appealRequestReceivedFromRole;
	}
	public String getAppealRequestReceivedFromName() {
		return appealRequestReceivedFromName;
	}
	public void setAppealRequestReceivedFromName(
			String appealRequestReceivedFromName) {
		this.appealRequestReceivedFromName = appealRequestReceivedFromName;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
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

	public String getDecisionSubmittedDate() {
		return decisionSubmittedDate;
	}
	public void setDecisionSubmittedDate(String decisionSubmittedDate) {
		this.decisionSubmittedDate = decisionSubmittedDate;
	}
	
	public Boolean getIsAppealRequested() {
		return isAppealRequested;
	}
	public void setIsAppealRequested(Boolean isAppealRequested) {
		this.isAppealRequested = isAppealRequested;
	}
	public String getAppealPlace() {
		return appealPlace;
	}
	public void setAppealPlace(String appealPlace) {
		this.appealPlace = appealPlace;
	}
	public String getAppealRequestReceivedDate() {
		return appealRequestReceivedDate;
	}
	public void setAppealRequestReceivedDate(String appealRequestReceivedDate) {
		this.appealRequestReceivedDate = appealRequestReceivedDate;
	}
	public String getAppealRequestReceivedFrom() {
		return appealRequestReceivedFrom;
	}
	public void setAppealRequestReceivedFrom(String appealRequestReceivedFrom) {
		this.appealRequestReceivedFrom = appealRequestReceivedFrom;
	}
	public String getAffidavitIndigencyReceivedDate() {
		return affidavitIndigencyReceivedDate;
	}
	public void setAffidavitIndigencyReceivedDate(
			String affidavitIndigencyReceivedDate) {
		this.affidavitIndigencyReceivedDate = affidavitIndigencyReceivedDate;
	}
	public Boolean getIsAffidavitIndigencyReceived() {
		return isAffidavitIndigencyReceived;
	}
	public String getDueDate() {
		return dueDate;
	}
	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}
	public void setIsAffidavitIndigencyReceived(Boolean isAffidavitIndigencyReceived) {
		this.isAffidavitIndigencyReceived = isAffidavitIndigencyReceived;
	}
	public Boolean getIsFeesReceived() {
		return isFeesReceived;
	}
	public void setIsFeesReceived(Boolean isFeesReceived) {
		this.isFeesReceived = isFeesReceived;
	}
	public BigDecimal getAmountReceived() {
		return amountReceived;
	}
	public void setAmountReceived(BigDecimal amountReceived) {
		this.amountReceived = amountReceived;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime
				* result
				+ ((affidavitIndigencyReceivedDate == null) ? 0
						: affidavitIndigencyReceivedDate.hashCode());
		result = prime * result
				+ ((amountReceived == null) ? 0 : amountReceived.hashCode());
		result = prime
				* result
				+ ((appealItemForRole == null) ? 0 : appealItemForRole
						.hashCode());
		result = prime * result
				+ ((appealPlace == null) ? 0 : appealPlace.hashCode());
		result = prime
				* result
				+ ((appealRequestList == null) ? 0 : appealRequestList
						.hashCode());
		result = prime
				* result
				+ ((appealRequestReceivedDate == null) ? 0
						: appealRequestReceivedDate.hashCode());
		result = prime
				* result
				+ ((appealRequestReceivedFrom == null) ? 0
						: appealRequestReceivedFrom.hashCode());
		result = prime
				* result
				+ ((appealRequestReceivedFromName == null) ? 0
						: appealRequestReceivedFromName.hashCode());
		result = prime
				* result
				+ ((appealRequestReceivedFromRole == null) ? 0
						: appealRequestReceivedFromRole.hashCode());
		result = prime
				* result
				+ ((appealsBoardDecision == null) ? 0 : appealsBoardDecision
						.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime
				* result
				+ ((decisionDetailId == null) ? 0 : decisionDetailId.hashCode());
		result = prime * result
				+ ((decisionId == null) ? 0 : decisionId.hashCode());
		result = prime
				* result
				+ ((decisionSubmittedDate == null) ? 0 : decisionSubmittedDate
						.hashCode());
		result = prime
				* result
				+ ((decisionTypeDescription == null) ? 0
						: decisionTypeDescription.hashCode());
		result = prime * result
				+ ((decisionTypeId == null) ? 0 : decisionTypeId.hashCode());
		result = prime * result
				+ ((decnDtlHstyList == null) ? 0 : decnDtlHstyList.hashCode());
		result = prime * result + ((dueDate == null) ? 0 : dueDate.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime
				* result
				+ ((isAffidavitIndigencyReceived == null) ? 0
						: isAffidavitIndigencyReceived.hashCode());
		result = prime
				* result
				+ ((isAppealFiledTimely == null) ? 0 : isAppealFiledTimely
						.hashCode());
		result = prime
				* result
				+ ((isAppealRequested == null) ? 0 : isAppealRequested
						.hashCode());
		result = prime * result
				+ ((isAppealSaved == null) ? 0 : isAppealSaved.hashCode());
		result = prime
				* result
				+ ((isAppealSubmitted == null) ? 0 : isAppealSubmitted
						.hashCode());
		result = prime
				* result
				+ ((isDecisionDetailSelected == null) ? 0
						: isDecisionDetailSelected.hashCode());
		result = prime * result
				+ ((isEditClicked == null) ? 0 : isEditClicked.hashCode());
		result = prime * result
				+ ((isFeesReceived == null) ? 0 : isFeesReceived.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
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
		DecisionDetail other = (DecisionDetail) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (affidavitIndigencyReceivedDate == null) {
			if (other.affidavitIndigencyReceivedDate != null)
				return false;
		} else if (!affidavitIndigencyReceivedDate
				.equals(other.affidavitIndigencyReceivedDate))
			return false;
		if (amountReceived == null) {
			if (other.amountReceived != null)
				return false;
		} else if (!amountReceived.equals(other.amountReceived))
			return false;
		if (appealItemForRole == null) {
			if (other.appealItemForRole != null)
				return false;
		} else if (!appealItemForRole.equals(other.appealItemForRole))
			return false;
		if (appealPlace == null) {
			if (other.appealPlace != null)
				return false;
		} else if (!appealPlace.equals(other.appealPlace))
			return false;
		if (appealRequestList == null) {
			if (other.appealRequestList != null)
				return false;
		} else if (!appealRequestList.equals(other.appealRequestList))
			return false;
		if (appealRequestReceivedDate == null) {
			if (other.appealRequestReceivedDate != null)
				return false;
		} else if (!appealRequestReceivedDate
				.equals(other.appealRequestReceivedDate))
			return false;
		if (appealRequestReceivedFrom == null) {
			if (other.appealRequestReceivedFrom != null)
				return false;
		} else if (!appealRequestReceivedFrom
				.equals(other.appealRequestReceivedFrom))
			return false;
		if (appealRequestReceivedFromName == null) {
			if (other.appealRequestReceivedFromName != null)
				return false;
		} else if (!appealRequestReceivedFromName
				.equals(other.appealRequestReceivedFromName))
			return false;
		if (appealRequestReceivedFromRole == null) {
			if (other.appealRequestReceivedFromRole != null)
				return false;
		} else if (!appealRequestReceivedFromRole
				.equals(other.appealRequestReceivedFromRole))
			return false;
		if (appealsBoardDecision == null) {
			if (other.appealsBoardDecision != null)
				return false;
		} else if (!appealsBoardDecision.equals(other.appealsBoardDecision))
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
		if (decisionDetailId == null) {
			if (other.decisionDetailId != null)
				return false;
		} else if (!decisionDetailId.equals(other.decisionDetailId))
			return false;
		if (decisionId == null) {
			if (other.decisionId != null)
				return false;
		} else if (!decisionId.equals(other.decisionId))
			return false;
		if (decisionSubmittedDate == null) {
			if (other.decisionSubmittedDate != null)
				return false;
		} else if (!decisionSubmittedDate.equals(other.decisionSubmittedDate))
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
		if (decnDtlHstyList == null) {
			if (other.decnDtlHstyList != null)
				return false;
		} else if (!decnDtlHstyList.equals(other.decnDtlHstyList))
			return false;
		if (dueDate == null) {
			if (other.dueDate != null)
				return false;
		} else if (!dueDate.equals(other.dueDate))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (isAffidavitIndigencyReceived == null) {
			if (other.isAffidavitIndigencyReceived != null)
				return false;
		} else if (!isAffidavitIndigencyReceived
				.equals(other.isAffidavitIndigencyReceived))
			return false;
		if (isAppealFiledTimely == null) {
			if (other.isAppealFiledTimely != null)
				return false;
		} else if (!isAppealFiledTimely.equals(other.isAppealFiledTimely))
			return false;
		if (isAppealRequested == null) {
			if (other.isAppealRequested != null)
				return false;
		} else if (!isAppealRequested.equals(other.isAppealRequested))
			return false;
		if (isAppealSaved == null) {
			if (other.isAppealSaved != null)
				return false;
		} else if (!isAppealSaved.equals(other.isAppealSaved))
			return false;
		if (isAppealSubmitted == null) {
			if (other.isAppealSubmitted != null)
				return false;
		} else if (!isAppealSubmitted.equals(other.isAppealSubmitted))
			return false;
		if (isDecisionDetailSelected == null) {
			if (other.isDecisionDetailSelected != null)
				return false;
		} else if (!isDecisionDetailSelected
				.equals(other.isDecisionDetailSelected))
			return false;
		if (isEditClicked == null) {
			if (other.isEditClicked != null)
				return false;
		} else if (!isEditClicked.equals(other.isEditClicked))
			return false;
		if (isFeesReceived == null) {
			if (other.isFeesReceived != null)
				return false;
		} else if (!isFeesReceived.equals(other.isFeesReceived))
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
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (success != other.success)
			return false;
		return true;
	}
	@Override
	public String toString() {
		return "DecisionDetail [decisionDetailId=" + decisionDetailId
				+ ", decisionId=" + decisionId + ", decisionSubmittedDate="
				+ decisionSubmittedDate + ", isAppealRequested="
				+ isAppealRequested + ", appealPlace=" + appealPlace
				+ ", appealRequestReceivedDate=" + appealRequestReceivedDate
				+ ", appealRequestReceivedFrom=" + appealRequestReceivedFrom
				+ ", affidavitIndigencyReceivedDate="
				+ affidavitIndigencyReceivedDate
				+ ", isAffidavitIndigencyReceived="
				+ isAffidavitIndigencyReceived + ", isFeesReceived="
				+ isFeesReceived + ", amountReceived=" + amountReceived
				+ ", createBy=" + createBy + ", lastUpdateBy=" + lastUpdateBy
				+ ", createDate=" + createDate + ", lastUpdateDate="
				+ lastUpdateDate + ", isAppealFiledTimely="
				+ isAppealFiledTimely + ", isAppealSaved=" + isAppealSaved
				+ ", isAppealSubmitted=" + isAppealSubmitted + ", dueDate="
				+ dueDate + ", appealRequestReceivedFromRole="
				+ appealRequestReceivedFromRole
				+ ", appealRequestReceivedFromName="
				+ appealRequestReceivedFromName + ", appealRequestList="
				+ appealRequestList + ", appealItemForRole="
				+ appealItemForRole + ", isDecisionDetailSelected="
				+ isDecisionDetailSelected + ", decisionTypeId="
				+ decisionTypeId + ", decisionTypeDescription="
				+ decisionTypeDescription + ", action=" + action + ", success="
				+ success + ", error=" + error + ", appealsBoardDecision="
				+ appealsBoardDecision + ", status=" + status
				+ ", isEditClicked=" + isEditClicked + ", decnDtlHstyList="
				+ decnDtlHstyList + "]";
	}
	public List<AppealItem> getAppealRequestList() {
		return appealRequestList;
	}
	public void setAppealRequestList(List<AppealItem> appealRequestList) {
		this.appealRequestList = appealRequestList;
	}
	public List<AppealItem> getAppealItemForRole() {
		return appealItemForRole;
	}
	public void setAppealItemForRole(List<AppealItem> appealItemForRole) {
		this.appealItemForRole = appealItemForRole;
	}
	

	
	
}
