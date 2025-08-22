package com.tn.gov.entity;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity(name = "ScheduleHistoryEntity")
@Table(name = "TNC_CT_SCHD_HST")
public class ScheduleHistoryEntity extends AbstractDateEntity implements Serializable {

	private static final long serialVersionUID = 8775967166378971292L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SCHD_HST_SEQ")
	@SequenceGenerator(name = "SCHD_HST_SEQ", sequenceName = "SCHD_HST_SEQ", allocationSize = 1)
	@Column(name = "SCHD_HST_ID")
	private Long scheduleHistoryId;
	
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
	
	@Column(name = "SCHD_CRTE_DTE")
	private Date scheduleCreateDate;
	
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
	
	@Column(name = "SCHD_UID", updatable=false)
	private String uid;
	
	@Transient
	private String action;

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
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
		return "ScheduleHistoryEntity [scheduleHistoryId=" + scheduleHistoryId + ", scheduleId=" + scheduleId
				+ ", hearingTypeId=" + hearingTypeId + ", claimId=" + claimId + ", startTime=" + startTime
				+ ", endTime=" + endTime + ", hearingMode=" + hearingMode + ", phoneNo=" + phoneNo + ", locationId="
				+ locationId + ", conferenceRoomId=" + conferenceRoomId + ", reminderDays=" + reminderDays
				+ ", trialCtAssignedJudge=" + trialCtAssignedJudge + ", scheduleCreateDate=" + scheduleCreateDate
				+ ", schedulingNeeded=" + schedulingNeeded + ", timeZone=" + timeZone + ", status=" + status
				+ ", scheduleSubTypeId=" + scheduleSubTypeId + ", scheduleSubTypeOther=" + scheduleSubTypeOther
				+ ", statusCode=" + statusCode + ", uid=" + uid + ", action=" + action + "]";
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
