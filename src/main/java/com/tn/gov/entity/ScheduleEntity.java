package com.tn.gov.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "ScheduleEntity")
@Table(name = "TNC_CT_SCHD_MSTR")
public class ScheduleEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775967166378971292L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SCHD_MSTR_SEQ")
	@SequenceGenerator(name = "SCHD_MSTR_SEQ", sequenceName = "SCHD_MSTR_SEQ", allocationSize = 1)
	@Column(name = "SCHD_ID")
	private Long scheduleId;
	
	@Column(name = "HEAR_TYP_ID")
	private Long hearingTypeId;
	@Column(name = "CLM_ID")
	private Long claimId;
	@Column(name = "STRT_TME")
	private Timestamp startTime;
	@Column(name = "END_TME")
	private Timestamp endTime;
	@Column(name = "HEAR_MODE")
	private String hearingMode;
	@Column(name = "PHNE_NBR")
	private String phoneNo;
	@Column(name = "LOC_ID")
	private Long locationId;
	@Column(name = "CNFR_ROOM_ID")
	private Long conferenceRoomId;
	@Column(name = "RMNDR_DAYS")
	private Long reminderDays;
	@Column(name = "TRIAL_CT_ASGN_JUD")
	private String trialCtAssignedJudge;

/*	@Column(name = "HEAR_DTE")
	private Date hearingDate;*/
	
	@Column(name = "SCHD_REQ")
	private Boolean schedulingNeeded;
	@Column(name = "TME_ZNE")
	private String timeZone;
	@Column(name = "STA")
	private String status;
	@Column(name="SCHD_SUB_TYP_ID")
	private Long scheduleSubTypeId;
	@Column(name="SCHD_SUB_TYP_OTHR")
	private String scheduleSubTypeOther;
	@Column(name="SCHD_STA_CDE")
	private String statusCode;
	@Column(name = "IS_AB_MOTION")
	private Boolean isABMotion;
	
	@Column(name = "SCHD_UID", updatable=false)
	private String uid;
	/*@Column(name = "TRL_CRT_SCHD_STA_ID")
	private Long trialCtSchdStatusId;
	*/
	
	@Transient
	private String action;

	
	
	
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + ((action == null) ? 0 : action.hashCode());
		result = prime * result + ((claimId == null) ? 0 : claimId.hashCode());
		result = prime * result + ((conferenceRoomId == null) ? 0 : conferenceRoomId.hashCode());
		result = prime * result + ((endTime == null) ? 0 : endTime.hashCode());
		result = prime * result + ((hearingMode == null) ? 0 : hearingMode.hashCode());
		result = prime * result + ((hearingTypeId == null) ? 0 : hearingTypeId.hashCode());
		result = prime * result + ((isABMotion == null) ? 0 : isABMotion.hashCode());
		result = prime * result + ((locationId == null) ? 0 : locationId.hashCode());
		result = prime * result + ((phoneNo == null) ? 0 : phoneNo.hashCode());
		result = prime * result + ((reminderDays == null) ? 0 : reminderDays.hashCode());
		result = prime * result + ((scheduleId == null) ? 0 : scheduleId.hashCode());
		result = prime * result + ((scheduleSubTypeId == null) ? 0 : scheduleSubTypeId.hashCode());
		result = prime * result + ((scheduleSubTypeOther == null) ? 0 : scheduleSubTypeOther.hashCode());
		result = prime * result + ((schedulingNeeded == null) ? 0 : schedulingNeeded.hashCode());
		result = prime * result + ((startTime == null) ? 0 : startTime.hashCode());
		result = prime * result + ((status == null) ? 0 : status.hashCode());
		result = prime * result + ((statusCode == null) ? 0 : statusCode.hashCode());
		result = prime * result + ((timeZone == null) ? 0 : timeZone.hashCode());
		result = prime * result + ((trialCtAssignedJudge == null) ? 0 : trialCtAssignedJudge.hashCode());
		result = prime * result + ((uid == null) ? 0 : uid.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		ScheduleEntity other = (ScheduleEntity) obj;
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
		if (conferenceRoomId == null) {
			if (other.conferenceRoomId != null)
				return false;
		} else if (!conferenceRoomId.equals(other.conferenceRoomId))
			return false;
		if (endTime == null) {
			if (other.endTime != null)
				return false;
		} else if (!endTime.equals(other.endTime))
			return false;
		if (hearingMode == null) {
			if (other.hearingMode != null)
				return false;
		} else if (!hearingMode.equals(other.hearingMode))
			return false;
		if (hearingTypeId == null) {
			if (other.hearingTypeId != null)
				return false;
		} else if (!hearingTypeId.equals(other.hearingTypeId))
			return false;
		if (isABMotion == null) {
			if (other.isABMotion != null)
				return false;
		} else if (!isABMotion.equals(other.isABMotion))
			return false;
		if (locationId == null) {
			if (other.locationId != null)
				return false;
		} else if (!locationId.equals(other.locationId))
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
		if (schedulingNeeded == null) {
			if (other.schedulingNeeded != null)
				return false;
		} else if (!schedulingNeeded.equals(other.schedulingNeeded))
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
		if (statusCode == null) {
			if (other.statusCode != null)
				return false;
		} else if (!statusCode.equals(other.statusCode))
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
		if (uid == null) {
			if (other.uid != null)
				return false;
		} else if (!uid.equals(other.uid))
			return false;
		return true;
	}

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public Boolean getIsABMotion() {
		return isABMotion;
	}

	public void setIsABMotion(Boolean isABMotion) {
		this.isABMotion = isABMotion;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTimeZone() {
		return timeZone;
	}

	public void setTimeZone(String timeZone) {
		this.timeZone = timeZone;
	}

	public Boolean getSchedulingNeeded() {
		return schedulingNeeded;
	}

	public void setSchedulingNeeded(Boolean schedulingNeeded) {
		this.schedulingNeeded = schedulingNeeded;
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

	public Timestamp getStartTime() {
		return startTime;
	}

	public void setStartTime(Timestamp hearingDateFrom) {
		this.startTime = hearingDateFrom;
	}

	public Timestamp getEndTime() {
		return endTime;
	}

	public void setEndTime(Timestamp hearingDateTo) {
		this.endTime = hearingDateTo;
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


	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}



	@Override
	public String toString() {
		return "ScheduleEntity [scheduleId=" + scheduleId + ", hearingTypeId=" + hearingTypeId + ", claimId=" + claimId
				+ ", startTime=" + startTime + ", endTime=" + endTime + ", hearingMode=" + hearingMode + ", phoneNo="
				+ phoneNo + ", locationId=" + locationId + ", conferenceRoomId=" + conferenceRoomId + ", reminderDays="
				+ reminderDays + ", trialCtAssignedJudge=" + trialCtAssignedJudge + ", schedulingNeeded="
				+ schedulingNeeded + ", timeZone=" + timeZone + ", status=" + status + ", scheduleSubTypeId="
				+ scheduleSubTypeId + ", scheduleSubTypeOther=" + scheduleSubTypeOther + ", statusCode=" + statusCode
				+ ", isABMotion=" + isABMotion + ", uid=" + uid + ", action=" + action + "]";
	}

	public Long getScheduleId() {
		return scheduleId;
	}

	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
	}

	public String getHearingMode() {
		return hearingMode;
	}

	public void setHearingMode(String hearingMode) {
		this.hearingMode = hearingMode;
	}

	public Long getConferenceRoomId() {
		return conferenceRoomId;
	}

	public void setConferenceRoomId(Long conferenceRoomId) {
		this.conferenceRoomId = conferenceRoomId;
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

}
