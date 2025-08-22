package com.tn.gov.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;


public class ClaimSummaryForReport  {
	private static final long serialVersionUID = -2273662764927283940L;

	private Long claimSummaryId;

	private Long claimId;
	private String docketNo;
	private String eventDate;
	
   	private String eventDescription;
    
	private String eventDetail;
	
	private String createBy;
	private String updateBy;
	@JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd")
	private Date lastUpdateDate;
	private Date createDate;
	
	private String action;
	
	private String success = "";
	private String error = "";
	

	private List<ClaimSummary> claimSummaryList = new ArrayList<ClaimSummary> ();
	
	private List<ClaimSummaryForCSV> claimSummaryCSVList = new ArrayList<ClaimSummaryForCSV> ();
	
	
	public String getDocketNo() {
		return docketNo;
	}

	public void setDocketNo(String docketNo) {
		this.docketNo = docketNo;
	}

	public List<ClaimSummaryForCSV> getClaimSummaryCSVList() {
		return claimSummaryCSVList;
	}

	public void setClaimSummaryCSVList(List<ClaimSummaryForCSV> claimSummaryCSVList) {
		this.claimSummaryCSVList = claimSummaryCSVList;
	}

	public List<ClaimSummary> getClaimSummaryList() {
		return claimSummaryList;
	}

	public void setClaimSummaryList(List<ClaimSummary> claimSummaryList) {
		this.claimSummaryList = claimSummaryList;
	}

	public String getSuccess() {
		return success;
	}

	public void setSuccess(String success) {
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

	public Long getClaimSummaryId() {
		return claimSummaryId;
	}

	public void setClaimSummaryId(Long claimSummaryId) {
		this.claimSummaryId = claimSummaryId;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public String getEventDate() {
		return eventDate;
	}

	public void setEventDate(String eventDate) {
		this.eventDate = eventDate;
	}

	public String getEventDescription() {
		return eventDescription;
	}

	public void setEventDescription(String eventDescription) {
		this.eventDescription = eventDescription;
	}

	public String getEventDetail() {
		return eventDetail;
	}

	public void setEventDetail(String eventDetail) {
		this.eventDetail = eventDetail;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result
				+ ((claimSummaryId == null) ? 0 : claimSummaryId.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result
				+ ((eventDate == null) ? 0 : eventDate.hashCode());
		result = prime
				* result
				+ ((eventDescription == null) ? 0 : eventDescription.hashCode());
		result = prime * result
				+ ((eventDetail == null) ? 0 : eventDetail.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result + ((success == null) ? 0 : success.hashCode());
		result = prime * result
				+ ((updateBy == null) ? 0 : updateBy.hashCode());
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
		ClaimSummaryForReport other = (ClaimSummaryForReport) obj;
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
		if (claimSummaryId == null) {
			if (other.claimSummaryId != null)
				return false;
		} else if (!claimSummaryId.equals(other.claimSummaryId))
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
		if (eventDate == null) {
			if (other.eventDate != null)
				return false;
		} else if (!eventDate.equals(other.eventDate))
			return false;
		if (eventDescription == null) {
			if (other.eventDescription != null)
				return false;
		} else if (!eventDescription.equals(other.eventDescription))
			return false;
		if (eventDetail == null) {
			if (other.eventDetail != null)
				return false;
		} else if (!eventDetail.equals(other.eventDetail))
			return false;
		if (lastUpdateDate == null) {
			if (other.lastUpdateDate != null)
				return false;
		} else if (!lastUpdateDate.equals(other.lastUpdateDate))
			return false;
		if (success == null) {
			if (other.success != null)
				return false;
		} else if (!success.equals(other.success))
			return false;
		if (updateBy == null) {
			if (other.updateBy != null)
				return false;
		} else if (!updateBy.equals(other.updateBy))
			return false;
		return true;
	}

	public String getCreateBy() {
		return createBy;
	}

	public void setCreateBy(String createBy) {
		this.createBy = createBy;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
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

	@Override
	public String toString() {
		return "ClaimSummary [claimSummaryId=" + claimSummaryId + ", claimId="
				+ claimId + ", eventDate=" + eventDate + ", eventDescription="
				+ eventDescription + ", eventDetail=" + eventDetail
				+ ", createBy=" + createBy + ", updateBy=" + updateBy
				+ ", lastUpdateDate=" + lastUpdateDate + ", createDate="
				+ createDate + ", action=" + action + ", success=" + success
				+ ", error=" + error + "]";
	}



}