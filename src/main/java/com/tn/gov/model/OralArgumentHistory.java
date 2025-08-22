package com.tn.gov.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.Date;

public class OralArgumentHistory implements Serializable {

	private static final long serialVersionUID = -1059148740427019578L;
	
	private Long oralArgumentHistoryId;
	private Long oralArgumentId;

	private Long claimId;
	private Long motionId;
	private Timestamp startTime;
	private Timestamp endTime;
	private boolean allDay = false;
	private String oralArgumentMode;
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

	private String oralArgumentDate;
	private String oralArgumentTimeFrom;
	private String oralArgumentTimeTo;

	private Long reminderDays;
	private String oralArgumentTypeDescription;
	private String timeZone;
	
	private String locationCity;
	private String conferenceDescription;

	
	private String phoneLocation;
	
	private String scheduleTime;
	private Date oralArgumentCreateDate;
	private String oralArgumentModeDescription;
	
	
	private Boolean selectedOralArgument;

	
	private String statusCode;
	
	
	
	
	public Long getMotionId() {
		return motionId;
	}

	public void setMotionId(Long motionId) {
		this.motionId = motionId;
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

	
	public Long getReminderDays() {
		return reminderDays;
	}

	public void setReminderDays(Long reminderDays) {
		this.reminderDays = reminderDays;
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

	

	

	public Long getOralArgumentHistoryId() {
		return oralArgumentHistoryId;
	}

	public void setOralArgumentHistoryId(Long oralArgumentHistoryId) {
		this.oralArgumentHistoryId = oralArgumentHistoryId;
	}

	public Long getOralArgumentId() {
		return oralArgumentId;
	}

	public void setOralArgumentId(Long oralArgumentId) {
		this.oralArgumentId = oralArgumentId;
	}

	public String getOralArgumentMode() {
		return oralArgumentMode;
	}

	public void setOralArgumentMode(String oralArgumentMode) {
		this.oralArgumentMode = oralArgumentMode;
	}

	public String getOralArgumentDate() {
		return oralArgumentDate;
	}

	public void setOralArgumentDate(String oralArgumentDate) {
		this.oralArgumentDate = oralArgumentDate;
	}

	public String getOralArgumentTimeFrom() {
		return oralArgumentTimeFrom;
	}

	public void setOralArgumentTimeFrom(String oralArgumentTimeFrom) {
		this.oralArgumentTimeFrom = oralArgumentTimeFrom;
	}

	public String getOralArgumentTimeTo() {
		return oralArgumentTimeTo;
	}

	public void setOralArgumentTimeTo(String oralArgumentTimeTo) {
		this.oralArgumentTimeTo = oralArgumentTimeTo;
	}

	public String getOralArgumentTypeDescription() {
		return oralArgumentTypeDescription;
	}

	public void setOralArgumentTypeDescription(String oralArgumentTypeDescription) {
		this.oralArgumentTypeDescription = oralArgumentTypeDescription;
	}

	public Date getOralArgumentCreateDate() {
		return oralArgumentCreateDate;
	}

	public void setOralArgumentCreateDate(Date oralArgumentCreateDate) {
		this.oralArgumentCreateDate = oralArgumentCreateDate;
	}

	public String getOralArgumentModeDescription() {
		return oralArgumentModeDescription;
	}

	public void setOralArgumentModeDescription(String oralArgumentModeDescription) {
		this.oralArgumentModeDescription = oralArgumentModeDescription;
	}

	public Boolean getSelectedOralArgument() {
		return selectedOralArgument;
	}

	public void setSelectedOralArgument(Boolean selectedOralArgument) {
		this.selectedOralArgument = selectedOralArgument;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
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

	@Override
	public String toString() {
		return "OralArgumentHistory [oralArgumentHistoryId="
				+ oralArgumentHistoryId + ", oralArgumentId=" + oralArgumentId
				+ ", claimId=" + claimId + ", motionId=" + motionId
				+ ", startTime=" + startTime + ", endTime=" + endTime
				+ ", allDay=" + allDay + ", oralArgumentMode="
				+ oralArgumentMode + ", phoneNo=" + phoneNo + ", locationId="
				+ locationId + ", conferenceRoomId=" + conferenceRoomId
				+ ", action=" + action + ", success=" + success + ", error="
				+ error + ", createBy=" + createBy + ", lastUpdateBy="
				+ lastUpdateBy + ", createDate=" + createDate
				+ ", lastUpdateDate=" + lastUpdateDate + ", oralArgumentDate="
				+ oralArgumentDate + ", oralArgumentTimeFrom="
				+ oralArgumentTimeFrom + ", oralArgumentTimeTo="
				+ oralArgumentTimeTo + ", reminderDays=" + reminderDays
				+ ", oralArgumentTypeDescription="
				+ oralArgumentTypeDescription + ", timeZone=" + timeZone
				+ ", locationCity=" + locationCity + ", conferenceDescription="
				+ conferenceDescription + ", phoneLocation=" + phoneLocation
				+ ", scheduleTime=" + scheduleTime
				+ ", oralArgumentCreateDate=" + oralArgumentCreateDate
				+ ", oralArgumentModeDescription="
				+ oralArgumentModeDescription + ", selectedOralArgument="
				+ selectedOralArgument + ", statusCode=" + statusCode + "]";
	}


	
}
