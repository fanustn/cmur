package com.tn.gov.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

public class ScheduleHistory implements Serializable {

	private static final long serialVersionUID = -1059148740427019578L;
	
	private Long scheduleHistoryId;
	private Long scheduleId;

	private Long hearingTypeId;
	private Long claimId;

	private Timestamp startTime;
	private Timestamp endTime;
	private boolean allDay = false;
	private String hearingMode;
	private String phoneNo;
	private Long locationId;
	private Long conferenceRoomId;

	private String action;
	private boolean success;
	private String error;
	private String createBy;
	private String lastUpdateBy;
	private Date createDate;

    private Date lastUpdateDate;

	private String hearingDate;
	private String hearingTimeFrom;
	private String hearingTimeTo;

	private Boolean schedulingNeeded;
	
	private String trialCtAssignedJudge;
	private String appealCtAssignedJudge;

	private Long reminderDays;
	private String hearingTypeDescription;
	private String timeZone;
	
	private String locationCity;
	private String conferenceDescription;
	private String status;
	
	private String phoneLocation;
	
	private String scheduleTime;
	private Date scheduleCreateDate;
	private String hearingModeDescription;
	
	private String trialCtAssignedJudgeName;
	private String appealCtAssignedJudgeName;
	private Boolean selectedSchd;

	private Long scheduleSubTypeId;
	private String scheduleSubTypeOther;
	private String statusCode;
	private String schedulesubTypeDescription;

	private String uid;

	
	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}	
	public String getSchedulesubTypeDescription() {
		return schedulesubTypeDescription;
	}

	public void setSchedulesubTypeDescription(String schedulesubTypeDescription) {
		this.schedulesubTypeDescription = schedulesubTypeDescription;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public Long getScheduleSubTypeId() {
		return scheduleSubTypeId;
	}

	public void setScheduleSubTypeId(Long scheduleSubTypeId) {
		this.scheduleSubTypeId = scheduleSubTypeId;
	}

	public String getScheduleSubTypeOther() {
		return scheduleSubTypeOther;
	}

	public void setScheduleSubTypeOther(String scheduleSubTypeOther) {
		this.scheduleSubTypeOther = scheduleSubTypeOther;
	}

	public Long getScheduleHistoryId() {
		return scheduleHistoryId;
	}

	public void setScheduleHistoryId(Long scheduleHistoryId) {
		this.scheduleHistoryId = scheduleHistoryId;
	}

	public Date getScheduleCreateDate() {
		return scheduleCreateDate;
	}

	public void setScheduleCreateDate(Date scheduleCreateDate) {
		this.scheduleCreateDate = scheduleCreateDate;
	}

	public Boolean getSelectedSchd() {
		return selectedSchd;
	}

	public void setSelectedSchd(Boolean selectedSchd) {
		this.selectedSchd = selectedSchd;
	}

	public String getHearingModeDescription() {
		return hearingModeDescription;
	}

	public String getTrialCtAssignedJudgeName() {
		return trialCtAssignedJudgeName;
	}

	public void setTrialCtAssignedJudgeName(String trialCtAssignedJudgeName) {
		this.trialCtAssignedJudgeName = trialCtAssignedJudgeName;
	}

	public String getAppealCtAssignedJudgeName() {
		return appealCtAssignedJudgeName;
	}

	public void setAppealCtAssignedJudgeName(String appealCtAssignedJudgeName) {
		this.appealCtAssignedJudgeName = appealCtAssignedJudgeName;
	}

	public void setHearingModeDescription(String hearingModeDescription) {
		this.hearingModeDescription = hearingModeDescription;
	}

	public String getScheduleTime() {
		return scheduleTime;
	}

	public void setScheduleTime(String scheduleTime) {
		this.scheduleTime = scheduleTime;
	}

	public String getPhoneLocation() {
		return phoneLocation;
	}

	public void setPhoneLocation(String phoneLocation) {
		this.phoneLocation = phoneLocation;
	}

	public String getLocationCity() {
		return locationCity;
	}

	public void setLocationCity(String locationCity) {
		this.locationCity = locationCity;
	}

	public String getConferenceDescription() {
		return conferenceDescription;
	}

	public void setConferenceDescription(String conferenceDescription) {
		this.conferenceDescription = conferenceDescription;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getTimeZone() {
		return timeZone;
	}

	public void setTimeZone(String timeZone) {
		this.timeZone = timeZone;
	}

	public String getHearingTypeDescription() {
		return hearingTypeDescription;
	}

	public void setHearingTypeDescription(String hearingTypeDescription) {
		this.hearingTypeDescription = hearingTypeDescription;
	}

	public Long getReminderDays() {
		return reminderDays;
	}

	public void setReminderDays(Long reminderDays) {
		this.reminderDays = reminderDays;
	}

	public String getTrialCtAssignedJudge() {
		return trialCtAssignedJudge;
	}

	public void setTrialCtAssignedJudge(String trialCtAssignedJudge) {
		this.trialCtAssignedJudge = trialCtAssignedJudge;
	}

	public String getAppealCtAssignedJudge() {
		return appealCtAssignedJudge;
	}

	public void setAppealCtAssignedJudge(String appealCtAssignedJudge) {
		this.appealCtAssignedJudge = appealCtAssignedJudge;
	}

	public Boolean getSchedulingNeeded() {
		return schedulingNeeded;
	}

	public void setSchedulingNeeded(Boolean schedulingNeeded) {
		this.schedulingNeeded = schedulingNeeded;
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

	public boolean getSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public Long getConferenceRoomId() {
		return conferenceRoomId;
	}

	public void setConferenceRoomId(Long conferenceRoomId) {
		this.conferenceRoomId = conferenceRoomId;
	}

	public Long getHearingTypeId() {
		return hearingTypeId;
	}

	public void setHearingTypeId(Long schedulingTypeId) {
		this.hearingTypeId = schedulingTypeId;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public boolean isAllDay() {
		return allDay;
	}

	public void setAllDay(boolean allDay) {
		this.allDay = allDay;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public Long getLocationId() {
		return locationId;
	}

	public void setLocationId(Long locationId) {
		this.locationId = locationId;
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

	public Long getScheduleId() {
		return scheduleId;
	}

	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
	}

	public String getHearingDate() {
		return hearingDate;
	}

	public void setHearingDate(String hearingDate) {
		this.hearingDate = hearingDate;
	}

	public String getHearingTimeFrom() {
		return hearingTimeFrom;
	}

	public void setHearingTimeFrom(String hearingTimeFrom) {
		this.hearingTimeFrom = hearingTimeFrom;
	}

	public String getHearingTimeTo() {
		return hearingTimeTo;
	}

	public void setHearingTimeTo(String hearingTimeTo) {
		this.hearingTimeTo = hearingTimeTo;
	}

	public Timestamp getStartTime() {
		return startTime;
	}

	public void setStartTime(Timestamp startTime) {
		this.startTime = startTime;
	}

	public Timestamp getEndTime() {
		return endTime;
	}

	public void setEndTime(Timestamp endTime) {
		this.endTime = endTime;
	}


	public String getHearingMode() {
		return hearingMode;
	}

	public void setHearingMode(String hearingMode) {
		this.hearingMode = hearingMode;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + (allDay ? 1231 : 1237);
		result = prime
				* result
				+ ((appealCtAssignedJudge == null) ? 0 : appealCtAssignedJudge
						.hashCode());
		result = prime
				* result
				+ ((appealCtAssignedJudgeName == null) ? 0
						: appealCtAssignedJudgeName.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime
				* result
				+ ((conferenceDescription == null) ? 0 : conferenceDescription
						.hashCode());
		result = prime
				* result
				+ ((conferenceRoomId == null) ? 0 : conferenceRoomId.hashCode());
		result = prime * result
				+ ((createBy == null) ? 0 : createBy.hashCode());
		result = prime * result
				+ ((createDate == null) ? 0 : createDate.hashCode());
		result = prime * result + ((endTime == null) ? 0 : endTime.hashCode());
		result = prime * result + ((error == null) ? 0 : error.hashCode());
		result = prime * result
				+ ((hearingDate == null) ? 0 : hearingDate.hashCode());
		result = prime * result
				+ ((hearingMode == null) ? 0 : hearingMode.hashCode());
		result = prime
				* result
				+ ((hearingModeDescription == null) ? 0
						: hearingModeDescription.hashCode());
		result = prime * result
				+ ((hearingTimeFrom == null) ? 0 : hearingTimeFrom.hashCode());
		result = prime * result
				+ ((hearingTimeTo == null) ? 0 : hearingTimeTo.hashCode());
		result = prime
				* result
				+ ((hearingTypeDescription == null) ? 0
						: hearingTypeDescription.hashCode());
		result = prime * result
				+ ((hearingTypeId == null) ? 0 : hearingTypeId.hashCode());
		result = prime * result
				+ ((lastUpdateBy == null) ? 0 : lastUpdateBy.hashCode());
		result = prime * result
				+ ((lastUpdateDate == null) ? 0 : lastUpdateDate.hashCode());
		result = prime * result
				+ ((locationCity == null) ? 0 : locationCity.hashCode());
		result = prime * result
				+ ((locationId == null) ? 0 : locationId.hashCode());
		result = prime * result
				+ ((phoneLocation == null) ? 0 : phoneLocation.hashCode());
		result = prime * result + ((phoneNo == null) ? 0 : phoneNo.hashCode());
		result = prime * result
				+ ((reminderDays == null) ? 0 : reminderDays.hashCode());
		result = prime
				* result
				+ ((scheduleCreateDate == null) ? 0 : scheduleCreateDate
						.hashCode());
		result = prime
				* result
				+ ((scheduleHistoryId == null) ? 0 : scheduleHistoryId
						.hashCode());
		result = prime * result
				+ ((scheduleId == null) ? 0 : scheduleId.hashCode());
		result = prime
				* result
				+ ((scheduleSubTypeId == null) ? 0 : scheduleSubTypeId
						.hashCode());
		result = prime
				* result
				+ ((scheduleSubTypeOther == null) ? 0 : scheduleSubTypeOther
						.hashCode());
		result = prime * result
				+ ((scheduleTime == null) ? 0 : scheduleTime.hashCode());
		result = prime
				* result
				+ ((schedulingNeeded == null) ? 0 : schedulingNeeded.hashCode());
		result = prime * result
				+ ((selectedSchd == null) ? 0 : selectedSchd.hashCode());
		result = prime * result
				+ ((startTime == null) ? 0 : startTime.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + (success ? 1231 : 1237);
		result = prime * result
				+ ((timeZone == null) ? 0 : timeZone.hashCode());
		result = prime
				* result
				+ ((trialCtAssignedJudge == null) ? 0 : trialCtAssignedJudge
						.hashCode());
		result = prime
				* result
				+ ((trialCtAssignedJudgeName == null) ? 0
						: trialCtAssignedJudgeName.hashCode());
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
		ScheduleHistory other = (ScheduleHistory) obj;
		if (action == null) {
			if (other.action != null)
				return false;
		} else if (!action.equals(other.action))
			return false;
		if (allDay != other.allDay)
			return false;
		if (appealCtAssignedJudge == null) {
			if (other.appealCtAssignedJudge != null)
				return false;
		} else if (!appealCtAssignedJudge.equals(other.appealCtAssignedJudge))
			return false;
		if (appealCtAssignedJudgeName == null) {
			if (other.appealCtAssignedJudgeName != null)
				return false;
		} else if (!appealCtAssignedJudgeName
				.equals(other.appealCtAssignedJudgeName))
			return false;
		if (claimId == null) {
			if (other.claimId != null)
				return false;
		} else if (!claimId.equals(other.claimId))
			return false;
		if (conferenceDescription == null) {
			if (other.conferenceDescription != null)
				return false;
		} else if (!conferenceDescription.equals(other.conferenceDescription))
			return false;
		if (conferenceRoomId == null) {
			if (other.conferenceRoomId != null)
				return false;
		} else if (!conferenceRoomId.equals(other.conferenceRoomId))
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
		if (endTime == null) {
			if (other.endTime != null)
				return false;
		} else if (!endTime.equals(other.endTime))
			return false;
		if (error == null) {
			if (other.error != null)
				return false;
		} else if (!error.equals(other.error))
			return false;
		if (hearingDate == null) {
			if (other.hearingDate != null)
				return false;
		} else if (!hearingDate.equals(other.hearingDate))
			return false;
		if (hearingMode == null) {
			if (other.hearingMode != null)
				return false;
		} else if (!hearingMode.equals(other.hearingMode))
			return false;
		if (hearingModeDescription == null) {
			if (other.hearingModeDescription != null)
				return false;
		} else if (!hearingModeDescription.equals(other.hearingModeDescription))
			return false;
		if (hearingTimeFrom == null) {
			if (other.hearingTimeFrom != null)
				return false;
		} else if (!hearingTimeFrom.equals(other.hearingTimeFrom))
			return false;
		if (hearingTimeTo == null) {
			if (other.hearingTimeTo != null)
				return false;
		} else if (!hearingTimeTo.equals(other.hearingTimeTo))
			return false;
		if (hearingTypeDescription == null) {
			if (other.hearingTypeDescription != null)
				return false;
		} else if (!hearingTypeDescription.equals(other.hearingTypeDescription))
			return false;
		if (hearingTypeId == null) {
			if (other.hearingTypeId != null)
				return false;
		} else if (!hearingTypeId.equals(other.hearingTypeId))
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
		if (locationCity == null) {
			if (other.locationCity != null)
				return false;
		} else if (!locationCity.equals(other.locationCity))
			return false;
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
			return false;
		if (phoneLocation == null) {
			if (other.phoneLocation != null)
				return false;
		} else if (!phoneLocation.equals(other.phoneLocation))
			return false;
		if (phoneNo == null) {
			if (other.phoneNo != null)
				return false;
		} else if (!phoneNo.equals(other.phoneNo))
			return false;
		if (reminderDays == null) {
			if (other.reminderDays != null)
				return false;
		} else if (!reminderDays.equals(other.reminderDays))
			return false;
		if (scheduleCreateDate == null) {
			if (other.scheduleCreateDate != null)
				return false;
		} else if (!scheduleCreateDate.equals(other.scheduleCreateDate))
			return false;
		if (scheduleHistoryId == null) {
			if (other.scheduleHistoryId != null)
				return false;
		} else if (!scheduleHistoryId.equals(other.scheduleHistoryId))
			return false;
		if (scheduleId == null) {
			if (other.scheduleId != null)
				return false;
		} else if (!scheduleId.equals(other.scheduleId))
			return false;
		if (scheduleSubTypeId == null) {
			if (other.scheduleSubTypeId != null)
				return false;
		} else if (!scheduleSubTypeId.equals(other.scheduleSubTypeId))
			return false;
		if (scheduleSubTypeOther == null) {
			if (other.scheduleSubTypeOther != null)
				return false;
		} else if (!scheduleSubTypeOther.equals(other.scheduleSubTypeOther))
			return false;
		if (scheduleTime == null) {
			if (other.scheduleTime != null)
				return false;
		} else if (!scheduleTime.equals(other.scheduleTime))
			return false;
		if (schedulingNeeded == null) {
			if (other.schedulingNeeded != null)
				return false;
		} else if (!schedulingNeeded.equals(other.schedulingNeeded))
			return false;
		if (selectedSchd == null) {
			if (other.selectedSchd != null)
				return false;
		} else if (!selectedSchd.equals(other.selectedSchd))
			return false;
		if (startTime == null) {
			if (other.startTime != null)
				return false;
		} else if (!startTime.equals(other.startTime))
			return false;
		if (status == null) {
			if (other.status != null)
				return false;
		} else if (!status.equals(other.status))
			return false;
		if (success != other.success)
			return false;
		if (timeZone == null) {
			if (other.timeZone != null)
				return false;
		} else if (!timeZone.equals(other.timeZone))
			return false;
		if (trialCtAssignedJudge == null) {
			if (other.trialCtAssignedJudge != null)
				return false;
		} else if (!trialCtAssignedJudge.equals(other.trialCtAssignedJudge))
			return false;
		if (trialCtAssignedJudgeName == null) {
			if (other.trialCtAssignedJudgeName != null)
				return false;
		} else if (!trialCtAssignedJudgeName
				.equals(other.trialCtAssignedJudgeName))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "ScheduleHistory [scheduleHistoryId=" + scheduleHistoryId + ", scheduleId=" + scheduleId
				+ ", hearingTypeId=" + hearingTypeId + ", claimId=" + claimId + ", startTime=" + startTime
				+ ", endTime=" + endTime + ", allDay=" + allDay + ", hearingMode=" + hearingMode + ", phoneNo="
				+ phoneNo + ", locationId=" + locationId + ", conferenceRoomId=" + conferenceRoomId + ", action="
				+ action + ", success=" + success + ", error=" + error + ", createBy=" + createBy + ", lastUpdateBy="
				+ lastUpdateBy + ", createDate=" + createDate + ", lastUpdateDate=" + lastUpdateDate + ", hearingDate="
				+ hearingDate + ", hearingTimeFrom=" + hearingTimeFrom + ", hearingTimeTo=" + hearingTimeTo
				+ ", schedulingNeeded=" + schedulingNeeded + ", trialCtAssignedJudge=" + trialCtAssignedJudge
				+ ", appealCtAssignedJudge=" + appealCtAssignedJudge + ", reminderDays=" + reminderDays
				+ ", hearingTypeDescription=" + hearingTypeDescription + ", timeZone=" + timeZone + ", locationCity="
				+ locationCity + ", conferenceDescription=" + conferenceDescription + ", status=" + status
				+ ", phoneLocation=" + phoneLocation + ", scheduleTime=" + scheduleTime + ", scheduleCreateDate="
				+ scheduleCreateDate + ", hearingModeDescription=" + hearingModeDescription
				+ ", trialCtAssignedJudgeName=" + trialCtAssignedJudgeName + ", appealCtAssignedJudgeName="
				+ appealCtAssignedJudgeName + ", selectedSchd=" + selectedSchd + ", scheduleSubTypeId="
				+ scheduleSubTypeId + ", scheduleSubTypeOther=" + scheduleSubTypeOther + ", statusCode=" + statusCode
				+ ", schedulesubTypeDescription=" + schedulesubTypeDescription + ", uid=" + uid + "]";
	}

}
