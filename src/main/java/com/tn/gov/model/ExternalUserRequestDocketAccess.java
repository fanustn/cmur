package com.tn.gov.model;

import java.io.Serializable;
import java.sql.Blob;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ExternalUserRequestDocketAccess implements Serializable {
	private static final long serialVersionUID = 6137785441757314474L;
	
	private Long requestAccessId;
	
	private String userId;

	private String docketNo;
	
	private Boolean isGrantedAccess;

	private String roleName;
    
	private String requestAccessNote;
	private String approvalNote;
	
	private String accessGrantDate;
	
	private String accessRemoveDate;
	
	private Boolean isAccessEligible;
	private List<ExternalUserRequestDocketAccessHistory> docketAccessHistoryList = new ArrayList<ExternalUserRequestDocketAccessHistory> ();
	private String createBy;
	private String lastUpdateBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;
	private Date createDate;
	private String action;
	private boolean success;
	private String error;
	
	private Long claimId;
	
	private ExternalUser extUser;
	
	private String rejectionNote;
	private String docketEmployeeName;
	
	private String dcnSubmittedDate;
	
	private Date dcnSubmittedDateDT;
	private Date accessGrantDateDT;
	
	private Date accessRemoveDateDT;


	public String getDocketEmployeeName() {
		return docketEmployeeName;
	}


	public void setDocketEmployeeName(String docketEmployeeName) {
		this.docketEmployeeName = docketEmployeeName;
	}


	public String getDcnSubmittedDate() {
		return dcnSubmittedDate;
	}


	public void setDcnSubmittedDate(String dcnSubmittedDate) {
		this.dcnSubmittedDate = dcnSubmittedDate;
	}


	public Date getDcnSubmittedDateDT() {
		return dcnSubmittedDateDT;
	}


	public void setDcnSubmittedDateDT(Date dcnSubmittedDateDT) {
		this.dcnSubmittedDateDT = dcnSubmittedDateDT;
	}


	public Date getAccessGrantDateDT() {
		return accessGrantDateDT;
	}


	public void setAccessGrantDateDT(Date accessGrantDateDT) {
		this.accessGrantDateDT = accessGrantDateDT;
	}


	public Date getAccessRemoveDateDT() {
		return accessRemoveDateDT;
	}


	public void setAccessRemoveDateDT(Date accessRemoveDateDT) {
		this.accessRemoveDateDT = accessRemoveDateDT;
	}


	public String getRejectionNote() {
		return rejectionNote;
	}


	public void setRejectionNote(String rejectionNote) {
		this.rejectionNote = rejectionNote;
	}


	public Long getClaimId() {
		return claimId;
	}


	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}


	public ExternalUser getExtUser() {
		return extUser;
	}


	public void setExtUser(ExternalUser extUser) {
		this.extUser = extUser;
	}


	@Override
	public String toString() {
		return "ExternalUserRequestDocketAccess [requestAccessId=" + requestAccessId + ", userId=" + userId
				+ ", docketNo=" + docketNo + ", isGrantedAccess=" + isGrantedAccess + ", roleName=" + roleName
				+ ", requestAccessNote=" + requestAccessNote + ", approvalNote=" + approvalNote + ", accessGrantDate="
				+ accessGrantDate + ", accessRemoveDate=" + accessRemoveDate + ", isAccessEligible=" + isAccessEligible
				+ ", docketAccessHistoryList=" + docketAccessHistoryList + ", createBy=" + createBy + ", lastUpdateBy="
				+ lastUpdateBy + ", lastUpdateDate=" + lastUpdateDate + ", createDate=" + createDate + ", action="
				+ action + ", success=" + success + ", error=" + error + ", claimId=" + claimId + ", extUser=" + extUser
				+ ", rejectionNote=" + rejectionNote + ", docketEmployeeName=" + docketEmployeeName
				+ ", dcnSubmittedDate=" + dcnSubmittedDate + ", dcnSubmittedDateDT=" + dcnSubmittedDateDT
				+ ", accessGrantDateDT=" + accessGrantDateDT + ", accessRemoveDateDT=" + accessRemoveDateDT + "]";
	}


	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((accessGrantDate == null) ? 0 : accessGrantDate.hashCode());
		result = prime * result + ((accessGrantDateDT == null) ? 0 : accessGrantDateDT.hashCode());
		result = prime * result + ((accessRemoveDate == null) ? 0 : accessRemoveDate.hashCode());
		result = prime * result + ((accessRemoveDateDT == null) ? 0 : accessRemoveDateDT.hashCode());
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((approvalNote == null) ? 0 : approvalNote.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result + ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result + ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((dcnSubmittedDate == null) ? 0 : dcnSubmittedDate.hashCode());
		result = prime * result + ((dcnSubmittedDateDT == null) ? 0 : dcnSubmittedDateDT.hashCode());
		result = prime * result + ((docketAccessHistoryList == null) ? 0 : docketAccessHistoryList.hashCode());
		result = prime * result + ((docketEmployeeName == null) ? 0 : docketEmployeeName.hashCode());
		result = prime * result + ((docketNo == null) ? 0 : docketNo.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result + ((extUser == null) ? 0 : extUser.hashCode());
		result = prime * result + ((isAccessEligible == null) ? 0 : isAccessEligible.hashCode());
		result = prime * result + ((isGrantedAccess == null) ? 0 : isGrantedAccess.hashCode());
		result = prime * result + ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result + ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + ((rejectionNote == null) ? 0 : rejectionNote.hashCode());
		result = prime * result + ((requestAccessId == null) ? 0 : requestAccessId.hashCode());
		result = prime * result + ((requestAccessNote == null) ? 0 : requestAccessNote.hashCode());
		result = prime * result + ((roleName == null) ? 0 : roleName.hashCode());
		result = prime * result + (success ? 1231 : 1237);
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
		ExternalUserRequestDocketAccess other = (ExternalUserRequestDocketAccess) obj;
		if (accessGrantDate == null) {
			if (other.accessGrantDate != null)
				return false;
		} else if (!accessGrantDate.equals(other.accessGrantDate))
			return false;
		if (accessGrantDateDT == null) {
			if (other.accessGrantDateDT != null)
				return false;
		} else if (!accessGrantDateDT.equals(other.accessGrantDateDT))
			return false;
		if (accessRemoveDate == null) {
			if (other.accessRemoveDate != null)
				return false;
		} else if (!accessRemoveDate.equals(other.accessRemoveDate))
			return false;
		if (accessRemoveDateDT == null) {
			if (other.accessRemoveDateDT != null)
				return false;
		} else if (!accessRemoveDateDT.equals(other.accessRemoveDateDT))
			return false;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (approvalNote == null) {
			if (other.approvalNote != null)
				return false;
		} else if (!approvalNote.equals(other.approvalNote))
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
		if (dcnSubmittedDate == null) {
			if (other.dcnSubmittedDate != null)
				return false;
		} else if (!dcnSubmittedDate.equals(other.dcnSubmittedDate))
			return false;
		if (dcnSubmittedDateDT == null) {
			if (other.dcnSubmittedDateDT != null)
				return false;
		} else if (!dcnSubmittedDateDT.equals(other.dcnSubmittedDateDT))
			return false;
		if (docketAccessHistoryList == null) {
			if (other.docketAccessHistoryList != null)
				return false;
		} else if (!docketAccessHistoryList.equals(other.docketAccessHistoryList))
			return false;
		if (docketEmployeeName == null) {
			if (other.docketEmployeeName != null)
				return false;
		} else if (!docketEmployeeName.equals(other.docketEmployeeName))
			return false;
		if (docketNo == null) {
			if (other.docketNo != null)
				return false;
		} else if (!docketNo.equals(other.docketNo))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (extUser == null) {
			if (other.extUser != null)
				return false;
		} else if (!extUser.equals(other.extUser))
			return false;
		if (isAccessEligible == null) {
			if (other.isAccessEligible != null)
				return false;
		} else if (!isAccessEligible.equals(other.isAccessEligible))
			return false;
		if (isGrantedAccess == null) {
			if (other.isGrantedAccess != null)
				return false;
		} else if (!isGrantedAccess.equals(other.isGrantedAccess))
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
		if (rejectionNote == null) {
			if (other.rejectionNote != null)
				return false;
		} else if (!rejectionNote.equals(other.rejectionNote))
			return false;
		if (requestAccessId == null) {
			if (other.requestAccessId != null)
				return false;
		} else if (!requestAccessId.equals(other.requestAccessId))
			return false;
		if (requestAccessNote == null) {
			if (other.requestAccessNote != null)
				return false;
		} else if (!requestAccessNote.equals(other.requestAccessNote))
			return false;
		if (roleName == null) {
			if (other.roleName != null)
				return false;
		} else if (!roleName.equals(other.roleName))
			return false;
		if (success != other.success)
			return false;
		if (userId == null) {
			if (other.userId != null)
				return false;
		} else if (!userId.equals(other.userId))
			return false;
		return true;
	}


	public Long getRequestAccessId() {
		return requestAccessId;
	}


	public void setRequestAccessId(Long requestAccessId) {
		this.requestAccessId = requestAccessId;
	}


	public String getUserId() {
		return userId;
	}


	public void setUserId(String userId) {
		this.userId = userId;
	}


	public String getDocketNo() {
		return docketNo;
	}


	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}


	public Boolean getIsGrantedAccess() {
		return isGrantedAccess;
	}


	public void setIsGrantedAccess(Boolean isGrantedAccess) {
		this.isGrantedAccess = isGrantedAccess;
	}



	public Boolean getIsAccessEligible() {
		return isAccessEligible;
	}


	public void setIsAccessEligible(Boolean isAccessEligible) {
		this.isAccessEligible = isAccessEligible;
	}


	public List<ExternalUserRequestDocketAccessHistory> getDocketAccessHistoryList() {
		return docketAccessHistoryList;
	}


	public void setDocketAccessHistoryList(List<ExternalUserRequestDocketAccessHistory> docketAccessHistoryList) {
		this.docketAccessHistoryList = docketAccessHistoryList;
	}


	public String getRoleName() {
		return roleName;
	}


	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}


	public String getRequestAccessNote() {
		return requestAccessNote;
	}


	public void setRequestAccessNote(String requestAccessNote) {
		this.requestAccessNote = requestAccessNote;
	}


	public String getApprovalNote() {
		return approvalNote;
	}


	public void setApprovalNote(String approvalNote) {
		this.approvalNote = approvalNote;
	}


	public String getAccessGrantDate() {
		return accessGrantDate;
	}


	public void setAccessGrantDate(String accessGrantDate) {
		this.accessGrantDate = accessGrantDate;
	}


	public String getAccessRemoveDate() {
		return accessRemoveDate;
	}


	public void setAccessRemoveDate(String accessRemoveDate) {
		this.accessRemoveDate = accessRemoveDate;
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


	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}


	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}


	public Date getCreateDate() {
		return createDate;
	}


	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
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


}